package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xqz implements erz {
    public final int a;
    public final String b;
    public final Long c;

    public xqz(int i, Long l, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
        this.c = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xqz)) {
            return false;
        }
        xqz xqzVar = (xqz) obj;
        return this.a == xqzVar.a && Intrinsics.f(this.b, xqzVar.b) && Intrinsics.f(this.c, xqzVar.c);
    }

    public final int hashCode() {
        int iA = fbu.a(Integer.hashCode(this.a) * 31, 31, this.b);
        Long l = this.c;
        return iA + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        return h18.m(yjx.m(this.a, "OnGuideClick(index=", ", slug=", this.b, ", guideId="), this.c, ")");
    }
}
