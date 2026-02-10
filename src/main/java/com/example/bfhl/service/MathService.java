package com.example.bfhl.service;

import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class MathService {

    public List<Integer> fibonacci(int n) {
        List<Integer> list = new ArrayList<>();
        int a = 0, b = 1;

        for (int i = 0; i < n; i++) {
            list.add(a);
            int temp = a + b;
            a = b;
            b = temp;
        }
        return list;
    }

    public List<Integer> primes(List<Integer> nums) {
        List<Integer> res = new ArrayList<>();
        for (int n : nums) {
            if (isPrime(n)) res.add(n);
        }
        return res;
    }

    private boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i * i <= n; i++)
            if (n % i == 0) return false;
        return true;
    }

    public int hcf(List<Integer> nums) {
        return nums.stream().reduce(this::gcd).orElse(0);
    }

    public int lcm(List<Integer> nums) {
        return nums.stream().reduce(this::lcmTwo).orElse(0);
    }

    private int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }

    private int lcmTwo(int a, int b) {
        return a * (b / gcd(a, b));
    }
}
