package Basics;

import java.util.*;

public class A0_Input {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int integer = sc.nextInt();
        Double dub = sc.nextDouble();

        sc.nextLine(); // to consume leftover newline

        String str = sc.nextLine();

        System.out.println(integer);
        System.out.println(dub);
        System.out.println(str);

    }
}

/*
 * here extra nextline is inserted beacause:
 * nextint or next double or float(how they behave is they skip spaces and
 * newline(enter) before the number
 * and as soon as the number hit they read and if newline comes they
 * terminate there but didnot consume that newline
 * and leaves it in input buffer)
 * 
 * but nextline simply start caputring till it hit first newline, it didnot skip
 * newline(s) before the string
 * 
 * the input we gave (just an example)
 * // 42 ^ 3.14 ^ my name is garima ^ (^ represents enter)
 * 
 * so here when the input of int is captured it takes till number and leaves the
 * enter(newline) in buffer
 * when double takes input it skip the newline before the number and takes the
 * number only and leaver the enter in buffer
 * 
 * so now buffer have a newline then the input string
 * now next line captures
 * till it have first newline and terminates, there is nothing before newline so
 * it end up capturing nothing or empty string so to solve this we put a extra
 * nextline which
 * captures
 * that one extra newline before string and didnot store it anywhere coz we do
 * not want to print it anywhere basically dont need it
 * and the next nextline captures the string till it hits first newline
 */
