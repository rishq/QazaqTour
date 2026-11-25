package defpackage;

import android.content.Context;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class mf40 implements jf40 {
    public final /* synthetic */ byte b;
    public final Object c;
    public final Map d;

    public mf40() {
        this.b = (byte) 1;
        this.c = new Object();
        this.d = new HashMap();
    }

    public void a(String str, xf40 xf40Var) {
        synchronized (this.c) {
            ((HashMap) this.d).put(str, xf40Var);
        }
    }

    @Override // defpackage.jf40
    public final void f(Object obj, Map map) {
        switch (this.b) {
            case 0:
                Map map2 = this.d;
                qo40 qo40VarB = g470.b();
                Context context = (Context) this.c;
                if (qo40VarB.h(context)) {
                    String str = (String) map.get("eventName");
                    String str2 = (String) map.get("eventId");
                    int iHashCode = str.hashCode();
                    if (iHashCode != 94399) {
                        if (iHashCode != 94401) {
                            if (iHashCode == 94407 && str.equals("_ai")) {
                                g470.b().f(context, str2, (Map) map2.get("_ai"));
                                return;
                            }
                        } else if (str.equals("_ac")) {
                            g470.b().e(context, str2, (Map) map2.get("_ac"));
                            return;
                        }
                    } else if (str.equals("_aa")) {
                        g470.b().d(context, str2);
                        return;
                    }
                    zvz.T("logScionEvent gmsg contained unsupported eventName");
                    return;
                }
                return;
            default:
                String str3 = (String) map.get("id");
                String str4 = (String) map.get("fail");
                String str5 = (String) map.get("fail_reason");
                String str6 = (String) map.get("fail_stack");
                String str7 = (String) map.get("result");
                if (true == TextUtils.isEmpty(str6)) {
                    str5 = "Unknown Fail Reason.";
                }
                String strConcat = TextUtils.isEmpty(str6) ? "" : "\n".concat(String.valueOf(str6));
                synchronized (this.c) {
                    try {
                        xf40 xf40Var = (xf40) ((HashMap) this.d).remove(str3);
                        if (xf40Var == null) {
                            zvz.W("Received result for unexpected method invocation: " + str3);
                            return;
                        }
                        if (!TextUtils.isEmpty(str4)) {
                            xf40Var.l(str5 + strConcat);
                            return;
                        }
                        if (str7 == null) {
                            xf40Var.a(null);
                            return;
                        }
                        try {
                            JSONObject jSONObject = new JSONObject(str7);
                            if (zvz.P()) {
                                zvz.N("Result GMSG: " + jSONObject.toString(2));
                            }
                            xf40Var.a(jSONObject);
                            break;
                        } catch (JSONException e) {
                            xf40Var.l(e.getMessage());
                        }
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
        }
    }

    public mf40(Context context, HashMap map) {
        this.b = (byte) 0;
        this.c = context;
        this.d = map;
    }
}
