package cu.xetid.ticket.core.retrofit_network.wrapper;

import cu.xetid.ticket.recovered.PaymentMethodKey;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Kotlin file facade for the {@code toPaymentMethodKey} extension. */
public final class PaymentWrapperKt {
    private PaymentWrapperKt() { }

    /** Maps names with valueOf(); null input yields emptyList(), unknown names are printed and skipped. */
    public static List<PaymentMethodKey> toPaymentMethodKey(List<String> names) {
        if (names == null) return Collections.emptyList();
        ArrayList<PaymentMethodKey> result = new ArrayList<>();
        for (String name : names) {
            try {
                result.add(PaymentMethodKey.valueOf(name));
            } catch (Exception e) {
                e.printStackTrace();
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
