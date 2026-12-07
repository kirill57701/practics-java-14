import java.math.BigDecimal;
import java.time.LocalDateTime;

public abstract class Transaction {
    private final String id;
    private final BigDecimal amo;
    private final LocalDateTime dat;
    private final TransactionType typ;
    private final String des;
    protected Transaction(String id, BigDecimal amo, LocalDateTime dat, TransactionType typ, String des) {

    }
}