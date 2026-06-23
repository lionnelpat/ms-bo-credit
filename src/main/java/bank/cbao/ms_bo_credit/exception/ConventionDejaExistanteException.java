package bank.cbao.ms_bo_credit.exception;

/** Une convention active/en attente existe déjà pour cet indice client (RG6) → HTTP 409. */
public class ConventionDejaExistanteException extends RuntimeException {
    public ConventionDejaExistanteException(String message) {
        super(message);
    }
}
