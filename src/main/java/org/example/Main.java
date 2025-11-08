package org.example;


import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        if (!argsAreValid(args)) {
            System.out.println("The arguments are invalid.\n Format: ./program <numerator> <denominator>");
            System.exit(0);
        }

        int numerator = Integer.parseInt(args[0]);
        int denominator = Integer.parseInt(args[1]);
        int gcd = primeFactorizationsGCD(numerator, denominator);
        System.out.println("Te GCD of " + args[0] + " and " + args[1] + " is: " + gcd);
        System.out.println("So we divide both numerator and denominator by the GCD to reduce the fraction...");

        int reducedNumerator = numerator / gcd;
        int reducedDenominator = denominator / gcd;

        if (reducedDenominator < 0) {
            reducedNumerator *= -1;
            reducedDenominator *= -1;
        }


        System.out.println("The reduced fraction is: " + reducedNumerator + " / " + reducedDenominator);
    }

    static int euclidGCD(int a, int b) {
        int result;

        if (a == b) {
            result = a;
        } else {
            if (a < b) {
                int c = a;
                a = b;
                b = c;
            }
            result = euclidGCD(a - b, b);
        }

        return result;
    }

    static int euclideanGCD(int a, int b) {
        int result;

        if (a == b) {
            result = a;
        } else {
            if(a==0){
                return b;
            }
            if(b==0){
                return a;
            }
            if (a < b) {
                int c = a;
                a = b;
                b = c;
            }
            result = euclideanGCD(a % b, b);
        }

        return result;
    }
    static int primeFactorizationsGCD(int a, int b){
        final List<Factor> aFactors;
        final List<Factor> bFactors;

        final List<Integer> primeList = new ArrayList<>();

        final List<Factor> leastCommonFactors = new ArrayList<>();

        int result;

        if(a==0) return b;

        if(b==0) return a;

        int larger=0;
        if(a==b) return a;
        if(a>b)larger=a;
        if(a<b)larger=b;

        //Find all the prime numbers from 2 to a or 2 to b, whichever is larger.
        for (int i = 2; i <=larger; i++) {
            int numberOfDivisors=0;
            for(int j=1;j<=i;j++){
                if(i%j==0)numberOfDivisors++;
            }
            if(numberOfDivisors==2)primeList.add(i);
        }

        //Generate aFactors;
        aFactors=generateFactors(a, primeList);
        bFactors=generateFactors(b, primeList);

        //Calculate greater common factors
        for (Factor aFactor : aFactors) {
            final boolean common;
            int greaterExponent;
            for(Factor bFactor : bFactors){
                if(aFactor.getBase()==bFactor.getBase()){
                    if(aFactor.getExponent()<=bFactor.getExponent()){
                        leastCommonFactors.add(aFactor);
                    }else{
                        leastCommonFactors.add(bFactor);
                    }
                }
            }
        }

        //Compute result
        result =1;
        for(Factor factor : leastCommonFactors){
            result*= (int) Math.pow(factor.getBase(), factor.getExponent());
        }

        return result;

    }

    static List<Factor> generateFactors(int x, List<Integer> primeList){
        List<Factor> xFactors = new ArrayList<>();

        Factor factor;

        for(int i= 0; i<primeList.size();i++){
            int exponent=0;
            int prime=primeList.get(i);
            while(x%prime==0){
                x=x/prime;
                exponent++;
            }

            if(exponent>0)xFactors.add(new Factor(prime,exponent));

        }

        return xFactors;
    }

    static boolean argsAreValid(String[] args) {
        boolean valid = true;

        if (args.length < 2) {
            System.out.println("Missing arguments. Format: ./program <numerator> <denominator>");
            valid=false;
        }


        try {
            int a = Integer.parseInt(args[0]);
            int b = Integer.parseInt(args[1]);
            if(a==0&&b==0){
                valid=false;
                System.out.println("0 / 0 is not a valid fraction. Exiting...");

            }
        } catch (NumberFormatException e) {
            valid = false;
        }

        return valid;
    }
}

