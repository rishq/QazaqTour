package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class je8 {
    public final cpy a;
    public final x8g b;
    public final boolean c;

    public je8(cpy cpyVar, x8g x8gVar, boolean z) {
        cpyVar.getClass();
        this.a = cpyVar;
        this.b = x8gVar;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof je8)) {
            return false;
        }
        je8 je8Var = (je8) obj;
        return Intrinsics.f(this.a, je8Var.a) && Intrinsics.f(this.b, je8Var.b) && this.c == je8Var.c;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        x8g x8gVar = this.b;
        return Boolean.hashCode(this.c) + ((iHashCode + (x8gVar == null ? 0 : x8gVar.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Day(text=");
        sb.append(this.a);
        sb.append(", weatherIcon=");
        sb.append(this.b);
        sb.append(", isPaywalled=");
        return u.m(")", sb, this.c);
    }
}
