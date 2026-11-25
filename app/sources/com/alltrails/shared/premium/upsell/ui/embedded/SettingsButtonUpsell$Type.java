package com.alltrails.shared.premium.upsell.ui.embedded;

import defpackage.bvv;
import defpackage.j740;
import defpackage.mth;
import defpackage.ued;
import defpackage.zoe;
import defpackage.zuv;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/alltrails/shared/premium/upsell/ui/embedded/SettingsButtonUpsell$Type", "Lcom/alltrails/shared/premium/upsell/ui/embedded/EmbeddedUpsell$SelfManaged;", "Lzuv;", "<init>", "()V", "shared-premium-upsell-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final /* data */ class SettingsButtonUpsell$Type implements EmbeddedUpsell.SelfManaged<zuv> {
    public static final SettingsButtonUpsell$Type a = new SettingsButtonUpsell$Type();

    private SettingsButtonUpsell$Type() {
    }

    @Override // com.alltrails.shared.premium.upsell.ui.embedded.EmbeddedUpsell.SelfManaged
    public final Object a(zoe zoeVar, Continuation continuation) {
        bvv bvvVar = zoeVar.h;
        return ued.a(j740.v(bvvVar.a.a()), new mth(2, bvvVar, bvv.class, "resolve", "resolve(Lcom/alltrails/shared/premium/upsell/domain/PremiumUpsellState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 27));
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof SettingsButtonUpsell$Type);
    }

    public final int hashCode() {
        return 490680750;
    }

    public final String toString() {
        return "Type";
    }
}
