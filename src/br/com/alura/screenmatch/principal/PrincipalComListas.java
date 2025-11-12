package br.com.alura.screenmatch.principal;

import br.com.alura.screenmatch.modelos.Filme;
import br.com.alura.screenmatch.modelos.Serie;
import br.com.alura.screenmatch.modelos.Titulo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class PrincipalComListas {
    public static void main(String[] args) {
        Serie lost = new Serie("Lost", 2002);
        Filme outroFilme = new Filme("Avatar", 2023);
        Filme filmeNovo = new Filme("Matrix", 1999);
        Filme meuFilme = new Filme("Demolidor", 2002);

        ArrayList<Titulo> lista = new ArrayList<>();
        lista.add(filmeNovo);
        lista.add(outroFilme);
        lista.add(meuFilme);
        lista.add(lost);

        // percorre a lista
        for (Titulo item : lista) {
            System.out.println(item.getNome());
            if (item instanceof Filme) {
                Filme filme = (Filme) item;
                System.out.println("Classificação: " + filme.getClassificacao());
            }
        }

        // lista de artistas — isso não precisa estar dentro do loop
        ArrayList<String> buscaPorArtistas = new ArrayList<>();
        buscaPorArtistas.add("Diego");
        buscaPorArtistas.add("Ana");
        buscaPorArtistas.add("Carina");
        buscaPorArtistas.add("Edilson");

        Collections.sort(buscaPorArtistas);
        System.out.println(buscaPorArtistas);

        // agora sim pode ordenar a lista
        Collections.sort(lista);
        System.out.println("Ordenado por nome:");
        System.out.println(lista);

        lista.sort(Comparator.comparing(Titulo::getAnoDeLancamento));
        System.out.println("Ordenado por ano de lançamento:");
        System.out.println(lista);
    }
}
