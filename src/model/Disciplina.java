package model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Disciplina {
    private int codigo;
    private String nome;
    private int cargaHoraria;
    private int creditos;
    private List<Disciplina> preRequisito;

    public Disciplina(int codigo, String nome, int cargaHoraria, int creditos, List<Disciplina> preRequisito) {
        this.codigo = Objects.requireNonNull(codigo, "O código não pode ser nulo");
        this.nome = nome;
        this.cargaHoraria = cargaHoraria;
        this.creditos = creditos;
        this.preRequisito = (preRequisito != null) ? new ArrayList<>(preRequisito) : new ArrayList<>();
    }

    public Disciplina(int codigo, String nome, int cargaHoraria, int creditos) {
        this(codigo, nome, cargaHoraria, creditos, new ArrayList<>());
    }

    public int getCodigo() {
        return codigo;
    }

    public String getNome() {
        return nome;
    }

    public int getCargaHoraria() {
        return cargaHoraria;
    }

    public int getCreditos() {
        return creditos;
    }

    public List<Disciplina> getPreRequisito() {
        return new ArrayList<>(preRequisito);
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setCargaHoraria(int cargaHoraria) {
        this.cargaHoraria = cargaHoraria;
    }

    public void setCreditos(int creditos) {
        this.creditos = creditos;
    }

    public void adicionarPreRequisito(Disciplina P) {
        if (P == null)
            return;
        if (P.equals(this))
            return;
        if (!this.preRequisito.contains(P)) {
            this.preRequisito.add(P);
        }
    }

    public void removerPreRequisito(Disciplina P) {
        if (P == null)
            return;
        if (P.equals(this))
            return;
        if (this.preRequisito.contains(P)) {
            this.preRequisito.remove(P);
        }
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null || getClass() != obj.getClass())
            return false;
        Disciplina outra = (Disciplina) obj;
        return codigo == outra.codigo;
    }

    @Override
    public int hashCode() {
        return Objects.hash(codigo);
    }

    @Override
    public String toString() {
        return String.format("Codigo: %s, Nome: %s, CargaHoraria: %d, Creditos: %d, PreRequisitos: %s",
                codigo, nome, cargaHoraria, creditos, preRequisito);
    }
}
