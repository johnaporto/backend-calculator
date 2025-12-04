package poo.utils;

public class CalculadoraProbabilidade {

    public static double calculateCapChance(int n, int c, double p){

        double probability = 0;

        if( c > n){

            return 0;
        }

        while (c <= n) {

            double currentStatChance = prob(n, c, p);
            probability += currentStatChance;
            c++;
        }

        return probability;
    }

    public static double calculateCapChance(int n, int base, double p, int promo, int lowCap, int maxCap){

        double probability = 0;
        double totalPrePromotion = 0;

        for (int c = 0; c < n; c++) {

            double currentStatChance = prob(n, c, p);

            if (c >= n - base){

                totalPrePromotion += currentStatChance;
            } else {

                currentStatChance *= calculateCapChance(19, maxCap - (c + base + promo), p);
                probability += currentStatChance;
            }
        }

        probability += totalPrePromotion * calculateCapChance(19, maxCap-(lowCap+promo), p);

        return probability;
    }

    private static double prob(int n, int c, double p) {

        long nFat = fat(n);
        long cFat = fat(c);
        long dFat = fat(n-c);

        return (Math.pow(p, c)) * (Math.pow(1-p, n-c)) * ((double) nFat / (cFat * dFat));
        //(p)^c * (1-p)^(n-c) * ( n! / (c!*(n-c)!) )
        //chance de ganhar exatamente c atributos em n níveis com probabilidade p.
    }

    private static long fat(long n) {

        if(n == 0)

            return 1;
        else {
            long result = 1;

            while(n > 0){
                result *= n;
                n--;

            }

            return result;
        }
    }
}
