package model;

import java.util.Objects;
import enums.DiaDaSemana;
import enums.Horarios;
import enums.Turno;

public class Horario {
    private final DiaDaSemana diaDaSemana;
    private final Turno turno;
    private final Horarios horaInicio;
    private final Horarios horaFinal;

    public Horario(DiaDaSemana diaDaSemana, Horarios horaInicio, Horarios horaFinal, Turno turno) {
        validarHorario(horaInicio, horaFinal);

        this.diaDaSemana = Objects.requireNonNull(diaDaSemana, "diaDaSemana não pode ser nulo");
        this.horaInicio = Objects.requireNonNull(horaInicio, "horaInicio não pode ser nulo");
        this.horaFinal = Objects.requireNonNull(horaFinal, "horaFinal não pode ser nulo");
        this.turno = Objects.requireNonNull(turno, "turno não pode ser nulo");
        validarHorario(horaInicio, horaFinal);
    }

    public DiaDaSemana getDiaDaSemana() {
        return diaDaSemana;
    }

    public Horarios getHoraFinal() {
        return horaFinal;
    }

    public Horarios getHoraInicio() {
        return horaInicio;
    }

    public Turno getTurno() {
        return turno;
    }

    private void validarHorario(Horarios inicio, Horarios fim) {
        if (fim.compareTo(inicio) < 0) {
            throw new IllegalArgumentException("Hora final deve ser depois ou igual ao horário de início");
        }
    }

    public boolean conflitaCom(Horario outro) {
    if (outro == null) {
        return false;
    }
    if (!this.diaDaSemana.equals(outro.diaDaSemana)) {
        return false;
    }
    if (!this.turno.equals(outro.turno)) {
        return false;
    }
    return this.horaFinal.ordinal() >= outro.horaInicio.ordinal()
            && outro.horaFinal.ordinal() >= this.horaInicio.ordinal();
}

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        Horario horario = (Horario) o;
        return diaDaSemana == horario.diaDaSemana &&
                Objects.equals(horaInicio, horario.horaInicio) &&
                Objects.equals(horaFinal, horario.horaFinal) &&
                Objects.equals(turno, horario.turno);
    }

    @Override
    public int hashCode() {
        return Objects.hash(diaDaSemana, horaInicio, horaFinal, turno);
    }

    @Override
    public String toString() {
        return String.format("DiaDaSemana: %s turno: %s Inicio: %s Final: %s",
                diaDaSemana, turno, horaInicio, horaFinal);
    }
}
