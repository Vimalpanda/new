import java.util.Scanner;

class ArrayString {
    public static void main(String[] args) {
        // Input string and arrays
        Scanner scanner = new Scanner(System.in);
        int choice;
        String str = "";

        // Menu Based Program
        do {
            System.out.println("-----Menu-------");
            System.out.println("1. Is Palindrome");
            System.out.println("2. Merge and Primes in array");
            System.out.println("3. String with replaced consonants");
            System.out.println("4. Longest Prime and Vowel Count");
            System.out.println("0. Exit");
            System.out.println("Enter your choice");
            choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    // 1. Check if the merged string is a palindrome
                    System.out.println("Enter the string");
                    str = scanner.nextLine();
                    boolean isPalindrome = checkPalindrome(str);
                    System.out.println("Is Palindrome: " + (isPalindrome ? "Yes" : "No"));
                    break;

                case 2:
                    // 2. Combine arrays and extract prime numbers
                    System.out.println("Enter the length of the array");
                    int n = scanner.nextInt();
                    int[] arr1 = new int[n];
                    int[] arr2 = new int[n];

                    System.out.println("Enter elements of first array:");
                    for (int i = 0; i < n; i++)
                        arr1[i] = scanner.nextInt();

                    System.out.println("Enter elements of second array:");
                    for (int i = 0; i < n; i++)
                        arr2[i] = scanner.nextInt();

                    int[] primes = extractPrimes(arr1, arr2);
                    System.out.print("Primes in array: ");
                    printArray(primes);
                    break;

                case 3:
                    // 3. Replace consonants in the merged string with their preceding alphabet character
                    System.out.println("Enter the String");
                    str = scanner.nextLine();
                    String replacedString = replaceConsonants(str);
                    System.out.println("String with replaced consonants: " + replacedString);
                    break;

                case 4:
                    // 4. Find largest prime and count vowels
                    System.out.println("Enter the length of the array");
                    int len = scanner.nextInt();
                    int[] primeArray = new int[len];
                    for (int i = 0; i < len; i++)
                        primeArray[i] = scanner.nextInt();

                    System.out.println("Enter the String");
                    scanner.nextLine();
                    str = scanner.nextLine();

                    int largestPrime = findLargestPrime(primeArray);
                    int vowelCount = countVowels(str);
                    System.out.println("Largest Prime: " + largestPrime + ", Vowel Count: " + vowelCount);
                    break;

                case 0:
                    // complete the code to exit
                    System.out.println("Exiting the program...");
                    break;

                default:
                    System.out.println("Please enter the correct input");
                    break;
            }
        } while (choice != 0);

        scanner.close();
    }

    // Function to extract prime numbers from two arrays
    public static int[] extractPrimes(int[] arr1, int[] arr2) {
        int[] merged = new int[arr1.length + arr2.length];
        int k = 0;
        for (int i = 0; i < arr1.length; i++) merged[k++] = arr1[i];
        for (int i = 0; i < arr2.length; i++) merged[k++] = arr2[i];

        int count = 0;
        for (int num : merged)
            if (isPrime(num)) count++;

        int[] primes = new int[count];
        int index = 0;
        for (int num : merged)
            if (isPrime(num)) primes[index++] = num;

        return primes;
    }

    // Function to check if a number is prime
    public static boolean isPrime(int num) {
        if (num <= 1) return false;
        for (int i = 2; i <= Math.sqrt(num); i++)
            if (num % i == 0) return false;
        return true;
    }

    // Function to replace consonants with their preceding character
    public static String replaceConsonants(String str) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            char lower = Character.toLowerCase(c);
            if (lower == 'a' || lower == 'e' || lower == 'i' || lower == 'o' || lower == 'u')
                result.append(c);
            else
                result.append((char) (c - 1));
        }
        return result.toString();
    }

    // Function to find the largest prime in an array
    public static int findLargestPrime(int[] primes) {
        int maxPrime = -1;
        for (int num : primes)
            if (isPrime(num) && num > maxPrime)
                maxPrime = num;
        return maxPrime;
    }

    // Function to count vowels in a string
    public static int countVowels(String str) {
        int count = 0;
        for (int i = 0; i < str.length(); i++) {
            char c = Character.toLowerCase(str.charAt(i));
            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u')
                count++;
        }
        return count;
    }

    // Function to check if a string is a palindrome
    public static boolean checkPalindrome(String str) {
        int n = str.length();
        for (int i = 0; i < n / 2; i++) {
            if (str.charAt(i) != str.charAt(n - i - 1))
                return false;
        }
        return true;
    }

    // Helper function to print an array
    public static void printArray(int[] arr) {
        for (int i : arr)
            System.out.print(i + " ");
        System.out.println();
    }
}