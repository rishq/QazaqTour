package defpackage;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class y550 implements sl60 {
    public final ae40 a;
    public final wl60 b;
    public final sf40 c;
    public final sl60 d;
    public final o650 e;
    public final wl60 f;
    public final wl60 g;
    public final rl60 h;
    public final rl60 i;
    public final rl60 j;
    public final rl60 k;
    public final rl60 l;
    public final iy40 m;
    public final wl60 n;
    public final wl60 o;
    public final wl60 p;
    public final rl60 q;
    public final rl60 r;
    public final wl60 s;

    public y550(ae40 ae40Var, rl60 rl60Var, sf40 sf40Var, sl60 sl60Var, o650 o650Var, wl60 wl60Var, l550 l550Var, rl60 rl60Var2, rl60 rl60Var3, rl60 rl60Var4, rl60 rl60Var5, rl60 rl60Var6, iy40 iy40Var, rl60 rl60Var7, su40 su40Var, iu40 iu40Var, rl60 rl60Var8, rl60 rl60Var9, rl60 rl60Var10) {
        this.a = ae40Var;
        this.b = rl60Var;
        this.c = sf40Var;
        this.d = sl60Var;
        this.e = o650Var;
        this.f = wl60Var;
        this.g = l550Var;
        this.h = rl60Var2;
        this.i = rl60Var3;
        this.j = rl60Var4;
        this.k = rl60Var5;
        this.l = rl60Var6;
        this.m = iy40Var;
        this.n = rl60Var7;
        this.o = su40Var;
        this.p = iu40Var;
        this.q = rl60Var8;
        this.r = rl60Var9;
        this.s = rl60Var10;
    }

    @Override // defpackage.wl60
    public final Object g() {
        dl dlVarA = this.a.a();
        Executor executor = (Executor) this.b.g();
        b650 b650VarA = this.c.a();
        e650 e650Var = (e650) this.d.g();
        n650 n650VarA = this.e.a();
        d650 d650Var = (d650) this.f.g();
        h650 h650Var = (h650) ((l550) this.g).a.c;
        av50.b(h650Var);
        pl60 pl60VarA = rl60.a(this.h);
        pl60 pl60VarA2 = rl60.a(this.i);
        pl60 pl60VarA3 = rl60.a(this.j);
        pl60 pl60VarA4 = rl60.a(this.k);
        pl60 pl60VarA5 = rl60.a(this.l);
        iy40 iy40Var = this.m;
        lo40 lo40Var = new lo40(((iu40) iy40Var.b).a(), ((q050) iy40Var.c).a().f);
        x340 x340Var = (x340) this.n.g();
        VersionInfoParcel versionInfoParcelA = ((su40) this.o).a();
        Context contextA = ((iu40) this.p).a();
        z550 z550Var = (z550) this.q.g();
        nj50 nj50Var = (nj50) this.r.g();
        return new x550(dlVarA, executor, b650VarA, e650Var, n650VarA, d650Var, h650Var, pl60VarA, pl60VarA2, pl60VarA3, pl60VarA4, pl60VarA5, lo40Var, x340Var, versionInfoParcelA, contextA, z550Var, nj50Var);
    }
}
