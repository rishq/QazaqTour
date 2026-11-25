package defpackage;

import ch.qos.logback.core.CoreConstants;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class hc9 {
    public final String a;
    public final double b;
    public final Map c;

    public hc9(String str, double d, Map map) {
        this.a = str;
        this.b = d;
        this.c = map;
    }

    public final JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("event_name", this.a);
        jSONObject.put(RtspHeaders.Values.TIME, this.b);
        Map map = this.c;
        if (map != null) {
            JSONObject jSONObject2 = new JSONObject();
            for (Map.Entry entry : map.entrySet()) {
                jSONObject2.put((String) entry.getKey(), nat.U(entry.getValue()));
            }
            jSONObject.put("event_properties", jSONObject2);
        }
        return jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hc9)) {
            return false;
        }
        hc9 hc9Var = (hc9) obj;
        return this.a.equals(hc9Var.a) && Double.compare(this.b, hc9Var.b) == 0 && Intrinsics.f(this.c, hc9Var.c);
    }

    public final int hashCode() {
        int iA = jg3.a(this.b, this.a.hashCode() * 31, 31);
        Map map = this.c;
        return iA + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DiagnosticsEvent(eventName=");
        sb.append(this.a);
        sb.append(", time=");
        sb.append(this.b);
        sb.append(", eventProperties=");
        return fbu.m(sb, this.c, CoreConstants.RIGHT_PARENTHESIS_CHAR);
    }
}
