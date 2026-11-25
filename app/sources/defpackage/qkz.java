package defpackage;

import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lqkz;", "Lbl20;", "trails-advanced-conditions-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class qkz extends bl20 {
    public final akz c;
    public final kv d;
    public final wy20 e;
    public final ho5 f;
    public final ne8 g;
    public final kmu h;
    public final g830 i;
    public final p8b j;
    public final cko k;
    public final long l;
    public final e6x m;
    public final bps n;
    public final e6x o;
    public final g1s p;
    public final g1s q;

    public qkz(spu spuVar, akz akzVar, kv kvVar, wy20 wy20Var, ho5 ho5Var, ne8 ne8Var, kmu kmuVar, g830 g830Var, p8b p8bVar, cko ckoVar) {
        spuVar.getClass();
        akzVar.getClass();
        kvVar.getClass();
        wy20Var.getClass();
        ho5Var.getClass();
        ne8Var.getClass();
        g830Var.getClass();
        ckoVar.getClass();
        this.c = akzVar;
        this.d = kvVar;
        this.e = wy20Var;
        this.f = ho5Var;
        this.g = ne8Var;
        this.h = kmuVar;
        this.i = g830Var;
        this.j = p8bVar;
        this.k = ckoVar;
        Object objH = spuVar.b.h("KEY_TRAIL_REMOTE_ID");
        Continuation continuation = null;
        if (objH == null) {
            k530.f("Required value was null.");
            throw null;
        }
        this.l = ((Number) objH).longValue();
        this.m = al6.O(null);
        this.n = new bps();
        e6x e6xVarO = al6.O(0);
        this.o = e6xVarO;
        oh4 oh4VarC = ued.c(e6xVarO, new kkz((byte) 0, this, continuation));
        mr4 mr4VarG = a930.G(this);
        c66 c66Var = i5w.b;
        g1s g1sVarU = oo3.U(oh4VarC, mr4VarG, c66Var, null);
        g1s g1sVarU2 = oo3.U(ued.c(ued.c(e6xVarO, new kkz((byte) 1, this, continuation)), new kkz((byte) 2, this, continuation)), a930.G(this), c66Var, null);
        this.p = g1sVarU2;
        byte b = 3;
        this.q = oo3.U(new nfd(new nf(new qm(continuation, new nfd(new w8b(g1sVarU, b), e6xVarO, ckz.b), new d90(this, continuation, (byte) 22), (byte) 5), (byte) 6), new nfd(g1sVarU, g1sVarU2, new yso(this, null)), new e6m((int) b, continuation, (byte) 23)), a930.G(this), new t4x(5000L, Long.MAX_VALUE), dp5.c);
    }

    public final ZonedDateTime B6(int i, Long l) {
        if (l == null) {
            return null;
        }
        long jLongValue = l.longValue();
        this.h.getClass();
        ZonedDateTime zonedDateTimeNow = ZonedDateTime.now(ZoneId.ofOffset("UTC", ZoneOffset.ofTotalSeconds((int) jLongValue)));
        zonedDateTimeNow.getClass();
        return zonedDateTimeNow.plusDays(i);
    }
}
