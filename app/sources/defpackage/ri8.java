package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ri8 {
    public final qi8 a;
    public final String b;
    public final boolean c;

    public ri8(qi8 qi8Var, String str, boolean z) {
        str.getClass();
        this.a = qi8Var;
        this.b = str;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ri8)) {
            return false;
        }
        ri8 ri8Var = (ri8) obj;
        return this.a.equals(ri8Var.a) && Intrinsics.f(this.b, ri8Var.b) && this.c == ri8Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + fbu.a(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DeepLinkParameter(value=");
        sb.append(this.a);
        sb.append(", description=");
        sb.append(this.b);
        sb.append(", isOptional=");
        return u.m(")", sb, this.c);
    }
}
