package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class r2s extends unh implements Function1 {
    public final /* synthetic */ pi6 h;
    public final /* synthetic */ pi6 i;
    public final /* synthetic */ zg6 j;
    public final /* synthetic */ qke k;
    public final /* synthetic */ zg6 l;
    public final /* synthetic */ z2s m;
    public final /* synthetic */ long n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r2s(pi6 pi6Var, pi6 pi6Var2, zg6 zg6Var, qke qkeVar, zg6 zg6Var2, z2s z2sVar, long j) {
        super(1);
        this.h = pi6Var;
        this.i = pi6Var2;
        this.j = zg6Var;
        this.k = qkeVar;
        this.l = zg6Var2;
        this.m = z2sVar;
        this.n = j;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        se1 se1Var = (se1) obj;
        se1Var.getClass();
        pi6 pi6Var = this.h;
        float f = pi6Var.b;
        pi6 pi6Var2 = this.i;
        float f2 = pi6Var2.b;
        nqw nqwVar = (nqw) se1Var.e;
        final pi6 pi6Var3 = new pi6(pi6Var.a, p45.V(f, f2, ((Number) nqwVar.getValue()).floatValue()));
        final qke qkeVar = this.k;
        final zg6 zg6Var = new zg6(this.j.a, cb60.w(hzg.I(((Number) nqwVar.getValue()).floatValue(), cb60.I(qkeVar.a ^ (-9223372034707292160L), pi6Var.a()), cb60.I(this.l.b ^ (-9223372034707292160L), pi6Var2.a())) ^ (-9223372034707292160L), pi6Var3.a()));
        final long j = this.n;
        rke rkeVar = new rke(qkeVar, zg6Var, pi6Var3, j) { // from class: q2s
            public final /* synthetic */ zg6 a;
            public final /* synthetic */ pi6 b;
            public final /* synthetic */ long c;

            {
                this.a = zg6Var;
                this.b = pi6Var3;
                this.c = j;
            }

            @Override // defpackage.rke
            public final qke a(ske skeVar) {
                return new qke(this.b.b, this.a.b, this.c);
            }
        };
        fzq fzqVar = z2s.o;
        ((nqw) this.m.j).setValue(rkeVar);
        return Unit.a;
    }
}
