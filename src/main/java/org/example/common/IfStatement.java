package org.example.common;

import java.util.*;

public class IfStatement extends StatementNode {
    public final String condition;
    public final List<StatementNode> thenStatements = new ArrayList<>();
    public final List<StatementNode> elseStatements = new ArrayList<>();
    public IfStatement(String raw, String condition) { super(raw); this.condition = condition; }
}