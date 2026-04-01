package com.ifantastici2.comunitaenergetica.business;

import java.util.List;
import com.ifantastici2.comunitaenergetica.domain.CER;
import com.ifantastici2.comunitaenergetica.domain.Richiesta;
import com.ifantastici2.comunitaenergetica.domain.Utente;

/*
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public interface RichiestaService {
    // Consente ad un utente di effettuare una richiesta di qualunque tipo.
    void effettuaRichiesta(Richiesta richiesta) throws BusinessException;

    // Consente di rimuovere una richiesta dalla lista delle richieste dopo l'accettazione o il rifiuto da parte dell'amministratore.
    void rimuoviRichiesta(Richiesta richiesta) throws BusinessException;

    // Consente di listare tutte le richieste effettuate (di qualsiasi tipo) dai membri che fanno parte di una CER (passata in input).
    List<Richiesta> findAllRichiesteByCER(CER cer) throws BusinessException;

    // Consente di listare tutte le richieste di assistenza effettuate da un determinato membro utente.
    List<Richiesta> findAllRichiesteByUtente(Utente utente) throws BusinessException;
}
