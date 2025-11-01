package lotto.domain;

import lotto.exception.ExceptionMessage;
import lotto.exception.LottoException;

import java.util.List;

import static lotto.domain.LottoConstants.*;

public class Lotto {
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
        if (numbers.size() != LOTTO_NUMBERS_SIZE) {
            throw LottoException.from(ExceptionMessage.INVALID_LOTTO_NUMBERS_SIZE, LOTTO_NUMBERS_SIZE);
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
            if (number < LOTTO_MIN_NUMBER || number > LOTTO_MAX_NUMBER) {
                throw LottoException.from(
                        ExceptionMessage.INVALID_LOTTO_NUMBER_RANGE,
                        LOTTO_MIN_NUMBER, LOTTO_MAX_NUMBER
                );
            }
        });
    }

    @Override
    public String toString() {
        return numbers.toString();
    }

    // TODO: 추가 기능 구현
}
