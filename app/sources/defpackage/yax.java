package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class yax implements zax {
    public final long a;

    public yax(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yax)) {
            return false;
        }
        long j = ((yax) obj).a;
        int i = xty.b;
        return wu9.d(this.a, j);
    }

    public final int hashCode() {
        int i = xty.b;
        vu9 vu9Var = wu9.c;
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return d6e.B("Success(expirationTime=", xty.b(this.a), ")");
    }
}
