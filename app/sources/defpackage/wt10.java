package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wt10 implements yt10 {
    public final wq10 a;
    public final int b;
    public final int c;

    public wt10(wq10 wq10Var, int i, int i2) {
        wq10Var.getClass();
        this.a = wq10Var;
        this.b = i;
        this.c = i2;
    }

    @Override // defpackage.yt10
    public final int a() {
        return this.b;
    }

    @Override // defpackage.yt10
    public final int b() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wt10)) {
            return false;
        }
        wt10 wt10Var = (wt10) obj;
        return Intrinsics.f(this.a, wt10Var.a) && this.b == wt10Var.b && this.c == wt10Var.c;
    }

    @Override // defpackage.yt10
    public final wq10 getUser() {
        return this.a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + d6e.a(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FirstParty(user=");
        sb.append(this.a);
        sb.append(", reviewCount=");
        sb.append(this.b);
        sb.append(", photoCount=");
        return d6e.q(sb, ")", this.c);
    }
}
