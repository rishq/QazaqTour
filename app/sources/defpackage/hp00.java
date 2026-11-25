package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class hp00 implements gp00 {
    public final Object a;
    public final Object b;

    public hp00(Object obj, Object obj2) {
        this.a = obj;
        this.b = obj2;
    }

    @Override // defpackage.gp00
    public final Object a() {
        return this.b;
    }

    @Override // defpackage.gp00
    public final Object b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof gp00)) {
            return false;
        }
        gp00 gp00Var = (gp00) obj;
        return Intrinsics.f(this.a, gp00Var.b()) && Intrinsics.f(this.b, gp00Var.a());
    }

    public final int hashCode() {
        Object obj = this.a;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Object obj2 = this.b;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }
}
