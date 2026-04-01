package com.ifantastici2.comunitaenergetica.business;

import java.util.List;
import com.ifantastici2.comunitaenergetica.domain.CER;

/*
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public interface CERService {
    // Consente di creare una nuova comunità energetica.
    void aggiungiCER(CER cer) throws BusinessException;


    // Consente di modificare una comunità già esistente.
    void modificaCER(CER cer) throws BusinessException;


    // Consente di eliminare una comunità già esistente.
    void cancellaCER(CER cer) throws BusinessException;


    // Consente di cercare tutte le comunità.
    List<CER> findAllCER() throws BusinessException;
}
