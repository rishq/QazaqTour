package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class e440 implements sl60 {
    public final /* synthetic */ byte a = 2;
    public final rl60 b;
    public final rl60 c;
    public final rl60 d;
    public final wl60 e;
    public final wl60 f;
    public final wl60 g;
    public final wl60 h;
    public final wl60 i;
    public final wl60 j;
    public final wl60 k;
    public final wl60 l;
    public final wl60 m;

    public e440(iu40 iu40Var, rl60 rl60Var, rl60 rl60Var2, rl60 rl60Var3, rl60 rl60Var4, rl60 rl60Var5, rl60 rl60Var6, rl60 rl60Var7, rl60 rl60Var8, rl60 rl60Var9, b850 b850Var, rl60 rl60Var10) {
        this.e = iu40Var;
        this.b = rl60Var;
        this.c = rl60Var2;
        this.d = rl60Var3;
        this.g = rl60Var4;
        this.f = rl60Var5;
        this.h = rl60Var6;
        this.j = rl60Var7;
        this.i = rl60Var8;
        this.k = rl60Var9;
        this.l = b850Var;
        this.m = rl60Var10;
    }

    public gbl a() {
        wr50 wr50Var = (wr50) this.b.g();
        VersionInfoParcel versionInfoParcelA = ((su40) this.e).a();
        ApplicationInfo applicationInfo = (ApplicationInfo) this.f.g();
        String packageName = ((iu40) ((ad50) this.g).a).a().getPackageName();
        av50.b(packageName);
        qa40 qa40Var = xa40.a;
        return new gbl(wr50Var, versionInfoParcelA, applicationInfo, packageName, qb40.d.a.a(), (PackageInfo) this.h.g(), rl60.a(this.c), ((hu40) this.i).g(), (String) this.j.g(), ((kb40) this.k).b(), ((q050) this.l).a(), (x250) this.d.g(), ((Integer) this.m.g()).intValue());
    }

    public fi50 b() {
        Context contextA = ((iu40) this.e).a();
        wr50 wr50Var = (wr50) this.b.g();
        ci50 ci50Var = (ci50) this.c.g();
        z050 z050Var = (z050) this.d.g();
        ht50 ht50Var = (ht50) ((rl60) this.g).g();
        it50 it50Var = (it50) this.f.g();
        fz40 fz40Var = (fz40) ((rl60) this.h).g();
        pp40 pp40Var = qp40.a;
        av50.b(pp40Var);
        return new fi50(contextA, wr50Var, ci50Var, z050Var, ht50Var, it50Var, fz40Var, pp40Var, (ScheduledExecutorService) this.j.g(), (rg50) ((rl60) this.i).g(), (hs50) this.k.g(), ((b850) this.l).a(), (ia50) this.m.g());
    }

    @Override // defpackage.wl60
    public final Object g() {
        switch (this.a) {
            case 0:
                av40 av40Var = (av40) ((tl60) this.e).a;
                Context contextA = ((iu40) this.f).a();
                x340 x340Var = (x340) this.b.g();
                pq50 pq50Var = (pq50) this.c.g();
                pp40 pp40Var = qp40.a;
                av50.b(pp40Var);
                return new r340(av40Var, contextA, x340Var, pq50Var, pp40Var, (ScheduledExecutorService) this.d.g(), (sa50) ((rl60) this.g).g(), (it50) ((rl60) this.h).g(), ((su40) this.l).a(), ((kb40) this.m).a(), (eq50) ((rl60) this.i).g(), (rx60) ((rl60) this.j).g(), (tp50) ((rl60) this.k).g());
            case 1:
                return a();
            default:
                return b();
        }
    }

    public e440(rl60 rl60Var, su40 su40Var, rl60 rl60Var2, ad50 ad50Var, rl60 rl60Var3, rl60 rl60Var4, hu40 hu40Var, rl60 rl60Var5, kb40 kb40Var, q050 q050Var, rl60 rl60Var6, rl60 rl60Var7) {
        this.b = rl60Var;
        this.e = su40Var;
        this.f = rl60Var2;
        this.g = ad50Var;
        this.h = rl60Var3;
        this.c = rl60Var4;
        this.i = hu40Var;
        this.j = rl60Var5;
        this.k = kb40Var;
        this.l = q050Var;
        this.d = rl60Var6;
        this.m = rl60Var7;
    }

    public e440(tl60 tl60Var, iu40 iu40Var, rl60 rl60Var, rl60 rl60Var2, rl60 rl60Var3, rl60 rl60Var4, rl60 rl60Var5, su40 su40Var, kb40 kb40Var, rl60 rl60Var6, rl60 rl60Var7, rl60 rl60Var8) {
        this.e = tl60Var;
        this.f = iu40Var;
        this.b = rl60Var;
        this.c = rl60Var2;
        this.d = rl60Var3;
        this.g = rl60Var4;
        this.h = rl60Var5;
        this.l = su40Var;
        this.m = kb40Var;
        this.i = rl60Var6;
        this.j = rl60Var7;
        this.k = rl60Var8;
    }
}
