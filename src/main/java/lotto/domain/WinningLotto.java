package lotto.domain;

import java.util.ArrayList;
import java.util.List;
import lotto.domain.dto.LottoDto;
import lotto.domain.dto.UserLottoDto;
import lotto.exception.LottoErrorMessage;
import lotto.exception.LottoException;

public class WinningLotto {
    private final Lotto lotto;
    private final int bonusNumber;

    private WinningLotto(Lotto lotto, int bonusNumber) {
        this.lotto = lotto;
        this.bonusNumber = bonusNumber;
    }

    public static WinningLotto from(Lotto lotto, int bonusNumber){
        Lotto.validateNumberInRange(bonusNumber);
        validateBonusNumber(lotto, bonusNumber);

        return new WinningLotto(lotto, bonusNumber);
    }

    public LottoRank match(Lotto userLotto) {
        int matchCount = lotto.countMatches(userLotto);
        boolean bonusMatch = userLotto.isContain(bonusNumber);

        return LottoRank.match(matchCount, bonusMatch);
    }

    private static void validateBonusNumber(Lotto lotto, int bonusNumber){
        if(lotto.isContain(bonusNumber)){
            throw new LottoException(LottoErrorMessage.LOTTO_BONUS_NUMBER_DUPLICATE);
        }
    }
}
