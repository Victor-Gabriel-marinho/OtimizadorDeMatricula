package model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Aluno {
    private String matricula;
    private String nome;
    private List<Disciplina> disciplinasCursadas;

    public Aluno(String matricula, String nome, List<Disciplina> disciplinasCursadas) {
        this.matricula = Objects.requireNonNull(matricula, "A matrícula não pode ser nula");
        this.nome = Objects.requireNonNull(nome, "O nome não pode ser nulo");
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
 
    public boolean podeCursar (Disciplina d) {  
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
}
