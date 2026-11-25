package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zaj implements dbj {
    public final long a;
    public final uaj b = uaj.HighAccuracy;

    public zaj(long j) {
        this.a = j;
    }

    @Override // defpackage.dbj
    public final long a() {
        return this.a;
    }

    @Override // defpackage.dbj
    public final Long b() {
        return null;
    }

    @Override // defpackage.dbj
    public final long c() {
        return 1000L;
    }

    @Override // defpackage.dbj
    public final uaj d() {
        return this.b;
    }

    @Override // defpackage.dbj
    public final float e() {
        return 0.0f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zaj) && this.a == ((zaj) obj).a;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return d6e.j(this.a, "HighAccuracyDeferred(maxUpdateDelayMillis=", ")");
    }
}
