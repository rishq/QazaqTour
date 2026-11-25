package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class u1o {
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public u1o(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
        this.c = z && z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u1o)) {
            return false;
        }
        u1o u1oVar = (u1o) obj;
        return this.a == u1oVar.a && this.b == u1oVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return yjx.k("OfflineRetryState(canRefresh=", this.a, ", isForcedOffline=", this.b, ")");
    }
}
