INSERT INTO `filter_type` (`id`, `code`, `name`)
VALUES (NULL, 'KEY_VALUE_FILTER', 'Key:Value filter'),
       (NULL, 'KEYWORD_FILTER', 'Keyword filter'),
       (NULL, 'LOG_FIELD_REMOVE', 'Log field remove');

INSERT INTO `exact_like` (`id`, `code`, `name`)
VALUES (NULL, 'EXACT', 'exact'),
       (NULL, 'LIKE', 'like');

INSERT INTO `include_exclude` (`id`, `code`, `name`)
VALUES (NULL, 'INCLUDE', 'include'),
       (NULL, 'EXCLUDE', 'exclude');