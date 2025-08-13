package org.example.common;

import java.util.*;

public class DivisionNode extends AstNode {
    public String name;
    public List<SectionNode> sections = new ArrayList<>();
    public DivisionNode(String name) { this.name = name; }
}
