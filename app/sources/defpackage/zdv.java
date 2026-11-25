package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zdv {
    public final String a;
    public final String b;
    public final boolean c;
    public final int d;

    public zdv(String str, String str2, boolean z, int i) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = i;
    }

    public static zdv a(zdv zdvVar, boolean z) {
        String str = zdvVar.a;
        String str2 = zdvVar.b;
        int i = zdvVar.d;
        str.getClass();
        str2.getClass();
        return new zdv(str, str2, z, i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zdv)) {
            return false;
        }
        zdv zdvVar = (zdv) obj;
        return Intrinsics.f(this.a, zdvVar.a) && Intrinsics.f(this.b, zdvVar.b) && this.c == zdvVar.c && this.d == zdvVar.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + jg3.b(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("SelectableActivity(name=", this.a, ", uid=", this.b, ", selected=");
        sbW.append(this.c);
        sbW.append(", drawableRes=");
        sbW.append(this.d);
        sbW.append(")");
        return sbW.toString();
    }
}
