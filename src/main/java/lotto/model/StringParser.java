package lotto.model;

public class StringParser {
    public static int parseInt(String text){
        try{
            return Integer.parseInt(text);
        }catch (NumberFormatException e){
            throw new IllegalArgumentException("올바른 숫자 형식을 입력해 주세요.");
        }
    }
}
