package modulo4_4_4_5_actividad09;

import java.util.Random;

public class Actividad09 {
    public static void main(String[] args) {
        // TODO
        int state = (new Random()).nextInt(3);
        System.out.println(state == 0 ? "piedra" : state == 1 ? "papel" : "tijera");
    }
}
