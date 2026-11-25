package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ozl extends f0m {
    public final long b;

    public ozl(long j) {
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ozl) && wu9.d(this.b, ((ozl) obj).b);
    }

    public final int hashCode() {
        vu9 vu9Var = wu9.c;
        return Long.hashCode(this.b);
    }

    public final String toString() {
        return d6e.B("TickElapsedTime(displayTime=", wu9.r(this.b), ")");
    }
}
