package defpackage;

import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class t2s extends unh implements Function1 {
    public final /* synthetic */ byte h = 0;
    public final /* synthetic */ z2s i;
    public final /* synthetic */ long j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t2s(pi6 pi6Var, long j, z2s z2sVar, zis zisVar, ske skeVar) {
        super(1);
        this.k = pi6Var;
        this.j = j;
        this.i = z2sVar;
        this.l = zisVar;
        this.m = skeVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.h;
        Object obj2 = this.m;
        long j = this.j;
        z2s z2sVar = this.i;
        Object obj3 = this.l;
        Object obj4 = this.k;
        switch (b) {
            case 0:
                long j2 = ((z1o) obj).a;
                pi6 pi6Var = (pi6) obj4;
                long jC = fuu.c(pi6Var.a(), -1.0f);
                return new z1o(cb60.w(z1o.h(((z1o) new cc1(z2sVar, (zis) obj3, pi6Var, (ske) obj2).invoke(new z1o(z1o.i(cb60.I(j2, jC), j)))).a, j), jC));
            default:
                se1 se1Var = (se1) obj;
                se1Var.getClass();
                long j3 = ((qke) obj4).c;
                nqw nqwVar = (nqw) se1Var.e;
                dls dlsVar = (dls) obj3;
                long jH = z1o.h(((z1o) nqwVar.getValue()).a, dlsVar.b);
                if (hzg.E(jH)) {
                    fs8.a((fs8) obj2, 0.0f, jH, j3, 5);
                    dlsVar.b = ((z1o) nqwVar.getValue()).a;
                    return Unit.a;
                }
                Pair[] pairArr = {new Pair("value", nqwVar.getValue()), new Pair("previous", new z1o(dlsVar.b)), new Pair("velocity", new ge20(j))};
                fzq fzqVar = z2s.o;
                k530.d(u.j("Can't fling with an invalid pan = ", z1o.k(jH), ". ", z2sVar.g(pairArr)));
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t2s(qke qkeVar, dls dlsVar, fs8 fs8Var, z2s z2sVar, long j) {
        super(1);
        this.k = qkeVar;
        this.l = dlsVar;
        this.m = fs8Var;
        this.i = z2sVar;
        this.j = j;
    }
}
