package com.ifantastici2.comunitaenergetica.business;

import java.util.List;
import com.ifantastici2.comunitaenergetica.domain.CER;
import com.ifantastici2.comunitaenergetica.domain.Membro;
import com.ifantastici2.comunitaenergetica.domain.Utente;

/*
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public interface MembroService {
	// Consente di effettuare l'autenticazione al sistema.
	Membro autenticazione(String username, String password) throws MembroNotFoundException, BusinessException;


	// Consente di effettuare la registrazione al sistema.
	Utente registrazione(Utente utente) throws BusinessException;


	// Consente di aggiungere un membro all'interno di una CER.
	void aggiungiUtente(Utente utente) throws BusinessException;


	// Consente di modificare un membro facente già parte di una CER.
	void modificaUtente(Utente utente) throws BusinessException;


	// Consente di rimuovere un membro da una CER.
	void cancellaUtente(Utente utente) throws BusinessException;


	// Restituisce tutti gli utenti che "non" fanno parte ancora di una comunità.
	List<Utente> findAllUtenti() throws BusinessException;

	
	// Restituisce tutti gli utenti facenti parte di una specifica comunità passata in input.
	List<Utente> findAllUtentiByCER(CER cer) throws BusinessException;
}
