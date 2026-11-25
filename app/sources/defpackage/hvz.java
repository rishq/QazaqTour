package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class hvz {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hvz) || !fp9.b(6.0f, 6.0f)) {
            return false;
        }
        x19 x19Var = x19.d;
        return true;
    }

    public final int hashCode() {
        return x19.d.hashCode() + (Float.hashCode(6.0f) * 31);
    }

    public final String toString() {
        return "LockedScrim(imageBlurRadius=" + fp9.c(6.0f) + ", color=" + x19.d + ")";
    }
}
