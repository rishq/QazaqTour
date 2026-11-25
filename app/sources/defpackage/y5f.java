package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class y5f {
    public final List a;
    public final x5f b;

    public y5f(List list, x5f x5fVar) {
        x5fVar.getClass();
        this.a = list;
        this.b = x5fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y5f)) {
            return false;
        }
        y5f y5fVar = (y5f) obj;
        return this.a.equals(y5fVar.a) && this.b == y5fVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "GridMenuLayout(tabs=" + this.a + ", initialTabKind=" + this.b + ")";
    }
}
