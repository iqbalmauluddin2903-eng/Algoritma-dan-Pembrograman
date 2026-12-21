public class StackInfixPostfix {

    static class StackSederhana {
        int[] data = new int[100];
        int top = -1;

        void push(int nilai) { data[++top] = nilai; }
        int pop() { return data[top--]; }
        int peek() { return data[top]; }
        boolean isEmpty() { return top == -1; }
    }

    static int prioritas(char op) {
        if (op == '^') return 3;
        if (op == '*' || op == '/') return 2;
        if (op == '+' || op == '-') return 1;
        return 0;
    }

    static String infixKePostfix(String infix) {
        StackSederhana stack = new StackSederhana();
        String hasil = "";

        for (int i = 0; i < infix.length(); i++) {
            char c = infix.charAt(i);
            if (c == ' ') continue;

            if (Character.isLetterOrDigit(c)) {
                hasil += c + " ";
            } else if (c == '(') {
                stack.push(c);
            } else if (c == ')') {
                while (!stack.isEmpty() && stack.peek() != '(') {
                    hasil += (char) stack.pop() + " ";
                }
                stack.pop();
            } else {
                while (!stack.isEmpty() && stack.peek() != '(' &&
                       prioritas((char) stack.peek()) >= prioritas(c)) {
                    hasil += (char) stack.pop() + " ";
                }
                stack.push(c);
            }
        }

        while (!stack.isEmpty()) {
            hasil += (char) stack.pop() + " ";
        }
        return hasil.trim();
    }

    static int hitungPostfix(String postfix) {
        StackSederhana stack = new StackSederhana();

        for (int i = 0; i < postfix.length(); i++) {
            char c = postfix.charAt(i);
            if (c == ' ') continue;

            if (Character.isDigit(c)) {
                stack.push(c - '0');
            } else {
                int b = stack.pop();
                int a = stack.pop();
                if (c == '+') stack.push(a + b);
                else if (c == '-') stack.push(a - b);
                else if (c == '*') stack.push(a * b);
                else if (c == '/') stack.push(a / b);
                else if (c == '^') stack.push((int) Math.pow(a, b));
            }
        }
        return stack.pop();
    }

    public static void main(String[] args) {
        String soal1 = "6-(2+3)*3";
        String postfix1 = infixKePostfix(soal1);
        System.out.println("Infix   : " + soal1);
        System.out.println("Postfix : " + postfix1);
        System.out.println("Hasil   : " + hitungPostfix(postfix1));

        String soal2 = "(A+B)*C";
        System.out.println("\nInfix   : " + soal2);
        System.out.println("Postfix : " + infixKePostfix(soal2));
    }
}
