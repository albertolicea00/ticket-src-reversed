package cu.xetid.ticket.core.retrofit_network.wrapper;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/** Kotlin file facade for the {@code toAreaFormat} extension. */
public final class AreaWrapperKt {
    private AreaWrapperKt() { }

    /**
     * Flattens nested flat coordinate arrays into pairs. At every odd index i it emits
     * listOf(values[i], values[i - 1]), which swaps each consecutive pair. Ends with Kotlin {@code toList()}.
     */
    public static List<List<Double>> toAreaFormat(List<? extends List<? extends List<Double>>> coordinates) {
        Objects.requireNonNull(coordinates, "coordinates");
        ArrayList<List<Double>> result = new ArrayList<>();
        for (List<? extends List<Double>> group : coordinates) {
            for (List<Double> values : group) {
                boolean odd = false;
                for (int i = 0; i < values.size(); i++) {
                    double value = values.get(i).doubleValue();
                    if (odd) result.add(Arrays.asList(value, values.get(i - 1).doubleValue()));
                    odd = !odd;
                }
            }
        }
        // Kotlin Iterable.toList() on a Collection.
        switch (result.size()) {
            case 0: return Collections.emptyList();
            case 1: return Collections.singletonList(result.get(0));
            default: return new ArrayList<>(result);
        }
    }
}
