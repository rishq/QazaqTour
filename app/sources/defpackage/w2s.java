package defpackage;

import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class w2s extends unh implements Function1 {
    public final /* synthetic */ long h;
    public final /* synthetic */ pi6 i;
    public final /* synthetic */ pi6 j;
    public final /* synthetic */ long k;
    public final /* synthetic */ z2s l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w2s(long j, pi6 pi6Var, pi6 pi6Var2, long j2, z2s z2sVar) {
        super(1);
        this.h = j;
        this.i = pi6Var;
        this.j = pi6Var2;
        this.k = j2;
        this.l = z2sVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        long j = ((z1o) obj).a;
        pi6 pi6Var = this.i;
        long jA = pi6Var.a();
        long j2 = this.h;
        long jI = z1o.i(j, cb60.w(j2, jA));
        pi6 pi6Var2 = this.j;
        long jW = cb60.w(j2, pi6Var2.a());
        long jA2 = pi6Var.a();
        long j3 = this.k;
        long jH = z1o.h(jI, z1o.i(jW, cb60.w(j3, jA2)));
        if (hzg.E(jH)) {
            return new z1o(jH);
        }
        k530.d("retainCentroidPositionAfterZoom() generated an infinite value. ".concat(this.l.g(new Pair("centroid", new z1o(j2)), new Pair("panDelta", new z1o(j3)), new Pair("oldZoom", pi6Var), new Pair("newZoom", pi6Var2))));
        return null;
    }
}
