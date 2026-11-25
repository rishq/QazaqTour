package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class azt {
    public final long a;
    public final p17 b;

    public azt(long j, p17 p17Var) {
        this.a = j;
        this.b = p17Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof azt)) {
            return false;
        }
        azt aztVar = (azt) obj;
        return r30.b(this.a, aztVar.a) && this.b.equals(aztVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "RouteDirections(canonicalMapId=" + r30.c(this.a) + ", cues=" + this.b + ")";
    }
}
