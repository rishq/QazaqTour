package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vzl extends f0m {
    public final y44 b;

    public vzl(y44 y44Var) {
        y44Var.getClass();
        this.b = y44Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof vzl) && this.b == ((vzl) obj).b;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "UpdateMapCameraStateReducerType(cameraReducerType=" + this.b + ")";
    }
}
