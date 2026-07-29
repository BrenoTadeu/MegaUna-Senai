package br.com.senai.v2;

import java.util.Random;

public class Jogo {
    private Random rd = new Random();
    private int atempt;
    private int raffle;

    public Jogo() {
        atempt = 5;
        raffle = rd.nextInt(1, 101);
    }

    public int GetterAtempt(){
        return atempt;
    }

    public int GetterRaffle(){
        return raffle;
    }
}
