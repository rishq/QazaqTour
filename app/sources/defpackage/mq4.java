package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class mq4 implements rxo {
    public static final lq4 Companion = new lq4();
    public final bj10 a;
    public final bj10 b;
    public final bj10 c;
    public final bj10 d;
    public final String e;
    public final x8v f;

    public /* synthetic */ mq4(int i, bj10 bj10Var, bj10 bj10Var2, bj10 bj10Var3, bj10 bj10Var4, String str, x8v x8vVar) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = bj10Var;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = bj10Var2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = bj10Var3;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = bj10Var4;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str;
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
        if (!(obj instanceof mq4)) {
            return false;
        }
        mq4 mq4Var = (mq4) obj;
        return Intrinsics.f(this.a, mq4Var.a) && Intrinsics.f(this.b, mq4Var.b) && Intrinsics.f(this.c, mq4Var.c) && Intrinsics.f(this.d, mq4Var.d) && Intrinsics.f(this.e, mq4Var.e) && Intrinsics.f(this.f, mq4Var.f);
    }

    public final int hashCode() {
        bj10 bj10Var = this.a;
        int iHashCode = (bj10Var == null ? 0 : bj10Var.hashCode()) * 31;
        bj10 bj10Var2 = this.b;
        int iHashCode2 = (iHashCode + (bj10Var2 == null ? 0 : bj10Var2.hashCode())) * 31;
        bj10 bj10Var3 = this.c;
        int iHashCode3 = (iHashCode2 + (bj10Var3 == null ? 0 : bj10Var3.hashCode())) * 31;
        bj10 bj10Var4 = this.d;
        int iHashCode4 = (iHashCode3 + (bj10Var4 == null ? 0 : bj10Var4.hashCode())) * 31;
        String str = this.e;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        x8v x8vVar = this.f;
        return iHashCode5 + (x8vVar != null ? x8vVar.hashCode() : 0);
    }

    public final String toString() {
        return "ClientUpsellBannerSectionDto(standard=" + this.a + ", trialEligible=" + this.b + ", promo=" + this.c + ", promoFallback=" + this.d + ", sectionId=" + this.e + ", eventProperties=" + this.f + ")";
    }
}
