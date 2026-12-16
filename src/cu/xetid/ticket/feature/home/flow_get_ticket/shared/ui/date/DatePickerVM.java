package cu.xetid.ticket.feature.home.flow_get_ticket.shared.ui.date;

import D0.c;
import V8.w;
import X1.J;
import X1.N;
import p217x4.a;
import p230y9.h;
import p241z9.C1808b;
import p241z9.V;
import p241z9.i0;
import w9.AbstractC1712z;

/* JADX INFO: loaded from: classes.dex */
public final class DatePickerVM extends N {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f15816b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f15817c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f15818d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Integer f15819e;
    public final String f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final i0 f15820g = V.c(w.f10723d);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final h f15821h;
    public final C1808b i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final i0 f15822j;

    public DatePickerVM(a aVar, int i, Integer num, boolean z10, Integer num2, String str) {
        this.f15816b = aVar;
        this.f15817c = i;
        this.f15818d = num;
        this.f15819e = num2;
        this.f = str;
        h hVarA = c.a(0, 7, null);
        this.f15821h = hVarA;
        this.i = V.s(hVarA);
        this.f15822j = V.c(Boolean.FALSE);
        if (z10) {
            return;
        }
        AbstractC1712z.u(J.i(this), null, null, new p057f7.a(this, null), 3);
    }
}
