package services;

import model.Aluno;
import model.OfertaDisciplina;

public class MartriculaService {

    public void matricular(Aluno aluno, OfertaDisciplina oferta) {
        if (!aluno.podeMatricular(oferta)) {
            return;
        }
        
        aluno.getDisciplinasMatriculado().add(oferta); 
    }
    
}
