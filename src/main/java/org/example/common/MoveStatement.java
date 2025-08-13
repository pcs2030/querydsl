package org.example.common;

public class MoveStatement extends StatementNode {
    public final String src;
    public final String dst;
    public MoveStatement(String raw, String src, String dst) { super(raw); this.src = src; this.dst = dst; }
}