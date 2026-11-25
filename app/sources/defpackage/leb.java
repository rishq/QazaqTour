package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class leb {
    public final String a;
    public final cpy b;
    public final Integer c;
    public final Integer d;
    public final boolean e;

    public leb(String str, cpy cpyVar, Integer num, Integer num2, int i) {
        num = (i & 4) != 0 ? null : num;
        num2 = (i & 8) != 0 ? null : num2;
        str.getClass();
        this.a = str;
        this.b = cpyVar;
        this.c = num;
        this.d = num2;
        this.e = true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof leb)) {
            return false;
        }
        leb lebVar = (leb) obj;
        return odg.m582equalsimpl0(this.a, lebVar.a) && this.b.equals(lebVar.b) && Intrinsics.f(this.c, lebVar.c) && Intrinsics.f(this.d, lebVar.d) && this.e == lebVar.e;
    }

    public final int hashCode() {
        int iB = rr4.b(this.b, odg.m583hashCodeimpl(this.a) * 31, 31);
        Integer num = this.c;
        int iHashCode = (iB + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.d;
        return Boolean.hashCode(this.e) + ((iHashCode + (num2 != null ? num2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        String strM585toStringimpl = odg.m585toStringimpl(this.a);
        StringBuilder sb = new StringBuilder("Image(url=");
        sb.append(strM585toStringimpl);
        sb.append(", contentDescription=");
        sb.append(this.b);
        sb.append(", fallbackResource=");
        sh5.x(sb, this.c, ", errorResource=", this.d, ", clickable=");
        return u.m(")", sb, this.e);
    }
}
