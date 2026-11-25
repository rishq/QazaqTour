package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class k20 {
    public static final j20 Companion = new j20();
    public final long a;

    public /* synthetic */ k20(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof k20) {
            return this.a == ((k20) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return d6e.j(this.a, "Price(priceInMicros=", ")");
    }
}
