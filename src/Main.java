import br.com.dio.desafio.dominio.Bootcamp;
import br.com.dio.desafio.dominio.Conteudo;
import br.com.dio.desafio.dominio.Cursos;
import br.com.dio.desafio.dominio.Dev;
import br.com.dio.desafio.dominio.Mentoria;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {


        Cursos curso = new Cursos();
        curso.setTitulo("linguagem java");
        curso.setDescricao("estudando python");
        curso.setCargaHoraria(76);

        Cursos curso1 = new Cursos();
        curso.setTitulo("linguagem javeira");
        curso.setDescricao("basico a avançado");
        curso.setCargaHoraria(40);





        Mentoria mentoria = new Mentoria();
        mentoria.setDescricao("estudando java");
        mentoria.setTitulo("java");
        mentoria.setDataMentoria(LocalDate.now());


        Bootcamp bootcamp = new Bootcamp();
        bootcamp.setNome("java");
        bootcamp.setDescricao("java constante");
        bootcamp.getConteudos().add(curso);
        bootcamp.getConteudos().add(curso1);
        bootcamp.getConteudos().add(mentoria);


        Dev devKalleo = new Dev();
        devKalleo.setNome(" Kalleo future dev: ");
        devKalleo.InscreveBootcamp(bootcamp);

        System.out.println("Conteúdo inscritos Kalleo:"  + devKalleo.getConteudosIncritos());
        System.out.println("Conteúdo concluidos Kalleo:"  + devKalleo.getConteudosIncritos());

        Dev devjoao = new Dev();
        devjoao.setNome(" João future dev: " +devjoao);
        devjoao.InscreveBootcamp(bootcamp);
        System.out.println("Conteúdo inscritos joao: "  + devjoao.getConteudosIncritos());
        System.out.println("Conteúdo concluidos joao: "  + devjoao.getConteudosIncritos());










    }
}
