package org.example.common;


import java.util.*;

public class SymbolTable {
    private final Map<String, VariableNode> variables = new LinkedHashMap<>();

    public void declare(String name, String pic) {
        String key = normalize(name);
        VariableNode v = new VariableNode(name);
        v.pic = pic;
        v.javaType = inferTypeFromPic(pic);
        variables.put(key, v);
    }

    public void declare(String name) { declare(name, null); }

    public VariableNode lookup(String name) { return variables.get(normalize(name)); }

    public Collection<VariableNode> allVariables() { return variables.values(); }

    private String normalize(String s) {
        if (s == null) return null;
        return s.trim().toUpperCase().replaceAll("[^A-Z0-9_]", "_");
    }

    private String inferTypeFromPic(String pic) {
        if (pic == null) return "String";
        String p = pic.toUpperCase();
        if (p.contains("X")) return "String";
        if (p.contains("COMP-3") || p.contains("COMP")) return "java.math.BigDecimal";
        if (p.contains("9")) {
            if (p.contains("V") || p.contains(".")) return "java.math.BigDecimal";
            return "int";
        }
        return "String";
    }
}
