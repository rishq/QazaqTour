package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class zof {
    public final int a;
    public final String b;
    public final String c;

    public zof(int i, String str, String str2) {
        str.getClass();
        this.a = i;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zof)) {
            return false;
        }
        zof zofVar = (zof) obj;
        return this.a == zofVar.a && Intrinsics.f(this.b, zofVar.b) && Intrinsics.f(this.c, zofVar.c);
    }

    public final int hashCode() {
        int iA = fbu.a(Integer.hashCode(this.a) * 31, 31, this.b);
        String str = this.c;
        return iA + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return u.p(yjx.m(this.a, "HeroImageUrl(index=", ", url=", this.b, ", cursor="), this.c, ")");
    }
}
