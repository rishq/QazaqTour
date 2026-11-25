package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mw00 implements ow00 {
    public final String a;
    public final String b;

    public mw00(String str, String str2) {
        str.getClass();
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mw00)) {
            return false;
        }
        mw00 mw00Var = (mw00) obj;
        return Intrinsics.f(this.a, mw00Var.a) && Intrinsics.f(this.b, mw00Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return u.k("ShareItinerary(taskId=", this.a, ", tripName=", this.b, ")");
    }
}
