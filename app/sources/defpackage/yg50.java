package defpackage;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.zzfaw;
import io.netty.handler.codec.http.HttpConstants;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class yg50 implements sg50 {
    public final /* synthetic */ byte a;
    public final Context b;
    public final Object c;

    public /* synthetic */ yg50(byte b, Context context, Object obj) {
        this.a = b;
        this.b = context;
        this.c = obj;
    }

    @Override // defpackage.sg50
    public final Object a(zp50 zp50Var, fp50 fp50Var, qg50 qg50Var) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                gi40 gi40Var = new gi40(fp50Var, (ck40) qg50Var.b, jo.APP_OPEN_AD);
                tnt tntVar = new tnt(zp50Var, fp50Var, qg50Var.a);
                m330 m330Var = new m330(gi40Var, null, HttpConstants.CR);
                ad2 ad2Var = new ad2(fp50Var.a0, (byte) 8);
                dv40 dv40Var = (dv40) obj;
                av40 av40Var = dv40Var.c;
                dv40 dv40Var2 = dv40Var.d;
                bv40 bv40Var = new bv40(av40Var, dv40Var2, tntVar, m330Var, ad2Var);
                rl60 rl60Var = bv40Var.i;
                gi40Var.f = (f150) rl60Var.g();
                ((jh50) qg50Var.c).c4(new qi50((w050) bv40Var.m.g(), (n450) bv40Var.o.g(), (f150) rl60Var.g(), (n150) bv40Var.l.g(), (p150) bv40Var.p.g(), (t250) dv40Var2.d0.g(), (y150) bv40Var.q.g(), (u450) bv40Var.r.g(), (p250) bv40Var.s.g(), (d150) bv40Var.u.g()));
                return bv40Var.h();
            case 1:
                gi40 gi40Var2 = new gi40(fp50Var, (ck40) qg50Var.b, jo.INTERSTITIAL);
                hv40 hv40VarA = ((iv40) obj).a(new tnt(zp50Var, fp50Var, qg50Var.a), new m330(gi40Var2, null, HttpConstants.CR));
                rl60 rl60Var2 = hv40VarA.h;
                gi40Var2.f = (f150) rl60Var2.g();
                ((jh50) qg50Var.c).c4(new qi50((w050) hv40VarA.l.g(), (n450) hv40VarA.o.g(), (f150) rl60Var2.g(), (n150) hv40VarA.k.g(), (p150) hv40VarA.p.g(), (t250) hv40VarA.d.i0.g(), (y150) hv40VarA.r.g(), (u450) hv40VarA.s.g(), (p250) hv40VarA.t.g(), (d150) hv40VarA.v.g()));
                return hv40VarA.h();
            default:
                gi40 gi40Var3 = new gi40(fp50Var, (ck40) qg50Var.b, jo.REWARDED);
                tnt tntVar2 = new tnt(zp50Var, fp50Var, qg50Var.a);
                c950 c950Var = new c950(gi40Var3, null, (byte) 0);
                mv40 mv40Var = (mv40) obj;
                av40 av40Var2 = mv40Var.c;
                mv40 mv40Var2 = mv40Var.d;
                jv40 jv40Var = new jv40(av40Var2, mv40Var2, tntVar2, c950Var);
                rl60 rl60Var3 = jv40Var.h;
                gi40Var3.f = (f150) rl60Var3.g();
                ((jh50) qg50Var.c).c4(new pi50((w050) jv40Var.l.g(), (n450) jv40Var.n.g(), (f150) rl60Var3.g(), (n150) jv40Var.k.g(), (p150) jv40Var.o.g(), (d150) jv40Var.u.g(), (t250) mv40Var2.g0.g(), (u450) jv40Var.r.g(), (y150) jv40Var.q.g(), (r450) jv40Var.w.g(), (p250) jv40Var.s.g()));
                return jv40Var.h();
        }
    }

    @Override // defpackage.sg50
    public final void b(zp50 zp50Var, fp50 fp50Var, qg50 qg50Var) throws zzfaw {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                Object obj = qg50Var.b;
                try {
                    ((ck40) obj).X1(fp50Var.Z);
                    ((ck40) obj).k3(fp50Var.U, fp50Var.v.toString(), ((dq50) zp50Var.a.c).d, new ngn(context), new xg50(qg50Var), (zi40) qg50Var.c);
                    return;
                } catch (RemoteException e) {
                    zvz.O("Remote exception loading an app open RTB ad", e);
                    throw new zzfaw(e);
                }
            case 1:
                Object obj2 = qg50Var.b;
                try {
                    ((ck40) obj2).X1(fp50Var.Z);
                    ((ck40) obj2).a3(fp50Var.U, fp50Var.v.toString(), ((dq50) zp50Var.a.c).d, new ngn(context), new mh50(qg50Var), (zi40) qg50Var.c);
                    return;
                } catch (RemoteException e2) {
                    zvz.O("Remote exception loading a interstitial RTB ad", e2);
                    throw new zzfaw(e2);
                }
            default:
                Object obj3 = qg50Var.b;
                try {
                    o150 o150Var = qg50Var.c;
                    String str = fp50Var.Z;
                    JSONObject jSONObject = fp50Var.v;
                    ((ck40) obj3).X1(str);
                    vp40 vp40Var = zp50Var.a;
                    dq50 dq50Var = (dq50) vp40Var.c;
                    if (((dq50) vp40Var.c).o.b == 3) {
                        ((ck40) obj3).X3(fp50Var.U, jSONObject.toString(), dq50Var.d, new ngn(context), new hi50(qg50Var), (zi40) o150Var);
                    } else {
                        ((ck40) obj3).J3(fp50Var.U, jSONObject.toString(), dq50Var.d, new ngn(context), new hi50(qg50Var), (zi40) o150Var);
                    }
                    return;
                } catch (RemoteException e3) {
                    zvz.O("Remote exception loading a rewarded RTB ad", e3);
                    return;
                }
        }
    }
}
