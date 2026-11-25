package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class vyr implements wyr {
    public final String a;
    public final String b;
    public final String c;
    public final String d;

    public vyr(String str, String str2, String str3, String str4) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vyr)) {
            return false;
        }
        vyr vyrVar = (vyr) obj;
        return Intrinsics.f(this.a, vyrVar.a) && Intrinsics.f(this.b, vyrVar.b) && Intrinsics.f(this.c, vyrVar.c) && Intrinsics.f(this.d, vyrVar.d);
    }

    public final int hashCode() {
        int iA = fbu.a(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return rr4.r(rr4.w("Text(title=", this.a, ", description=", this.b, ", primaryButtonText="), this.c, ", secondaryButtonText=", this.d, ")");
    }

    public /* synthetic */ vyr(String str, String str2, String str3, int i) {
        this(str, str2, (String) null, (i & 8) != 0 ? null : str3);
    }
}
