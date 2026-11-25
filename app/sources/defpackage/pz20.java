package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class pz20 {
    public final String a;
    public final mz20 b;

    public pz20(String str, mz20 mz20Var) {
        str.getClass();
        this.a = str;
        this.b = mz20Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pz20)) {
            return false;
        }
        pz20 pz20Var = (pz20) obj;
        return Intrinsics.f(this.a, pz20Var.a) && this.b.equals(pz20Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Precipitation(day=" + this.a + ", description=" + this.b + ")";
    }
}
