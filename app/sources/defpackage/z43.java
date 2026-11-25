package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class z43 extends a53 {
    public final String d;
    public final x43 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z43(String str, x43 x43Var) {
        super(str, x43Var);
        str.getClass();
        this.d = str;
        this.e = x43Var;
    }

    @Override // defpackage.a53, defpackage.ptp
    public final fsp a() {
        return this.e;
    }

    @Override // defpackage.a53
    /* JADX INFO: renamed from: b */
    public final x43 a() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z43)) {
            return false;
        }
        z43 z43Var = (z43) obj;
        return Intrinsics.f(this.d, z43Var.d) && this.e.equals(z43Var.e);
    }

    @Override // defpackage.a53, defpackage.cd20
    public final String getKey() {
        return this.d;
    }

    public final int hashCode() {
        return this.e.hashCode() + (this.d.hashCode() * 31);
    }

    public final String toString() {
        return "Remote(key=" + this.d + ", payload=" + this.e + ")";
    }
}
