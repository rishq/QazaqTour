package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.internal.ads.zzbud;
import java.util.ArrayDeque;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ar40 implements sl60 {
    public final /* synthetic */ byte a;
    public final wl60 b;
    public final wl60 c;
    public final wl60 d;
    public final Object e;
    public final wl60 f;

    public ar40(iu40 iu40Var, rl60 rl60Var, wl60 wl60Var, rl60 rl60Var2, rl60 rl60Var3) {
        this.a = (byte) 19;
        this.e = iu40Var;
        this.b = rl60Var;
        this.f = wl60Var;
        this.c = rl60Var2;
        this.d = rl60Var3;
    }

    public r050 a() {
        return new r050(((lz40) this.e).a(), (String) ((lz40) this.b).b.d, (rg50) this.c.g(), ((lz40) this.d).b.A(), (String) this.f.g());
    }

    public ve50 b() {
        return new ve50(((iu40) ((wl60) this.e)).a(), ((e440) this.b).a(), (te50) this.c.g(), ((re50) this.d).g(), ((hu40) this.f).g());
    }

    @Override // defpackage.wl60
    public final Object g() {
        byte b = this.a;
        wl60 wl60Var = this.d;
        wl60 wl60Var2 = this.c;
        wl60 wl60Var3 = this.f;
        wl60 wl60Var4 = this.b;
        Object obj = this.e;
        switch (b) {
            case 0:
                return new c740(((iu40) obj).a(), ((Long) ((rl60) wl60Var4).g()).longValue(), (PackageInfo) ((rl60) wl60Var2).g(), (r350) ((rl60) wl60Var).g(), (ScheduledExecutorService) ((rl60) wl60Var3).g());
            case 1:
                return new mx40((ji40) ((rl60) wl60Var4).g(), (jx40) ((rl60) wl60Var2).g(), (Executor) ((wl60) obj).g(), (ix40) ((rl60) wl60Var).g(), (vl8) wl60Var3.g());
            case 2:
                return new sy40(((iu40) ((wl60) obj)).a(), (gt40) ((gy40) wl60Var2).b.f, ((lz40) wl60Var).a(), ((su40) wl60Var3).a(), (hg50) ((rl60) wl60Var4).g());
            case 3:
                return a();
            case 4:
                return new e550(((iu40) ((wl60) obj)).a(), (gt40) ((x450) wl60Var2).b.d, ((lz40) wl60Var).a(), ((su40) wl60Var3).a(), (hg50) ((rl60) wl60Var4).g());
            case 5:
                iy40 iy40Var = (iy40) obj;
                lo40 lo40Var = new lo40(((iu40) iy40Var.b).a(), ((q050) iy40Var.c).a().f);
                Context contextA = ((iu40) wl60Var4).a();
                qo40 qo40Var = (qo40) wl60Var2.g();
                gt40 gt40Var = (gt40) ((x450) wl60Var).b.d;
                return new g550(lo40Var, contextA, qo40Var, gt40Var == null ? null : gt40Var.u(), (j840) wl60Var3.g());
            case 6:
                Map mapG = ((ul60) obj).g();
                Map mapG2 = ((ul60) wl60Var2).g();
                Map mapG3 = ((ul60) wl60Var).g();
                h650 h650Var = (h650) ((l550) wl60Var3).a.c;
                av50.b(h650Var);
                return new h550(mapG, mapG2, mapG3, (rl60) wl60Var4, h650Var);
            case 7:
                Context contextA2 = ((iu40) ((wl60) obj)).a();
                String packageName = ((iu40) ((ad50) wl60Var2).a).a().getPackageName();
                av50.b(packageName);
                VersionInfoParcel versionInfoParcelA = ((su40) wl60Var).a();
                j840 j840Var = (j840) wl60Var3.g();
                String str = (String) ((rl60) wl60Var4).g();
                i840 i840Var = new i840(new wgw(contextA2, (byte) 15));
                b940 b940VarC = c940.C();
                int i = versionInfoParcelA.c;
                b940VarC.d();
                ((c940) b940VarC.c).z(i);
                int i2 = versionInfoParcelA.d;
                b940VarC.d();
                ((c940) b940VarC.c).B(i2);
                int i3 = true != versionInfoParcelA.e ? 2 : 0;
                b940VarC.d();
                ((c940) b940VarC.c).A(i3);
                i840Var.a(new gi40(j840Var, packageName, (c940) b940VarC.c(), false, str, (byte) 8));
                return i840Var;
            case 8:
                Context contextA3 = ((iu40) ((wl60) obj)).a();
                pp40 pp40Var = qp40.a;
                av50.b(pp40Var);
                u4u u4uVar = new u4u((byte) 16);
                av40 av40Var = (av40) ((ru40) wl60Var4).a.a;
                av50.b(av40Var);
                return new ce50(contextA3, pp40Var, u4uVar, av40Var, new vwh((Object) ((uu40) ((ya50) wl60Var2).b).g(), (byte) 26), (ArrayDeque) wl60Var.g(), (is50) wl60Var3.g());
            case 9:
                return b();
            case 10:
                return new hg50(((iu40) ((wl60) obj)).a(), ((su40) wl60Var4).a(), ((lz40) wl60Var2).a(), (gt40) ((sl60) wl60Var).g(), (pa50) wl60Var3.g());
            case 11:
                return new ih50((Context) ((rl60) wl60Var4).g(), (Executor) ((wl60) obj).g(), (iv40) ((tl60) wl60Var2).a, (ep50) wl60Var.g(), (pa50) wl60Var3.g());
            case 12:
                vu40 vu40Var = (vu40) ((tl60) obj).a;
                pp40 pp40Var2 = qp40.a;
                av50.b(pp40Var2);
                ho40 ho40Var = (ho40) wl60Var2;
                av50.b(pp40Var2);
                return new ph50(vu40Var, pp40Var2, new mxt(pp40Var2, ((r750) ho40Var.b).g(), new f000((Object) pp40Var2, (Object) ((r750) ((sf40) ho40Var.c).b).g(), (byte) 18)), (pq50) wl60Var.g(), (y850) ((rl60) wl60Var4).g(), (ia50) wl60Var3.g());
            case 13:
                return new yh50((av40) ((wl60) obj).g(), ((o050) wl60Var).b.n(), ((w350) wl60Var3).b, (ci50) ((rl60) wl60Var4).g(), (rg50) ((rl60) wl60Var2).g());
            case 14:
                vl8 vl8Var = (vl8) wl60Var2.g();
                mb40 mb40Var = (mb40) wl60Var;
                tnt tntVar = new tnt((kq50) mb40Var.b.g(), (n950) mb40Var.c.g(), (pa50) mb40Var.d.g());
                rg50 rg50Var = (rg50) ((rl60) wl60Var4).g();
                it50 it50Var = (it50) wl60Var3.g();
                ci50 ci50Var = (ci50) ((gfz) obj).c;
                return ci50Var != null ? ci50Var : new ci50(vl8Var, tntVar, rg50Var, it50Var);
            case 15:
                return new ih50((Context) ((rl60) wl60Var4).g(), (py40) ((tl60) obj).a, (wr50) ((rl60) wl60Var2).g(), (pp40) wl60Var.g(), (eb40) ((yi50) wl60Var3).b.c);
            case 16:
                return new gj50((Context) ((wl60) obj).g(), (eg40) ((j550) wl60Var4).a.d, ((q050) wl60Var2).a(), ((dy40) ((sf40) wl60Var).b).a(), (pa50) wl60Var3.g());
            case 17:
                onu onuVar = new onu((byte) 16);
                Context contextA4 = ((iu40) ((wl60) obj)).a();
                ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) wl60Var4.g();
                pp40 pp40Var3 = qp40.a;
                av50.b(pp40Var3);
                return new zm50(onuVar, contextA4, scheduledExecutorService, pp40Var3, ((mn50) wl60Var2).b.c, ((zzbud) ((mn50) wl60Var).b.d).m, ((zzbud) ((mn50) wl60Var3).b.d).l);
            case 18:
                return new qo50((Context) ((tl60) obj).a, (Executor) wl60Var.g(), (av40) wl60Var3.g(), (mj50) ((rl60) wl60Var4).g(), (vo50) ((rl60) wl60Var2).g(), new cq50());
            default:
                Context contextA5 = ((iu40) obj).a();
                pp40 pp40Var4 = qp40.a;
                av50.b(pp40Var4);
                return new it50(contextA5, pp40Var4, (m660) ((rl60) wl60Var4).g(), (g370) wl60Var3.g(), (gt50) ((rl60) wl60Var2).g(), (is50) ((rl60) wl60Var).g());
        }
    }

    public /* synthetic */ ar40(Object obj, wl60 wl60Var, wl60 wl60Var2, rl60 rl60Var, wl60 wl60Var3, byte b) {
        this.a = b;
        this.e = obj;
        this.c = wl60Var;
        this.d = wl60Var2;
        this.b = rl60Var;
        this.f = wl60Var3;
    }

    public /* synthetic */ ar40(rl60 rl60Var, Object obj, Object obj2, rl60 rl60Var2, wl60 wl60Var, byte b) {
        this.a = b;
        this.b = rl60Var;
        this.e = obj;
        this.c = (wl60) obj2;
        this.d = rl60Var2;
        this.f = wl60Var;
    }

    public ar40(rl60 rl60Var, rl60 rl60Var2, rl60 rl60Var3, rl60 rl60Var4, rl60 rl60Var5) {
        this.a = (byte) 1;
        this.b = rl60Var;
        this.c = rl60Var2;
        this.e = rl60Var3;
        this.d = rl60Var4;
        this.f = rl60Var5;
    }

    public /* synthetic */ ar40(tl60 tl60Var, wl60 wl60Var, sl60 sl60Var, rl60 rl60Var, rl60 rl60Var2, byte b) {
        this.a = b;
        this.e = tl60Var;
        this.d = wl60Var;
        this.f = sl60Var;
        this.b = rl60Var;
        this.c = rl60Var2;
    }

    public /* synthetic */ ar40(wl60 wl60Var, sl60 sl60Var, wl60 wl60Var2, wl60 wl60Var3, rl60 rl60Var, byte b) {
        this.a = b;
        this.e = wl60Var;
        this.c = sl60Var;
        this.d = wl60Var2;
        this.f = wl60Var3;
        this.b = rl60Var;
    }

    public /* synthetic */ ar40(wl60 wl60Var, wl60 wl60Var2, wl60 wl60Var3, wl60 wl60Var4, wl60 wl60Var5, byte b) {
        this.a = b;
        this.e = wl60Var;
        this.b = wl60Var2;
        this.c = wl60Var3;
        this.d = wl60Var4;
        this.f = wl60Var5;
    }
}
