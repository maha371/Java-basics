# Java Number Programs – Practice

## 1. Sum of numbers from 1 to 5

```java
class Main {
    public static void main(String[] args) {
        int sum = 0;

        for (int i = 1; i <= 5; i++) {
            sum += i;
        }

        System.out.println(sum);
    }
}
```
**Output:** `15`

## 2. Factorial of a number

```java
class Main {
    public static void main(String[] args) {
        int fact = 1;

        for (int i = 1; i <= 5; i++) {
            fact = fact * i;
        }

        System.out.println(fact);
    }
}
```
**Output:** `120`

## 3. Reverse a number

```java
class Main {
    public static void main(String[] args) {
        int num = 1234;
        int reversed = 0;

        while (num != 0) {
            int digit = num % 10;
            reversed = reversed * 10 + digit;
            num = num / 10;
        }

        System.out.println(reversed);
    }
}
```
**Output:** `4321`

## 4. Count the digits in a number

```java
class Main {
    public static void main(String[] args) {
        int num = 1234;
        int count = 0;

        while (num > 0) {
            num = num / 10;
            count++;
        }

        System.out.println(count);
    }
}
```
**Output:** `4`

## 5. Sum of digits

```java
class Main {
    public static void main(String[] args) {
        int num = 1234;
        int sum = 0;

        while (num != 0) {
            int digit = num % 10;
            sum = sum + digit;
            num = num / 10;
        }

        System.out.println(sum);
    }
}
```
**Output:** `10`

## 6. Check whether a number is a palindrome

```java
class Main {
    public static void main(String[] args) {
        int num = 121;
        int original = num;
        int reversed = 0;

        while (num != 0) {
            int digit = num % 10;
            reversed = reversed * 10 + digit;
            num = num / 10;
        }

        if (reversed == original) {
            System.out.println("true");
        } else {
            System.out.println("false");
        }
    }
}
```
**Output:** `true`
    
## 7. Smallest of a number
class Main {
    public static void main(String[] args) {
int num = 58329;
        
        int smallest = 9;
     
            while (num!=0){
            int digit = num%10;
                if(digit<smallest){
            smallest = digit;
                }
                num = num/10;
            
            }
            System.out.println(smallest);


    }
}

## 8. even and odd of a number
class Main {
    public static void main(String[] args) {
        int num = 58329;
        int evenCount = 0;
        int oddCount = 0;
        while (num!=0){
            int digit = num % 10;
                if(digit%2==0){
                       evenCount++;

                }
            else{
              oddCount++;
            }
            num = num/10;
        }
         System.out.println("even"+ evenCount);
         System.out.println("odd" + oddCount);
    }
}
## 9. Product of a number
    class Main {
    public static void main(String[] args) {
       int product = 1;
        int num = 234;
     while(num!=0){
         int digit = num%10;
         product = product * digit;
             num = num/10;
     }
                System.out.println(product);

    }
}
## 10. number is prime or not
class Main {
    public static void main(String[] args) {
       int num = 9;
        boolean isPrime = true;
           if (num <= 1) {
    isPrime = false;
}

        for(int i=2; i<num;i++){
             
     if(num%i==0){
            isPrime = false;
         break;
        }
    }
    
                System.out.println(isPrime);

    }
}
