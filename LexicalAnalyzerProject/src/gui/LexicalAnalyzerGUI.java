package gui;

import lexer.Lexer;
import lexer.Token;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.File;
import java.util.Scanner;

public class LexicalAnalyzerGUI extends JFrame {

    private JTextArea sourceCodeArea;
    private JTextArea errorArea;

    private JTable symbolTable;
    private DefaultTableModel symbolModel;

    private JButton analyzeButton;
    private JButton clearButton;
    private JButton openFileButton;

    public LexicalAnalyzerGUI() {

        setTitle("Lexical Analyzer");
        setSize(1200, 900);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        initUI();
        setVisible(true);
    }

    private void initUI() {

        setLayout(new BorderLayout(8, 8));

        // ================= SOURCE CODE =================
        sourceCodeArea = new JTextArea();
        sourceCodeArea.setFont(new Font("Consolas", Font.PLAIN, 14));
        sourceCodeArea.setLineWrap(true);
        sourceCodeArea.setWrapStyleWord(true);

        JScrollPane codePane = new JScrollPane(sourceCodeArea);
        codePane.setBorder(BorderFactory.createTitledBorder("Source Code Input"));

        // ================= SYMBOL TABLE =================
        String[] symCols = {"Token", "Line Number", "Type"};

        symbolModel = new DefaultTableModel(symCols, 0);
        symbolTable = new JTable(symbolModel);
        symbolTable.setRowHeight(20);
        symbolTable.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);

        JScrollPane symbolPane = new JScrollPane(symbolTable);
        symbolPane.setBorder(BorderFactory.createTitledBorder("Token Table"));

        // ================= ERROR AREA =================
        errorArea = new JTextArea();
        errorArea.setFont(new Font("Consolas", Font.PLAIN, 12));
        errorArea.setEditable(false);

        JScrollPane errorPane = new JScrollPane(errorArea);
        errorPane.setBorder(BorderFactory.createTitledBorder("Errors"));

        // ================= MAIN SPLIT PANE (Code vs Middle) =================
        JSplitPane topSplit = new JSplitPane(
                JSplitPane.VERTICAL_SPLIT,
                codePane,
                symbolPane
        );
        topSplit.setDividerLocation(0.25);
        topSplit.setResizeWeight(0.25);

        // ================= BOTTOM SPLIT PANE (Middle vs Errors) =================
        JSplitPane mainSplit = new JSplitPane(
                JSplitPane.VERTICAL_SPLIT,
                topSplit,
                errorPane
        );
        mainSplit.setDividerLocation(0.75);
        mainSplit.setResizeWeight(0.75);

        add(mainSplit, BorderLayout.CENTER);

        // ================= BUTTONS =================
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        openFileButton = new JButton("Open File");
        analyzeButton = new JButton("Analyze");
        clearButton = new JButton("Clear");

        buttonPanel.add(openFileButton);
        buttonPanel.add(analyzeButton);
        buttonPanel.add(clearButton);

        add(buttonPanel, BorderLayout.SOUTH);

        // ================= ACTIONS =================
        openFileButton.addActionListener(e -> openFile());
        analyzeButton.addActionListener(e -> analyzeCode());
        clearButton.addActionListener(e -> clearAll());
    }

    // ================= FILE OPEN =================
    private void openFile() {

        JFileChooser fileChooser = new JFileChooser();
        int option = fileChooser.showOpenDialog(this);

        if (option == JFileChooser.APPROVE_OPTION) {
            try {
                File file = fileChooser.getSelectedFile();
                Scanner scanner = new Scanner(file);

                StringBuilder content = new StringBuilder();

                while (scanner.hasNextLine()) {
                    content.append(scanner.nextLine()).append("\n");
                }

                sourceCodeArea.setText(content.toString());
                scanner.close();

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                        "File cannot be opened!");
            }
        }
    }

    // ================= ANALYZE =================
    private void analyzeCode() {

        symbolModel.setRowCount(0);
        errorArea.setText("");

        Lexer lexer = new Lexer();
        lexer.analyze(sourceCodeArea.getText());

        for (Token token : lexer.getTokens()) {

            // ================= SYMBOL TABLE LOGIC =================
            int lineNo = token.getLineNumber();

            symbolModel.addRow(new Object[]{
                    token.getLexeme(),
                    lineNo,
                    token.getTokenType()
            });
        }

        if (!lexer.getErrors().isEmpty()) {
            errorArea.append("Lexical Errors:\n\n");
        }

        lexer.getErrors().forEach(error ->
                errorArea.append(error.getMessage() + "\n")
        );
    }

    // ================= CLEAR =================
    private void clearAll() {

        sourceCodeArea.setText("");
        errorArea.setText("");

        symbolModel.setRowCount(0);
    }
}