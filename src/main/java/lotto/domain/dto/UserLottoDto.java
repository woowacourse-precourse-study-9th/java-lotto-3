package lotto.domain.dto;

import java.util.List;

public record UserLottoDto(List<LottoDto> lottos, int count) {

}
