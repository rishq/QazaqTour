package defpackage;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class acv implements ccv {
    public final long a;
    public final String b;
    public final String c;
    public final String d;
    public final wbv e;
    public final tfg f;
    public final boolean g;

    public acv(long j, String str, String str2, String str3, wbv wbvVar, tfg tfgVar) {
        str3.getClass();
        wbvVar.getClass();
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = wbvVar;
        this.f = tfgVar;
        this.g = !StringsKt.T(str);
    }

    public static acv a(acv acvVar, String str, String str2, wbv wbvVar, int i) {
        long j = acvVar.a;
        if ((i & 2) != 0) {
            str = acvVar.b;
        }
        String str3 = str;
        String str4 = acvVar.c;
        if ((i & 8) != 0) {
            str2 = acvVar.d;
        }
        String str5 = str2;
        if ((i & 16) != 0) {
            wbvVar = acvVar.e;
        }
        wbv wbvVar2 = wbvVar;
        tfg tfgVar = acvVar.f;
        str5.getClass();
        wbvVar2.getClass();
        return new acv(j, str3, str4, str5, wbvVar2, tfgVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof acv)) {
            return false;
        }
        acv acvVar = (acv) obj;
        return q0u.b(this.a, acvVar.a) && this.b.equals(acvVar.b) && this.c.equals(acvVar.c) && Intrinsics.f(this.d, acvVar.d) && this.e == acvVar.e && this.f.equals(acvVar.f);
    }

    public final int hashCode() {
        return this.f.b.hashCode() + ((this.e.hashCode() + fbu.a(fbu.a(fbu.a(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("Edit(routeId=", q0u.c(this.a), ", name=", this.b, ", defaultName=");
        rr4.B(sbW, this.c, ", description=", this.d, ", selectedColor=");
        sbW.append(this.e);
        sbW.append(", availableColors=");
        sbW.append(this.f);
        sbW.append(")");
        return sbW.toString();
    }
}
