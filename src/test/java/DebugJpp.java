import groovy.transform.CompileStatic;
import org.codehaus.groovy.control.CompilationUnit;
import org.codehaus.groovy.control.CompilerConfiguration;
import org.codehaus.groovy.control.Phases;
import org.codehaus.groovy.control.customizers.ASTTransformationCustomizer;

public class DebugJpp {
    public static void main(String[] args) {
        CompilerConfiguration config = new CompilerConfiguration();
        // @CompileStatic을 기본으로 켜는 설정
        config.addCompilationCustomizers(new ASTTransformationCustomizer(CompileStatic.class));

        CompilationUnit unit = new CompilationUnit(config); // unit 추가?
        unit.addSource("Test.groovy", "class Test { static int add(int a, int b) { return a + b; } }");
        unit.compile(Phases.CLASS_GENERATION); // Phase 7까지만 돌려보기
    }
}
