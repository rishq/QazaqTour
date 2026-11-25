package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class myl extends f0m {
    public final cm0 b;

    public myl(cm0 cm0Var) {
        cm0Var.getClass();
        this.b = cm0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof myl) && this.b == ((myl) obj).b;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "OnPreStart(navigatorControlsLocations=" + this.b + ")";
    }
}
