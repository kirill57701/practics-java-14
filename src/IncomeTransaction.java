import java.math.BigDecimal;
import java.time.LocalDateTime;

public class IncomeTransaction extends Transaction {
    private final IncomeSource incsou;
    private final String pay;
    public IncomeTransaction(String id, BigDecimal amo, LocalDateTime dat, String des, IncomeSource incsou, String pay) {
        super(id, amo, dat, TransactionType.INC, des);
        this.incsou = incsou;
        this.pay = pay;
    }
    public IncomeSource getIncsou() {
        return incsou;
    }
    public String getPay() {
        return pay;
    }
}