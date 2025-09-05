package integracao;

public class Aluno {
    private boolean matriculado;
    private boolean cursoConcluido;
    private double mediaFinal;
    private int cursosAdicionais;

    public boolean isMatriculado() { return matriculado; }
    public void setMatriculado(boolean matriculado) { this.matriculado = matriculado; }

    public boolean isCursoConcluido() { return cursoConcluido; }
    public void setCursoConcluido(boolean cursoConcluido) { this.cursoConcluido = cursoConcluido; }

    public double getMediaFinal() { return mediaFinal; }
    public void setMediaFinal(double mediaFinal) { this.mediaFinal = mediaFinal; }

    public int getCursosAdicionais() { return cursosAdicionais; }
    public void creditar3Cursos() { this.cursosAdicionais += 3; }
}
