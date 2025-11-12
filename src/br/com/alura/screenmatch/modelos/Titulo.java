package br.com.alura.screenmatch.modelos;

import br.com.alura.screenmatch.excecao.ErrorDeConversaoAno;
import com.google.gson.annotations.SerializedName;

public class Titulo implements Comparable <Titulo>{

    private String nome;
    private int anoDeLancamento;
    private double incluidoNoPlano;
    private double somaDeAvaliaçoes;
    private int totalDeAvaliacoes;
    private int duracaoEmMinutos;


    public Titulo(String nome, int anoDeLancamento) {
        this.nome = nome;
        this.anoDeLancamento = anoDeLancamento;
    }

    public Titulo(TituloOmdb meuTituloOmdb) {
        this.nome = meuTituloOmdb.title();

        if (meuTituloOmdb.year().length() > 4){
            throw new ErrorDeConversaoAno("Não consegui converter o ano, existe mais de 4 caracteres");
        }
        this.anoDeLancamento = Integer.valueOf(meuTituloOmdb.year());
        this.duracaoEmMinutos = Integer.valueOf(meuTituloOmdb.runtime().substring(0,2));
    }

    public int getTotalDeAvaliacoes(){
        return totalDeAvaliacoes;
    }

    public String getNome() {
        return nome;
    }

    public int getAnoDeLancamento() {
        return anoDeLancamento;
    }

    public double getIncluidoNoPlano() {
        return incluidoNoPlano;
    }

    public int getDuracaoEmMinutos() {
        return duracaoEmMinutos;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setIncluidoNoPlano(double incluidoNoPlano) {
        this.incluidoNoPlano = incluidoNoPlano;
    }

    public void setAnoDeLancamento(int anoDeLancamento) {
        this.anoDeLancamento = anoDeLancamento;
    }

    public void setDuracaoEmMinutos(int duracaoEmMinutos) {
        this.duracaoEmMinutos = duracaoEmMinutos;
    }

    public void exibeFichaTecnica(){

        System.out.println("Nome do br.com.alura.screenmatch.modelos.Filme: " + nome);
        System.out.println("Ano de Lançamento: " +anoDeLancamento);
        System.out.println("Duração do br.com.alura.screenmatch.modelos.Filme: " +duracaoEmMinutos);
        System.out.println("Incluido no Plano: " + incluidoNoPlano);

    }

    public void avalia (double nota){
        somaDeAvaliaçoes += nota;
        totalDeAvaliacoes++;
    }
    public double pegaMedia(){
        return somaDeAvaliaçoes / totalDeAvaliacoes;
    }

    @Override
    public int compareTo(Titulo outroTitulo) {
        return this.getNome().compareTo(outroTitulo.getNome());
    }

    @Override
    public String toString() {
        return "nome= '" +  nome + '\'' +
                ", anoDeLancamento=" + anoDeLancamento + "," + "duração=: " + duracaoEmMinutos;
    }
}

