import java.util.List;

import enums.DiaDaSemana;
import enums.Horarios;
import enums.Turno;
import model.Disciplina;
import model.Horario;
import model.OfertaDisciplina;

public class App {
    public static void main(String[] args) throws Exception {
       Horario AB = new Horario(DiaDaSemana.SEGUNDA, Horarios.A, Horarios.B, Turno.MANHA);
       List<Horario> horariosAB = List.of(AB);
       Disciplina OC = new Disciplina(1, "Organização de Computadores", 5, 4);
       OfertaDisciplina OC2026_1 = new OfertaDisciplina(OC,horariosAB, "Henrique", "2026.1");
       System.out.println(AB.toString());
       System.out.println(OC2026_1.toString());
    }
}
