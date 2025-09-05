package integracao;

import org.junit.jupiter.api.Test; // Usar JUnit 5
import static org.junit.jupiter.api.Assertions.assertEquals;

class AlunoTest {

    // Cenário 1: Aluno conclui o curso com média alta
    @Test
    void deveCreditarCursosQuandoMediaAlta() {
        // Arrange
        Aluno aluno = new Aluno();
        aluno.setMatriculado(true);
        aluno.setCursoConcluido(true);

        // Act
        // Neste ponto, você invocaria a lógica de negócio, mas não vamos fazer isso AGORA.
        // Vamos forçar a falha
        aluno.setMediaFinal(8.5);

        // Assert
        // A lógica do teste assume que o método abaixo irá ser chamado e atualizar o objeto aluno
        // como ainda nao temos a logica, a quantidade de cursos sera 0, fazendo o teste falhar
        assertEquals(3, aluno.getCursosAdicionais());
    }

    // Cenário 2: Aluno conclui o curso com média exatamente 7,0
    @Test
    void deveCreditarCursosQuandoMediaExatamenteSete() {
        // Arrange
        Aluno aluno = new Aluno();
        aluno.setMatriculado(true);
        aluno.setCursoConcluido(true);

        // Act
        aluno.setMediaFinal(7.0);

        // Assert
        assertEquals(3, aluno.getCursosAdicionais());
    }

    // Cenário 3: Aluno conclui o curso com média abaixo de 7,0
    @Test
    void naoDeveCreditarCursosQuandoMediaBaixa() {
        // Arrange
        Aluno aluno = new Aluno();
        aluno.setMatriculado(true);
        aluno.setCursoConcluido(true);

        // Act
        aluno.setMediaFinal(6.9);

        // Assert
        assertEquals(0, aluno.getCursosAdicionais());
    }

    // Cenário 4: Aluno ainda não concluiu o curso
    @Test
    void naoDeveCreditarCursosQuandoCursoNaoConcluido() {
        // Arrange
        Aluno aluno = new Aluno();
        aluno.setMatriculado(true);
        aluno.setCursoConcluido(false);

        // Act
        aluno.setMediaFinal(8.5); // Média alta, mas o curso não foi concluído.

        // Assert
        assertEquals(0, aluno.getCursosAdicionais());
    }
}