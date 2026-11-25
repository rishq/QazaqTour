package defpackage;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class wa60 {
    public static final wa60 b = new wa60(Collections.unmodifiableMap(new HashMap()));
    public final Map a;

    public /* synthetic */ wa60(Map map) {
        this.a = map;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof wa60) {
            return this.a.equals(((wa60) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a.toString();
    }
}
