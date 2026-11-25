package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class k17 implements l17 {
    public final long a;
    public final x8g b;

    public k17(long j, x8g x8gVar) {
        this.a = j;
        this.b = x8gVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k17)) {
            return false;
        }
        k17 k17Var = (k17) obj;
        return this.a == k17Var.a && this.b.equals(k17Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "Remote(poiRemoteId=" + this.a + ", fallbackIconSource=" + this.b + ")";
    }
}
