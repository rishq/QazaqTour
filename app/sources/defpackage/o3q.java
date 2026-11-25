package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class o3q implements p3q {
    public final long a;
    public final String b;

    public o3q(long j, String str) {
        str.getClass();
        this.a = j;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o3q)) {
            return false;
        }
        o3q o3qVar = (o3q) obj;
        return this.a == o3qVar.a && Intrinsics.f(this.b, o3qVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.a, "RemovePet(petId=", ", name=", this.b);
        sbS.append(")");
        return sbS.toString();
    }
}
