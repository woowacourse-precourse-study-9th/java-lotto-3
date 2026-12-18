package lotto.domain.dto;

import java.util.List;

public record UserLottoDto(List<List<Integer>> lottos) {
    public int count(){
        return lottos.size();
    }
}
