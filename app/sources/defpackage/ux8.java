package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ux8 {
    public final String a;
    public final String b;
    public final boolean c;
    public final p6c d;
    public final p6c e;

    public ux8(String str, String str2, boolean z, p6c p6cVar, p6c p6cVar2) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = p6cVar;
        this.e = p6cVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ux8) {
            ux8 ux8Var = (ux8) obj;
            return Intrinsics.f(this.a, ux8Var.a) && Intrinsics.f(this.b, ux8Var.b) && this.c == ux8Var.c && this.d == ux8Var.d && this.e == ux8Var.e;
        }
        return false;
    }

    public final int hashCode() {
        return this.e.hashCode() + ((this.d.hashCode() + jg3.b(jg3.b(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, false)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("ItemData(key=", this.a, ", name=", this.b, ", isSelected=");
        sbW.append(this.c);
        sbW.append(", isLoading=false, onClickOn=");
        sbW.append(this.d);
        sbW.append(", onClickOff=");
        sbW.append(this.e);
        sbW.append(")");
        return sbW.toString();
    }
}
