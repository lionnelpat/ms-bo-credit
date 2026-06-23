package bank.cbao.ms_bo_credit.exception;

/** Le ms-simulateur-credit est injoignable → HTTP 502. */
public class SimulateurIndisponibleException extends RuntimeException {
    public SimulateurIndisponibleException(String message) {
        super(message);
    }
}
