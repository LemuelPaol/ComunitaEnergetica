package com.ifantastici2.comunitaenergetica.business.impl.ram;

import java.util.ArrayList;
import java.util.List;
import com.ifantastici2.comunitaenergetica.business.BusinessException;
import com.ifantastici2.comunitaenergetica.business.RichiestaService;
import com.ifantastici2.comunitaenergetica.domain.CER;
import com.ifantastici2.comunitaenergetica.domain.Richiesta;
import com.ifantastici2.comunitaenergetica.domain.Utente;

/*
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public class RAMRichiestaServiceImpl implements RichiestaService {
    private static List<Richiesta> richieste = new ArrayList<>();
    private static int idContatoreRichieste = 1;

    @Override
    public void effettuaRichiesta(Richiesta richiesta) throws BusinessException {
        richiesta.setId(idContatoreRichieste++);
        richieste.add(richiesta);
    }


    @Override
    public void rimuoviRichiesta(Richiesta richiesta) throws BusinessException { 
        List<Richiesta> daRimuovere = new ArrayList<>();
        
        for (Richiesta r : richieste) {
            if (richiesta.getId() == r.getId()) {
                daRimuovere.add(richiesta);
            }
        }

        richieste.removeAll(daRimuovere);
    }


    @Override
    public List<Richiesta> findAllRichiesteByCER(CER cer) throws BusinessException {
        List<Richiesta> richiesteTrovate = new ArrayList<>();

        for (Richiesta richiesta : richieste) {
            if (richiesta.getCer().getId() == cer.getId()) {
                richiesteTrovate.add(richiesta);
            }
        }

        return richiesteTrovate;
    }


    @Override
    public List<Richiesta> findAllRichiesteByUtente(Utente utente) throws BusinessException {
        List<Richiesta> richiesteTrovate = new ArrayList<>();

        for (Richiesta richiesta : richieste) {
            if (richiesta.getMembro().getId() == utente.getId()) {
                richiesteTrovate.add(richiesta);
            }
        }

        return richiesteTrovate;
    }
}
