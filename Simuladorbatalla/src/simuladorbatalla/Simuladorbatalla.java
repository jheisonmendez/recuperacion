/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package simuladorbatalla;

import java.util.Random;
import java.util.Scanner;



/**
 *
 * @author Aprendiz
 */
public class Simuladorbatalla {

    public static void main(String[] args) throws InterruptedException {
        Scanner sc = new Scanner(System.in);
        Random rng = new Random();

        System.out.print("Vida para Deadpool: ");
        Deadpool dp = new Deadpool(sc.nextInt());
        System.out.print("Vida para Wolverine: ");
        Wolverine wv = new Wolverine(sc.nextInt());

        boolean stunnDP = false, stunnWV = false;
        int turno = 1;

        while (dp.vida > 0 && wv.vida > 0) {
            System.out.println(" Turno " + turno + "");

            
            if (!stunnDP) {
                stunnWV = realizarAtaque(dp, wv, rng);
            } else {
                System.out.println("Deadpool se esta regenerando y no ataca.");
                stunnDP = false;
            }

            if (wv.vida <= 0) break;

            
            if (!stunnWV) {
                stunnDP = realizarAtaque(wv, dp, rng);
            } else {
                System.out.println("Wolverine se esta regenerando y no ataca.");
                stunnWV = false;
            }

            System.out.println("Vida: Deadpool(" + dp.vida + ") | Wolverine(" + wv.vida + ")");
            turno++;
            Thread.sleep(1000);
        }

        System.out.println("\nGANADOR: " + (dp.vida > 0 ? "Deadpool" : "Wolverine"));
    }

    public static boolean realizarAtaque(Luchadores atacante, Luchadores defensor, Random rng) {
        if (rng.nextInt(100) < defensor.evasion) {
            System.out.println(defensor.nombre + " esquivo el ataque!");
            return false;
        }

        int daño = rng.nextInt((atacante.maxDmg - atacante.minDmg) + 1) + atacante.minDmg;
        defensor.vida -= daño;
        System.out.println(atacante.nombre + " golpea con " + daño + " de danio.");

        if (daño == atacante.maxDmg) {
            System.out.println("Golpe critico! El rival queda aturdido.");
            return true;
        }
        return false;
    }
}