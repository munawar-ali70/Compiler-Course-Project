package symboltable;

import java.util.ArrayList;
import java.util.List;

public class SymbolTable {

    private List<Symbol> symbols = new ArrayList<>();

    public void addSymbol(String name) {

        for (Symbol s : symbols) {
            if (s.getName().equals(name)) {
                return;
            }
        }

        symbols.add(new Symbol(name, "Identifier"));
    }

    public List<Symbol> getSymbols() {
        return symbols;
    }
}