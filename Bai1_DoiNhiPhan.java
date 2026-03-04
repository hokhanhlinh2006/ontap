
//Sử dụng danh sách liên kết đơn khai báo cấu trúc dữ liệu và xây dựng các thao tác cơ bản cho Stack số nguyên. Ứng dụng Stack để đổi một số N cơ số 10 sang cơ số 2.
//Ví dụ:
//Input: 5
//Output: 101
import java.util.Scanner;

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class StackInt {
    Node top;

    void push(int x) {
        Node newNode = new Node(x);
        newNode.next = top;
        top = newNode;
    }

    int pop() {
        if (top == null) return -1;
        int value = top.data;
        top = top.next;
        return value;
    }

    boolean isEmpty() {
        return top == null;
    }
}

public class Bai1_DoiNhiPhan {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap so N: ");
        int n = sc.nextInt();

        StackInt stack = new StackInt();

        while (n > 0) {
            stack.push(n % 2);
            n = n / 2;
        }

        System.out.print("So nhi phan: ");
        while (!stack.isEmpty()) {
            System.out.print(stack.pop());
        }

        sc.close();
    }
}