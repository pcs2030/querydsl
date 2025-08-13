package org.example.common;
public class VariableNode extends AstNode {
    public String name;
    public String pic;      // raw PIC if available
    public String javaType; // inferred java type

    public VariableNode(String name) { this.name = name; }
}
