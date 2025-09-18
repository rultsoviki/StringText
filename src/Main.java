//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    //задание 1
    static void formatText(String text) {
        System.out.println(text.toUpperCase());
    }

    static void formatText(String text, boolean x) {
        if (x == true) {
            System.out.println(text.toUpperCase());
        } else {
            System.out.println(text.toLowerCase());
        }
    }

    static void formatText(String text, int start, int end) {
        String reform;
        reform = text.substring(start, end);
        System.out.println(reform.toUpperCase());
    }
//задание 2

    static void containsSubstring(String text, String text1){
        if (text.contains(text1)) {
            System.out.println(text + " " + text1 + " = " + true);
        } else {
            System.out.println(text + " " + text1 + " = " + false);
        }
    }


    static boolean containsSubstring(String text, String text1, boolean ignoreCase){
        if(ignoreCase == true){
            return text.toLowerCase().contains(text1.toLowerCase());
        } else {
            return text.contains(text1);
        }
    }
    static boolean containsSubstring(String text, char character){
        if(text.indexOf(character) >= 0){
            return true;
        }
        return false;
    }

    // задание 3

    static void replaceCharacter(String text){
        System.out.println(text.replace("а", "1"));
    }

    static String replaceCharacter(String text, char old, char newChar){
        return text.replace(old, newChar);
    }

    static String replaceCharacter(String text, String oldString, String newString){
        return text.replaceAll(oldString, newString);
    }

    //задание 4

    static int findWorld(String text, String name){
        return text.indexOf(name);
    }

    static int findWorld(String text, String word, boolean ignorCase){
        if(ignorCase) {
            return text.toLowerCase().indexOf(word.toLowerCase());
        } else {
            return text.indexOf(word);
        }
    }

    static int findWorld(String text, char character){
        return text.indexOf(character);
    }

    // задание 5
    static String trimAndConvertCose(String text){
        return text.trim().toUpperCase();
    }

    static String trimAndConvertCose(String text, boolean toUpperCase){
        if(toUpperCase){
            return text.trim().toUpperCase();
        } else {
            return text.trim().toLowerCase();
        }
    }
    static String trimAndConvertCose(String text, boolean toUpperCase, boolean removeAllSpaces){
        if(toUpperCase){
            return text.trim().toUpperCase().replaceAll(" ", "");
        } else {
            return text.trim().toLowerCase();

        }
    }

//задание 6

    static String boilderText(String[]a){
        String s = "";
        for(int i = 0; i < a.length; i++){
            s+=a[i];
        }
        return s;
    }









    public static void main(String[] args) {
        replaceCharacter("Кабачок");
        System.out.println(replaceCharacter("Шляпа", 'Ш', 'б'));
        System.out.println(replaceCharacter("Банкок", "ок", "кукуреку"));

        System.out.println(findWorld("Всем привет я тут новенький", "залупу"));

        System.out.println(findWorld("Как тут дела ", "ДЕЛА", false));
        System.out.println(findWorld("Как тут у вас. Все хорошо", '.'));

        System.out.println(trimAndConvertCose("         приветули       "));

        System.out.println(trimAndConvertCose( "       ПрИвЕт      ", true));

        System.out.println(trimAndConvertCose( "       ПрИвЕт      как дела    ", false, true));


        String [] a = new String[]{"Привет","как дела."," У меня все хорошо" };
        System.out.println(boilderText(a));


    }
}