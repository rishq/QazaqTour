package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zff {
    public final long a;
    public final String b;
    public final String c;
    public final String d;
    public final double e;
    public final String f;
    public final tfg g;

    public zff(long j, String str, String str2, String str3, double d, String str4, tfg tfgVar) {
        d6e.y(str, str2, str4);
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = d;
        this.f = str4;
        this.g = tfgVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zff)) {
            return false;
        }
        zff zffVar = (zff) obj;
        return this.a == zffVar.a && Intrinsics.f(this.b, zffVar.b) && Intrinsics.f(this.c, zffVar.c) && this.d.equals(zffVar.d) && Double.compare(this.e, zffVar.e) == 0 && Intrinsics.f(this.f, zffVar.f) && this.g.equals(zffVar.g);
    }

    public final int hashCode() {
        return this.g.b.hashCode() + fbu.a(jg3.a(this.e, fbu.a(fbu.a(fbu.a(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31), 31, this.f);
    }

    public final String toString() {
        String strK = nw4.K(this.f);
        StringBuilder sbS = rr4.s(this.a, "ParkViewState(id=", ", parkName=", this.b);
        rr4.B(sbS, ", stateName=", this.c, ", parkType=", this.d);
        jg3.o(sbS, ", popularity=", this.e, ", parkIconImageUrl=");
        sbS.append(strK);
        sbS.append(", guides=");
        sbS.append(this.g);
        sbS.append(")");
        return sbS.toString();
    }
}
