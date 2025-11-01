package lotto;

import lotto.exception.ExceptionMessage;
import lotto.exception.LottoException;

import java.util.List;

public class Lotto {
    private static final int NUMBERS_SIZE = 6;
    private static final int MIN_NUMBER = 1;
    private static final int MAX_NUMBER = 45;

    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validate(numbers);
        this.numbers = numbers;
    }

    private void validate(List<Integer> numbers) {
        validateSize(numbers);
        validateDuplication(numbers);
        validateNumberRange(numbers);
    }

    private void validateSize(List<Integer> numbers) {
        if (numbers.size() != NUMBERS_SIZE) {
            throw LottoException.from(ExceptionMessage.INVALID_LOTTO_NUMBERS_SIZE, NUMBERS_SIZE);
        }
    }

    private void validateDuplication(List<Integer> numbers) {
        long uniqueCount = numbers.stream().distinct().count();
        if (uniqueCount != numbers.size()) {
            throw LottoException.from(ExceptionMessage.DUPLICATE_LOTTO_NUMBER);
        }
    }

    private void validateNumberRange(List<Integer> numbers) {
        numbers.forEach(number -> {
            if (number < MIN_NUMBER || number > MAX_NUMBER) {
                throw LottoException.from(ExceptionMessage.INVALID_LOTTO_NUMBER_RANGE, MIN_NUMBER, MAX_NUMBER);
            }
        });
    }

    // TODO: 추가 기능 구현
}
