package com.embg.model;

public class NilaiGizi {

    private int kalori, protein, karbohidrat, lemak;

    public NilaiGizi(int kalori, int protein, int karbohidrat, int lemak) {
        this.kalori = kalori;
        this.protein = protein;
        this.karbohidrat = karbohidrat;
        this.lemak = lemak;
    }

    public int getKalori() {
        return kalori;
    }

    public int getProtein() {
        return protein;
    }

    public int getKarbohidrat() {
        return karbohidrat;
    }

    public int getLemak() {
        return lemak;
    }
}
