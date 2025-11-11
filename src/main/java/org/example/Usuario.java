package org.example;

public class Usuario implements DAO {

    private String nome;
    private String genero;
    private String data_nascimento;
    private String nacionalidade;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getData_nascimento() {
        return data_nascimento;
    }

    public void setData_nascimento(String data_nascimento) {
        this.data_nascimento = data_nascimento;
    }

    public String getNacionalidade() {
        return nacionalidade;
    }

    public void setNacionalidade(String nacionalidade) {
        this.nacionalidade = nacionalidade;
    }

    @Override
    public void inserir() {

    }

    @Override
    public void atualizar() {

    }

    @Override
    public void deletar() {

    }

    @Override
    public void listar() {

    }
}
