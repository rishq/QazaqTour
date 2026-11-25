package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class exn implements gxn {
    public final long a;
    public final String b;
    public final boolean c;

    public exn(long j, String str, boolean z) {
        this.a = j;
        this.b = str;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof exn)) {
            return false;
        }
        exn exnVar = (exn) obj;
        return this.a == exnVar.a && this.b.equals(exnVar.b) && this.c == exnVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + fbu.a(Long.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        return coi.m(rr4.s(this.a, "NavigateToResults(observationLocalId=", ", imageFilePath=", this.b), ", isLocalOnly=", this.c, ")");
    }
}
