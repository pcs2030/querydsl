package org.example.common;

import java.util.*;

public class SectionNode extends AstNode {
    public String name;
    public List<ParagraphNode> paragraphs = new ArrayList<>();
    public SectionNode(String name) { this.name = name; }
}
