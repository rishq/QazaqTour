package defpackage;

import java.util.Map;
import java.util.NavigableMap;
import java.util.SortedMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class u060 {
    public transient n060 b;
    public transient t4 c;
    public transient f4 d;

    public final Map a() {
        f4 r060Var;
        f4 f4Var = this.d;
        if (f4Var != null) {
            return f4Var;
        }
        c260 c260Var = (c260) this;
        Map map = c260Var.e;
        if (map instanceof NavigableMap) {
            r060Var = new o060(c260Var, (NavigableMap) map);
        } else {
            r060Var = map instanceof SortedMap ? new r060(c260Var, (SortedMap) map) : new f4(c260Var, map, (byte) 1);
        }
        this.d = r060Var;
        return r060Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof u060) {
            return a().equals(((u060) obj).a());
        }
        return false;
    }

    public final int hashCode() {
        return ((f4) a()).c.hashCode();
    }

    public final String toString() {
        return ((f4) a()).c.toString();
    }
}
