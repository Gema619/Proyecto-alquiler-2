package com.gemamaisapanta.sistema.excepciones;

/**
 * Excepción checked para errores de validación en entradas de usuario.
 */
public class DatosInvalidosException extends Exception {
    public DatosInvalidosException() { super(); }
    public DatosInvalidosException(String message) { super(message); }
    public DatosInvalidosException(String message, Throwable cause) { super(message, cause); }
}
