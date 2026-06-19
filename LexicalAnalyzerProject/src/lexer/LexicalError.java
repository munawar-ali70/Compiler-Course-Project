package lexer;

public class LexicalError {

    private String message;
    private int lineNumber;

    public LexicalError(String message, int lineNumber) {
        this.message = message;
        this.lineNumber = lineNumber;
    }

    public String getMessage() {
        return "Line " + lineNumber + ": " + message;
    }

    public int getLineNumber() {
        return lineNumber;
    }
}