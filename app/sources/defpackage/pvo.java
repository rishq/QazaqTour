package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class pvo implements svo {
    public final nix a;
    public final np4 b;
    public final String c;
    public final u8v d;

    public pvo(nix nixVar, np4 np4Var, String str, u8v u8vVar) {
        this.a = nixVar;
        this.b = np4Var;
        this.c = str;
        this.d = u8vVar;
    }

    @Override // defpackage.svo
    public final u8v b() {
        return this.d;
    }

    @Override // defpackage.svo
    public final String c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pvo)) {
            return false;
        }
        pvo pvoVar = (pvo) obj;
        return this.a.equals(pvoVar.a) && this.b.equals(pvoVar.b) && this.c.equals(pvoVar.c) && Intrinsics.f(this.d, pvoVar.d);
    }

    public final int hashCode() {
        int iA = fbu.a((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c);
        u8v u8vVar = this.d;
        return iA + (u8vVar == null ? 0 : u8vVar.hashCode());
    }

    public final String toString() {
        return "SubscriptionBenefitsCard(card=" + this.a + ", clickAction=" + this.b + ", sectionId=" + a9v.a(this.c) + ", eventProperties=" + this.d + ")";
    }
}
