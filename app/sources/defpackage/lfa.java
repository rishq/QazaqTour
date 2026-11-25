package defpackage;

import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class lfa {
    public static final wq10 a(kfa.a.b bVar) {
        wq10 wq10Var = new wq10();
        Integer id = bVar.getId();
        wq10Var.setRemoteId(id != null ? id.intValue() : -1L);
        wq10Var.setUsername(bVar.getUsername());
        wq10Var.setFirstName(bVar.getFirstName());
        wq10Var.setLastName(bVar.getLastName());
        wq10Var.setEmail(bVar.getEmail());
        Integer reputation = bVar.getReputation();
        wq10Var.setReputation(reputation != null ? reputation.intValue() : 0);
        Integer reviews = bVar.getReviews();
        wq10Var.setReviews(reviews != null ? reviews.intValue() : 0);
        Integer completed = bVar.getCompleted();
        wq10Var.setCompleted(completed != null ? completed.intValue() : 0);
        wq10Var.setFollowing(bVar.getFollowing());
        wq10Var.setFollowers(bVar.getFollowers());
        Integer tracks = bVar.getTracks();
        wq10Var.setTracks(tracks != null ? tracks.intValue() : 0);
        Integer maps = bVar.getCom.mapbox.common.MapboxServices.MAPS java.lang.String();
        wq10Var.setMaps(maps != null ? maps.intValue() : 0);
        Integer lists = bVar.getLists();
        wq10Var.setLists(lists != null ? lists.intValue() : 0);
        Integer photos = bVar.getPhotos();
        wq10Var.setPhotos(photos != null ? photos.intValue() : 0);
        Boolean isPremium = bVar.getIsPremium();
        wq10Var.setPro(isPremium != null ? isPremium.booleanValue() : false);
        Boolean isTrialEligible = bVar.getIsTrialEligible();
        wq10Var.setIsPromoEligible(isTrialEligible != null ? isTrialEligible.booleanValue() : false);
        Boolean metric = bVar.getMetric();
        wq10Var.setMetric(metric != null ? metric.booleanValue() : false);
        Boolean displaySpeed = bVar.getDisplaySpeed();
        wq10Var.setDisplaySpeed(displaySpeed != null ? displaySpeed.booleanValue() : false);
        wq10Var.setSlug(bVar.getSlug());
        wq10Var.setMarketingLanguagePreference(bVar.getMarketingLangPreference());
        wq10Var.setReferralCode(bVar.getReferralCode());
        wq10Var.setReferralLink(bVar.getReferralLink());
        wq10Var.setSubscriptionTier(bVar.getSubscriptionTier());
        wq10Var.setPlusToPeakDiscountEligible(bVar.getIsPlusToPeakDiscountEligible());
        wq10Var.setCanPurchaseNewSubscription(bVar.getCanPurchaseNewSubscription());
        wq10Var.setReiMemberId(bVar.getReiMemberId());
        wq10Var.setPhoneNumber(bVar.getPhone());
        wq10Var.setFeatureEntitlements(bVar.getFeatureEntitlements());
        wq10Var.setServerPreviewableFeatures(bVar.getServerPreviewableFeatures());
        List audiences = bVar.getAudiences();
        wq10Var.setFeatureAudiences(audiences != null ? CollectionsKt.S(audiences) : null);
        kfa.a.b.C0060b location = bVar.getLocation();
        if (location != null) {
            k8j k8jVar = new k8j();
            k8jVar.setCity(location.getCity());
            k8jVar.setCityId(location.getCityId());
            k8jVar.setCountry(location.getCom.appsflyer.AdRevenueScheme.COUNTRY java.lang.String());
            k8jVar.setCountryName(location.getCountryName());
            k8jVar.setRegion(location.getRegion());
            k8jVar.setRegionName(location.getRegionName());
            k8jVar.setPostalCode(location.getPostalCode());
            wq10Var.setLocation(k8jVar);
        }
        return wq10Var;
    }
}
