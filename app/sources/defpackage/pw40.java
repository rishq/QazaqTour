package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.CookieManager;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class pw40 implements dw40 {
    public final /* synthetic */ byte a;
    public final Object b;

    public pw40(Context context) {
        this.a = (byte) 2;
        this.b = g470.A.e.i0();
    }

    @Override // defpackage.dw40
    public final void a(HashMap map) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                if (((Boolean) qb40.d.c.a(xa40.aa)).booleanValue()) {
                    ha50.c(a660.r(((fn3) obj).d(true)), Throwable.class, new ry30((byte) 1), qp40.a);
                    break;
                }
                break;
            case 1:
                String str = (String) map.get("render_in_browser");
                if (!TextUtils.isEmpty(str)) {
                    try {
                        ((ep50) obj).a(Boolean.parseBoolean(str));
                    } catch (Exception e) {
                        i1f.n("Invalid render_in_browser state", e);
                        return;
                    }
                }
                break;
            default:
                CookieManager cookieManager = (CookieManager) obj;
                if (cookieManager != null) {
                    if (((String) map.get("clear")) != null) {
                        String str2 = (String) qb40.d.c.a(xa40.P0);
                        String cookie = cookieManager.getCookie(str2);
                        if (cookie != null) {
                            List listF = fe20.e(new hz50(';')).f(cookie);
                            for (int i = 0; i < listF.size(); i++) {
                                String str3 = (String) listF.get(i);
                                fe20 fe20VarE = fe20.e(new hz50('='));
                                str3.getClass();
                                yz50 yz50Var = (yz50) ((zz50) fe20VarE.c).d(fe20VarE, str3);
                                if (!yz50Var.hasNext()) {
                                    wg3.m("position (0) must be less than the number of elements that remained (0)");
                                } else {
                                    cookieManager.setCookie(str2, String.valueOf((String) yz50Var.next()).concat(String.valueOf((String) qb40.d.c.a(xa40.B0))));
                                }
                            }
                        }
                        break;
                    } else {
                        String str4 = (String) map.get("cookie");
                        if (!TextUtils.isEmpty(str4)) {
                            cookieManager.setCookie((String) qb40.d.c.a(xa40.P0), str4);
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ pw40(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
