package lotto.dto;

import lotto.domain.Lotto;

public record WinningLotto(
    Lotto winningLotto,
    int bonusNumber
) {
}
