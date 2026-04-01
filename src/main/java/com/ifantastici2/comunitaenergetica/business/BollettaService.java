package com.ifantastici2.comunitaenergetica.business;

import java.util.List;
import com.ifantastici2.comunitaenergetica.domain.Bolletta;

/*
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public interface BollettaService {
    // Elenca tutte le bollette (pagate e non) di un certo membro.
    List<Bolletta> findAllBollette() throws BusinessException;
}
