package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zfz {
    public final long a;
    public final long b;
    public final long c;
    public final String d;

    public zfz(long j, long j2, long j3, String str) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zfz)) {
            return false;
        }
        zfz zfzVar = (zfz) obj;
        return this.a == zfzVar.a && this.b == zfzVar.b && this.c == zfzVar.c && Intrinsics.f(this.d, zfzVar.d);
    }

    public final int hashCode() {
        int iB = u.b(u.b(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c);
        String str = this.d;
        return iB + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sbP = fbu.p(this.a, "Params(trailId=", ", reviewLocalId=");
        sbP.append(this.b);
        u.B(this.c, ", reviewRemoteId=", ", reviewSourceName=", sbP);
        return u.p(sbP, this.d, ")");
    }
}
