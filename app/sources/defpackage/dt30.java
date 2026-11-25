package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class dt30 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ v340 c;

    public /* synthetic */ dt30(v340 v340Var, byte b) {
        this.b = b;
        this.c = v340Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        v340 v340Var = this.c;
        switch (b) {
            case 0:
                v340Var.c(v340Var.a);
                return;
            case 1:
                v340Var.g = 4;
                v340Var.b();
                return;
            case 2:
                g470 g470Var = g470.A;
                ay3 ay3Var = g470Var.m;
                Context context = v340Var.a;
                String str = v340Var.d;
                String str2 = v340Var.e;
                qa40 qa40Var = xa40.D4;
                qb40 qb40Var = qb40.d;
                String strJ = ay3.j(context, ay3Var.k(context, (String) qb40Var.c.a(qa40Var), str, str2).toString(), str2);
                if (!TextUtils.isEmpty(strJ)) {
                    try {
                        JSONObject jSONObject = new JSONObject(strJ.trim());
                        String strOptString = jSONObject.optString("gct");
                        ay3Var.f = jSONObject.optString("status");
                        if (((Boolean) qb40Var.c.a(xa40.R8)).booleanValue()) {
                            boolean z = "0".equals((String) ay3Var.f) || "2".equals((String) ay3Var.f);
                            ay3Var.d(z);
                            g470Var.g.d().q(!z ? "" : str);
                        }
                        synchronized (ay3Var.e) {
                            ay3Var.d = strOptString;
                            break;
                        }
                        if ("2".equals((String) ay3Var.f)) {
                            zvz.R("Creative is not pushed for this device.");
                            ay3.e(context, "There was no creative pushed from DFP to the device.", false, false);
                            return;
                        } else if ("1".equals((String) ay3Var.f)) {
                            zvz.R("The app is not linked for creative preview.");
                            ay3Var.b(context, str, str2);
                            return;
                        } else {
                            if ("0".equals((String) ay3Var.f)) {
                                zvz.R("Device is linked for in app preview.");
                                ay3.e(context, "The device is successfully linked for creative preview.", false, true);
                                return;
                            }
                            return;
                        }
                    } catch (JSONException e) {
                        zvz.X("Fail to get in app preview response json.", e);
                    }
                    break;
                } else {
                    zvz.R("Not linked for in app preview.");
                }
                ay3.e(context, "In-app preview failed to load because of a system error. Please try again later.", true, true);
                return;
            case 3:
                g470.A.m.a(v340Var.a);
                return;
            case 4:
                v340Var.c(v340Var.a);
                return;
            case 5:
                g470.A.m.a(v340Var.a);
                return;
            default:
                ay3 ay3Var2 = g470.A.m;
                String str3 = v340Var.d;
                String str4 = v340Var.e;
                String str5 = v340Var.f;
                boolean zH = ay3Var2.h();
                Context context2 = v340Var.a;
                boolean zF = ay3Var2.f(context2, str3, str4);
                synchronized (ay3Var2.e) {
                    ay3Var2.a = zF;
                    break;
                }
                if (!ay3Var2.h()) {
                    ay3Var2.b(context2, str3, str4);
                    return;
                }
                if (!zH && !TextUtils.isEmpty(str5)) {
                    ay3Var2.c(context2, str4, str5, str3);
                }
                zvz.R("Device is linked for debug signals.");
                ay3.e(context2, "The device is successfully linked for troubleshooting.", false, true);
                return;
        }
    }
}
