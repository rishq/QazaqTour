package defpackage;

import android.app.Application;
import android.content.Context;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Ld7x;", "Lbl20;", "trails-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class d7x extends bl20 {
    public final Application c;
    public final jp8 d;
    public final lmz e;
    public final hz0 f;
    public final long g;
    public final g1s h;
    public final e6x i;
    public final g1s j;

    public d7x(spu spuVar, Application application, jp8 jp8Var, lmz lmzVar, hz0 hz0Var, cl00 cl00Var, zxm zxmVar) {
        spuVar.getClass();
        lmzVar.getClass();
        hz0Var.getClass();
        cl00Var.getClass();
        this.c = application;
        this.d = jp8Var;
        this.e = lmzVar;
        this.f = hz0Var;
        Object objH = spuVar.b.h("KEY_TRAIL_REMOTE_ID");
        Continuation continuation = null;
        if (objH == null) {
            k530.f("Required value was null.");
            throw null;
        }
        this.g = ((Number) objH).longValue();
        this.h = oo3.U(zxmVar.G(), a930.G(this), i5w.a, null);
        e6x e6xVarO = al6.O(f99.a);
        this.i = e6xVarO;
        byte b = 3;
        this.j = oo3.U(new nfd(e6xVarO, oo3.U(new jnu(cl00Var.g, b), a930.G(this), new t4x(0L, Long.MAX_VALUE), Boolean.FALSE), new v61((int) b, continuation, (byte) 20)), a930.G(this), new t4x(0L, Long.MAX_VALUE), l200.c);
        ln1.f0(a930.G(this), null, null, new egt(this, continuation, (byte) 21), 3);
    }

    public static String B6(oxz oxzVar, String str, long j, k92 k92Var, boolean z) {
        if (!(oxzVar instanceof jxz) && !(oxzVar instanceof nxz)) {
            if (Intrinsics.f(oxzVar, gxz.a)) {
                return oie.w(str, j, false, k92Var, z, 4);
            }
            k530.a();
            return null;
        }
        k92Var.getClass();
        return new oeg(str, d6e.j(j, "v4/trails/", "/static_map"), new ydg(343, 220), new sdg(2), null, false, k92Var, false, z, null, null, null, null, null, null, 65200).p;
    }

    public final Unit C6(long j, oxz oxzVar, boolean z) {
        y50 y50VarA = this.d.a();
        y50 y50Var = y50.Satellite;
        meg megVar = meg.b;
        k92 k92Var = y50VarA == y50Var ? neg.b : megVar;
        ri1 ri1Var = ri1.a;
        Context applicationContext = this.c.getApplicationContext();
        applicationContext.getClass();
        ri1Var.getClass();
        String strA = ri1.a(applicationContext);
        g99 g99Var = new g99(4, B6(oxzVar, strA, j, k92Var, true), B6(oxzVar, strA, j, megVar, false), null, z);
        e6x e6xVar = this.i;
        e6xVar.getClass();
        e6xVar.m(null, g99Var);
        return Unit.a;
    }
}
