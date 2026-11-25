package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class wpm implements vpm {
    public final String a;
    public final String b;
    public final String c;
    public final String d;

    public wpm(String str, String str2, String str3, String str4) {
        d6e.y(str, str3, str4);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
    }

    @Override // defpackage.vpm
    public final cpy a(rk5 rk5Var) {
        wce wceVar = (wce) rk5Var;
        wceVar.F0(59926445);
        apy apyVarF = dpy.f(this.a);
        wceVar.w(false);
        return apyVarF;
    }

    @Override // defpackage.vpm
    public final apy b(rk5 rk5Var) {
        wce wceVar = (wce) rk5Var;
        wceVar.F0(2061692611);
        apy apyVarF = dpy.f(this.d);
        wceVar.w(false);
        return apyVarF;
    }

    @Override // defpackage.vpm
    public final String c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wpm)) {
            return false;
        }
        wpm wpmVar = (wpm) obj;
        return Intrinsics.f(this.a, wpmVar.a) && Intrinsics.f(this.b, wpmVar.b) && Intrinsics.f(this.c, wpmVar.c) && Intrinsics.f(this.d, wpmVar.d);
    }

    @Override // defpackage.vpm
    public final String getLabel() {
        return this.c;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return this.d.hashCode() + fbu.a((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.c);
    }

    public final String toString() {
        return rr4.r(rr4.w("NavigatorStatString(statText=", this.a, ", unitText=", this.b, ", label="), this.c, ", contentDescription=", this.d, ")");
    }
}
