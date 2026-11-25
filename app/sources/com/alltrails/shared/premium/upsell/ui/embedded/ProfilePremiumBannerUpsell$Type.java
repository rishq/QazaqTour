package com.alltrails.shared.premium.upsell.ui.embedded;

import defpackage.fer;
import defpackage.ggc;
import defpackage.her;
import defpackage.j740;
import defpackage.nfd;
import defpackage.uuk;
import defpackage.zoe;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/alltrails/shared/premium/upsell/ui/embedded/ProfilePremiumBannerUpsell$Type", "Lcom/alltrails/shared/premium/upsell/ui/embedded/EmbeddedUpsell$SelfManaged;", "Lfer;", "<init>", "()V", "shared-premium-upsell-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class ProfilePremiumBannerUpsell$Type implements EmbeddedUpsell.SelfManaged<fer> {
    public static final ProfilePremiumBannerUpsell$Type a = new ProfilePremiumBannerUpsell$Type();

    private ProfilePremiumBannerUpsell$Type() {
    }

    @Override // com.alltrails.shared.premium.upsell.ui.embedded.EmbeddedUpsell.SelfManaged
    public final Object a(zoe zoeVar, Continuation continuation) {
        her herVar = zoeVar.g;
        return new nfd(j740.v(herVar.a.a()), herVar.b.a(ggc.MemberBenefits), new uuk(herVar, null, (byte) 1));
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof ProfilePremiumBannerUpsell$Type);
    }

    public final int hashCode() {
        return -778073463;
    }

    public final String toString() {
        return "Type";
    }
}
