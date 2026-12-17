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

    public List<LottoRank> match(UserLottoDto userLottos){
        List<LottoRank> rankList =new ArrayList<>();
        for(LottoDto userLotto : userLottos.lottos()){
            int count = lotto.matchLotto(userLotto.lotto());
            boolean bonusMatch = userLotto.lotto().contains(bonusNumber);

            rankList.add(LottoRank.match(count, bonusMatch));
        }

        return rankList;
    }

    private static void validateBonusNumber(Lotto lotto, int bonusNumber){
        if(lotto.isContain(bonusNumber)){
            throw new LottoException(LottoErrorMessage.LOTTO_BONUS_NUMBER_DUPLICATE);
        }
    }
}
