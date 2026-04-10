/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package simuladorbatalla;

import java.util.Random;

/**
 *
 * @author Aprendiz
 */
public abstract class Luchadores {
protected String nombre;
    protected int vida;
    protected int vidaMaxima;
    protected double probabilidadEsquive;
    protected boolean aturdido = false;
    protected Random random = new Random();
    int evasion;
    int maxDmg;
    int minDmg;

    public Luchadores (String nombre, int vida, double probabilidadEsquive) {
        this.nombre = nombre;
        this.vida = vida;
        this.vidaMaxima = vida;
        this.probabilidadEsquive = probabilidadEsquive;
    }

    public abstract int calcularDanio();

    public boolean esquivaAtaque() {
        return random.nextDouble() < probabilidadEsquive;
    }

    public void recibirDanio(int danio) {
        this.vida -= danio;
        if (this.vida < 0) this.vida = 0;
    }

    // Getters y Setters
    public int getVida() { return vida; }
    public String getNombre() { return nombre; }
    public boolean isAturdido() { return aturdido; }
    public void setAturdido(boolean aturdido) { this.aturdido = aturdido; }
}

