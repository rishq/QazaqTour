package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class qfo {
    public final String a;
    public final String b;
    public final String c;
    public final String d;

    public qfo(String str, String str2, String str3, String str4) {
        d6e.z(str, str2, str3, str4);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qfo)) {
            return false;
        }
        qfo qfoVar = (qfo) obj;
        return Intrinsics.f(this.a, qfoVar.a) && Intrinsics.f(this.b, qfoVar.b) && Intrinsics.f(this.c, qfoVar.c) && Intrinsics.f(this.d, qfoVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + fbu.a(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        return rr4.r(rr4.w("Param(name=", this.a, ", key=", this.b, ", icon="), d6e.B("IconName(value=", this.c, ")"), ", value=", this.d, ")");
    }
}
