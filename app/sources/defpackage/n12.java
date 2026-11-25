package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class n12 implements p12 {
    public final String a;
    public final List b;
    public final m22 c;
    public final int d;

    public n12(String str, List list, m22 m22Var, int i) {
        str.getClass();
        list.getClass();
        this.a = str;
        this.b = list;
        this.c = m22Var;
        this.d = i;
    }

    @Override // defpackage.p12
    public final List a() {
        return this.b;
    }

    @Override // defpackage.p12
    public final m22 d() {
        return this.c;
    }

    @Override // defpackage.p12
    public final int e() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n12)) {
            return false;
        }
        n12 n12Var = (n12) obj;
        return Intrinsics.f(this.a, n12Var.a) && Intrinsics.f(this.b, n12Var.b) && this.c.equals(n12Var.c) && this.d == n12Var.d;
    }

    @Override // defpackage.p12
    public final String getName() {
        return this.a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + ((this.c.hashCode() + fbu.b(this.a.hashCode() * 31, 31, this.b)) * 31);
    }

    public final String toString() {
        return "Impl(name=" + this.a + ", trailIds=" + this.b + ", areaToDownload=" + this.c + ", attempts=" + this.d + ")";
    }
}
