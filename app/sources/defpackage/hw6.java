package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class hw6 {
    public final LinkedHashMap a = new LinkedHashMap();

    public Object a(gw6 gw6Var) {
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof hw6) {
            return this.a.equals(((hw6) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "CreationExtras(extras=" + this.a + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
