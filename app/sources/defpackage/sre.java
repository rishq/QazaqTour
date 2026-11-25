package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class sre {
    public final qn0 a;
    public final String b;

    public sre(qn0 qn0Var, String str) {
        qn0Var.getClass();
        this.a = qn0Var;
        this.b = str;
    }

    public final qn0 a() {
        return this.a;
    }

    public final String b() {
        return this.b;
    }

    public final qn0 c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sre)) {
            return false;
        }
        sre sreVar = (sre) obj;
        return this.a == sreVar.a && Intrinsics.f(this.b, sreVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "NetworkInfo(type=" + this.a + ", subtype=" + this.b + ")";
    }
}
