package cu.xetid.ticket.core.retrofit_network.wrapper;

import V8.n;
import V8.o;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p086i9.k;

/* JADX INFO: loaded from: classes.dex */
public final class AreaWrapperKt {
    public static final List<List<Double>> toAreaFormat(List<? extends List<? extends List<Double>>> list) {
        k.f(list, "coordinates");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            for (List list2 : (List) it.next()) {
                int i = 0;
                boolean z10 = false;
                for (Object obj : list2) {
                    int i8 = i + 1;
                    if (i < 0) {
                        o.j0();
                        throw null;
                    }
                    double dDoubleValue = ((Number) obj).doubleValue();
                    if (z10) {
                        arrayList.add(o.g0(Double.valueOf(dDoubleValue), Double.valueOf(((Number) list2.get(i - 1)).doubleValue())));
                    }
                    z10 = !z10;
                    i = i8;
                }
            }
        }
        return n.O0(arrayList);
    }
}
