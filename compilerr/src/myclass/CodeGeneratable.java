package myclass;

import codegeneration.CodeGenerationContext;
import java.io.IOException;


public interface CodeGeneratable {
    default void generate(CodeGenerationContext ctx) throws IOException {
    }
}
