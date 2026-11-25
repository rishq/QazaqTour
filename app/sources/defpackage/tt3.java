package defpackage;

import ch.qos.logback.core.joran.action.Action;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class tt3 extends v4e implements Function1 {
    public static final tt3 b = new tt3(1, ut3.class, "encodeVariantToStorage", "encodeVariantToStorage(Lcom/amplitude/experiment/Variant;)Ljava/lang/String;", 1);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        tc20 tc20Var = (tc20) obj;
        tc20Var.getClass();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(Action.KEY_ATTRIBUTE, tc20Var.d);
            String str = tc20Var.a;
            if (str != null) {
                jSONObject.put("value", str);
            }
            Object obj2 = tc20Var.b;
            if (obj2 != null) {
                jSONObject.put("payload", obj2);
            }
            String str2 = tc20Var.c;
            if (str2 != null) {
                jSONObject.put("expKey", str2);
            }
            Map map = tc20Var.e;
            if (map != null) {
                jSONObject.put("metadata", uq50.l0(map));
            }
        } catch (JSONException unused) {
            ofj ofjVar = ofj.s;
            if (ofjVar != null) {
                cb60.M(ofjVar, "Error converting Variant to json string");
            }
        }
        String string = jSONObject.toString();
        string.getClass();
        return string;
    }
}
