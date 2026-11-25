package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class z7d implements l7d, www {
    public final kl0 a;

    public z7d(kl0 kl0Var) {
        kl0Var.getClass();
        this.a = kl0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof z7d) && this.a == ((z7d) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ShowMapOptions(mapLocation=" + this.a + ")";
    }
}
