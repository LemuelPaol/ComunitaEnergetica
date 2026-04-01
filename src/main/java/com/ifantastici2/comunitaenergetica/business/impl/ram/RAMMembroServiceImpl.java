package com.ifantastici2.comunitaenergetica.business.impl.ram;

import java.util.List;
import java.util.ArrayList;
import com.ifantastici2.comunitaenergetica.business.BusinessException;
import com.ifantastici2.comunitaenergetica.business.MembroNotFoundException;
import com.ifantastici2.comunitaenergetica.business.MembroService;
import com.ifantastici2.comunitaenergetica.business.UsernameAlreadyExistsException;
import com.ifantastici2.comunitaenergetica.domain.Amministratore;
import com.ifantastici2.comunitaenergetica.domain.CER;
import com.ifantastici2.comunitaenergetica.domain.Membro;
import com.ifantastici2.comunitaenergetica.domain.Utente;

/*
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public class RAMMembroServiceImpl implements MembroService {
    // Lista degli utenti registrati al portale, ma che non fanno ancora parte di una comunità.
    private static List<Utente> utentiRegistrati = new ArrayList<>();
    private static int idContatoreUtenti = 1;




    @Override
    public Membro autenticazione(String username, String password) throws MembroNotFoundException, BusinessException {
        for (Utente utente : utentiRegistrati) {
            // Nel caso dell'utente.
            if (username.equals(utente.getUsername()) && password.equals(utente.getPassword())) {
                return utente;
            }
        }

        /*
         * Nel caso dell'amministratore.
         * 
         * Username: admin.
         * Password: admin.
         */
        if ("admin".equals(username) && "admin".equals(password)) {
            Membro amministratore = new Amministratore();
            amministratore.setNome("Amministratore");
            amministratore.setUsername(username);
            amministratore.setPassword(password);
            return amministratore;
        }

        // Se il membro non viene trovato, viene sollevata un'eccezione.
        throw new MembroNotFoundException();
    }


    @Override
    public Utente registrazione(Utente utente) throws BusinessException {
        // Controllo degli errori.
        if (utente.getUsername().equals("admin"))
            throw new UsernameAlreadyExistsException();
        for (Utente u : utentiRegistrati) {
            if (u.getUsername().equals(utente.getUsername())) {
                throw new UsernameAlreadyExistsException();
            }
        }

        // Viene registrato l'utente.
        utentiRegistrati.add(utente);
        utente.setId(idContatoreUtenti++);
        return utente;
    }


    @Override
    public void aggiungiUtente(Utente utente) throws BusinessException {
		for (Utente u : utentiRegistrati) {
			if (u.getId() == utente.getId()) {
                u.setLimiteConsumo(utente.getLimiteConsumo());
                u.setComunitaEnergetica(utente.getComunitaEnergetica());
            }
		}
    }


    @Override
    public void modificaUtente(Utente utente) throws BusinessException {
        for (Utente u : utentiRegistrati) {
			if (u.getId() == utente.getId()) {
                u.setLimiteConsumo(utente.getLimiteConsumo());
            }
		}
    }


    @Override
    public void cancellaUtente(Utente utente) throws BusinessException {
        for (Utente u : utentiRegistrati) {
			if (u.getId() == utente.getId()) {
                u.setLimiteConsumo(0.0);
                u.setComunitaEnergetica(null);
            }
		}
    }


    @Override
    public List<Utente> findAllUtenti() throws BusinessException {
        List<Utente> utentiTrovati = new ArrayList<>();

		for (Utente utente : utentiRegistrati) {
			utentiTrovati.add(utente);
		}

		return utentiTrovati;
    }


    @Override
    public List<Utente> findAllUtentiByCER(CER cer) throws BusinessException {
        List<Utente> utentiTrovati = new ArrayList<>();

		for (Utente utente : utentiRegistrati) {
			if (utente.getComunitaEnergetica() != null) {
                if (utente.getComunitaEnergetica().getId() == cer.getId()) {
                    utentiTrovati.add(utente);
                }
            }
		}

		return utentiTrovati;
    }
}
