package bank.cbao.ms_bo_credit.exception;

/** Indice client introuvable dans le core banking (RG3) → HTTP 404. */
public class IndiceClientIntrouvableException extends RuntimeException {
    public IndiceClientIntrouvableException(String message) {
        super(message);
    }
}
