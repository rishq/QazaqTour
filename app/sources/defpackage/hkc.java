package defpackage;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class hkc implements ikc {
    public final long a;
    public final String b;
    public final String c;
    public final fkc d;
    public final String e;
    public final Function0 f;

    public hkc(long j, String str, String str2, fkc fkcVar, String str3, Function0 function0) {
        d6e.y(str, str2, str3);
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = fkcVar;
        this.e = str3;
        this.f = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hkc)) {
            return false;
        }
        hkc hkcVar = (hkc) obj;
        return this.a == hkcVar.a && Intrinsics.f(this.b, hkcVar.b) && Intrinsics.f(this.c, hkcVar.c) && this.d.equals(hkcVar.d) && Intrinsics.f(this.e, hkcVar.e) && this.f.equals(hkcVar.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + fbu.a((this.d.hashCode() + fbu.a(fbu.a(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c)) * 31, 31, this.e);
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.a, "Ready(id=", ", title=", this.b);
        sbS.append(", subtitle=");
        sbS.append(this.c);
        sbS.append(", button=");
        sbS.append(this.d);
        sbS.append(", promptMessage=");
        sbS.append(this.e);
        sbS.append(", onPrimaryButtonClick=");
        sbS.append(this.f);
        sbS.append(")");
        return sbS.toString();
    }
}
