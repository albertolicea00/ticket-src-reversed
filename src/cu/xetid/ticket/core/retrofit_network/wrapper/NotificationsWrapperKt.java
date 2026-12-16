package cu.xetid.ticket.core.retrofit_network.wrapper;

import U8.o;
import V8.n;
import V8.p;
import java.util.ArrayList;
import java.util.Iterator;
import p086i9.k;
import p102k5.a;
import p102k5.b;
import p102k5.d;
import p102k5.e;

/* JADX INFO: loaded from: classes.dex */
public final class NotificationsWrapperKt {
    public static final a getSendNotificationsIds(b bVar) {
        k.f(bVar, "<this>");
        ArrayList arrayList = new ArrayList();
        ArrayList<d> arrayList2 = bVar.f19660a;
        ArrayList arrayList3 = new ArrayList(p.k0(arrayList2, 10));
        for (d dVar : arrayList2) {
            if (dVar.f == e.f) {
                arrayList.add(dVar);
            }
            arrayList3.add(o.f8422a);
        }
        ArrayList arrayList4 = new ArrayList(p.k0(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList4.add(((d) it.next()).f19664a);
        }
        return new a(n.O0(arrayList4));
    }
}
