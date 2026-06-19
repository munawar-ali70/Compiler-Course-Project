package main;

import gui.LexicalAnalyzerGUI;

public class Main {

    public static void main(String[] args) {

        new LexicalAnalyzerGUI();
    }
}


// To compile and run the project, you can use the following commands in the terminal:
// javac -d bin src/main/Main.java src/gui/*.java src/lexer/*.java src/symboltable/*.java
// java -cp bin main.Main