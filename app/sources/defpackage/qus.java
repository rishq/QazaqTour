package defpackage;

import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qus implements avs {
    public final UpsellTrigger.GenericWithParams.ReiDiscountClaim a;

    public qus(UpsellTrigger.GenericWithParams.ReiDiscountClaim reiDiscountClaim) {
        this.a = reiDiscountClaim;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof qus) && this.a.equals(((qus) obj).a);
    }

    public final int hashCode() {
        return this.a.b.hashCode();
    }

    public final String toString() {
        return "LaunchUpsell(trigger=" + this.a + ")";
    }
}
