package cu.xetid.ticket.core.retrofit_network.wrapper;

import V8.n;
import V8.w;
import X4.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class PaymentWrapperKt {
    public static final List<l> toPaymentMethodKey(List<String> list) {
        if (list == null) {
            return w.f10723d;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            try {
                arrayList.add(l.valueOf((String) it.next()));
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        return n.O0(arrayList);
    }
}
