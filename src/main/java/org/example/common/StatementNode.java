package org.example.common;


public abstract class StatementNode extends AstNode {
    public final String raw;
    public StatementNode(String raw) { this.raw = raw; }
}