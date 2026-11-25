package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class sx00 {
    public static final rx00 Companion = new rx00();
    public final String a;
    public final String b;
    public final String c;

    public /* synthetic */ sx00(String str, int i, String str2, String str3) {
        if (5 != (i & 5)) {
            waj.j0(i, 5, qx00.a.getDescriptor());
            throw null;
        }
        this.a = str;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sx00)) {
            return false;
        }
        sx00 sx00Var = (sx00) obj;
        return Intrinsics.f(this.a, sx00Var.a) && Intrinsics.f(this.b, sx00Var.b) && Intrinsics.f(this.c, sx00Var.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return this.c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        return u.p(rr4.w("Itinerary(taskId=", this.a, ", tripName=", this.b, ", createdAt="), this.c, ")");
    }
}
