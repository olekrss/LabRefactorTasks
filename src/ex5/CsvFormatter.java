package ex5;

import java.util.StringJoiner;

public class CsvFormatter {
    private static final char DELIMITER = ',';
    private static final char QUOTE = '"';

    public String formatLine(String[] fields) {
        if (fields.length == 0) {
            return "";
        }
        StringJoiner joiner = new StringJoiner(String.valueOf(DELIMITER));
        for (String field : fields) {
            joiner.add(formatField(field));
        }
        return joiner.toString();
    }

    public String formatField(String field) {
        if (requiresQuoting(field)) {
            return QUOTE + escapeQuotes(field) + QUOTE;
        }
        return field;
    }

    private boolean requiresQuoting(String field) {
        return field.indexOf(DELIMITER) != -1 || field.indexOf(QUOTE) != -1;
    }

    private String escapeQuotes(String field) {
        return field.replace("\"", "\"\"");
    }
}
