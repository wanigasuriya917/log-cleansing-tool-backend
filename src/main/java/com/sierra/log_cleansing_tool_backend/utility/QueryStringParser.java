package com.sierra.log_cleansing_tool_backend.utility;

import org.elasticsearch.index.query.BoolQueryBuilder;
import org.elasticsearch.index.query.QueryBuilder;
import org.elasticsearch.index.query.QueryBuilders;
import org.elasticsearch.index.query.WildcardQueryBuilder;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class QueryStringParser {

	public static BoolQueryBuilder parseQueryString(String queryString) {
		if (queryString == null || queryString.trim().isEmpty()) {
			return QueryBuilders.boolQuery();
		}
		List<String> tokens = tokenize(queryString);
		Parser parser = new Parser(tokens);
		QueryBuilder qb = parser.parseExpression();
		// Always wrap into a Bool for consistent composition by callers
		if (qb instanceof BoolQueryBuilder) {
			return (BoolQueryBuilder) qb;
		}
		return QueryBuilders.boolQuery().must(qb);
	}

	private static List<String> tokenize(String input) {
		List<String> tokens = new ArrayList<>();
		StringBuilder current = new StringBuilder();
		for (int i = 0; i < input.length(); i++) {
			char c = input.charAt(i);
			if (Character.isWhitespace(c)) {
				flush(current, tokens);
				continue;
			}
			if (c == '(' || c == ')') {
				flush(current, tokens);
				tokens.add(String.valueOf(c));
				continue;
			}
			current.append(c);
		}
		flush(current, tokens);
		return normalizeOperators(tokens);
	}

	private static void flush(StringBuilder current, List<String> tokens) {
		if (current.length() > 0) {
			tokens.add(current.toString());
			current.setLength(0);
		}
	}

	private static List<String> normalizeOperators(List<String> tokens) {
		List<String> result = new ArrayList<>(tokens.size());
		for (String t : tokens) {
			if (t.equalsIgnoreCase("AND")) result.add("AND");
			else if (t.equalsIgnoreCase("OR")) result.add("OR");
			else result.add(t);
		}
		return result;
	}

	private static class Parser {
		private final List<String> tokens;
		private int pos = 0;

		Parser(List<String> tokens) { this.tokens = tokens; }

		QueryBuilder parseExpression() {
			return parseOr();
		}

		private QueryBuilder parseOr() {
			QueryBuilder left = parseAnd();
			List<QueryBuilder> shoulds = new ArrayList<>();
			shoulds.add(asBool(left));
			while (match("OR")) {
				QueryBuilder right = parseAnd();
				shoulds.add(asBool(right));
			}
			if (shoulds.size() == 1) {
				return shoulds.get(0);
			}
			BoolQueryBuilder or = QueryBuilders.boolQuery();
			for (QueryBuilder qb : shoulds) {
				or.should(qb);
			}
			or.minimumShouldMatch(1);
			return or;
		}

		private QueryBuilder parseAnd() {
			QueryBuilder left = parsePrimary();
			List<QueryBuilder> musts = new ArrayList<>();
			musts.add(asBool(left));
			while (match("AND")) {
				QueryBuilder right = parsePrimary();
				musts.add(asBool(right));
			}
			if (musts.size() == 1) {
				return musts.get(0);
			}
			BoolQueryBuilder and = QueryBuilders.boolQuery();
			for (QueryBuilder qb : musts) {
				and.must(qb);
			}
			return and;
		}

		private QueryBuilder parsePrimary() {
			if (match("(")) {
				QueryBuilder inner = parseExpression();
				expect(")");
				return inner;
			}
			// TERM
			String term = expectTerm();
			return createQueryForTerm(term);
		}

		private boolean match(String expected) {
			if (pos < tokens.size() && tokens.get(pos).equals(expected)) {
				pos++;
				return true;
			}
			return false;
		}

		private void expect(String expected) {
			if (!match(expected)) {
				// Best-effort recovery: when unexpected, just continue.
			}
		}

		private String expectTerm() {
			if (pos >= tokens.size()) return "";
			String t = tokens.get(pos);
			if (t.equals("AND") || t.equals("OR") || t.equals(")") || t.equals("(")) {
				return ""; // empty term if malformed
			}
			pos++;
			return t;
		}

		private BoolQueryBuilder asBool(QueryBuilder qb) {
			if (qb instanceof BoolQueryBuilder) return (BoolQueryBuilder) qb;
			return QueryBuilders.boolQuery().must(qb);
		}

		private QueryBuilder createQueryForTerm(String token) {
			String trimmed = token == null ? "" : token.trim();
			if (trimmed.isEmpty()) {
				return QueryBuilders.matchAllQuery();
			}
			int colonIdx = trimmed.indexOf(':');
			if (colonIdx > 0 && colonIdx < trimmed.length() - 1) {
				String key = trimmed.substring(0, colonIdx).trim();
				String value = trimmed.substring(colonIdx + 1).trim();
				List<String> mappedKeys = mapAliasKeys(key);
				if (mappedKeys.size() == 1 && mappedKeys.get(0).equals("__RAW__")) {
					// No alias mapping: use the provided key as-is
					return QueryBuilders.wildcardQuery("message.keyword", "*" + key + "=" + value + "*");
				}
				// Build OR over mapped keys
				BoolQueryBuilder should = QueryBuilders.boolQuery();
				for (String mk : mappedKeys) {
					WildcardQueryBuilder wc = QueryBuilders.wildcardQuery("message.keyword", "*" + mk + "=" + value + "*");
					should.should(wc);
				}
				should.minimumShouldMatch(1);
				return should;
			}
			// Bare token: case-insensitive match against message by lowercasing the token
			String lowered = trimmed.toLowerCase();
			return QueryBuilders.wildcardQuery("message.keyword", "*" + lowered + "*");
		}

		private List<String> mapAliasKeys(String key) {
			String upper = key.toUpperCase();
			switch (upper) {
				case "IP":
					return Arrays.asList("srcip", "dstip", "tranip");
				case "PORT":
					return Arrays.asList("srcport", "dstport", "tranport");
				case "COUNTRY":
					return Arrays.asList("srccountry", "dstcountry");
				case "INTF":
					return Arrays.asList("srcintf", "dstintf");
				default:
					return Arrays.asList("__RAW__");
			}
		}
	}
}
