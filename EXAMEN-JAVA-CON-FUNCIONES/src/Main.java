import java.util.Random;
import java.util.Scanner;

public class Main {

    static final int MAX_FIL = 10;
    static final int MAX_COL = 10;
    static final char YODA = 'Y';
    static final char LIBRE = '.';
    static final char DM = 'D';
    static final char MURO = 'M';
    static final char VADER = 'V';
    static final char POCIMA = 'P';
    static Random aleat = new Random();
    static int filaAl = -1;
    static int colAl = -1;
    static int filaOficial = -1;
    static int columnaOficial = -1;
    static char PERSONAJE;

    static void rellenarTablero(char[][] tablero){
        for (int i = 0; i < MAX_FIL; i++) {
            for (int j = 0; j < MAX_COL; j++) {
                tablero[i][j] = LIBRE;
            }
        }
    }
    static void imprimirTablero(char[][] tablero){
        for (int i = 0; i < MAX_FIL; i++) {
            for (int j = 0; j < MAX_COL; j++) {
                System.out.print(tablero[i][j] + " ");
            }
            System.out.println();
        }
    }
    static void personajeAleatorio(char[][] tablero, char PERSONAJE){
        do{
            filaAl = aleat.nextInt(MAX_FIL);
            colAl = aleat.nextInt(MAX_COL);
        }while(tablero[filaAl][colAl]!=LIBRE);
        tablero[filaAl][colAl] = PERSONAJE;
    }
    static void muroAleatorio(char[][] tablero){
        for (int i = 0; i < 10 ; i++) {
            do {
                filaAl = aleat.nextInt(MAX_FIL);
                colAl = aleat.nextInt(MAX_COL);
            }while(tablero[filaAl][colAl] != LIBRE);
            tablero[filaAl][colAl] = MURO;
        }
    }
    static void vaderAleatorio(char[][] tablero){
        for (int i = 0; i < 10 ; i++) {
            do {
                filaAl = aleat.nextInt(MAX_FIL);
                colAl = aleat.nextInt(MAX_COL);
            }while(tablero[filaAl][colAl] != LIBRE);
            tablero[filaAl][colAl] = VADER;
        }
    }
    static void pocionAleatoria(char[][] tablero){
        for (int i = 0; i < 5; i++) {
            do{
                filaAl = aleat.nextInt(MAX_FIL);
                colAl = aleat.nextInt(MAX_COL);
            }while(tablero[filaAl][colAl]!=LIBRE);
            tablero[filaAl][colAl] = POCIMA;
        }
    }
    static void movimiento(char[][] tablero, char mov){
        switch (mov){ // W, A, S o D
            case 'W':
                filaOficial = filaOficial - 1;
                break;
            case 'A':
                columnaOficial = columnaOficial - 1;
                break;
            case 'S':
                filaOficial = filaOficial + 1;
                break;
            case 'D':
                columnaOficial = columnaOficial + 1;
                break;
        }
    }

    public static void main(String[] args) {
        boolean changeplayer = true;
        char[][] tableroYoda = new char[MAX_FIL][MAX_COL];
        char[][] tableroDM = new char[MAX_FIL][MAX_COL];
        char[][] tableroactivo = null;

        for (int i = 0; i < 2; i++) {
            if(changeplayer==true){
                tableroactivo = tableroYoda;
                PERSONAJE = YODA;

                changeplayer = false;

            }else if (changeplayer==false){
                tableroactivo = tableroDM;
                PERSONAJE = DM;
            }

            rellenarTablero(tableroactivo);
            personajeAleatorio(tableroactivo , PERSONAJE);

            filaOficial = filaAl;
            columnaOficial = colAl;

            muroAleatorio(tableroactivo);
            pocionAleatoria(tableroactivo);
            vaderAleatorio(tableroactivo);

            // EMPIEZA EL JUEGO !!!
            int vidas = 10;
            Scanner lector = new Scanner(System.in);
            do {
                imprimirTablero(tableroactivo);
                System.out.println("EMPIEZA EL JUEGO!!");
                System.out.println("Te mueves en WASD");
                System.out.println("Dime una letra de movimiento !!");
                char mov = lector.next().charAt(0);
                int filaAnterior = filaOficial;
                int colAnterior = columnaOficial;
                movimiento(tableroactivo, mov);
                // Y SI YODA SE SALE DEL TABLERO ??????????????????
                if(
                        filaOficial < 0 ||
                                filaOficial > 9 ||
                                columnaOficial < 0 ||
                                columnaOficial > 9
                ){
                    System.out.println("EHHHHHHHH!!!!!!!!!!!!");
                    System.out.println("LÍMITE DE TABLERO!!!!!!");
                    filaOficial = filaAnterior;
                    columnaOficial = colAnterior;
                }else{
                    if(tableroactivo[filaOficial][columnaOficial] == MURO){
                        System.out.println("NO PUEDES PASAR!!!!!");
                        filaOficial = filaAnterior;
                        columnaOficial = colAnterior;
                    }else if(tableroactivo[filaOficial][columnaOficial] == POCIMA){
                        tableroactivo[filaOficial][columnaOficial] = PERSONAJE;
                        tableroactivo[filaAnterior][colAnterior] = LIBRE;
                        vidas++;
                    }else if(tableroactivo[filaOficial][columnaOficial] == VADER){
                        tableroactivo[filaOficial][columnaOficial] = PERSONAJE;
                        tableroactivo[filaAnterior][colAnterior] = LIBRE;
                        vidas--;
                        System.out.println("Vidas: " + vidas);
                    }else if(tableroactivo[filaOficial][columnaOficial] == LIBRE){
                        tableroactivo[filaOficial][columnaOficial] = PERSONAJE;
                        tableroactivo[filaAnterior][colAnterior] = LIBRE;
                    }

                }

            }while(vidas>0);

        }
    }
}