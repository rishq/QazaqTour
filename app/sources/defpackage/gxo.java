package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class gxo implements rxo {
    public static final fxo Companion = new fxo();
    public final String a;
    public final String b;
    public final String c;
    public final azw d;
    public final String e;
    public final x8v f;

    public /* synthetic */ gxo(int i, String str, String str2, String str3, azw azwVar, String str4, x8v x8vVar) {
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
            this.c = str3;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = azwVar;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str4;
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
        if (!(obj instanceof gxo)) {
            return false;
        }
        gxo gxoVar = (gxo) obj;
        return Intrinsics.f(this.a, gxoVar.a) && Intrinsics.f(this.b, gxoVar.b) && Intrinsics.f(this.c, gxoVar.c) && Intrinsics.f(this.d, gxoVar.d) && Intrinsics.f(this.e, gxoVar.e) && Intrinsics.f(this.f, gxoVar.f);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        azw azwVar = this.d;
        int iHashCode4 = (iHashCode3 + (azwVar == null ? 0 : azwVar.hashCode())) * 31;
        String str4 = this.e;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        x8v x8vVar = this.f;
        return iHashCode5 + (x8vVar != null ? x8vVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("HeaderContent(title=", this.a, ", titleHtml=", this.b, ", paragraph=");
        sbW.append(this.c);
        sbW.append(", sponsoredCta=");
        sbW.append(this.d);
        sbW.append(", sectionId=");
        sbW.append(this.e);
        sbW.append(", eventProperties=");
        sbW.append(this.f);
        sbW.append(")");
        return sbW.toString();
    }
}
