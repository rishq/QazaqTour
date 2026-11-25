package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class rpz implements oqz {
    public final yg9 a;

    public rpz(yg9 yg9Var) {
        yg9Var.getClass();
        this.a = yg9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof rpz) && this.a == ((rpz) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "DrivingDirectionsClick(source=" + this.a + ")";
    }
}
