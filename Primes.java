public class Primes {
    public static void main(String[] args) {
        int n = Integer.parseInt(args[0]); // You can change this value to test with different n
        System.out.println("Prime numbers up to " + n + ":");
        boolean[] sieve = isPrime(n);
        int primeCounter = 0;
        for (int i = 2; i <= n; i++) {
            if (sieve[i]) {
                System.out.print(i);
                System.out.println();
                primeCounter++;
            }
        }
        int precentageOfPrimes = (primeCounter * 100) / (n);
        System.out
                .println("There are " + primeCounter + " primes between 2 and " + n + " (" + precentageOfPrimes
                        + "% are primes)");

    }

    public static boolean[] isPrime(int num) {
        boolean[] sieve = new boolean[num + 1];
        if (num <= 1) {
            return null;
        }
        int counter = 0;
        while (counter < num + 1) {
            sieve[counter] = true;
            counter++;
        }
        counter = 2;
        int PrimeCandidate = 2;
        for (int i = 2; i <= Math.sqrt(num); i++) {
            while (counter < num + 1) {
                if (counter % PrimeCandidate == 0 && counter != PrimeCandidate) {
                    sieve[counter] = false;
                }
                counter++;
            }
            PrimeCandidate++;
            counter = PrimeCandidate;
        }
        return sieve;
    }
}