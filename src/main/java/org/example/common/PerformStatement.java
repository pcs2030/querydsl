package org.example.common;

import java.util.*;

public class PerformStatement extends StatementNode {
    public String targetParagraph; // may be null for inline
    public List<StatementNode> inlineStatements; // if inline
    public Integer times; // optional times
    public PerformStatement(String raw) { super(raw); }
}
