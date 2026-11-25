package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class a4q {
    public final long a;
    public final String b;
    public final String c;
    public final y3q d;
    public final z3q e;

    public a4q(long j, String str, String str2, y3q y3qVar, z3q z3qVar) {
        str.getClass();
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = y3qVar;
        this.e = z3qVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a4q) {
            a4q a4qVar = (a4q) obj;
            if (this.a == a4qVar.a && Intrinsics.f(this.b, a4qVar.b) && this.c.equals(a4qVar.c) && Intrinsics.f(this.d, a4qVar.d) && Intrinsics.f(this.e, a4qVar.e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iA = fbu.a(fbu.a(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c);
        y3q y3qVar = this.d;
        int iHashCode = (iA + (y3qVar == null ? 0 : y3qVar.hashCode())) * 31;
        z3q z3qVar = this.e;
        return iHashCode + (z3qVar != null ? Long.hashCode(z3qVar.a) : 0);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("PetProfile(petCanonicalId=", x3q.a(this.a), ", name=", this.b, ", type=");
        sbW.append(this.c);
        sbW.append(", profilePhoto=");
        sbW.append(this.d);
        sbW.append(", taggedPetId=");
        sbW.append(this.e);
        sbW.append(")");
        return sbW.toString();
    }
}
