package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.internal.ads.zzbud;
import com.google.android.gms.internal.ads.zzbwk;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class bi40 implements sl60 {
    public final /* synthetic */ byte a;
    public final wl60 b;
    public final wl60 c;
    public final wl60 d;

    public bi40(iu40 iu40Var, ju40 ju40Var, rl60 rl60Var) {
        this.a = (byte) 11;
        this.b = iu40Var;
        this.d = ju40Var;
        this.c = rl60Var;
    }

    public f2w a() {
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) this.b.g();
        pp40 pp40Var = qp40.a;
        av50.b(pp40Var);
        pp40 pp40Var2 = qp40.b;
        av50.b(pp40Var2);
        Context contextA = ((iu40) ((ya50) this.c).b).a();
        av50.b(pp40Var);
        return new f2w(scheduledExecutorService, pp40Var, pp40Var2, new ed50(contextA, pp40Var, (byte) 1), rl60.a((ar40) this.d), (byte) 17);
    }

    public ak50 b() {
        pp40 pp40Var = qp40.a;
        av50.b(pp40Var);
        return new ak50(pp40Var, ((iu40) this.b).a(), ((q050) this.c).a(), (ViewGroup) ((gfz) ((sf40) this.d).b).c, (byte) 0);
    }

    public ak50 c() {
        pp40 pp40Var = qp40.a;
        av50.b(pp40Var);
        return new ak50(pp40Var, (ViewGroup) ((gfz) ((sf40) this.b).b).c, (Context) ((rl60) this.c).g(), ((xl60) this.d).g());
    }

    @Override // defpackage.wl60
    public final Object g() {
        Set setSingleton;
        switch (this.a) {
            case 0:
                return new mh40((c740) this.b.g(), ((Integer) ((rl60) this.c).g()).intValue(), (String) ((rl60) this.d).g());
            case 1:
                mp60 mp60Var = (mp60) ((tl60) this.c).a;
                return new io40(mp60Var);
            case 2:
                return new wy40(((lz40) this.b).a(), (f150) ((rl60) this.c).g(), (w150) ((rl60) this.d).g());
            case 3:
                Context context = (Context) this.b.g();
                VersionInfoParcel versionInfoParcelA = ((su40) this.c).a();
                fp50 fp50VarA = ((lz40) this.d).a();
                zzbwk zzbwkVar = fp50VarA.A;
                if (zzbwkVar == null) {
                    return null;
                }
                ip50 ip50Var = fp50VarA.s;
                return new do40(context, versionInfoParcelA, zzbwkVar, ip50Var != null ? ip50Var.b : null);
            case 4:
                c150 c150Var = new c150(((x050) this.c).b.g());
                Set setG = ((xl60) this.d).g();
                pp40 pp40Var = qp40.a;
                av50.b(pp40Var);
                return new d150(c150Var, setG, pp40Var, (ScheduledExecutorService) this.b.g());
            case 5:
                return new j450((Context) this.b.g(), ((xl60) this.c).g(), ((lz40) this.d).a());
            case 6:
                b650 b650VarA = ((sf40) this.c).a();
                c650 c650Var = (c650) ((b050) this.d).b.g();
                av50.b(c650Var);
                Executor executor = (Executor) this.b.g();
                pp40 pp40Var2 = qp40.a;
                av50.b(pp40Var2);
                return new d750(b650VarA, c650Var, executor, pp40Var2);
            case 7:
                byte b = ((q050) this.b).a().o.b;
                if (b != 0) {
                    return b + (-1) != 0 ? ((kb40) this.d).c() : ((kb40) this.c).c();
                }
                throw null;
            case 8:
                String str = ((zzbud) ((mn50) this.c).b.d).i;
                av50.b(str);
                Context contextA = ((iu40) this.b).a();
                pp40 pp40Var3 = qp40.a;
                av50.b(pp40Var3);
                Map mapG = ((ul60) this.d).g();
                if (((Boolean) qb40.d.c.a(xa40.O4)).booleanValue()) {
                    i840 i840Var = new i840(new wgw(contextA, (byte) 15));
                    synchronized (i840Var) {
                        try {
                            if (i840Var.c) {
                                try {
                                    ja40 ja40Var = i840Var.b;
                                    ja40Var.d();
                                    ((ka40) ja40Var.c).B(str);
                                } catch (NullPointerException e) {
                                    g470.A.g.h("AdMobClearcutLogger.modify", e);
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                    setSingleton = Collections.singleton(new i450(new ba50(i840Var, mapG), pp40Var3));
                } else {
                    setSingleton = Collections.EMPTY_SET;
                }
                av50.b(setSingleton);
                return setSingleton;
            case 9:
                return new ra50((ia50) this.b.g(), ((xl60) this.c).g(), (vl8) this.d.g());
            case 10:
                pp40 pp40Var4 = qp40.a;
                av50.b(pp40Var4);
                g370 g370Var = (g370) this.b.g();
                oz6 oz6Var = (oz6) this.c;
                return new sa50(pp40Var4, g370Var, new pl40((Context) oz6Var.b.g(), (VersionInfoParcel) oz6Var.c.g()), new m860(), ((iu40) this.d).a());
            case 11:
                Context contextA2 = ((iu40) this.b).a();
                WeakReference weakReference = ((ju40) this.d).b.d;
                av50.b(weakReference);
                fc50 fc50Var = (fc50) ((rl60) this.c).g();
                pp40 pp40Var5 = qp40.a;
                av50.b(pp40Var5);
                return new oc50(contextA2, weakReference, fc50Var, pp40Var5);
            case 12:
                return a();
            case 13:
                return b();
            case 14:
                fs40 fs40Var = (fs40) this.b;
                pp40 pp40Var6 = qp40.a;
                av50.b(pp40Var6);
                mk50 mk50Var = new mk50(pp40Var6, fs40Var.b.a(), (byte) 2);
                vl8 vl8Var = (vl8) ((rl60) this.c).g();
                av50.b(pp40Var6);
                return new dl50(mk50Var, ((Long) ub40.c.e()).longValue(), vl8Var, pp40Var6, (pa50) ((rl60) this.d).g());
            case 15:
                Context contextA3 = ((fs40) this.b).b.a();
                pp40 pp40Var7 = qp40.a;
                av50.b(pp40Var7);
                mk50 mk50Var2 = new mk50(contextA3, pp40Var7, (byte) 6);
                vl8 vl8Var2 = (vl8) ((rl60) this.c).g();
                av50.b(pp40Var7);
                return new dl50(mk50Var2, 2147483647L, vl8Var2, pp40Var7, (pa50) ((rl60) this.d).g());
            case 16:
                fs40 fs40Var2 = (fs40) this.b;
                pp40 pp40Var8 = qp40.a;
                av50.b(pp40Var8);
                mk50 mk50Var3 = new mk50(pp40Var8, fs40Var2.b.a(), (byte) 7);
                vl8 vl8Var3 = (vl8) ((rl60) this.c).g();
                av50.b(pp40Var8);
                return new dl50(mk50Var3, ((Long) ub40.d.e()).longValue(), vl8Var3, pp40Var8, (pa50) ((rl60) this.d).g());
            case 17:
                xj50 xj50Var = new xj50(((iu40) ((zj50) this.b).a).a(), (byte) 0);
                vl8 vl8Var4 = (vl8) ((rl60) this.c).g();
                pp40 pp40Var9 = qp40.a;
                av50.b(pp40Var9);
                return new dl50(xj50Var, 2147483647L, vl8Var4, pp40Var9, (pa50) ((rl60) this.d).g());
            case 18:
                ck50 ck50VarG = ((qk50) this.b).g();
                vl8 vl8Var5 = (vl8) ((rl60) this.c).g();
                pp40 pp40Var10 = qp40.a;
                av50.b(pp40Var10);
                return new dl50(ck50VarG, ((Long) ub40.a.e()).longValue(), vl8Var5, pp40Var10, (pa50) ((rl60) this.d).g());
            case 19:
                ck50 ck50VarG2 = ((wk50) this.b).g();
                vl8 vl8Var6 = (vl8) ((rl60) this.c).g();
                pp40 pp40Var11 = qp40.a;
                av50.b(pp40Var11);
                return new dl50(ck50VarG2, 2147483647L, vl8Var6, pp40Var11, (pa50) ((rl60) this.d).g());
            case 20:
                mk50 mk50VarG = ((zk50) this.b).g();
                vl8 vl8Var7 = (vl8) ((rl60) this.c).g();
                pp40 pp40Var12 = qp40.a;
                av50.b(pp40Var12);
                return new dl50(mk50VarG, ((Long) ub40.b.e()).longValue(), vl8Var7, pp40Var12, (pa50) ((rl60) this.d).g());
            case 21:
                ck50 ck50VarG3 = ((sl50) this.b).g();
                vl8 vl8Var8 = (vl8) ((rl60) this.c).g();
                pp40 pp40Var13 = qp40.a;
                av50.b(pp40Var13);
                return new dl50(ck50VarG3, ((Long) ub40.e.e()).longValue(), vl8Var8, pp40Var13, (pa50) ((rl60) this.d).g());
            case 22:
                yl50 yl50VarG = ((am50) this.b).g();
                vl8 vl8Var9 = (vl8) ((rl60) this.c).g();
                pp40 pp40Var14 = qp40.a;
                av50.b(pp40Var14);
                return new dl50(yl50VarG, 2147483647L, vl8Var9, pp40Var14, (pa50) ((rl60) this.d).g());
            case 23:
                ak50 ak50VarG = ((lm50) this.b).g();
                vl8 vl8Var10 = (vl8) ((rl60) this.c).g();
                pp40 pp40Var15 = qp40.a;
                av50.b(pp40Var15);
                return new dl50(ak50VarG, ((Long) ub40.g.e()).longValue(), vl8Var10, pp40Var15, (pa50) ((rl60) this.d).g());
            case 24:
                mk50 mk50VarG2 = ((wm50) this.b).g();
                vl8 vl8Var11 = (vl8) ((rl60) this.c).g();
                pp40 pp40Var16 = qp40.a;
                av50.b(pp40Var16);
                return new dl50(mk50VarG2, ((Long) ub40.h.e()).longValue(), vl8Var11, pp40Var16, (pa50) ((rl60) this.d).g());
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return c();
            default:
                av50.b(((zzbud) ((mn50) this.c).b.d).e);
                lp40 lp40Var = (lp40) this.b.g();
                ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) this.d.g();
                pp40 pp40Var17 = qp40.a;
                av50.b(pp40Var17);
                return new hk50(lp40Var, scheduledExecutorService, pp40Var17);
        }
    }

    public /* synthetic */ bi40(sl60 sl60Var, sl60 sl60Var2, wl60 wl60Var, byte b) {
        this.a = b;
        this.c = sl60Var;
        this.d = sl60Var2;
        this.b = wl60Var;
    }

    public /* synthetic */ bi40(sl60 sl60Var, wl60 wl60Var, wl60 wl60Var2, byte b) {
        this.a = b;
        this.c = sl60Var;
        this.b = wl60Var;
        this.d = wl60Var2;
    }

    public /* synthetic */ bi40(wl60 wl60Var, wl60 wl60Var2, wl60 wl60Var3, byte b) {
        this.a = b;
        this.b = wl60Var;
        this.c = wl60Var2;
        this.d = wl60Var3;
    }
}
