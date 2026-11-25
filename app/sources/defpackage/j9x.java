package defpackage;

import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class j9x {
    public final String a;
    public final xfg b;
    public final xfg c;
    public final xfg d;

    public j9x(String str, HashMap map, HashMap map2, HashMap map3) {
        this.a = str;
        this.b = xfg.b(map);
        this.c = xfg.b(map2);
        this.d = xfg.b(map3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j9x)) {
            return false;
        }
        j9x j9xVar = (j9x) obj;
        return Objects.equals(this.a, j9xVar.a) && this.b.equals(j9xVar.b) && this.c.equals(j9xVar.c) && this.d.equals(j9xVar.d);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c, this.d);
    }
}
