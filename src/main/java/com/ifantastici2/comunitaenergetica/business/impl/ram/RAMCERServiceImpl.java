package com.ifantastici2.comunitaenergetica.business.impl.ram;

import java.util.ArrayList;
import java.util.List;
import com.ifantastici2.comunitaenergetica.business.BusinessException;
import com.ifantastici2.comunitaenergetica.business.CERAlreadyExistsException;
import com.ifantastici2.comunitaenergetica.business.CERService;
import com.ifantastici2.comunitaenergetica.business.MembroService;
import com.ifantastici2.comunitaenergetica.domain.CER;
import com.ifantastici2.comunitaenergetica.domain.Utente;

/*
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public class RAMCERServiceImpl implements CERService {
    private MembroService membroService;

    private static List<CER> cerAggiunte = new ArrayList<>();
    private static int idContatoreCER = 1;




    public RAMCERServiceImpl() {
        this.membroService = new RAMMembroServiceImpl();
    }


    @Override
    public void aggiungiCER(CER cer) throws BusinessException {
        // Controllo degli errori.
        for (CER c : cerAggiunte) {
            if (c.getNome().equals(cer.getNome())) {
                throw new CERAlreadyExistsException();
            }
        }

        // Viene aggiunta la CER.
        cer.setId(idContatoreCER++);
        cerAggiunte.add(cer);
    }


    @Override
    public void modificaCER(CER cer) throws BusinessException {
        for (CER c : cerAggiunte) {
            if (cer.getId() == c.getId()) {
                c.setNome(cer.getNome());
            }
        }
    }


    @Override
    public void cancellaCER(CER cer) throws BusinessException {
        // Prima rimuoviamo i membri dalla CER da rimuovere.
        List<Utente> utentiDaRimuovereDallaCER = membroService.findAllUtentiByCER(cer);
        
        for (Utente utente : utentiDaRimuovereDallaCER) {
            if (utente.getComunitaEnergetica().getId() == cer.getId()) {
                membroService.cancellaUtente(utente);
            }
        }



        // Dopo aver rimosso i membri dalla CER da rimuovere, rimuoviamo la CER stessa.
        List<CER> daRimuovere = new ArrayList<>();
		
		for (CER c : cerAggiunte) {
			if (cer.getId() == c.getId()) {
				daRimuovere.add(cer);
			}
		}
		 
		cerAggiunte.removeAll(daRimuovere);
    }


    @Override
    public List<CER> findAllCER() throws BusinessException {
        List<CER> cerTrovate = new ArrayList<>();

        for (CER cer : cerAggiunte) {
            cerTrovate.add(cer);
        }

        return cerTrovate;
    }
}
