package io.github.miguelteles.testeTokioMarine.exceptions;



public class ContaInvalidaException extends  RuntimeException {

    public ContaInvalidaException(Long id) {
        super("Conta " + id + " não existe");
    }
}
