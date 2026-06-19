package lexer;

import java.util.*;

public class Lexer {

    private List<Token> tokens = new ArrayList<>();
    private List<LexicalError> errors = new ArrayList<>();

 public void analyze(String sourceCode) {

    tokens.clear();
    errors.clear();

    sourceCode = sourceCode.replace("\r\n", "\n").replace("\r", "\n");
    StringBuilder buffer = new StringBuilder();
    int lineNumber = 1;

    for (int i = 0; i < sourceCode.length(); i++) {

        char ch = sourceCode.charAt(i);

        if (ch == '\n') {
            lineNumber++;
            continue;
        }

        // Ignore spaces and tabs
        if (Character.isWhitespace(ch)) {
            continue;
        }

        // IDENTIFIER or FUNCTION
        if (Character.isLetter(ch) || ch == '_') {

            buffer.setLength(0);

            while (i < sourceCode.length() &&
                   (Character.isLetterOrDigit(sourceCode.charAt(i)) || sourceCode.charAt(i) == '_')) {

                buffer.append(sourceCode.charAt(i));
                i++;
            }
            i--;

            String word = buffer.toString();
            int nextIndex = i + 1;
            while (nextIndex < sourceCode.length() && Character.isWhitespace(sourceCode.charAt(nextIndex))) {
                nextIndex++;
            }

            if (nextIndex < sourceCode.length() && sourceCode.charAt(nextIndex) == '(') {
                tokens.add(new Token(word, "FUNCTION", lineNumber));
            } else {
                tokens.add(new Token(word, "IDENTIFIER", lineNumber));
            }
        }

        // STRING LITERAL
        else if (ch == '"') {
            buffer.setLength(0);
            buffer.append(ch);
            i++;

            while (i < sourceCode.length() && sourceCode.charAt(i) != '"') {
                char current = sourceCode.charAt(i);
                buffer.append(current);
                if (current == '\n') {
                    lineNumber++;
                }
                i++;
            }

            if (i < sourceCode.length() && sourceCode.charAt(i) == '"') {
                buffer.append('"');
                tokens.add(new Token(buffer.toString(), "STRING", lineNumber));
            } else {
                errors.add(new LexicalError("Unterminated string literal", lineNumber));
            }
        }

        // NUMBER
        else if (Character.isDigit(ch)) {

            buffer.setLength(0);

            while (i < sourceCode.length() && Character.isDigit(sourceCode.charAt(i))) {
                buffer.append(sourceCode.charAt(i));
                i++;
            }
            i--;

            tokens.add(new Token(buffer.toString(), "NUMBER", lineNumber));
        }

        // OPERATORS
        else if ("=+-*/<>!".indexOf(ch) != -1) {
            tokens.add(new Token(String.valueOf(ch), "OPERATOR", lineNumber));
        }

        // SYMBOLS / DELIMITERS
        else if (";(){}".indexOf(ch) != -1) {
            tokens.add(new Token(String.valueOf(ch), "SYMBOL", lineNumber));
        }

        // INVALID CHARACTER
        else {
            errors.add(new LexicalError("Invalid character: " + ch, lineNumber));
        }
    }
}

    public List<Token> getTokens() {
        return tokens;
    }

    public List<LexicalError> getErrors() {
        return errors;
    }
}
