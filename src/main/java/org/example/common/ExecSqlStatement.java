package org.example.common;

public class ExecSqlStatement extends StatementNode {
    public final String sql;
    public ExecSqlStatement(String raw, String sql) { super(raw); this.sql = sql; }
}