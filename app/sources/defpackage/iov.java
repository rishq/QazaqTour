package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class iov {
    public static final hov Companion = new hov();
    public static final xvh[] e = {null, null, null, myh.a(f2i.PUBLICATION, new mcu(24))};
    public final String a;
    public final String b;
    public final String c;
    public final kov d;

    public /* synthetic */ iov(int i, String str, String str2, String str3, kov kovVar) {
        if (15 != (i & 15)) {
            waj.j0(i, 15, gov.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = kovVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iov)) {
            return false;
        }
        iov iovVar = (iov) obj;
        return Intrinsics.f(this.a, iovVar.a) && Intrinsics.f(this.b, iovVar.b) && Intrinsics.f(this.c, iovVar.c) && this.d == iovVar.d;
    }

    public final int hashCode() {
        return this.d.hashCode() + fbu.a(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("Alert(message=", this.a, ", type=", this.b, ", iconCode=");
        sbW.append(this.c);
        sbW.append(", level=");
        sbW.append(this.d);
        sbW.append(")");
        return sbW.toString();
    }
}
