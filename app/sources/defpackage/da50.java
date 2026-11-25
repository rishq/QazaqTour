package defpackage;

import android.content.Context;
import com.google.android.gms.ads.internal.client.zzr;
import com.google.android.gms.internal.ads.zzbud;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class da50 implements sl60 {
    public final /* synthetic */ byte a = 0;
    public final wl60 b;
    public final wl60 c;
    public final wl60 d;
    public final wl60 e;
    public final wl60 f;
    public final wl60 g;
    public final wl60 h;

    public da50(iu40 iu40Var, rl60 rl60Var, rl60 rl60Var2, lz40 lz40Var, lz40 lz40Var2, rl60 rl60Var3, wl60 wl60Var) {
        this.b = iu40Var;
        this.c = rl60Var;
        this.d = rl60Var2;
        this.g = lz40Var;
        this.h = lz40Var2;
        this.e = rl60Var3;
        this.f = wl60Var;
    }

    public dh50 a() {
        return new dh50((py40) ((tl60) this.e).a, (Context) ((rl60) this.f).g(), (Executor) this.b.g(), (i950) ((rl60) this.g).g(), ((q050) this.c).a(), (iz50) ((rl60) this.h).g(), (ia50) this.d.g());
    }

    @Override // defpackage.wl60
    public final Object g() {
        byte b = this.a;
        wl60 wl60Var = this.h;
        wl60 wl60Var2 = this.g;
        wl60 wl60Var3 = this.f;
        wl60 wl60Var4 = this.c;
        wl60 wl60Var5 = this.e;
        wl60 wl60Var6 = this.b;
        wl60 wl60Var7 = this.d;
        switch (b) {
            case 0:
                Context contextA = ((iu40) wl60Var6).a();
                kq50 kq50Var = (kq50) wl60Var4.g();
                pa50 pa50Var = (pa50) wl60Var7.g();
                zp50 zp50Var = (zp50) ((lz40) wl60Var2).b.b;
                av50.b(zp50Var);
                return new ca50(contextA, kq50Var, pa50Var, zp50Var, ((lz40) wl60Var).a(), (cf50) wl60Var5.g(), (String) wl60Var3.g());
            case 1:
                return new ia50(((iu40) wl60Var6).a(), (sa50) wl60Var4.g(), ((tu40) wl60Var7).g(), ((q050) wl60Var5).a(), (String) ((rl60) wl60Var2).g(), (String) wl60Var3.g(), (es60) wl60Var.g());
            case 2:
                return a();
            case 3:
                lp40 lp40Var = (lp40) wl60Var6.g();
                boolean z = ((zzbud) ((mn50) wl60Var7).b.d).b.getBoolean("is_gbid");
                boolean z2 = ((zzbud) ((mn50) wl60Var5).b.d).l;
                pp40 pp40Var = qp40.a;
                av50.b(pp40Var);
                av50.b(((zzbud) ((mn50) wl60Var3).b.d).e);
                return new nn50(lp40Var, z, z2, pp40Var, (ScheduledExecutorService) wl60Var4.g(), ((mn50) wl60Var2).a().intValue(), ((mn50) wl60Var).a().intValue());
            case 4:
                return new zn50((av40) wl60Var6.g(), (Context) ((tl60) wl60Var5).a, (String) ((tl60) wl60Var3).a, (tn50) ((rl60) wl60Var2).g(), (sn50) ((rl60) wl60Var).g(), ((su40) wl60Var4).a(), (pa50) wl60Var7.g());
            default:
                return new ao50((Context) ((tl60) wl60Var7).a, (Executor) wl60Var6.g(), (zzr) ((tl60) wl60Var5).a, (av40) wl60Var4.g(), (mj50) ((rl60) wl60Var3).g(), (oj50) ((rl60) wl60Var2).g(), new cq50(), (u250) ((rl60) wl60Var).g());
        }
    }

    public da50(rl60 rl60Var, mn50 mn50Var, mn50 mn50Var2, mn50 mn50Var3, rl60 rl60Var2, mn50 mn50Var4, mn50 mn50Var5) {
        this.b = rl60Var;
        this.d = mn50Var;
        this.e = mn50Var2;
        this.f = mn50Var3;
        this.c = rl60Var2;
        this.g = mn50Var4;
        this.h = mn50Var5;
    }

    public da50(tl60 tl60Var, rl60 rl60Var, rl60 rl60Var2, rl60 rl60Var3, q050 q050Var, rl60 rl60Var4, rl60 rl60Var5) {
        this.e = tl60Var;
        this.f = rl60Var;
        this.b = rl60Var2;
        this.g = rl60Var3;
        this.c = q050Var;
        this.h = rl60Var4;
        this.d = rl60Var5;
    }

    public da50(tl60 tl60Var, rl60 rl60Var, tl60 tl60Var2, tl60 tl60Var3, rl60 rl60Var2, rl60 rl60Var3, rl60 rl60Var4) {
        this.d = tl60Var;
        this.b = rl60Var;
        this.e = tl60Var2;
        this.c = tl60Var3;
        this.f = rl60Var2;
        this.g = rl60Var3;
        this.h = rl60Var4;
    }

    public da50(tl60 tl60Var, tl60 tl60Var2, tl60 tl60Var3, rl60 rl60Var, rl60 rl60Var2, su40 su40Var, rl60 rl60Var3) {
        this.b = tl60Var;
        this.e = tl60Var2;
        this.f = tl60Var3;
        this.g = rl60Var;
        this.h = rl60Var2;
        this.c = su40Var;
        this.d = rl60Var3;
    }

    public da50(wl60 wl60Var, wl60 wl60Var2, wl60 wl60Var3, q050 q050Var, rl60 rl60Var, wl60 wl60Var4, wl60 wl60Var5) {
        this.b = wl60Var;
        this.c = wl60Var2;
        this.d = wl60Var3;
        this.e = q050Var;
        this.g = rl60Var;
        this.f = wl60Var4;
        this.h = wl60Var5;
    }
}
