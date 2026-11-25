package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class lkv implements nkv {
    public final long a;

    public lkv(long j) {
        this.a = j;
    }

    @Override // defpackage.nkv
    public final long a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof lkv) && r30.b(this.a, ((lkv) obj).a);
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return d6e.B("CustomRoute(mapId=", r30.c(this.a), ")");
    }
}
