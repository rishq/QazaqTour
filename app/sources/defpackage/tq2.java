package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class tq2 {
    public final List a;

    public tq2(List list) {
        if (list != null) {
            this.a = list;
        } else {
            k530.j("Null entries");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof tq2) {
            return this.a.equals(((tq2) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return u.l("}", new StringBuilder("ArrayBasedTraceState{entries="), this.a);
    }
}
