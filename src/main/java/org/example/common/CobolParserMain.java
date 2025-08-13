package org.example.common;

import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.tree.ParseTree;
import org.antlr.v4.runtime.tree.ParseTreeWalker;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class CobolParserMain {
    public static void main(String[] args) throws Exception {


        // 1. Preprocess COBOL file
        String cobolFilePath = "C:\\Users\\chint\\ideaspace\\querydsl\\src\\main\\java\\org\\example\\common\\test.cbl";
        String preprocessedCobol = runPreprocessor(cobolFilePath);

        // 2. Parse preprocessed COBOL with ANTLR
        Cobol6_4Lexer lexer = new Cobol6_4Lexer(CharStreams.fromString(preprocessedCobol));
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        Cobol6_4Parser parser = new Cobol6_4Parser(tokens);

        // Use the actual start rule from the grammar (check COBOLParser.java)
        ParseTree tree = parser.startRule();

        // 3. Walk the parse tree with your converter visitor
        CobolToJavaVisitor visitor = new CobolToJavaVisitor();
        String javaCode = visitor.visit(tree);

        // 4. Save Java code
        Files.writeString(Path.of("Converted.java"), javaCode);

        System.out.println("Conversion complete: Converted.java");
    }

    // Dummy preprocessor call — replace with your actual preprocessing logic
    private static String runPreprocessor(String filePath) throws IOException {
        CobolPreprocessorLexer ppLexer = new CobolPreprocessorLexer(CharStreams.fromFileName(filePath));
        CommonTokenStream ppTokens = new CommonTokenStream(ppLexer);
        CobolPreprocessorParser ppParser = new CobolPreprocessorParser(ppTokens);

        // Parse the file (rule name might differ — check grammar)
        ParseTree preTree = ppParser.startRule();


        CobolPreprocessorBaseListener listener = new CobolPreprocessorBaseListener();
        ParseTreeWalker.DEFAULT.walk(listener, preTree);

        return listener.toString();//getExpandedText();
//
//        // Just join all tokens to reconstruct the expanded COBOL source
//        StringBuilder expanded = new StringBuilder();
//        ppTokens.fill(); // Load all tokens
//        for (Token token : ppTokens.getTokens()) {
//            if (token.getType() != Token.EOF) {
//                expanded.append(token.getText());
//                if (!token.getText().matches("\\s+")) {
//                    expanded.append(" ");
//                }
//            }
//        }
//        return expanded.toString();

    }
}
