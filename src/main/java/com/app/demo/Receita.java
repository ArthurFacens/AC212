package com.app.demo;

public class Receita {



        private String id;
        private String nome;
        private String categoria;
        private int tempoPreparo;
        private String ingredientes;
        private String dificuldade;
        private boolean favorita;

        public Receita() {
        }

        public Receita(String id, String nome, String categoria,
                       int tempoPreparo, String ingredientes,
                       String dificuldade, boolean favorita) {

            this.id = id;
            this.nome = nome;
            this.categoria = categoria;
            this.tempoPreparo = tempoPreparo;
            this.ingredientes = ingredientes;
            this.dificuldade = dificuldade;
            this.favorita = favorita;
        }

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getNome() {
            return nome;
        }

        public void setNome(String nome) {
            this.nome = nome;
        }

        public String getCategoria() {
            return categoria;
        }

        public void setCategoria(String categoria) {
            this.categoria = categoria;
        }

        public int getTempoPreparo() {
            return tempoPreparo;
        }

        public void setTempoPreparo(int tempoPreparo) {
            this.tempoPreparo = tempoPreparo;
        }

        public String getIngredientes() {
            return ingredientes;
        }

        public void setIngredientes(String ingredientes) {
            this.ingredientes = ingredientes;
        }

        public String getDificuldade() {
            return dificuldade;
        }

        public void setDificuldade(String dificuldade) {
            this.dificuldade = dificuldade;
        }

        public boolean isFavorita() {
            return favorita;
        }

        public void setFavorita(boolean favorita) {
            this.favorita = favorita;
        }
    }

