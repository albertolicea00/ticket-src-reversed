package cu.xetid.ticket.feature.bookings.model;

import V8.p;
import Y4.h;
import Y4.i;
import Y4.j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import p086i9.k;

/* JADX INFO: loaded from: classes.dex */
public final class TransportDataAdditionalKt {
    public static final TransportDataAdditionalList asInitialPoints(String str) {
        k.f(str, "<this>");
        try {
            return TransportDataAdditionalList.Companion.dataFromJson(str);
        } catch (Exception unused) {
            return null;
        }
    }

    public static final TransportDataAdditional asUi(i iVar) {
        k.f(iVar, "<this>");
        int i = Integer.parseInt(iVar.f11885g);
        j jVar = iVar.f11887j;
        return new TransportDataAdditional(iVar.f11880a, iVar.f11881b, iVar.f11882c, iVar.f11883d, iVar.f11884e, iVar.f, i, null, null, iVar.f11886h, iVar.i, 0.0f, jVar != null ? asUi(jVar) : null, 2432, null);
    }

    public static final String getStringCoordinates(Map<String, String> map) {
        k.f(map, "<this>");
        return map.get("coordenadas");
    }

    public static final TransportDataAdditionalBeneficiary asUi(h hVar) {
        k.f(hVar, "<this>");
        return new TransportDataAdditionalBeneficiary(hVar.f11875a, hVar.f11876b, hVar.f11877c, hVar.f11878d, hVar.f11879e, hVar.f);
    }

    public static final TransportDataAdditionalAdvanced asUi(j jVar) {
        k.f(jVar, "<this>");
        ArrayList arrayList = jVar.f;
        ArrayList arrayList2 = new ArrayList(p.k0(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(asUi((h) it.next()));
        }
        return new TransportDataAdditionalAdvanced(jVar.f11888a, jVar.f11889b, jVar.f11890c, jVar.f11891d, jVar.f11892e, arrayList2);
    }
}
