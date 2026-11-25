package com.qazaqtour.shared.premium.upsell.ui.embedded;

import defpackage.ivk;
import defpackage.ycd;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001¨\u0006\u0004"}, d2 = {"com/qazaqtour/shared/premium/upsell/ui/embedded/MembershipBenefitsCardUpsell$Type", "Lcom/qazaqtour/shared/premium/upsell/ui/embedded/EmbeddedUpsell$FeatureManaged;", "Lycd;", "Llvk;", "shared-premium-upsell-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class MembershipBenefitsCardUpsell$Type implements EmbeddedUpsell.FeatureManaged<ycd> {
    public final ivk a;

    public MembershipBenefitsCardUpsell$Type(ivk ivkVar) {
        this.a = ivkVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MembershipBenefitsCardUpsell$Type) && this.a.equals(((MembershipBenefitsCardUpsell$Type) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Type(payload=" + this.a + ")";
    }
}
