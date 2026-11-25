package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class xwo implements rxo {
    public static final wwo Companion = new wwo();
    public static final xvh[] g = {null, null, myh.a(f2i.PUBLICATION, new vpo(6)), null, null, null};
    public final String a;
    public final String b;
    public final i2p c;
    public final eq3 d;
    public final String e;
    public final x8v f;

    public /* synthetic */ xwo(int i, String str, String str2, i2p i2pVar, eq3 eq3Var, String str3, x8v x8vVar) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = i2pVar;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = eq3Var;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str3;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = x8vVar;
        }
    }

    @Override // defpackage.rxo
    public final String a() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xwo)) {
            return false;
        }
        xwo xwoVar = (xwo) obj;
        return Intrinsics.f(this.a, xwoVar.a) && Intrinsics.f(this.b, xwoVar.b) && this.c == xwoVar.c && Intrinsics.f(this.d, xwoVar.d) && Intrinsics.f(this.e, xwoVar.e) && Intrinsics.f(this.f, xwoVar.f);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        i2p i2pVar = this.c;
        int iHashCode3 = (iHashCode2 + (i2pVar == null ? 0 : i2pVar.hashCode())) * 31;
        eq3 eq3Var = this.d;
        int iHashCode4 = (iHashCode3 + (eq3Var == null ? 0 : eq3Var.hashCode())) * 31;
        String str3 = this.e;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        x8v x8vVar = this.f;
        return iHashCode5 + (x8vVar != null ? x8vVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("Content(title=", this.a, ", paragraph=", this.b, ", paragraphColor=");
        sbW.append(this.c);
        sbW.append(", button=");
        sbW.append(this.d);
        sbW.append(", sectionId=");
        sbW.append(this.e);
        sbW.append(", eventProperties=");
        sbW.append(this.f);
        sbW.append(")");
        return sbW.toString();
    }
}
