package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class k330 {
    public final String a;
    public final String b;
    public final boolean c;

    public k330(String str, String str2, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k330)) {
            return false;
        }
        k330 k330Var = (k330) obj;
        return this.a.equals(k330Var.a) && Intrinsics.f(this.b, k330Var.b) && this.c == k330Var.c;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return Boolean.hashCode(this.c) + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        return u.m(")", rr4.w("WildfireAlertDetail(alertId=", this.a, ", featureName=", this.b, ", isActive="), this.c);
    }
}
