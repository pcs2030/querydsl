package org.example.common;

import java.util.*;

public class ParagraphNode extends AstNode {
    public String name;
    public List<StatementNode> statements = new ArrayList<>();
    public ParagraphNode(String name) { this.name = name; }
}
