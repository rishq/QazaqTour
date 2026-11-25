package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class wya {
    public static final vya Companion = new vya();
    public final long a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;

    public /* synthetic */ wya(int i, long j, String str, String str2, String str3, String str4) {
        if (1 != (i & 1)) {
            waj.j0(i, 1, uya.a.getDescriptor());
            throw null;
        }
        this.a = j;
        if ((i & 2) == 0) {
            this.b = null;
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
            this.d = str3;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str4;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wya)) {
            return false;
        }
        wya wyaVar = (wya) obj;
        return this.a == wyaVar.a && Intrinsics.f(this.b, wyaVar.b) && Intrinsics.f(this.c, wyaVar.c) && Intrinsics.f(this.d, wyaVar.d) && Intrinsics.f(this.e, wyaVar.e);
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.e;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.a, "EventUserApiModel(id=", ", firstName=", this.b);
        rr4.B(sbS, ", lastName=", this.c, ", slug=", this.d);
        return u.q(sbS, ", uuid=", this.e, ")");
    }
}
