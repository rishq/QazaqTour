package defpackage;

import android.content.Context;
import android.view.View;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class gx40 implements sl60 {
    public final wl60 a;
    public final wl60 b;
    public final wl60 c;
    public final lz40 d;
    public final lz40 e;
    public final wl60 f;
    public final rl60 g;
    public final sl60 h;
    public final sl60 i;
    public final wl60 j;
    public final wl60 k;
    public final wl60 l;
    public final wl60 m;

    public gx40(iu40 iu40Var, rl60 rl60Var, rl60 rl60Var2, lz40 lz40Var, lz40 lz40Var2, rl60 rl60Var3, rl60 rl60Var4, sl60 sl60Var, sl60 sl60Var2, rl60 rl60Var5, rl60 rl60Var6, rl60 rl60Var7, p050 p050Var) {
        this.a = iu40Var;
        this.b = rl60Var;
        this.c = rl60Var2;
        this.d = lz40Var;
        this.e = lz40Var2;
        this.f = rl60Var3;
        this.g = rl60Var4;
        this.h = sl60Var;
        this.i = sl60Var2;
        this.j = rl60Var5;
        this.k = rl60Var6;
        this.l = rl60Var7;
        this.m = p050Var;
    }

    @Override // defpackage.wl60
    public final Object g() {
        Context contextA = ((iu40) this.a).a();
        pp40 pp40Var = qp40.a;
        av50.b(pp40Var);
        Executor executor = (Executor) this.b.g();
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) this.c.g();
        zp50 zp50Var = (zp50) this.d.b.b;
        av50.b(zp50Var);
        fp50 fp50VarA = this.e.a();
        ht50 ht50Var = (ht50) this.f.g();
        hq50 hq50Var = (hq50) this.g.g();
        View view = (View) this.h.g();
        gt40 gt40Var = (gt40) this.i.g();
        x340 x340Var = (x340) this.j.g();
        lb40 lb40Var = (lb40) this.k.g();
        return new fx40(contextA, pp40Var, executor, scheduledExecutorService, zp50Var, fp50VarA, ht50Var, hq50Var, view, gt40Var, x340Var, lb40Var, (mxt) ((p050) this.m).a.e);
    }
}
