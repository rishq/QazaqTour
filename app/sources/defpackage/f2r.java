package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class f2r {
    public final String a;
    public final long b;

    public f2r(String str, long j) {
        this.a = str;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f2r)) {
            return false;
        }
        f2r f2rVar = (f2r) obj;
        return this.a.equals(f2rVar.a) && wu9.d(this.b, f2rVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        vu9 vu9Var = wu9.c;
        return Long.hashCode(this.b) + iHashCode;
    }

    public final String toString() {
        return u.k("Valid(token=", this.a, ", validFor=", wu9.r(this.b), ")");
    }
}
