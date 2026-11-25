package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class vuo extends xuo {
    public final nnx a;
    public final uuo b;
    public final uuo c;
    public final uuo d;
    public final List e;
    public final np4 f;
    public final String g;
    public final u8v h;

    public vuo(nnx nnxVar, uuo uuoVar, uuo uuoVar2, uuo uuoVar3, List list, np4 np4Var, String str, u8v u8vVar) {
        uuoVar.getClass();
        uuoVar2.getClass();
        uuoVar3.getClass();
        this.a = nnxVar;
        this.b = uuoVar;
        this.c = uuoVar2;
        this.d = uuoVar3;
        this.e = list;
        this.f = np4Var;
        this.g = str;
        this.h = u8vVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vuo)) {
            return false;
        }
        vuo vuoVar = (vuo) obj;
        return this.a.equals(vuoVar.a) && Intrinsics.f(this.b, vuoVar.b) && Intrinsics.f(this.c, vuoVar.c) && Intrinsics.f(this.d, vuoVar.d) && this.e.equals(vuoVar.e) && this.f.equals(vuoVar.f) && this.g.equals(vuoVar.g) && Intrinsics.f(this.h, vuoVar.h);
    }

    public final int hashCode() {
        int iA = fbu.a((this.f.hashCode() + fbu.b((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31, 31, this.e)) * 31, 31, this.g);
        u8v u8vVar = this.h;
        return iA + (u8vVar == null ? 0 : u8vVar.hashCode());
    }

    public final String toString() {
        return "SubscriptionBenefitsCard(subscriptionTier=" + this.a + ", fullPrice=" + this.b + ", trialEligible=" + this.c + ", promo=" + this.d + ", features=" + this.e + ", clickAction=" + this.f + ", sectionId=" + a9v.a(this.g) + ", eventProperties=" + this.h + ")";
    }
}
