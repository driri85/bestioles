package org.sebsy.bestioles.demo;

/** Exception vérifiée : sans rollbackFor, Spring ne ferait pas de rollback. */
public class ControleException extends Exception {

    public ControleException(String message) {
        super(message);
    }
}
