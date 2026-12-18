package cu.xetid.ticket.recovered;

import java.util.Objects;

/**
 * Recovered from obfuscated {@code Z4.a}; name from toString(). R8 dropped the original package, copy() and
 * componentN(); the APK reads the fields directly.
 */
public final class Measure {
    private final int id;
    private final String name;

    public Measure(int id, String name) {
        this.id = id;
        this.name = Objects.requireNonNull(name, "name");
    }

    public int getId() { return id; }
    public String getName() { return name; }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Measure)) return false;
        Measure other = (Measure) o;
        return id == other.id && name.equals(other.name);
    }

    @Override public int hashCode() { return id * 31 + name.hashCode(); }

    @Override public String toString() { return "Measure(id=" + id + ", name=" + name + ")"; }
}
