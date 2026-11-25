package defpackage;

import android.content.Context;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.internal.ads.zzfaw;
import java.util.concurrent.Executor;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class gi50 implements sg50 {
    public final /* synthetic */ byte a;
    public final Context b;
    public final Executor c;
    public final mv40 d;

    public /* synthetic */ gi50(Context context, Executor executor, mv40 mv40Var, byte b) {
        this.a = b;
        this.b = context;
        this.c = executor;
        this.d = mv40Var;
    }

    public static final void c(zp50 zp50Var, fp50 fp50Var, qg50 qg50Var) {
        try {
            oq50 oq50Var = (oq50) qg50Var.b;
            try {
                oq50Var.a.D1(((dq50) zp50Var.a.c).d, fp50Var.v.toString());
            } catch (Throwable th) {
                throw new zzfaw(th);
            }
        } catch (Exception e) {
            zvz.X("Fail to load ad from adapter ".concat(String.valueOf(qg50Var.a)), e);
        }
    }

    @Override // defpackage.sg50
    public final Object a(zp50 zp50Var, fp50 fp50Var, qg50 qg50Var) {
        byte b = 0;
        switch (this.a) {
            case 0:
                tnt tntVar = new tnt(zp50Var, fp50Var, qg50Var.a);
                c950 c950Var = new c950(new vo30(qg50Var, (byte) 17), null, (byte) 0);
                mv40 mv40Var = this.d;
                jv40 jv40Var = new jv40(mv40Var.c, mv40Var.d, tntVar, c950Var);
                ((m150) jv40Var.e.g()).O1(new tw40((oq50) qg50Var.b, b), this.c);
                ((jh50) qg50Var.c).c4((ii50) jv40Var.y.g());
                return jv40Var.h();
            default:
                tnt tntVar2 = new tnt(zp50Var, fp50Var, qg50Var.a);
                c950 c950Var2 = new c950(new vwh(qg50Var, (byte) 27), null, (byte) 0);
                mv40 mv40Var2 = this.d;
                jv40 jv40Var2 = new jv40(mv40Var2.c, mv40Var2.d, tntVar2, c950Var2);
                ((m150) jv40Var2.e.g()).O1(new tw40((oq50) qg50Var.b, b), this.c);
                n150 n150Var = (n150) jv40Var2.k.g();
                w050 w050Var = (w050) jv40Var2.l.g();
                y150 y150Var = (y150) jv40Var2.q.g();
                r450 r450Var = (r450) jv40Var2.w.g();
                kh50 kh50Var = (kh50) qg50Var.c;
                oi50 oi50Var = new oi50(y150Var, w050Var, n150Var, r450Var);
                synchronized (kh50Var) {
                    kh50Var.b = oi50Var;
                }
                return jv40Var2.h();
        }
    }

    @Override // defpackage.sg50
    public final void b(zp50 zp50Var, fp50 fp50Var, qg50 qg50Var) throws zzfaw {
        switch (this.a) {
            case 0:
                JSONObject jSONObject = fp50Var.v;
                o150 o150Var = qg50Var.c;
                Context context = this.b;
                try {
                    dq50 dq50Var = (dq50) zp50Var.a.c;
                    ee20 ee20Var = dq50Var.o;
                    zzm zzmVar = dq50Var.d;
                    byte b = ee20Var.b;
                    Object obj = qg50Var.b;
                    if (b == 3) {
                        oq50 oq50Var = (oq50) obj;
                        try {
                            oq50Var.a.f2(new ngn(context), zzmVar, jSONObject.toString(), (zi40) o150Var);
                            return;
                        } catch (Throwable th) {
                            throw new zzfaw(th);
                        }
                    }
                    oq50 oq50Var2 = (oq50) obj;
                    try {
                        oq50Var2.a.K0(new ngn(context), zzmVar, jSONObject.toString(), (zi40) o150Var);
                        return;
                    } catch (Throwable th2) {
                        throw new zzfaw(th2);
                    }
                } catch (Exception e) {
                    zvz.X("Fail to load ad from adapter ".concat(String.valueOf(qg50Var.a)), e);
                    return;
                }
                zvz.X("Fail to load ad from adapter ".concat(String.valueOf(qg50Var.a)), e);
                return;
            default:
                if (((oq50) qg50Var.b).a()) {
                    c(zp50Var, fp50Var, qg50Var);
                    return;
                }
                gi40 gi40Var = new gi40(this, zp50Var, fp50Var, qg50Var, (byte) 11);
                kh50 kh50Var = (kh50) qg50Var.c;
                synchronized (kh50Var) {
                    kh50Var.d = gi40Var;
                }
                Object obj2 = qg50Var.b;
                Context context2 = this.b;
                oq50 oq50Var3 = (oq50) obj2;
                dq50 dq50Var2 = (dq50) zp50Var.a.c;
                dn40 dn40Var = (dn40) qg50Var.c;
                String string = fp50Var.v.toString();
                try {
                    oq50Var3.a.o2(new ngn(context2), dq50Var2.d, dn40Var, string);
                    return;
                } catch (Throwable th3) {
                    throw new zzfaw(th3);
                }
        }
    }
}
