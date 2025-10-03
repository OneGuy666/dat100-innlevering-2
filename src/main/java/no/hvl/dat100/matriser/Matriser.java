package no.hvl.dat100.matriser;

public class Matriser {

    public static void skrivUt(int[][] matrise) {
        for (int[] rad : matrise) {
            for (int tall : rad) {
                System.out.print(tall + " ");
            }
            System.out.println();
        }
    }

    public static String tilStreng(int[][] matrise) {
        StringBuilder sb = new StringBuilder();
        for (int[] rad : matrise) {
            for (int tall : rad) {
                sb.append(tall).append(" ");
            }
            sb.append("\n");
        }
        return sb.toString();
    }

    public static int[][] skaler(int tall, int[][] matrise) {
        int antRader = matrise.length;
        int antKolonner = matrise[0].length;

        int[][] resultat = new int[antRader][antKolonner];

        for (int i = 0; i < antRader; i++) {
            for (int j = 0; j < antKolonner; j++) {
                resultat[i][j] = matrise[i][j] * tall;
            }
        }
        return resultat;
    }

    public static boolean erLik(int[][] a, int[][] b) {
        if (a.length != b.length) {
            return false;
        }

        for (int i = 0; i < a.length; i++) {
            if (a[i].length != b[i].length) {
                return false;
            }
            for (int j = 0; j < a[i].length; j++) {
                if (a[i][j] != b[i][j]) {
                    return false;
                }
            }
        }
        return true;
    }


    public static int[][] speile(int[][] matrise) {
        int rader = matrise.length;
        int kolonner = matrise[0].length;

        int[][] transponert = new int[kolonner][rader];

        for (int i = 0; i < rader; i++) {
            for (int j = 0; j < kolonner; j++) {
                transponert[j][i] = matrise[i][j];
            }
        }

        return transponert;
    }


    public static int[][] multipliser(int[][] a, int[][] b) {
        int raderA = a.length;
        int kolonnerA = a[0].length;
        int kolonnerB = b[0].length;

        int[][] resultat = new int[raderA][kolonnerB];

        for (int i = 0; i < raderA; i++) {
            for (int j = 0; j < kolonnerB; j++) {
                int sum = 0;
                for (int k = 0; k < kolonnerA; k++) {
                    sum += a[i][k] * b[k][j];
                }
                resultat[i][j] = sum;
            }
        }
        return resultat;
    }
}
