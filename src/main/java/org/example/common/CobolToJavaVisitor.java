package org.example.common;

import java.util.*;
import org.antlr.v4.runtime.tree.*;

// Replace Cobol6_4Parser with the actual parser class name from your generated grammar
public class CobolToJavaVisitor extends Cobol6_4BaseVisitor<String> {

    private StringBuilder javaClass = new StringBuilder();
    private StringBuilder currentMethod = new StringBuilder();
    private Map<String, String> variables = new LinkedHashMap<>();

//    @Override
//    public String visitProgram(Cobol6_4Parser.ProgramNameContext ctx) {
//        javaClass.append("public class Converted {\n");
//        super.visitProgram(ctx); // visit children
//        javaClass.append("}\n");
//        return javaClass.toString();
//    }

    /* ===============================
       DATA DIVISION → Java fields
       =============================== */
    @Override
    public String visitDataDivision(Cobol6_4Parser.DataDivisionContext ctx) {
        super.visitDataDivision(ctx);
        // Append variables as fields
        for (Map.Entry<String, String> entry : variables.entrySet()) {
            javaClass.append("    ")
                    .append(entry.getValue()) // Java type
                    .append(" ")
                    .append(entry.getKey())   // variable name
                    .append(";\n");
        }
        javaClass.append("\n");
        return null;
    }

//    @Override
//    public String visitDataDescriptionEntry(Cobol6_4Parser.DataDescriptionEntryContext ctx) {
//        String varName = ctx.dataName().getText();
//        String javaType = mapCobolPicToJava(ctx.pictureClause() != null ? ctx.pictureClause().getText() : "");
//        variables.put(varName, javaType);
//        return null;
//    }

    /* ===============================
       PROCEDURE DIVISION → main method
       =============================== */
    @Override
    public String visitProcedureDivision(Cobol6_4Parser.ProcedureDivisionContext ctx) {
        currentMethod.append("    public static void main(String[] args) {\n");
        super.visitProcedureDivision(ctx);
        currentMethod.append("    }\n\n");
        javaClass.append(currentMethod.toString());
        return null;
    }

    /* ===============================
       Statements
       =============================== */
    @Override
    public String visitDisplayStatement(Cobol6_4Parser.DisplayStatementContext ctx) {
        String text = ctx.getText().replaceFirst("DISPLAY", "").trim();
        currentMethod.append("        System.out.println(")
                .append("\"").append(text).append("\"")
                .append(");\n");
        return null;
    }

//    @Override
//    public String visitMoveStatement(Cobol6_4Parser.MoveStatementContext ctx) {
//        String value = ctx.literal() != null ? ctx.literal().getText() : ctx.identifier(0).getText();
//        String target = ctx.identifier(ctx.identifier().size() - 1).getText();
//        currentMethod.append("        ").append(target)
//                .append(" = ").append(value).append(";\n");
//        return null;
//    }

    @Override
    public String visitIfStatement(Cobol6_4Parser.IfStatementContext ctx) {
        currentMethod.append("        if (")
                .append(ctx.condition().getText())
                .append(") {\n");
        super.visitIfStatement(ctx);
        currentMethod.append("        }\n");
        return null;
    }

    @Override
    public String visitPerformStatement(Cobol6_4Parser.PerformStatementContext ctx) {
        // Simplified: treat PERFORM paragraph-name as a method call
        if (ctx.performProcedureStatement() != null) {
            String methodName = ctx.performProcedureStatement().procedureName().getClass().getName();//todo
            currentMethod.append("        ").append(methodName).append("();\n");
        }
        return null;
    }

    /* ===============================
       Helper: COBOL PIC → Java type
       =============================== */
    private String mapCobolPicToJava(String picClause) {
        if (picClause == null) return "String";
        String pic = picClause.toUpperCase();
        if (pic.contains("9")) return "int";
        if (pic.contains("X")) return "String";
        if (pic.contains("COMP") || pic.contains("BINARY")) return "int";
        return "String";
    }

    /* ===============================
       Visitor result aggregation
       =============================== */
    @Override
    protected String aggregateResult(String aggregate, String nextResult) {
        if (aggregate == null) aggregate = "";
        if (nextResult == null) nextResult = "";
        return aggregate + nextResult;
    }
}

