package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class o4q {
    public final long a;
    public final String b;
    public final String c;
    public final z3q d;

    public o4q(long j, String str, String str2, z3q z3qVar) {
        str.getClass();
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = z3qVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o4q)) {
            return false;
        }
        o4q o4qVar = (o4q) obj;
        return this.a == o4qVar.a && Intrinsics.f(this.b, o4qVar.b) && this.c.equals(o4qVar.c) && Intrinsics.f(this.d, o4qVar.d);
    }

    public final int hashCode() {
        int iA = fbu.a(fbu.a(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c);
        z3q z3qVar = this.d;
        return iA + (z3qVar == null ? 0 : Long.hashCode(z3qVar.a));
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.a, "PetRowState(petId=", ", name=", this.b);
        sbS.append(", photoUrl=");
        sbS.append(this.c);
        sbS.append(", taggedPetId=");
        sbS.append(this.d);
        sbS.append(")");
        return sbS.toString();
    }
}
