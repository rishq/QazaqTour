package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class gb0 {
    public final va0 a;
    public final jag b;
    public final wvh c;

    public gb0(va0 va0Var, jag jagVar, wvh wvhVar) {
        va0Var.getClass();
        jagVar.getClass();
        wvhVar.getClass();
        this.a = va0Var;
        this.b = jagVar;
        this.c = wvhVar;
    }

    public final void a(String str) {
        y.e("AmplitudeLoggerImpl", "Logging Amplitude mobile web ID");
        try {
            va0 va0Var = this.a;
            e33 e33Var = new e33();
            e33Var.N = "mw_device_id_join";
            eya eyaVar = new eya();
            eyaVar.b = str;
            Unit unit = Unit.a;
            va0.q(va0Var, e33Var, eyaVar, 4);
        } catch (Exception e) {
            y.b("AmplitudeLoggerImpl", "Error logging amplitude mobile web ID", e);
        }
    }

    public final void b(String str, Map map) {
        try {
            e33 e33Var = new e33();
            e33Var.N = str;
            LinkedHashMap linkedHashMap = new LinkedHashMap(rjk.a(map.size()));
            for (Object obj : map.entrySet()) {
                linkedHashMap.put(((Map.Entry) obj).getKey(), ((tc0) ((Map.Entry) obj).getValue()).a());
            }
            e33Var.O = new LinkedHashMap(linkedHashMap);
            va0.q(this.a, e33Var, null, 6);
        } catch (Exception e) {
            y.b("AmplitudeLoggerImpl", "Error attempting to logEvent to AmplitudeClient", e);
        }
    }
}
