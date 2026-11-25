package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@lmv
public final class uwn extends ywn {
    public static final twn Companion = new twn();
    public final long b;
    public final long c;

    public /* synthetic */ uwn(long j, int i, long j2) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, swn.a.getDescriptor());
            throw null;
        }
        this.b = j;
        this.c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uwn)) {
            return false;
        }
        uwn uwnVar = (uwn) obj;
        return this.b == uwnVar.b && this.c == uwnVar.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + (Long.hashCode(this.b) * 31);
    }

    public final String toString() {
        return d6e.r(fbu.p(this.b, "ReportIssue(observationId=", ", suggestionId="), ")", this.c);
    }

    public uwn(long j, long j2) {
        this.b = j;
        this.c = j2;
    }
}
