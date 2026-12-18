package cu.xetid.ticket.recovered;

/** Recovered from obfuscated {@code X4.j}; name from toString(). Paging metadata of NotificationItem. */
public final class Meta {
    private final int currentPage;
    private final int total;
    private final int lastPage;

    public Meta(int currentPage, int total, int lastPage) {
        this.currentPage = currentPage;
        this.total = total;
        this.lastPage = lastPage;
    }

    public int getCurrentPage() { return currentPage; }
    public int getTotal() { return total; }
    public int getLastPage() { return lastPage; }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Meta)) return false;
        Meta other = (Meta) o;
        return currentPage == other.currentPage && total == other.total && lastPage == other.lastPage;
    }

    @Override public int hashCode() { return (currentPage * 31 + total) * 31 + lastPage; }

    @Override public String toString() {
        return "Meta(currentPage=" + currentPage + ", total=" + total + ", lastPage=" + lastPage + ")";
    }
}
