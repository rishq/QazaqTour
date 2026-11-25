package defpackage;

import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class jb40 extends ktr {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String b;
    public final /* synthetic */ Object c;

    public /* synthetic */ jb40(byte b, Object obj, String str) {
        this.a = b;
        this.b = str;
        this.c = obj;
    }

    @Override // defpackage.ktr
    public final void a(String str) {
        byte b = this.a;
        String str2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                zvz.W("Failed to generate query info for Custom Tab error: ".concat(String.valueOf(str)));
                try {
                    w4g w4gVar = (w4g) obj;
                    ((gw7) w4gVar.j).s(w4gVar.g(str2, str).toString());
                } catch (JSONException e) {
                    zvz.U("Error creating PACT Error Response JSON: ", e);
                    return;
                }
                break;
            default:
                e9y e9yVar = (e9y) obj;
                zvz.W("Failed to generate query info for the tagging library, error: ".concat(String.valueOf(str)));
                String strConcat = ((Boolean) hc40.a.e()).booleanValue() ? ",\"as\":".concat(e9yVar.k.a().toString()) : "";
                Locale locale = Locale.getDefault();
                nb40 nb40Var = hc40.c;
                String str3 = String.format(locale, "window.postMessage({\"paw_id\":\"%1$s\",\"error\":\"%2$s\",\"sdk_ttl_ms\":%3$d%4$s}, '*');", str2, str, Long.valueOf(((Boolean) nb40Var.e()).booleanValue() ? ((Long) hc40.f.e()).longValue() : 0L), strConcat);
                if (((Boolean) nb40Var.e()).booleanValue()) {
                    try {
                        e9yVar.h.execute(new a6e(this, str3, (byte) 22));
                    } catch (RuntimeException e2) {
                        g470.A.g.g("TaggingLibraryJsInterface.getQueryInfo.onFailure", e2);
                    }
                } else {
                    e9yVar.b.evaluateJavascript(str3, null);
                }
                if (((Boolean) hc40.a.e()).booleanValue() && ((Boolean) hc40.b.e()).booleanValue()) {
                    np60 np60Var = e9yVar.l;
                    np60Var.c.execute(new rj60(np60Var, (byte) 0));
                    break;
                }
                break;
        }
    }

    @Override // defpackage.ktr
    public final void b(kvf kvfVar) {
        nb40 nb40Var;
        String str;
        byte b = this.a;
        Object obj = this.c;
        String str2 = this.b;
        switch (b) {
            case 0:
                try {
                    w4g w4gVar = (w4g) obj;
                    ((gw7) w4gVar.j).s(w4gVar.h(str2, ((i960) kvfVar.b).c).toString());
                } catch (JSONException e) {
                    zvz.U("Error creating PACT Signal Response JSON: ", e);
                    return;
                }
                break;
            default:
                e9y e9yVar = (e9y) obj;
                tp50 tp50Var = e9yVar.k;
                String str3 = ((i960) kvfVar.b).c;
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("paw_id", str2);
                    jSONObject.put("signal", str3);
                    nb40Var = hc40.c;
                    jSONObject.put("sdk_ttl_ms", ((Boolean) nb40Var.e()).booleanValue() ? ((Long) hc40.f.e()).longValue() : 0L);
                    if (((Boolean) hc40.a.e()).booleanValue()) {
                        jSONObject.put("as", tp50Var.a());
                    }
                    str = String.format(Locale.getDefault(), "window.postMessage(%1$s, '*');", jSONObject);
                } catch (JSONException unused) {
                    String strConcat = ((Boolean) hc40.a.e()).booleanValue() ? ",\"as\":".concat(tp50Var.a().toString()) : "";
                    Locale locale = Locale.getDefault();
                    String str4 = ((i960) kvfVar.b).c;
                    nb40Var = hc40.c;
                    str = String.format(locale, "window.postMessage({\"paw_id\":\"%1$s\",\"signal\":\"%2$s\",\"sdk_ttl_ms\":%3$d%4$s}, '*');", str2, str4, Long.valueOf(((Boolean) nb40Var.e()).booleanValue() ? ((Long) hc40.f.e()).longValue() : 0L), strConcat);
                }
                if (((Boolean) nb40Var.e()).booleanValue()) {
                    try {
                        e9yVar.h.execute(new d660(this, str, (byte) 24));
                    } catch (RuntimeException e2) {
                        g470.A.g.g("TaggingLibraryJsInterface.getQueryInfo.onSuccess", e2);
                    }
                } else {
                    e9yVar.b.evaluateJavascript(str, null);
                }
                if (((Boolean) hc40.a.e()).booleanValue() && ((Boolean) hc40.b.e()).booleanValue()) {
                    np60 np60Var = e9yVar.l;
                    np60Var.c.execute(new rj60(np60Var, (byte) 0));
                    break;
                }
                break;
        }
    }
}
