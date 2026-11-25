package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class m2s {
    public final long a;
    public final float b;

    public m2s(long j, float f) {
        this.a = j;
        this.b = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof m2s) {
            m2s m2sVar = (m2s) obj;
            long j = m2sVar.a;
            int i = fuu.a;
            if (this.a == j && Float.compare(this.b, m2sVar.b) == 0) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = fuu.a;
        return Float.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "ScaleMetadata(initialScale=" + fuu.d(this.a) + ", userZoom=" + this.b + ")";
    }
}
