package lotto.domain;

import java.util.ArrayList;
import java.util.List;

public class UserLottos {
    private final List<Lotto> lottoList;
    private final LottoNumberGenerator lottoNumberGenerator;

    private UserLottos(int lottoCount, LottoNumberGenerator lottoNumberGenerator) {
        this.lottoNumberGenerator = lottoNumberGenerator;
        lottoList = generateLottoAsAmount(lottoCount);
    }

    public static UserLottos issue(int lottoCount, LottoNumberGenerator lottoNumberGenerator){
        return new UserLottos(lottoCount, lottoNumberGenerator);
    }

    private List<Lotto> generateLottoAsAmount(int count){
        List<Lotto> lottos = new ArrayList<>();

        for(int i = 0 ; i < count; i++){
            lottos.add(Lotto.from(lottoNumberGenerator.generate()));
        }

        return lottos;
    }
}
