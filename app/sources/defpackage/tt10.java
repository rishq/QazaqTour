package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class tt10 {
    public final vt10 a;
    public final Integer b;

    public tt10(vt10 vt10Var, Integer num) {
        vt10Var.getClass();
        this.a = vt10Var;
        this.b = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tt10)) {
            return false;
        }
        tt10 tt10Var = (tt10) obj;
        return this.a == tt10Var.a && Intrinsics.f(this.b, tt10Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Integer num = this.b;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "UserDetailNavOption(type=" + this.a + ", stats=" + this.b + ")";
    }
}
