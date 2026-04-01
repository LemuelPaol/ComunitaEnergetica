package com.ifantastici2.comunitaenergetica.controller;

/*
 * @author Davide Rossi
 * @author Lemuel Paolini
 */

public interface DataInitializable<T> {
	default void initializeData(T t) {
	}
}