import java.math.BigDecimal;
import java.time.LocalDateTime;

public abstract class Transaction {
    private final String id;
    private final BigDecimal amo;
    private final LocalDateTime dat;
    private final TransactionType typ;
    private final String des;
    protected Transaction(String id, BigDecimal amo, LocalDateTime dat, TransactionType typ, String des) {
        this.id = id;
        this.amo = amo;
        this.dat = dat;
        this.typ = typ;
        this.des = des;
    }
    public String getId(){
        return id;
    }
    public BigDecimal getAmo() {
        return amo;
    }
    public LocalDateTime getDat() {
        return dat;
    }
    public TransactionType getTyp() {
        return typ;
    }
    public String getDes() {
        return des;
    }
}