package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class st10 {
    public final byte a;
    public final boolean b;
    public final int c;
    public final String d;
    public final x73 e;
    public final boolean f;

    /* JADX WARN: Multi-variable type inference failed */
    public st10(int i, boolean z, int i2, String str, x73 x73Var, boolean z2) {
        str.getClass();
        this.a = i;
        this.b = z;
        this.c = i2;
        this.d = str;
        this.e = x73Var;
        this.f = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof st10)) {
            return false;
        }
        st10 st10Var = (st10) obj;
        return this.a == st10Var.a && this.b == st10Var.b && this.c == st10Var.c && Intrinsics.f(this.d, st10Var.d) && this.e.equals(st10Var.e) && this.f == st10Var.f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + ((this.e.hashCode() + fbu.a(d6e.a(this.c, jg3.b(Integer.hashCode(this.a) * 31, 31, this.b), 31), 31, this.d)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("UserDetailFollowButtonModel(groupVisibility=");
        sb.append((int) this.a);
        sb.append(", isLoading=");
        sb.append(this.b);
        sb.append(", animationResourceId=");
        jwo.n(this.c, ", buttonString=", this.d, ", clickHandler=", sb);
        sb.append(this.e);
        sb.append(", isClickable=");
        sb.append(this.f);
        sb.append(")");
        return sb.toString();
    }
}
