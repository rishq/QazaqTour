package defpackage;

import android.webkit.CookieManager;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class rx40 implements sl60 {
    public final /* synthetic */ byte a;
    public final rl60 b;
    public final rl60 c;

    public /* synthetic */ rx40(rl60 rl60Var, rl60 rl60Var2, byte b) {
        this.a = b;
        this.b = rl60Var;
        this.c = rl60Var2;
    }

    @Override // defpackage.wl60
    public final Object g() {
        pp40 pp40Var;
        byte b = this.a;
        rl60 rl60Var = this.c;
        rl60 rl60Var2 = this.b;
        switch (b) {
            case 0:
                q540 q540Var = (q540) rl60Var2.g();
                ji40 ji40Var = (ji40) rl60Var.g();
                qa40 qa40Var = xa40.u5;
                qb40 qb40Var = qb40.d;
                if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue()) {
                    pp40Var = qp40.c;
                } else {
                    pp40Var = ((Boolean) qb40Var.c.a(xa40.t5)).booleanValue() ? qp40.a : qp40.f;
                }
                av50.b(pp40Var);
                return new ix40(q540Var.c, ji40Var, pp40Var);
            case 1:
                mx40 mx40Var = (mx40) rl60Var2.g();
                pp40 pp40Var2 = qp40.a;
                av50.b(pp40Var2);
                Set setSingleton = ((JSONObject) rl60Var.g()) == null ? Collections.EMPTY_SET : Collections.singleton(new i450(mx40Var, pp40Var2));
                av50.b(setSingleton);
                return setSingleton;
            case 2:
                mx40 mx40Var2 = (mx40) rl60Var2.g();
                pp40 pp40Var3 = qp40.a;
                av50.b(pp40Var3);
                Set setSingleton2 = ((JSONObject) rl60Var.g()) == null ? Collections.EMPTY_SET : Collections.singleton(new i450(mx40Var2, pp40Var3));
                av50.b(setSingleton2);
                return setSingleton2;
            case 3:
                mx40 mx40Var3 = (mx40) rl60Var2.g();
                pp40 pp40Var4 = qp40.a;
                av50.b(pp40Var4);
                Set setSingleton3 = ((JSONObject) rl60Var.g()) == null ? Collections.EMPTY_SET : Collections.singleton(new i450(mx40Var3, pp40Var4));
                av50.b(setSingleton3);
                return setSingleton3;
            case 4:
                mx40 mx40Var4 = (mx40) rl60Var2.g();
                pp40 pp40Var5 = qp40.a;
                av50.b(pp40Var5);
                Set setSingleton4 = ((JSONObject) rl60Var.g()) == null ? Collections.EMPTY_SET : Collections.singleton(new i450(mx40Var4, pp40Var5));
                av50.b(setSingleton4);
                return setSingleton4;
            case 5:
                return new c550((y150) rl60Var2.g(), (f450) rl60Var.g());
            case 6:
                return new ta50((String) rl60Var2.g(), (sa50) rl60Var.g());
            case 7:
                return new wb50((pb50) rl60Var2.g(), (n950) rl60Var.g());
            case 8:
                wr50 wr50Var = (wr50) rl60Var2.g();
                CookieManager cookieManagerI0 = g470.A.e.i0();
                ur50 ur50Var = ur50.WEBVIEW_COOKIE;
                mh9 mh9Var = new mh9(cookieManagerI0, (byte) 11);
                sb60 sb60Var = new sb60(wr50Var, ur50Var, (String) null, wr50.d, Collections.EMPTY_LIST, ha50.i(wr50Var.a.b(mh9Var), 1L, TimeUnit.SECONDS, wr50Var.b));
                return new sb60((wr50) sb60Var.h, sb60Var.d, (String) sb60Var.c, (lpi) sb60Var.e, (List) sb60Var.f, ha50.c((lpi) sb60Var.g, Exception.class, new ry30((byte) 16), ((wr50) sb60Var.h).a)).C();
            case 9:
                pp40 pp40Var6 = qp40.a;
                av50.b(pp40Var6);
                el50 el50Var = new el50(pp40Var6, (byte) 2);
                vl8 vl8Var = (vl8) rl60Var2.g();
                av50.b(pp40Var6);
                return new dl50(el50Var, ((Long) ub40.f.e()).longValue(), vl8Var, pp40Var6, (pa50) rl60Var.g());
            default:
                return new ep50((vl8) rl60Var2.g(), (pa50) rl60Var.g());
        }
    }
}
