package defpackage;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class r750 implements sl60 {
    public final rl60 a;
    public final wl60 b;
    public final wl60 c;
    public final wl60 d;
    public final wl60 e;
    public final wl60 f;
    public final wl60 g;
    public final rl60 h;
    public final rl60 i;
    public final wl60 j;
    public final wl60 k;
    public final wl60 l;
    public final wl60 m;
    public final rl60 n;
    public final wl60 o;
    public final wl60 p;

    public r750(rl60 rl60Var, wl60 wl60Var, rl60 rl60Var2, su40 su40Var, ov40 ov40Var, rl60 rl60Var3, q050 q050Var, rl60 rl60Var4, rl60 rl60Var5, rl60 rl60Var6, rl60 rl60Var7, rl60 rl60Var8, rl60 rl60Var9, rl60 rl60Var10, rl60 rl60Var11, rl60 rl60Var12) {
        this.a = rl60Var;
        this.b = wl60Var;
        this.c = rl60Var2;
        this.d = su40Var;
        this.e = ov40Var;
        this.f = rl60Var3;
        this.g = q050Var;
        this.h = rl60Var4;
        this.i = rl60Var5;
        this.j = rl60Var6;
        this.k = rl60Var7;
        this.l = rl60Var8;
        this.m = rl60Var9;
        this.n = rl60Var10;
        this.o = rl60Var11;
        this.p = rl60Var12;
    }

    @Override // defpackage.wl60
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final ey7 g() {
        Context context = (Context) this.a.g();
        m750 m750Var = (m750) this.b.g();
        x340 x340Var = (x340) this.c.g();
        VersionInfoParcel versionInfoParcelA = ((su40) this.d).a();
        wku wkuVar = ((ov40) this.e).a;
        g620 g620VarA = ov40.a();
        i840 i840Var = (i840) this.f.g();
        pp40 pp40Var = qp40.a;
        av50.b(pp40Var);
        return new ey7(context, m750Var, x340Var, versionInfoParcelA, g620VarA, i840Var, pp40Var, ((q050) this.g).a(), (a850) this.h.g(), (i950) this.i.g(), (ScheduledExecutorService) this.j.g(), (pa50) this.k.g(), (it50) this.l.g(), (cf50) this.m.g(), (y850) this.n.g(), (cg50) this.o.g(), (eq50) this.p.g());
    }
}
