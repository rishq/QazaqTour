package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class e8d implements l7d, x9d {
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    public e8d(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e8d) && this.a == ((e8d) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return d6e.B("UpdateMapConfigurationTargetFps(targetFps=", nek.a(this.a), ")");
    }
}
