package org.example.common;


import java.util.*;

public class ProgramNode extends AstNode {
    public String programName;
    public List<VariableNode> variables = new ArrayList<>();
    public List<ParagraphNode> paragraphs = new ArrayList<>();
    public List<DivisionNode> divisions = new ArrayList<>();
}