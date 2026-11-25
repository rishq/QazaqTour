package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class o5u {
    public static final o5u i = new o5u(l5u.a, 0, new apy(""), false, "");
    public final n5u a;
    public final int b;
    public final cpy c;
    public final boolean d;
    public final String e;
    public final boolean f;
    public final boolean g;
    public final boolean h;

    public o5u(n5u n5uVar, int i2, cpy cpyVar, boolean z, String str) {
        n5uVar.getClass();
        this.a = n5uVar;
        this.b = i2;
        this.c = cpyVar;
        this.d = z;
        this.e = str;
        this.f = i2 > n5uVar.b();
        this.g = i2 < 50;
        if (n5uVar.equals(k5u.a) || n5uVar.equals(l5u.a) || n5uVar.equals(m5u.a)) {
            this.h = !z;
        } else {
            k530.a();
            throw null;
        }
    }

    public static o5u a(o5u o5uVar, n5u n5uVar, int i2, boolean z, String str, int i3) {
        if ((i3 & 1) != 0) {
            n5uVar = o5uVar.a;
        }
        n5u n5uVar2 = n5uVar;
        if ((i3 & 2) != 0) {
            i2 = o5uVar.b;
        }
        int i4 = i2;
        cpy cpyVar = o5uVar.c;
        if ((i3 & 8) != 0) {
            z = o5uVar.d;
        }
        boolean z2 = z;
        if ((i3 & 16) != 0) {
            str = o5uVar.e;
        }
        n5uVar2.getClass();
        return new o5u(n5uVar2, i4, cpyVar, z2, str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o5u)) {
            return false;
        }
        o5u o5uVar = (o5u) obj;
        return Intrinsics.f(this.a, o5uVar.a) && this.b == o5uVar.b && this.c.equals(o5uVar.c) && this.d == o5uVar.d && this.e.equals(o5uVar.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + jg3.b(rr4.b(this.c, d6e.a(this.b, this.a.hashCode() * 31, 31), 31), 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RouteSplitDrawerViewState(splitMethodType=");
        sb.append(this.a);
        sb.append(", segmentCount=");
        sb.append(this.b);
        sb.append(", perSegmentDistance=");
        sb.append(this.c);
        sb.append(", isLoadingSegments=");
        sb.append(this.d);
        sb.append(", prompt=");
        return u.p(sb, this.e, ")");
    }
}
