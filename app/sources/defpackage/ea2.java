package defpackage;

import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ea2 {
    public final s9 a;
    public final zrr b;
    public final dgn c;
    public final nf10 d;

    public ea2(s9 s9Var, zrr zrrVar, dgn dgnVar, nf10 nf10Var) {
        s9Var.getClass();
        zrrVar.getClass();
        this.a = s9Var;
        this.b = zrrVar;
        this.c = dgnVar;
        this.d = nf10Var;
    }

    public final void a(Function0 function0, Function1 function1) {
        s9 s9Var = this.a;
        s9Var.getClass();
        hm2 hm2Var = s9Var.a;
        ws10 ws10Var = hm2Var.k;
        ws10Var.getClass();
        if (ws10Var.t()) {
            nf10 nf10Var = this.d;
            byte b = 0;
            Continuation continuation = null;
            if (((Number) nf10Var.g.getValue(nf10Var, nf10.h[0])).longValue() + nf10.i <= wu9.f(((duy) nf10Var.b).a())) {
                ln1.f0(nf10Var.a, null, null, new mf10(nf10Var, continuation, b), 3);
            }
            ws10 ws10Var2 = hm2Var.k;
            ws10Var2.getClass();
            if (ws10Var2.s()) {
                ko40 ko40Var = new ko40(this, function0, function1, (byte) 6);
                zrr zrrVar = this.b;
                zrrVar.getClass();
                ofy ofyVar = zrrVar.e.a;
                tfj.b(ofyVar.a(), "PurchasesManagerImpl", "restorePurchase", null, 12);
                ofyVar.f(wqr.RestorePurchaseFlow);
                zrrVar.h = ko40Var;
                zrrVar.i = true;
                ln1.f0(zrrVar.f, null, null, new bio((Object) zrrVar, continuation, (byte) 17), 3);
            }
        }
    }
}
