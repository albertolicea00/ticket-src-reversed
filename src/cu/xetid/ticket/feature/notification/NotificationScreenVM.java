package cu.xetid.ticket.feature.notification;

import H7.m;
import H7.t;
import I4.h;
import J7.c;
import K6.w;
import R4.a;
import V8.n;
import X1.J;
import X1.N;
import java.util.List;
import p086i9.k;
import p102k5.d;
import p102k5.e;
import p241z9.C1811e;
import p241z9.InterfaceC1812f;
import p241z9.P;
import p241z9.V;
import p241z9.i0;
import w9.AbstractC1712z;

/* JADX INFO: loaded from: classes.dex */
public final class NotificationScreenVM extends N {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f15898b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i0 f15899c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final P f15900d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final w f15901e;
    public final i0 f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public InterfaceC1812f f15902g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final i0 f15903h;
    public final i0 i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final i0 f15904j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final i0 f15905k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final i0 f15906l;

    public NotificationScreenVM(h hVar, a aVar) {
        this.f15898b = hVar;
        i0 i0VarC = V.c(c.f4214a);
        this.f15899c = i0VarC;
        this.f15900d = new P(i0VarC);
        this.f15901e = aVar.a();
        this.f = V.c("new");
        this.f15902g = C1811e.f27056e;
        this.f15903h = V.c(V8.w.f10723d);
        this.i = V.c(null);
        this.f15904j = V.c(null);
        Boolean bool = Boolean.FALSE;
        this.f15905k = V.c(bool);
        this.f15906l = V.c(bool);
        AbstractC1712z.u(J.i(this), null, null, new m(this, null), 3);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void e(d dVar) {
        i0 i0Var;
        Object value;
        List listG0;
        i0 i0Var2;
        Object value2;
        k.f(dVar, "model");
        do {
            i0Var = this.f15903h;
            value = i0Var.getValue();
            listG0 = (List) value;
            if (!listG0.isEmpty()) {
                if (listG0.contains(dVar)) {
                    listG0 = n.F0(listG0, dVar);
                } else if (listG0.size() <= 20) {
                    listG0 = n.G0(listG0, dVar);
                }
            }
        } while (!i0Var.j(value, listG0));
        if (((List) i0Var.getValue()).isEmpty()) {
            do {
                i0Var2 = this.i;
                value2 = i0Var2.getValue();
            } while (!i0Var2.j(value2, dVar));
            if (dVar.f == e.f19669d) {
                f(e.f19670e, dVar.f19664a);
            }
        }
    }

    public final void f(e eVar, String... strArr) {
        k.f(strArr, "ids");
        AbstractC1712z.u(J.i(this), null, null, new t(this, eVar, strArr, null), 3);
    }

    public final void g(boolean z10) {
        i0 i0Var;
        Object value;
        do {
            i0Var = this.f15906l;
            value = i0Var.getValue();
            ((Boolean) value).getClass();
        } while (!i0Var.j(value, Boolean.valueOf(z10)));
    }

    public final void h() {
        i0 i0Var;
        Object value;
        do {
            i0Var = this.f15905k;
            value = i0Var.getValue();
            ((Boolean) value).getClass();
        } while (!i0Var.j(value, Boolean.FALSE));
    }
}
