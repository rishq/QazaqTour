package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class bj10 {
    public static final aj10 Companion = new aj10();
    public final String a;
    public final String b;
    public final k9h c;
    public final x8v d;

    public /* synthetic */ bj10(int i, String str, String str2, k9h k9hVar, x8v x8vVar) {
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
            this.c = k9hVar;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = x8vVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bj10)) {
            return false;
        }
        bj10 bj10Var = (bj10) obj;
        return Intrinsics.f(this.a, bj10Var.a) && Intrinsics.f(this.b, bj10Var.b) && Intrinsics.f(this.c, bj10Var.c) && Intrinsics.f(this.d, bj10Var.d);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        k9h k9hVar = this.c;
        int iHashCode3 = (iHashCode2 + (k9hVar == null ? 0 : k9hVar.hashCode())) * 31;
        x8v x8vVar = this.d;
        return iHashCode3 + (x8vVar != null ? x8vVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("UpsellBannerContentDto(title=", this.a, ", subtitle=", this.b, ", clickAction=");
        sbW.append(this.c);
        sbW.append(", eventProperties=");
        sbW.append(this.d);
        sbW.append(")");
        return sbW.toString();
    }
}
