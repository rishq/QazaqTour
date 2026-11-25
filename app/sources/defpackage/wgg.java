package defpackage;

import ch.qos.logback.core.CoreConstants;
import com.mapbox.bindgen.Value;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class wgg {
    public final HashMap a = new HashMap();

    public final void a(String str, Value value) {
        value.getClass();
        HashMap map = this.a;
        if (map.containsKey(str)) {
            k530.l(d6e.B("Config name [", str, "] already set"));
        } else {
            map.put(str, value);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof wgg) && this.a.equals(((wgg) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ImportConfigs(configs=" + this.a + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
