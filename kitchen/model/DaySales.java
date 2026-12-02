package kitchen.model;

public class DaySales {

    private int cnt = 0;
    private int total = 0;

    public synchronized int issueBill(int amt) {
        cnt++;
        total += amt;
        return cnt;
    }

    public synchronized int getBillCount() {
        return cnt;
    }

    public synchronized int getTotal() {
        return total;
    }
}