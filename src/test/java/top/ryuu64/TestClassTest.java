package top.ryuu64;

import com.google.testing.compile.Compilation;
import com.google.testing.compile.Compiler;
import com.google.testing.compile.JavaFileObjects;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import top.ryuu64.contract.MethodContractProcessor;

import javax.tools.JavaFileObject;

class TestClassTest {
    @Test
    public void should_compile_when_method_exists() {
        JavaFileObject annotation = JavaFileObjects.forSourceString(
                "test.RequiresFoo",
                """
                        package test;
                        
                        import top.ryuu64.contract.MethodContract;
                        import javax.lang.model.element.Modifier;
                        
                        @MethodContract(
                            methodName = "foo",
                            returnType = void.class,
                            parameterTypes = {},
                            modifiers = {Modifier.PUBLIC}
                        )
                        public @interface RequiresFoo {}
                        """
        );

        JavaFileObject okClass = JavaFileObjects.forSourceString(
                "test.OkClass",
                """
                        package test;
                        
                        @RequiresFoo
                        public class OkClass {
                            public void foo() {}
                        }
                        """
        );

        Compilation compilation = Compiler.javac()
                .withProcessors(new MethodContractProcessor())
                .compile(annotation, okClass);


        Assertions.assertEquals(
                Compilation.Status.SUCCESS,
                compilation.status()
        );
    }

}