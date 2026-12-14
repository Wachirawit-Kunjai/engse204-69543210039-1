package com.example;
import java.util.Arrays;
import java.util.Scanner;

public class work1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1. รับตัวเลข 3 ตัวเก็บลง Array
        int[] nums = new int[3];
        for (int i = 0; i < 3; i++) {
            nums[i] = sc.nextInt();
        }

        // 2. เรียงจากน้อยไปมาก (จะได้ nums[0] = A, nums[1] = B, nums[2] = C)
        Arrays.sort(nums);

        // 3. รับสตริงลำดับตัวอักษร (เช่น ABC หรือ CAB)
        String order = sc.next();

        // 4. แสดงผลตามลำดับตัวอักษรที่รับมา
        for (int i = 0; i < 3; i++) {
            char ch = order.charAt(i);
            if (ch == 'A') {
                System.out.print(nums[0]);
            } else if (ch == 'B') {
                System.out.print(nums[1]);
            } else if (ch == 'C') {
                System.out.print(nums[2]);
            }

            // เว้นวรรคระหว่างตัวเลข 1 ช่อง (ไม่เว้นหลังตัวสุดท้าย)
            if (i < 2) {
                System.out.print(" ");
            }
        }

        sc.close();
    }
}