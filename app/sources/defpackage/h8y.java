package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class h8y {
    public final String a;
    public final boolean b;
    public final long c;
    public final String d;

    public h8y(String str, long j, String str2, boolean z) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = z;
        this.c = j;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h8y)) {
            return false;
        }
        h8y h8yVar = (h8y) obj;
        return Intrinsics.f(this.a, h8yVar.a) && this.b == h8yVar.b && this.c == h8yVar.c && Intrinsics.f(this.d, h8yVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + u.b(jg3.b(this.a.hashCode() * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sbR = sh5.r(this.b, "Avatar(displayName=", this.a, ", isPro=", ", userId=");
        jg3.j(this.c, ", profilePhotoUrl=", this.d, sbR);
        sbR.append(")");
        return sbR.toString();
    }
}
