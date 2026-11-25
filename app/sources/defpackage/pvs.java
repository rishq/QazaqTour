package defpackage;

import com.alltrails.alltrails.R;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class pvs {
    public final wrs a;
    public final apy b;
    public final apy c;
    public final apy d;
    public final voy e;
    public final voy f;

    public pvs(wrs wrsVar, apy apyVar, apy apyVar2, apy apyVar3) {
        wrsVar.getClass();
        this.a = wrsVar;
        this.b = apyVar;
        this.c = apyVar2;
        this.d = apyVar3;
        this.e = dpy.g(R.string.rei_status_discount_pricing, apyVar2, apyVar, apyVar3);
        this.f = dpy.g(R.string.rei_status_multi_tier_pricing, apyVar, apyVar3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pvs)) {
            return false;
        }
        pvs pvsVar = (pvs) obj;
        return Intrinsics.f(this.a, pvsVar.a) && this.b.equals(pvsVar.b) && this.c.equals(pvsVar.c) && this.d.equals(pvsVar.d);
    }

    public final int hashCode() {
        return this.d.a.hashCode() + cy3.b(cy3.b(this.a.hashCode() * 31, 31, this.b.a), 31, this.c.a);
    }

    public final String toString() {
        return "ReiOfferDisplayPricing(offer=" + this.a + ", discountPrice=" + this.b + ", fullPrice=" + this.c + ", promoPercent=" + this.d + ")";
    }
}
