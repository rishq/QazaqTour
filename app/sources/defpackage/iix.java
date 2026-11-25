package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class iix implements rxo {
    public static final hix Companion = new hix();
    public static final xvh[] i = {null, null, null, null, myh.a(f2i.PUBLICATION, new qtw(22)), null, null, null};
    public final String a;
    public final tix b;
    public final tix c;
    public final tix d;
    public final List e;
    public final k9h f;
    public final String g;
    public final x8v h;

    public /* synthetic */ iix(int i2, String str, tix tixVar, tix tixVar2, tix tixVar3, List list, k9h k9hVar, String str2, x8v x8vVar) {
        if ((i2 & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = tixVar;
        }
        if ((i2 & 4) == 0) {
            this.c = null;
        } else {
            this.c = tixVar2;
        }
        if ((i2 & 8) == 0) {
            this.d = null;
        } else {
            this.d = tixVar3;
        }
        if ((i2 & 16) == 0) {
            this.e = null;
        } else {
            this.e = list;
        }
        if ((i2 & 32) == 0) {
            this.f = null;
        } else {
            this.f = k9hVar;
        }
        if ((i2 & 64) == 0) {
            this.g = null;
        } else {
            this.g = str2;
        }
        if ((i2 & 128) == 0) {
            this.h = null;
        } else {
            this.h = x8vVar;
        }
    }

    @Override // defpackage.rxo
    public final String a() {
        return this.g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iix)) {
            return false;
        }
        iix iixVar = (iix) obj;
        return Intrinsics.f(this.a, iixVar.a) && Intrinsics.f(this.b, iixVar.b) && Intrinsics.f(this.c, iixVar.c) && Intrinsics.f(this.d, iixVar.d) && Intrinsics.f(this.e, iixVar.e) && Intrinsics.f(this.f, iixVar.f) && Intrinsics.f(this.g, iixVar.g) && Intrinsics.f(this.h, iixVar.h);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        tix tixVar = this.b;
        int iHashCode2 = (iHashCode + (tixVar == null ? 0 : tixVar.hashCode())) * 31;
        tix tixVar2 = this.c;
        int iHashCode3 = (iHashCode2 + (tixVar2 == null ? 0 : tixVar2.hashCode())) * 31;
        tix tixVar3 = this.d;
        int iHashCode4 = (iHashCode3 + (tixVar3 == null ? 0 : tixVar3.hashCode())) * 31;
        List list = this.e;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        k9h k9hVar = this.f;
        int iHashCode6 = (iHashCode5 + (k9hVar == null ? 0 : k9hVar.hashCode())) * 31;
        String str2 = this.g;
        int iHashCode7 = (iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        x8v x8vVar = this.h;
        return iHashCode7 + (x8vVar != null ? x8vVar.hashCode() : 0);
    }

    public final String toString() {
        return "SubscriptionBenefitsCardSectionDto(subscriptionTier=" + this.a + ", fullPrice=" + this.b + ", trialEligible=" + this.c + ", promo=" + this.d + ", subscriptionFeatures=" + this.e + ", clickAction=" + this.f + ", sectionId=" + this.g + ", eventProperties=" + this.h + ")";
    }
}
