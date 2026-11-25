package com.qazaqtour.shared.premium.upsell.ui.embedded;

import defpackage.tos;
import defpackage.y5a;
import defpackage.zoe;
import io.ktor.sse.ServerSentEventKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/qazaqtour/shared/premium/upsell/ui/embedded/EmbeddedUpsell;", "", "FeatureManaged", "SelfManaged", "Lcom/qazaqtour/shared/premium/upsell/ui/embedded/EmbeddedUpsell$FeatureManaged;", "Lcom/qazaqtour/shared/premium/upsell/ui/embedded/EmbeddedUpsell$SelfManaged;", "shared-premium-upsell-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface EmbeddedUpsell {

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002\u0082\u0001\u0006\u0003\u0004\u0005\u0006\u0007\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/qazaqtour/shared/premium/upsell/ui/embedded/EmbeddedUpsell$FeatureManaged;", "Output", "Lcom/qazaqtour/shared/premium/upsell/ui/embedded/EmbeddedUpsell;", "Lcom/qazaqtour/shared/premium/upsell/ui/embedded/ExploreFsaBannerUpsell$Type;", "Lcom/qazaqtour/shared/premium/upsell/ui/embedded/ExplorePremiumBanner$Type;", "Lcom/qazaqtour/shared/premium/upsell/ui/embedded/ExploreRetentionBannerUpsell$Type;", "Lcom/qazaqtour/shared/premium/upsell/ui/embedded/MembershipBenefitsCardUpsell$Type;", "Lcom/qazaqtour/shared/premium/upsell/ui/embedded/NavigatorAlongTheTrailUpsell$Type;", "Lcom/qazaqtour/shared/premium/upsell/ui/embedded/NavigatorSelectRouteUpsell$Type;", "shared-premium-upsell-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public interface FeatureManaged<Output> extends EmbeddedUpsell {
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003\u0082\u0001\u0005\u0004\u0005\u0006\u0007\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/qazaqtour/shared/premium/upsell/ui/embedded/EmbeddedUpsell$SelfManaged;", "Ly5a;", "ViewState", "Lcom/qazaqtour/shared/premium/upsell/ui/embedded/EmbeddedUpsell;", "Lcom/qazaqtour/shared/premium/upsell/ui/embedded/ProfilePremiumBannerUpsell$Type;", "Lcom/qazaqtour/shared/premium/upsell/ui/embedded/SettingsButtonUpsell$Type;", "Lcom/qazaqtour/shared/premium/upsell/ui/embedded/TrailDetailsBenefitsCardUpsell$Type;", "Lcom/qazaqtour/shared/premium/upsell/ui/embedded/TrailDetailsInlineUpsell$Type;", "Lcom/qazaqtour/shared/premium/upsell/ui/embedded/TrailDetailsReviewsSearchUpsell$Type;", "shared-premium-upsell-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public interface SelfManaged<ViewState extends y5a> extends EmbeddedUpsell {
        Object a(zoe zoeVar, Continuation continuation);
    }

    default String b() {
        return "EmbeddedUpsell:" + tos.a.b(getClass()).t() + ServerSentEventKt.COLON + this;
    }
}
