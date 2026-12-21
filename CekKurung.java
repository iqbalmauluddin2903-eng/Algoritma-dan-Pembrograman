public class CekKurung extends Stack {

    public boolean periksaKurung(String ekspresi) {
        kosongkan();

        for (int i = 0; i < ekspresi.length(); i++) {
            char c = ekspresi.charAt(i);

            if (c == '(' || c == '[' || c == '{') {
                tumpuk(c);
            } 
            else if (c == ')' || c == ']' || c == '}') {
                if (apakahKosong()) {
                    return false;
                }

                char buka = (char) ambil();
                if ((c == ')' && buka != '(') ||
                    (c == ']' && buka != '[') ||
                    (c == '}' && buka != '{')) {
                    return false;
                }
            }
        }

        return apakahKosong();
    }

    public static void main(String[] args) {
        CekKurung pemeriksa = new CekKurung();
        String[] contoh = {"{x+(y-[a+b])}", "((a+b)*c)", "[(])", "{(a+b)"};

        for (int i = 0; i < contoh.length; i++) {
            String hasil = pemeriksa.periksaKurung(contoh[i]) ? "SEIMBANG" : "TIDAK SEIMBANG";
            System.out.println(contoh[i] + " -> " + hasil);
        }
    }
}