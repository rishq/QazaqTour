package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class xc extends cd {
    public final String a;
    public final String b;
    public final ngv c;

    public xc(String str, String str2, ngv ngvVar) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = ngvVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xc)) {
            return false;
        }
        xc xcVar = (xc) obj;
        return Intrinsics.f(this.a, xcVar.a) && Intrinsics.f(this.b, xcVar.b) && this.c.equals(xcVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + fbu.a(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("MyListsItem(name=", this.a, ", description=", this.b, ", listIdentifier=");
        sbW.append(this.c);
        sbW.append(")");
        return sbW.toString();
    }
}
