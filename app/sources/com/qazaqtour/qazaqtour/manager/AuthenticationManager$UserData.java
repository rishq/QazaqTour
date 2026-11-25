package com.qazaqtour.qazaqtour.manager;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.google.gson.annotations.SerializedName;
import defpackage.fwx;
import defpackage.im2;
import defpackage.ixp;
import defpackage.k530;
import defpackage.k8j;
import defpackage.nm2;
import defpackage.wq10;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class AuthenticationManager$UserData {

    @SerializedName("l")
    private String authToken;

    @SerializedName("k")
    private String authType;

    @SerializedName("f")
    private String city;

    @SerializedName("z")
    private String cityId;

    @SerializedName("r")
    private int completed;

    @SerializedName("m")
    private String country;

    @SerializedName("ak")
    private String createdDate;

    @SerializedName("A")
    public boolean displaySpeed;

    @SerializedName("e")
    public String email;

    @SerializedName("y")
    private int favorites;

    @SerializedName("featureAudiences")
    public List<String> featureAudiences;

    @SerializedName("c")
    private String firstName;

    @SerializedName("t")
    private Integer followers;

    @SerializedName("s")
    private Integer following;

    @SerializedName(IntegerTokenConverter.CONVERTER_KEY)
    private boolean isPro;

    @SerializedName("aj")
    private boolean isPromoEligible;

    @SerializedName("o")
    private boolean isUnsubscribed;

    @SerializedName(DateTokenConverter.CONVERTER_KEY)
    private String lastName;

    @SerializedName("w")
    private int lists;

    @SerializedName("v")
    private int maps;

    @SerializedName("B")
    private String marketingLanguage;

    @SerializedName("n")
    public boolean metric;

    @SerializedName("x")
    private int photos;

    @SerializedName("referralCode")
    public String referralCode;

    @SerializedName("g")
    private String region;

    @SerializedName("h")
    private int reputation;

    @SerializedName("q")
    private int reviews;

    @SerializedName("p")
    private String slug;

    @SerializedName("subscriptionTier")
    private String subscriptionTier;

    @SerializedName("u")
    private int tracks;

    @SerializedName("b")
    private long userLocalId;

    @SerializedName("a")
    public long userRemoteId;

    public AuthenticationManager$UserData(wq10 wq10Var, ixp ixpVar) {
        if (ixpVar == null) {
            k530.l("permissions cannot be null");
            throw null;
        }
        this.email = ixpVar.getEmail();
        this.authType = "QAZAQTOUR";
        this.authToken = ixpVar.getToken();
        this.userRemoteId = wq10Var.getRemoteId();
        if (wq10Var.getLocalId() > 0) {
            this.userLocalId = wq10Var.getLocalId();
        }
        this.firstName = wq10Var.getFirstName();
        this.lastName = wq10Var.getLastName();
        this.reputation = wq10Var.getReputation();
        k8j location = wq10Var.getLocation();
        if (location != null) {
            this.city = location.getCity();
            this.region = location.getRegion();
            this.country = location.getCountry();
            this.cityId = "cityo-" + location.getCityId();
        }
        this.isPro = wq10Var.isPro();
        this.isPromoEligible = wq10Var.isPromoEligible();
        this.metric = wq10Var.isMetric();
        this.displaySpeed = wq10Var.getDisplaySpeed();
        this.isUnsubscribed = wq10Var.getIsUnsubscribed();
        this.slug = wq10Var.getSlug();
        this.reviews = wq10Var.getReviews();
        this.completed = wq10Var.getCompleted();
        this.following = wq10Var.getFollowing();
        this.followers = wq10Var.getFollowers();
        this.tracks = wq10Var.getTracks();
        this.maps = wq10Var.getMaps();
        this.lists = wq10Var.getLists();
        this.photos = wq10Var.getPhotos();
        this.favorites = wq10Var.getFavorites();
        this.marketingLanguage = wq10Var.getMarketingLanguagePreference();
        this.featureAudiences = wq10Var.getFeatureAudiences();
        this.referralCode = wq10Var.getReferralCode();
        this.createdDate = wq10Var.getCreatedDate();
        this.subscriptionTier = wq10Var.getSubscriptionTier();
    }

    public final void A(nm2 nm2Var) {
        if (nm2Var == null) {
            this.authType = "UNKNOWN";
        } else {
            this.authType = nm2Var.getValue();
        }
    }

    public final String a() {
        if (this.authToken == null) {
            this.authToken = "";
        }
        return this.authToken;
    }

    public final nm2 b() {
        im2 im2Var = nm2.Companion;
        String str = this.authType;
        im2Var.getClass();
        return im2.a(str);
    }

    public final String c() {
        return this.city == null ? "" : this.city;
    }

    public final String d() {
        return this.cityId;
    }

    public final int e() {
        return this.completed;
    }

    public final String f() {
        return this.country == null ? "" : this.country;
    }

    public final String g() {
        return this.createdDate == null ? "" : this.createdDate;
    }

    public final int h() {
        return this.favorites;
    }

    public final String i() {
        if (this.firstName == null) {
            this.firstName = "";
        }
        return this.firstName;
    }

    public final Integer j() {
        return this.followers;
    }

    public final Integer k() {
        return this.following;
    }

    public final boolean l() {
        return this.isUnsubscribed;
    }

    public final String m() {
        if (this.lastName == null) {
            this.lastName = "";
        }
        return this.lastName;
    }

    public final int n() {
        return this.lists;
    }

    public final int o() {
        return this.maps;
    }

    public final String p() {
        return this.marketingLanguage == null ? "" : this.marketingLanguage;
    }

    public final int q() {
        return this.photos;
    }

    public final String r() {
        return this.region == null ? "" : this.region;
    }

    public final int s() {
        return this.reputation;
    }

    public final int t() {
        return this.reviews;
    }

    public final String u() {
        return this.slug;
    }

    public final int v() {
        return this.tracks;
    }

    public final fwx w() {
        return new fwx(this.email == null ? "" : this.email, this.userRemoteId, this.metric, this.isPro, this.subscriptionTier != null ? this.subscriptionTier : "", !this.isUnsubscribed, i(), m(), this.slug, this.reviews, this.photos, this.tracks, this.favorites, this.following, this.followers, this.lists, this.completed, this.maps, f(), g());
    }

    public final long x() {
        return this.userLocalId;
    }

    public final boolean y() {
        return this.isPro;
    }

    public final boolean z() {
        return this.isPromoEligible;
    }
}
