package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nj7 implements qj7 {
    public final long a;
    public final or20 b;

    public nj7(long j, or20 or20Var) {
        or20Var.getClass();
        this.a = j;
        this.b = or20Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nj7)) {
            return false;
        }
        nj7 nj7Var = (nj7) obj;
        return d50.b(this.a, nj7Var.a) && this.b == nj7Var.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "WaypointEditorScreen(waypointId=" + d50.c(this.a) + ", editorMode=" + this.b + ")";
    }
}
