package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class kkp implements qkp {
    public final String a;
    public final tfg b;
    public final boolean c;

    public kkp(String str, tfg tfgVar, boolean z) {
        str.getClass();
        tfgVar.getClass();
        this.a = str;
        this.b = tfgVar;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kkp)) {
            return false;
        }
        kkp kkpVar = (kkp) obj;
        return Intrinsics.f(this.a, kkpVar.a) && Intrinsics.f(this.b, kkpVar.b) && this.c == kkpVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + fbu.b(this.a.hashCode() * 31, 31, this.b.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PopularTrails(title=");
        sb.append(this.a);
        sb.append(", trailCards=");
        sb.append(this.b);
        sb.append(", isShowQazaqTourAvailable=");
        return u.m(")", sb, this.c);
    }
}
