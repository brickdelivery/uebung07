package p2;

public class LetterGame {
    private String keyString = "FRANZ JAGT IM KOMPLETT VERWAHRLOSTEN TAXI QUER DURCH BAYERN!";
    private String word = "";
    private int[] a;

    public LetterGame() {
        setWord(new int[]{14,2,0,0,19,19});
        System.out.println(word);
        findCode("UNI");
        setWord(a);
        System.out.println(word);

    }

    public void setWord(int[] a) {
        word = "";
        for (int i : a) {
            word = word.concat(keyString.charAt(i)+"");
        }
    }

    public void findCode(String s){
        a = new int[s.length()];
        for (int i = 0; i < s.length(); i++) {
            a[i] = keyString.indexOf(s.charAt(i));
        }
    }
}
