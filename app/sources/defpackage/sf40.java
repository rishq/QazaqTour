package defpackage;

import android.os.Bundle;
import android.view.ViewGroup;
import com.google.android.gms.internal.ads.zzbud;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class sf40 implements sl60 {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ sf40(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public b650 a() {
        b650 b650Var = (b650) ((vp40) this.b).c;
        av50.b(b650Var);
        return b650Var;
    }

    @Override // defpackage.wl60
    public final Object g() {
        Object r260Var;
        byte b = this.a;
        byte b2 = 0;
        byte b3 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                pp40 pp40Var = qp40.a;
                av50.b(pp40Var);
                return new df40(pp40Var, ((bi40) obj).a(), b2);
            case 1:
                return new pw40(new fn3(((iu40) ((ya50) obj).b).a()), b2);
            case 2:
                return (ViewGroup) ((gfz) obj).c;
            case 3:
                return ((dy40) obj).a();
            case 4:
                oy40 oy40Var = (oy40) obj;
                return new i450(new ny40(oy40Var.a.a(), (pa50) oy40Var.b.g(), oy40Var.c.a()), qp40.a);
            case 5:
                ho40 ho40Var = (ho40) obj;
                qy40 qy40Var = new qy40((gt40) ((gy40) ho40Var.b).b.f, (Executor) ho40Var.c.g());
                if (((Boolean) qb40.d.c.a(xa40.ic)).booleanValue()) {
                    i450 i450Var = new i450(qy40Var, qp40.a);
                    int i = t160.d;
                    r260Var = new r260(i450Var);
                } else {
                    int i2 = t160.d;
                    r260Var = m260.k;
                }
                av50.b(r260Var);
                return r260Var;
            case 6:
                return ((da50) obj).a();
            case 7:
                iy40 iy40Var = (iy40) obj;
                return new az40(new lo40(((iu40) iy40Var.b).a(), ((q050) iy40Var.c).a().f));
            case 8:
                return new ez40(((ul60) obj).g());
            case 9:
                return (i550) obj;
            case 10:
                h650 h650Var = (h650) ((l550) obj).a.c;
                av50.b(h650Var);
                Set setSingleton = h650Var.d != null ? Collections.singleton("banner") : Collections.EMPTY_SET;
                av50.b(setSingleton);
                return setSingleton;
            case 11:
                c650 c650Var = (c650) ((b050) obj).b.g();
                av50.b(c650Var);
                JSONObject jSONObject = c650Var.b;
                if (jSONObject != null) {
                    return jSONObject;
                }
                try {
                    return new JSONObject(c650Var.a.z);
                } catch (JSONException unused) {
                    return null;
                }
            case 12:
                q550 q550Var = new q550(((t550) obj).b.a());
                z550 z550Var = new z550();
                z550Var.a = q550Var;
                return z550Var;
            case 13:
                b650 b650Var = (b650) ((vp40) obj).c;
                av50.b(b650Var);
                return b650Var;
            case 14:
                pp40 pp40Var2 = qp40.a;
                av50.b(pp40Var2);
                return new f000((Object) pp40Var2, (Object) ((r750) obj).g(), (byte) 18);
            case 15:
                return new tw40((gt40) ((sl60) obj).g(), b3);
            case 16:
                return new i450(new tw40((gt40) ((sl60) ((sf40) obj).b).g(), b3), qp40.f);
            case 17:
                pp40 pp40Var3 = qp40.a;
                av50.b(pp40Var3);
                ho40 ho40Var2 = (ho40) obj;
                Set setSingleton2 = ((Boolean) qb40.d.c.a(xa40.O4)).booleanValue() ? Collections.singleton(new i450(new ba50((i840) ((wl60) ho40Var2.b).g(), ((ul60) ho40Var2.c).g()), pp40Var3)) : Collections.EMPTY_SET;
                av50.b(setSingleton2);
                return setSingleton2;
            case 18:
                iy40 iy40Var2 = (iy40) obj;
                nd50 nd50Var = new nd50(((iu40) iy40Var2.b).a(), (qo40) iy40Var2.c.g());
                pp40 pp40Var4 = qp40.a;
                av50.b(pp40Var4);
                return new i450(nd50Var, pp40Var4);
            case 19:
                ho40 ho40Var3 = (ho40) obj;
                te50 te50Var = (te50) ((rl60) ho40Var3.b).g();
                ho40 ho40Var4 = (ho40) ho40Var3.c;
                ba50 ba50Var = new ba50(te50Var, new ue50(((re50) ho40Var4.b).g(), ((hu40) ho40Var4.c).g()));
                pp40 pp40Var5 = qp40.a;
                av50.b(pp40Var5);
                return new i450(ba50Var, pp40Var5);
            case 20:
                return new xj50((Bundle) ((o050) obj).b.c, (byte) 5);
            default:
                av50.b(qp40.a);
                av50.b(((zzbud) ((mn50) obj).b.d).e);
                return new en50();
        }
    }
}
