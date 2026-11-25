package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class vna {
    public static final una Companion = new una();
    public final long a;
    public final String b;
    public final String c;
    public final Integer d;
    public final String e;
    public final String f;
    public final long g;
    public final long h;
    public final boolean i;
    public final pna j;

    public /* synthetic */ vna(int i, long j, String str, String str2, Integer num, String str3, String str4, long j2, long j3, boolean z, pna pnaVar) {
        if (1 != (i & 1)) {
            waj.j0(i, 1, tna.a.getDescriptor());
            throw null;
        }
        this.a = j;
        if ((i & 2) == 0) {
            this.b = "";
        } else {
            this.b = str;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str2;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = num;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str3;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str4;
        }
        if ((i & 64) == 0) {
            this.g = 0L;
        } else {
            this.g = j2;
        }
        if ((i & 128) == 0) {
            this.h = 0L;
        } else {
            this.h = j3;
        }
        this.i = (i & 256) == 0 ? false : z;
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = pnaVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vna)) {
            return false;
        }
        vna vnaVar = (vna) obj;
        return this.a == vnaVar.a && Intrinsics.f(this.b, vnaVar.b) && Intrinsics.f(this.c, vnaVar.c) && Intrinsics.f(this.d, vnaVar.d) && Intrinsics.f(this.e, vnaVar.e) && Intrinsics.f(this.f, vnaVar.f) && this.g == vnaVar.g && this.h == vnaVar.h && this.i == vnaVar.i && Intrinsics.f(this.j, vnaVar.j);
    }

    public final int hashCode() {
        int iA = fbu.a(Long.hashCode(this.a) * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.d;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.e;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f;
        int iB = jg3.b(u.b(u.b((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.g), 31, this.h), 31, this.i);
        pna pnaVar = this.j;
        return iB + (pnaVar != null ? pnaVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.a, "UserList(id=", ", name=", this.b);
        sbS.append(", description=");
        sbS.append(this.c);
        sbS.append(", order=");
        sbS.append(this.d);
        rr4.B(sbS, ", type=", this.e, ", contentPrivacy=", this.f);
        u.B(this.g, ", ownerId=", ", userId=", sbS);
        sbS.append(this.h);
        sbS.append(", isCollaborative=");
        sbS.append(this.i);
        sbS.append(", metadata=");
        sbS.append(this.j);
        sbS.append(")");
        return sbS.toString();
    }
}
