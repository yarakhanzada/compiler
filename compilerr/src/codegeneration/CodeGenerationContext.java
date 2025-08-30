package codegeneration;

import java.io.FileWriter;
import java.io.IOException;


public class CodeGenerationContext {
    public final FileWriter htmlWriter;
    public final FileWriter cssWriter;
    public final FileWriter jsWriter;

    private int idCounter = 1;

    public CodeGenerationContext(FileWriter htmlWriter, FileWriter cssWriter, FileWriter jsWriter) {
        this.htmlWriter = htmlWriter;
        this.cssWriter = cssWriter;
        this.jsWriter = jsWriter;
    }

    public String nextId(String prefix) {
        return (prefix == null || prefix.isEmpty() ? "node" : prefix) + (idCounter++);
    }

    public void writeHtml(String s) throws IOException { htmlWriter.write(s); }
    public void writeCss(String s)  throws IOException { cssWriter.write(s); }
    public void writeJs(String s)   throws IOException { jsWriter.write(s);  }
}
