package com.ifantastici2.comunitaenergetica.business.impl.ram;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import com.ifantastici2.comunitaenergetica.business.BollettaService;
import com.ifantastici2.comunitaenergetica.business.BusinessException;
import com.ifantastici2.comunitaenergetica.domain.Bolletta;

/*
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public class RAMBollettaServiceImpl implements BollettaService {
    @Override
    public List<Bolletta> findAllBollette() throws BusinessException {
        List<Bolletta> bollette = new ArrayList<>();
        
        Bolletta b1 = new Bolletta();
        b1.setId(1);
        b1.setDataFatturazione(LocalDate.of(2022, 7, 9));
        b1.setCosto(23.70);
        b1.setPagato(true);

        Bolletta b2 = new Bolletta();
        b2.setId(2);
        b2.setDataFatturazione(LocalDate.of(2022, 8, 7));
        b2.setCosto(21.95);
        b2.setPagato(true);

        Bolletta b3 = new Bolletta();
        b3.setId(3);
        b3.setDataFatturazione(LocalDate.of(2022, 9, 8));
        b3.setCosto(22.45);
        b3.setPagato(true);

        Bolletta b4 = new Bolletta();
        b4.setId(4);
        b4.setDataFatturazione(LocalDate.of(2022, 10, 12));
        b4.setCosto(23.10);
        b4.setPagato(true);

        Bolletta b5 = new Bolletta();
        b5.setId(5);
        b5.setDataFatturazione(LocalDate.of(2022, 11, 13));
        b5.setCosto(22.95);
        b5.setPagato(true);

        Bolletta b6 = new Bolletta();
        b6.setId(6);
        b6.setDataFatturazione(LocalDate.of(2022, 12, 11));
        b6.setCosto(25.90);
        b6.setPagato(false);

        bollette.add(b1);
        bollette.add(b2);
        bollette.add(b3);
        bollette.add(b4);
        bollette.add(b5);
        bollette.add(b6);

        return bollette;
    }
}
