package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class x2o {
    public final String a;
    public final long b;
    public final long c;

    public x2o(String str, long j, long j2) {
        this.a = str;
        this.b = j;
        this.c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x2o)) {
            return false;
        }
        x2o x2oVar = (x2o) obj;
        return this.a.equals(x2oVar.a) && this.b == x2oVar.b && this.c == x2oVar.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + u.b(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return hza.c(this.c, ", sdkClockStartTime=", ")", u.t(this.b, "CallData(id=", this.a, ", clockOffset="));
    }
}
