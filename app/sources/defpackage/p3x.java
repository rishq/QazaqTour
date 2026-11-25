package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class p3x implements te1 {
    public final te1 a;
    public final long b;

    public p3x(u2d u2dVar, long j) {
        this.a = u2dVar;
        this.b = j;
    }

    @Override // defpackage.te1
    public final wd20 a(o210 o210Var) {
        return new q3x(this.a.a(o210Var), this.b);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof p3x)) {
            return false;
        }
        p3x p3xVar = (p3x) obj;
        return p3xVar.b == this.b && Intrinsics.f(p3xVar.a, this.a);
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }
}
