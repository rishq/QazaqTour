package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class na0 extends unh implements Function0 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ va0 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ na0(va0 va0Var, byte b) {
        super(0);
        this.h = b;
        this.i = va0Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.h;
        va0 va0Var = this.i;
        switch (b) {
            case 0:
                jt5 jt5Var = va0Var.a;
                String str = jt5Var.e;
                vnv vnvVar = jt5Var.h;
                zgj zgjVarF = va0Var.f();
                na0 na0Var = new na0(va0Var, (byte) 1);
                na0 na0Var2 = new na0(va0Var, (byte) 2);
                str.getClass();
                vnvVar.getClass();
                zgjVarF.getClass();
                bb0 bb0Var = new bb0();
                myh.b(na0Var);
                myh.b(na0Var2);
                return bb0Var;
            case 1:
                return (zys) va0Var.p.getValue();
            case 2:
                return va0Var.c();
            case 3:
                jt5 jt5Var2 = va0Var.a;
                return new fc9(jt5Var2.a, jt5Var2.h, jt5Var2.e, jt5Var2.a(), va0Var.f(), va0Var.c, va0Var.e, va0Var.f, (zys) va0Var.p.getValue(), new anc(jt5Var2, va0Var.f()), new i51(jt5Var2.b, (byte) 0), jt5Var2.r);
            case 4:
                return va0Var.a.g.t(va0Var);
            case 5:
                jt5 jt5Var3 = va0Var.a;
                return new zys(jt5Var3.a, jt5Var3.h, va0Var.c, va0Var.e, va0Var.f, va0Var.g(), new anc(jt5Var3, va0Var.f()), va0Var.f());
            default:
                return va0Var.a.f.s(va0Var);
        }
    }
}
