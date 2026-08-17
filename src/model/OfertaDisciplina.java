package model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class OfertaDisciplina {
    private Disciplina disciplina;
    private List<Horario> horarios;
    private String professor;
    private String periodo;

    public OfertaDisciplina(Disciplina disciplina, List<Horario> horarios, String professor, String periodo) {
        this.disciplina = Objects.requireNonNull(disciplina, "O campo disciplina não pode ser vazio");
        this.professor = Objects.requireNonNull(professor, "O campo professor não pode ser vazio");
        this.periodo = Objects.requireNonNull(periodo, "O campo periodo não pode ser vazio");
        this.horarios = new ArrayList<>();
        if (horarios != null) {
            for (Horario h : horarios) {
                adicionarHorarios(h);
            }
        }
    }

    public Disciplina getDisciplina() {
        return disciplina;
    }

    public String getProfessor() {
        return professor;
    }

    public List<Horario> getHorarios() {
        return new ArrayList<>(horarios);
    }

    public String getPeriodo() {
        return periodo;
    }

    public void setProfessor(String professor) {
        this.professor = professor;
    }

    public void adicionarHorarios(Horario h) {
        if (h == null) {
            return;
        }
        if (!this.horarios.contains(h)) {
            return;
        }
        for (Horario existente : this.horarios) {
            if (h.conflitaCom(existente)) {
                return;
            }
            this.horarios.add(h);
        }
    }

    public void removerHorarios(Horario h) {
        if (h == null)
            return;
        if (this.horarios.contains(h)) {
            this.horarios.remove(h);
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        OfertaDisciplina oferta = (OfertaDisciplina) o;
        return Objects.equals(disciplina, oferta.disciplina) &&
                Objects.equals(periodo, oferta.periodo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(disciplina, periodo);
    }

    @Override
    public String toString() {  
        return "OfertaDisciplina{" +
                "disciplina=" + disciplina +
                ", horarios=" + horarios +
                ", professor='" + professor + '\'' +
                ", periodo='" + periodo + '\'' +
                '}';
    }

}
