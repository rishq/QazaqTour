package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c7 implements b4f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // defpackage.b4f
    public final void a(h4f h4fVar) {
        byte b = this.a;
        Boolean boolValueOf = null;
        Object obj = this.b;
        switch (b) {
            case 0:
                e7 e7Var = (e7) obj;
                h4fVar.getClass();
                JSONObject jSONObject = h4fVar.d;
                if (jSONObject != null) {
                    e7Var.c = jSONObject.optString("access_token");
                    e7Var.a = jSONObject.optInt("expires_at");
                    e7Var.b = jSONObject.optInt("expires_in");
                    e7Var.e = Long.valueOf(jSONObject.optLong("data_access_expiration_time"));
                    e7Var.d = jSONObject.optString("graph_domain", null);
                    break;
                }
                break;
            case 1:
                ArrayList arrayList = (ArrayList) obj;
                h4fVar.getClass();
                try {
                    if (h4fVar.c == null) {
                        JSONObject jSONObject2 = h4fVar.d;
                        if (jSONObject2 != null) {
                            boolValueOf = Boolean.valueOf(jSONObject2.getBoolean("success"));
                        }
                        if (Intrinsics.f(boolValueOf, Boolean.TRUE)) {
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                pjf.B(((yta) it.next()).a);
                                break;
                            }
                        }
                    }
                } catch (JSONException unused) {
                    return;
                }
                break;
            default:
                jtg jtgVar = (jtg) obj;
                h4fVar.getClass();
                try {
                    if (h4fVar.c == null) {
                        JSONObject jSONObject3 = h4fVar.d;
                        if (jSONObject3 != null) {
                            boolValueOf = Boolean.valueOf(jSONObject3.getBoolean("success"));
                        }
                        if (Intrinsics.f(boolValueOf, Boolean.TRUE)) {
                            pjf.B(jtgVar.a);
                        }
                    }
                } catch (JSONException unused2) {
                    return;
                }
                break;
        }
    }
}
