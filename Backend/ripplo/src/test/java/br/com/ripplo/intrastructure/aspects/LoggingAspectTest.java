package br.com.ripplo.intrastructure.aspects;

import br.com.ripplo.infrastructure.annotations.LogExecution;
import br.com.ripplo.infrastructure.aspects.LoggingAspect;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.reflect.MethodSignature;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.lang.reflect.Method;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@DisplayName("Aspect: LoggingAspect")
class LoggingAspectTest {

    private LoggingAspect loggingAspect;

    @Mock
    private ProceedingJoinPoint joinPoint;

    @Mock
    private MethodSignature methodSignature;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        loggingAspect = new LoggingAspect();
    }

    @Test
    @DisplayName("Deve logar execução do método com argumentos e retorno")
    void deveLogarExecucaoComArgumentosERetorno() throws Throwable {
        // Configuração do mock
        Method method = LoggingAspectTest.class.getDeclaredMethod("metodoExemplo");
        LogExecution logExecution = method.getAnnotation(LogExecution.class);

        when(joinPoint.getSignature()).thenReturn(methodSignature);
        when(methodSignature.getMethod()).thenReturn(method);
        when(joinPoint.getArgs()).thenReturn(new Object[]{"arg1", "arg2"});
        when(joinPoint.proceed()).thenReturn("resultado");

        // Execução
        Object result = loggingAspect.logMethodExecution(joinPoint);

        // Verificações
        assertEquals("resultado", result, "O retorno do método deve ser 'resultado'");
        verify(joinPoint, times(1)).proceed();
    }

    @Test
    @DisplayName("Deve logar execução do método sem argumentos e sem retorno")
    void deveLogarExecucaoSemArgumentosESemRetorno() throws Throwable {
        // Configuração do mock
        Method method = LoggingAspectTest.class.getDeclaredMethod("metodoExemploSemArgs");
        LogExecution logExecution = method.getAnnotation(LogExecution.class);

        when(joinPoint.getSignature()).thenReturn(methodSignature);
        when(methodSignature.getMethod()).thenReturn(method);
        when(joinPoint.getArgs()).thenReturn(new Object[]{});
        when(joinPoint.proceed()).thenReturn(null);

        // Execução
        Object result = loggingAspect.logMethodExecution(joinPoint);

        // Verificações
        assertNull(result, "O retorno do método deve ser nulo");
        verify(joinPoint, times(1)).proceed();
    }

    @Test
    @DisplayName("Deve logar exceção lançada durante a execução do método")
    void deveLogarExcecaoDuranteExecucao() throws Throwable {
        // Configuração do mock
        Method method = LoggingAspectTest.class.getDeclaredMethod("metodoExemplo");
        LogExecution logExecution = method.getAnnotation(LogExecution.class);

        when(joinPoint.getSignature()).thenReturn(methodSignature);
        when(methodSignature.getMethod()).thenReturn(method);
        when(joinPoint.proceed()).thenThrow(new RuntimeException("Erro simulado"));

        // Execução e Verificação
        RuntimeException exception = assertThrows(RuntimeException.class, () -> loggingAspect.logMethodExecution(joinPoint));
        assertEquals("Erro simulado", exception.getMessage(), "A mensagem da exceção deve ser 'Erro simulado'");
        verify(joinPoint, times(1)).proceed();
    }

    // Métodos auxiliares para os testes
    @LogExecution(logArguments = true, logReturnValue = true, trackExecutionTime = true)
    private String metodoExemplo() {
        return "resultado";
    }

    @LogExecution(logArguments = false, logReturnValue = false, trackExecutionTime = false)
    private void metodoExemploSemArgs() {
        // Método vazio
    }
}