package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class buy {
    public final long a;
    public final boolean b;

    public buy(long j, boolean z) {
        this.a = j;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof buy)) {
            return false;
        }
        buy buyVar = (buy) obj;
        return wu9.d(this.a, buyVar.a) && this.b == buyVar.b;
    }

    public final int hashCode() {
        vu9 vu9Var = wu9.c;
        return Boolean.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "TimeDimension(step=" + wu9.r(this.a) + ", isScrubbable=" + this.b + ")";
    }
}
