package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mue implements oue {
    public final String b;
    public final String c;
    public final ir7 d;

    public mue(String str, String str2, ir7 ir7Var) {
        ir7Var.getClass();
        this.b = str;
        this.c = str2;
        this.d = ir7Var;
    }

    @Override // defpackage.oue
    public final ir7 a() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mue)) {
            return false;
        }
        mue mueVar = (mue) obj;
        return Intrinsics.f(this.b, mueVar.b) && Intrinsics.f(this.c, mueVar.c) && this.d == mueVar.d;
    }

    public final int hashCode() {
        String str = this.b;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.c;
        return this.d.hashCode() + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("RouteError(message=", this.b, ", iconCode=", this.c, ", errorType=");
        sbW.append(this.d);
        sbW.append(")");
        return sbW.toString();
    }
}
