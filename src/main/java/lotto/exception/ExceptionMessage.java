package lotto.exception;

public enum ExceptionMessage {
    INVALID_LOTTO_NUMBERS_SIZE("로또 번호는 %d개여야 합니다."),
    DUPLICATE_LOTTO_NUMBER("로또 번호는 중복이 없어야 합니다."),
    INVALID_LOTTO_NUMBER_RANGE("로또 번호의 숫자 범위는 %d에서 %d까지여야 합니다."),
    ;

    private final String message;

    ExceptionMessage(String message) {
        this.message = message;
    }

    public String message() {
        return message;
    }
}
