package model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Aluno {
    private String matricula;
    private String nome;
    private List<Disciplina> disciplinasCursadas;
    private List<OfertaDisciplina> disciplinasMatriculado;

    public Aluno(String matricula, String nome, List<Disciplina> disciplinasCursadas, List<OfertaDisciplina> disciplinasMatriculado) {
        this.matricula = Objects.requireNonNull(matricula, "A matrícula não pode ser nula");
        this.nome = Objects.requireNonNull(nome, "O nome não pode ser nulo");
        this.disciplinasMatriculado = disciplinasMatriculado == null ? new ArrayList<>() : new ArrayList<>(disciplinasMatriculado); 
        this.disciplinasCursadas = new ArrayList<>(disciplinasCursadas);
    }

    public String getMatricula() {
        return matricula;
    }
    public String getNome() {
        return nome;
    }
    public List<Disciplina> getDisciplinasCursadas() {
        return new ArrayList<>(this.disciplinasCursadas) ;
    }
    public List<OfertaDisciplina> getDisciplinasMatriculado() {
        return disciplinasMatriculado;
    }

    public void adicionarDisciplina (Disciplina d) {
        if (d == null) {
            return;
        }
        if (this.disciplinasCursadas.contains(d)) {
            return;
        }
        disciplinasCursadas.add(d);
    }

    public void removerDisciplina (Disciplina d) {
        if (d == null) {
            return;
        }
        if (!this.disciplinasCursadas.contains(d)) {
            return;
        }
        disciplinasCursadas.remove(d);
    }
 
    public boolean jaCursou (Disciplina disciplina) {
        if (this.getDisciplinasCursadas().contains(disciplina)) return true;
        return false;
    }

    public boolean atendePreRequisito (Disciplina d) {  
        if (d == null) {
            return false;
        }
        if (this.disciplinasCursadas.contains(d)) {
            return false;
        }

        List<Disciplina> preReq = d.getPreRequisito();
        if (this.disciplinasCursadas.containsAll(preReq)) return true;
        
        return false;
    }

    public boolean verificaHorarios (OfertaDisciplina oferta) {

        List<Horario> horariosOferta = oferta.getHorarios();

        for (OfertaDisciplina disciplina : this.getDisciplinasMatriculado()) {
            for (Horario horarioMatriculado : disciplina.getHorarios()) {
                for (Horario horarioOferta : horariosOferta) {
                    if (horarioMatriculado.conflitaCom(horarioOferta)) {
                        return false;
                    }
                }
            }
        }

        return true;
    }
    
    public boolean podeMatricular(OfertaDisciplina oferta) {
        Disciplina disciplina = oferta.getDisciplina();

        if (this.jaCursou(disciplina)) return false;
        if (this.atendePreRequisito(disciplina)) return false;
        if (!this.verificaHorarios(oferta)) return false;
        return true;

    }

    
}
