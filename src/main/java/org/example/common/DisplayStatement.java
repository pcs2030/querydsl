package org.example.common;

public class DisplayStatement extends StatementNode {
    public final String expr;
    public DisplayStatement(String raw, String expr) { super(raw); this.expr = expr; }
}