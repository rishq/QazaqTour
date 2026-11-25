package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class e7s {
    public final long a;
    public final long b;
    public final boolean c;
    public final sgm d;
    public final f7s e;

    public e7s(long j, long j2, boolean z, sgm sgmVar, f7s f7sVar) {
        sgmVar.getClass();
        this.a = j;
        this.b = j2;
        this.c = z;
        this.d = sgmVar;
        this.e = f7sVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e7s)) {
            return false;
        }
        e7s e7sVar = (e7s) obj;
        return this.a == e7sVar.a && this.b == e7sVar.b && this.c == e7sVar.c && this.d == e7sVar.d && Intrinsics.f(this.e, e7sVar.e);
    }

    public final int hashCode() {
        int iHashCode = (this.d.hashCode() + jg3.b(u.b(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c)) * 31;
        f7s f7sVar = this.e;
        return iHashCode + (f7sVar == null ? 0 : f7sVar.hashCode());
    }

    public final String toString() {
        StringBuilder sbP = fbu.p(this.a, "RecorderContentRequest(mapLocalId=", ", trailRemoteId=");
        sbP.append(this.b);
        sbP.append(", autoStartRecording=");
        sbP.append(this.c);
        sbP.append(", mapLoadSource=");
        sbP.append(this.d);
        sbP.append(", trailSnapshot=");
        sbP.append(this.e);
        sbP.append(")");
        return sbP.toString();
    }
}
