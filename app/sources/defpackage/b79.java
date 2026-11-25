package defpackage;

import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.util.List;
import kotlin.collections.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class b79 {
    public final fcj a;
    public final z9l b;
    public final hct c;
    public final bn4 d;
    public final zf1 e;
    public final qro f;
    public final jy9 g;
    public final zta h;
    public final jy9 i;
    public final abd j;
    public final Iterable k;
    public final q3y l;
    public final ug5 m;
    public final su n;
    public final bfq o;
    public final z5c p;
    public final a1n q;
    public final List r;
    public final xra s;
    public final hn4 t;

    public b79(fcj fcjVar, z9l z9lVar, bn4 bn4Var, zf1 zf1Var, qro qroVar, zta ztaVar, abd abdVar, Iterable iterable, q3y q3yVar, su suVar, bfq bfqVar, z5c z5cVar, a1n a1nVar, ug5 ug5Var, List list, xra xraVar) {
        hct hctVar = hct.e;
        jy9 jy9Var = jy9.z;
        jy9 jy9Var2 = jy9.A;
        z9lVar.getClass();
        iterable.getClass();
        suVar.getClass();
        bfqVar.getClass();
        z5cVar.getClass();
        a1nVar.getClass();
        list.getClass();
        xraVar.getClass();
        this.a = fcjVar;
        this.b = z9lVar;
        this.c = hctVar;
        this.d = bn4Var;
        this.e = zf1Var;
        this.f = qroVar;
        this.g = jy9Var;
        this.h = ztaVar;
        this.i = jy9Var2;
        this.j = abdVar;
        this.k = iterable;
        this.l = q3yVar;
        this.m = cl6.a;
        this.n = suVar;
        this.o = bfqVar;
        this.p = z5cVar;
        this.q = a1nVar;
        this.r = list;
        this.s = xraVar;
        this.t = new hn4(this);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public b79(fcj fcjVar, z9l z9lVar, un8 un8Var, s39 s39Var, qro qroVar, Iterable iterable, q3y q3yVar, su suVar, bfq bfqVar, z5c z5cVar, a1n a1nVar, ug5 ug5Var, int i) {
        a1n a1nVar2;
        hct hctVar = hct.h;
        xra xraVar = vlf.l;
        if ((i & AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) != 0) {
            a1n.b.getClass();
            a1nVar2 = z0n.b;
        } else {
            a1nVar2 = a1nVar;
        }
        this(fcjVar, z9lVar, un8Var, s39Var, qroVar, zta.n0, hctVar, iterable, q3yVar, suVar, bfqVar, z5cVar, a1nVar2, ug5Var, a.c(is8.a), (i & 524288) != 0 ? fb20.g : xraVar);
    }
}
