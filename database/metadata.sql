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

INSERT INTO `execution` (`id`, `name`, `is_active`)
VALUES (NULL, 'Sample1', 1),
       (NULL, 'Sample2', 0);

INSERT INTO `processing_type` (`id`, `code`, `name`)
VALUES (NULL, 'LOGFILTER', 'Log filter'),
       (NULL, 'PROCESSINGLOGICSYMBOL', 'Processing Logic Symbol');

INSERT INTO `duplicate_removal` (`id`, `is_count`, `count_key`)
VALUES (NULL, 10.5, 'SampleDR1'),
       (NULL, 22.4, 'SampleDR2');

INSERT INTO `processing_logic_symbol` (`id`, `code`, `name`, `symbol`)
VALUES (NULL, 'AND', 'and', '&'),
       (NULL, 'OR', 'or', 'OR'),
       (NULL, 'STARTBRACKET', 'start_bracket', '('),
       (NULL, 'ENDBRACKET', 'end_bracket', ')');


INSERT INTO `log_filter` (`id`, `is_active`, `exact_like`, `filter_type`, `include_exclude`, `log_string`)
VALUES ('1', '1', '1', '1', '1', 'IP:127.0.0.1'),
('2', '1', '2', '1', '1', 'IP:127.0.0.1'),
('3', '1', '1', '1', '2', 'IP:127.0.0.1'),
('4', '1', '2', '1', '2', 'IP:127.0.0.1'),
('5', '1', '1', '2', '1', 'IP'),
('6', '1', '2', '2', '1', 'IP'),
('7', '1', '1', '2', '2', 'IP'),
('8', '1', '2', '2', '2', 'IP'),
('9', '1', '3', 'IP:127.0.0.1'),
('10', '1', '3', 'IP');

INSERT INTO `processing_logic_symbol` (`id`, `code`, `name`, `symbol`) VALUES ('1', 'AND', 'AND', 'OR');
INSERT INTO `processing_logic_symbol` (`id`, `code`, `name`, `symbol`) VALUES ('2', 'OR', 'OR', 'OR');
INSERT INTO `processing_logic_symbol` (`id`, `code`, `name`, `symbol`) VALUES ('3', 'START_BRACKET', 'START_BRACKET', '(');
INSERT INTO `processing_logic_symbol` (`id`, `code`, `name`, `symbol`) VALUES ('4', 'END_BRACKET', 'END_BRACKET', ')');

INSERT INTO `processing_logic` (`id`, `order_number`, `execution`, `processing_logic_symbol`, `processing_type`,
                                `log_filter`, `is_active`, `created_at`, `created_by`, `updated_at`, `updated_by`)
VALUES (NULL, 1, 1, 2, 2, 1, 1, NULL, NULL, NULL, NULL),
       (NULL, 2, 2, 2, 1, 1, 1, NULL, NULL, NULL, NULL);

-- {
--     "status": true,
--     "error_code": null,
--     "message": "",
--     "content": {
--         "data": [
--             {
--             "processing_type": "PROCESSING_LOGIC_SYMBOL",
--             "id": 3,
--             "order_number": 1
--             },
--             {
--             "processing_type": "LOG_FILTER",
--             "id": 2,
--             "order_number": 2
--             },
--             {
--             "processing_type": "PROCESSING_LOGIC_SYMBOL",
--             "id": 1,
--             "order_number": 2
--             }
--         ]
--     }
-- }