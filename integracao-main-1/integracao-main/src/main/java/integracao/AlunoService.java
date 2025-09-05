package integracao;

import org.springframework.stereotype.Service;

@Service
public class AlunoService {

    /**
     * Regra:
     * - Se aluno concluiu o curso E mediaFinal >= 7.0 -> credita 3 cursos.
     * - Caso contrário -> não credita.
     */
    public void avaliarConclusao(Aluno aluno) {
        if (!aluno.isMatriculado()) return; // opcional, já que os cenários assumem matrícula
        if (aluno.isCursoConcluido() && aluno.getMediaFinal() >= 7.0) {
            aluno.creditar3Cursos();
        }
    }
}
