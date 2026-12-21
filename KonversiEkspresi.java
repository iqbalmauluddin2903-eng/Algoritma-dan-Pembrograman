public class KonversiEkspresi {

    private boolean isOperand(char c) {
        return (c >= '0' && c <= '9') || (c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z');
    }

    private int derajat(char op) {
        if (op == '^') return 3;
        if (op == '*' || op == '/') return 2;
        if (op == '+' || op == '-') return 1;
        return 0;
    }

    private int pangkat(int dasar, int eksponen) {
        int hasil = 1;
        for (int i = 0; i < eksponen; i++) {
            hasil *= dasar;
        }
        return hasil;
    }

    public String infixToPostfix(String infix) {
        Stack stack = new Stack();
        String hasil = "";

        for (int i = 0; i < infix.length(); i++) {
            char c = infix.charAt(i);
            if (c == ' ') continue;

            if (isOperand(c)) {
                hasil += c + " ";
            } else if (c == '(') {
                stack.tumpuk(c);
            } else if (c == ')') {
                while (!stack.apakahKosong() && (char) stack.intip() != '(') {
                    hasil += (char) stack.ambil() + " ";
                }
                if (!stack.apakahKosong()) stack.ambil();
            } else {
                while (!stack.apakahKosong() && (char) stack.intip() != '(' &&
                       (derajat((char) stack.intip()) > derajat(c) ||
                       (derajat((char) stack.intip()) == derajat(c) && c != '^'))) {
                    hasil += (char) stack.ambil() + " ";
                }
                stack.tumpuk(c);
            }
        }

        while (!stack.apakahKosong()) {
            hasil += (char) stack.ambil() + " ";
        }
        return hasil.trim();
    }

    public String infixToPrefix(String infix) {
        String balik = "";
        for (int i = infix.length() - 1; i >= 0; i--) {
            char c = infix.charAt(i);
            if (c == '(') balik += ')';
            else if (c == ')') balik += '(';
            else balik += c;
        }

        Stack stack = new Stack();
        String sementara = "";
        for (int i = 0; i < balik.length(); i++) {
            char c = balik.charAt(i);
            if (c == ' ') continue;

            if (isOperand(c)) {
                sementara += c;
            } else if (c == '(') {
                stack.tumpuk(c);
            } else if (c == ')') {
                while (!stack.apakahKosong() && (char) stack.intip() != '(') {
                    sementara += (char) stack.ambil();
                }
                if (!stack.apakahKosong()) stack.ambil();
            } else {
                while (!stack.apakahKosong() && (char) stack.intip() != '(' &&
                       (derajat((char) stack.intip()) > derajat(c) ||
                       (derajat((char) stack.intip()) == derajat(c) && c == '^'))) {
                    sementara += (char) stack.ambil();
                }
                stack.tumpuk(c);
            }
        }
        while (!stack.apakahKosong()) {
            sementara += (char) stack.ambil();
        }

        String prefix = "";
        for (int i = sementara.length() - 1; i >= 0; i--) {
            prefix += sementara.charAt(i) + " ";
        }
        return prefix.trim();
    }

    public int evaluasiPostfix(String postfix) {
        Stack stack = new Stack();
        for (int i = 0; i < postfix.length(); i++) {
            char c = postfix.charAt(i);
            if (c == ' ') continue;

            if (c >= '0' && c <= '9') {
                stack.tumpuk(c - '0');
            } else {
                int b = (int) stack.ambil();
                int a = (int) stack.ambil();
                switch (c) {
                    case '+': stack.tumpuk(a + b); break;
                    case '-': stack.tumpuk(a - b); break;
                    case '*': stack.tumpuk(a * b); break;
                    case '/': stack.tumpuk(a / b); break;
                    case '^': stack.tumpuk(pangkat(a, b)); break;
                }
            }
        }
        return (int) stack.ambil();
    }

    public static void main(String[] args) {
        KonversiEkspresi konv = new KonversiEkspresi();
        String soal1 = "6-(2+3)*3";
        String soal2 = "(A+B)*C";

        String postfix = konv.infixToPostfix(soal1);
        System.out.println("Infix   : " + soal1);
        System.out.println("Postfix : " + postfix);
        System.out.println("Prefix  : " + konv.infixToPrefix(soal1));
        System.out.println("Hasil   : " + konv.evaluasiPostfix(postfix));

        System.out.println("\nInfix   : " + soal2);
        System.out.println("Postfix : " + konv.infixToPostfix(soal2));
        System.out.println("Prefix  : " + konv.infixToPrefix(soal2));
    }
}