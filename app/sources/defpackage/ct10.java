package defpackage;

import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.b;
import com.google.protobuf.c;
import com.google.protobuf.d;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ct10 extends d implements s1l {
    public static final int AUTHTOKEN_FIELD_NUMBER = 12;
    public static final int AUTHTYPE_FIELD_NUMBER = 11;
    public static final int CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER = 39;
    public static final int CITYID_FIELD_NUMBER = 26;
    public static final int CITY_FIELD_NUMBER = 6;
    public static final int COMPLETED_FIELD_NUMBER = 18;
    public static final int COUNTRY_FIELD_NUMBER = 13;
    public static final int CREATEDDATE_FIELD_NUMBER = 31;
    private static final ct10 DEFAULT_INSTANCE;
    public static final int DEVICECONNECTIONS_FIELD_NUMBER = 41;
    public static final int DISPLAYSPEED_FIELD_NUMBER = 27;
    public static final int EMAIL_FIELD_NUMBER = 5;
    public static final int FAVORITES_FIELD_NUMBER = 25;
    public static final int FEATUREAUDIENCES_FIELD_NUMBER = 29;
    public static final int FEATUREENTITLEMENTS_FIELD_NUMBER = 35;
    public static final int FIRSTNAME_FIELD_NUMBER = 3;
    public static final int FOLLOWERS_FIELD_NUMBER = 20;
    public static final int FOLLOWING_FIELD_NUMBER = 19;
    public static final int IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER = 34;
    public static final int IDENTITYSERVICEAUTHTOKEN_FIELD_NUMBER = 32;
    public static final int IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER = 33;
    public static final int ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER = 38;
    public static final int ISPROMOELIGIBLE_FIELD_NUMBER = 10;
    public static final int ISPRO_FIELD_NUMBER = 9;
    public static final int ISUNSUBSCRIBED_FIELD_NUMBER = 15;
    public static final int LASTNAME_FIELD_NUMBER = 4;
    public static final int LISTS_FIELD_NUMBER = 23;
    public static final int MAPS_FIELD_NUMBER = 22;
    public static final int MARKETINGLANGUAGE_FIELD_NUMBER = 28;
    public static final int METRIC_FIELD_NUMBER = 14;
    private static volatile epp PARSER = null;
    public static final int PHONENUMBER_FIELD_NUMBER = 42;
    public static final int PHOTOS_FIELD_NUMBER = 24;
    public static final int REFERRALCODE_FIELD_NUMBER = 30;
    public static final int REGION_FIELD_NUMBER = 7;
    public static final int REIMEMBERID_FIELD_NUMBER = 40;
    public static final int REPUTATION_FIELD_NUMBER = 8;
    public static final int REVIEWS_FIELD_NUMBER = 17;
    public static final int SERVERPREVIEWABLEFEATURES_FIELD_NUMBER = 36;
    public static final int SLUG_FIELD_NUMBER = 16;
    public static final int SUBSCRIPTIONTIER_FIELD_NUMBER = 37;
    public static final int TRACKS_FIELD_NUMBER = 21;
    public static final int USERLOCALID_FIELD_NUMBER = 2;
    public static final int USERREMOTEID_FIELD_NUMBER = 1;
    public static final int UUID_FIELD_NUMBER = 43;
    private boolean canPurchaseNewSubscription_;
    private int completed_;
    private String createdDate_;
    private awg deviceConnections_;
    private boolean displaySpeed_;
    private int favorites_;
    private awg featureAudiences_;
    private awg featureEntitlements_;
    private int followers_;
    private int following_;
    private long identityServiceAuthTokenExpiry_;
    private String identityServiceAuthToken_;
    private String identityServiceRefreshToken_;
    private boolean isPlusToPeakDiscountEligible_;
    private boolean isPro_;
    private boolean isPromoEligible_;
    private boolean isUnsubscribed_;
    private int lists_;
    private int maps_;
    private boolean metric_;
    private String phoneNumber_;
    private int photos_;
    private String referralCode_;
    private long reiMemberId_;
    private int reputation_;
    private int reviews_;
    private awg serverPreviewableFeatures_;
    private String subscriptionTier_;
    private int tracks_;
    private long userLocalId_;
    private long userRemoteId_;
    private String uuid_;
    private String firstName_ = "";
    private String lastName_ = "";
    private String email_ = "";
    private String city_ = "";
    private String region_ = "";
    private String authType_ = "";
    private String authToken_ = "";
    private String country_ = "";
    private String slug_ = "";
    private String cityId_ = "";
    private String marketingLanguage_ = "";

    static {
        ct10 ct10Var = new ct10();
        DEFAULT_INSTANCE = ct10Var;
        d.s(ct10.class, ct10Var);
    }

    public ct10() {
        unr unrVar = unr.e;
        this.featureAudiences_ = unrVar;
        this.referralCode_ = "";
        this.createdDate_ = "";
        this.identityServiceAuthToken_ = "";
        this.identityServiceRefreshToken_ = "";
        this.featureEntitlements_ = unrVar;
        this.serverPreviewableFeatures_ = unrVar;
        this.phoneNumber_ = "";
        this.uuid_ = "";
        this.subscriptionTier_ = "";
        this.deviceConnections_ = unrVar;
    }

    public static ct10 N() {
        return DEFAULT_INSTANCE;
    }

    public static bt10 x0(ct10 ct10Var) {
        lhe lheVarJ = DEFAULT_INSTANCE.j();
        lheVarJ.l(ct10Var);
        return (bt10) lheVarJ;
    }

    public static ct10 y0(ByteArrayInputStream byteArrayInputStream) throws InvalidProtocolBufferException {
        ct10 ct10Var = DEFAULT_INSTANCE;
        b bVar = new b(byteArrayInputStream);
        y5c y5cVarA = y5c.a();
        d dVarR = ct10Var.r();
        try {
            rnr rnrVar = rnr.c;
            rnrVar.getClass();
            jwu jwuVarA = rnrVar.a(dVarR.getClass());
            c cVar = (c) bVar.d;
            if (cVar == null) {
                cVar = new c(bVar);
            }
            jwuVarA.f(dVarR, cVar, y5cVarA);
            jwuVarA.b(dVarR);
            if (d.n(dVarR, true)) {
                return (ct10) dVarR;
            }
            throw new InvalidProtocolBufferException(new UninitializedMessageException().getMessage());
        } catch (InvalidProtocolBufferException e) {
            if (e.b) {
                throw new InvalidProtocolBufferException(e.getMessage(), e);
            }
            throw e;
        } catch (UninitializedMessageException e2) {
            throw new InvalidProtocolBufferException(e2.getMessage());
        } catch (IOException e3) {
            if (e3.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e3.getCause());
            }
            throw new InvalidProtocolBufferException(e3.getMessage(), e3);
        } catch (RuntimeException e4) {
            if (e4.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e4.getCause());
            }
            throw e4;
        }
    }

    public final void A() {
        this.authToken_ = DEFAULT_INSTANCE.authToken_;
    }

    public final void A0(String str) {
        str.getClass();
        this.authType_ = str;
    }

    public final void B() {
        this.deviceConnections_ = unr.e;
    }

    public final void B0(boolean z) {
        this.canPurchaseNewSubscription_ = z;
    }

    public final void C() {
        this.featureAudiences_ = unr.e;
    }

    public final void C0(String str) {
        str.getClass();
        this.city_ = str;
    }

    public final void D() {
        this.featureEntitlements_ = unr.e;
    }

    public final void D0(String str) {
        str.getClass();
        this.cityId_ = str;
    }

    public final void E() {
        this.serverPreviewableFeatures_ = unr.e;
    }

    public final void E0(int i) {
        this.completed_ = i;
    }

    public final String F() {
        return this.authToken_;
    }

    public final void F0(String str) {
        str.getClass();
        this.country_ = str;
    }

    public final String G() {
        return this.authType_;
    }

    public final void G0(String str) {
        str.getClass();
        this.createdDate_ = str;
    }

    public final boolean H() {
        return this.canPurchaseNewSubscription_;
    }

    public final void H0(boolean z) {
        this.displaySpeed_ = z;
    }

    public final String I() {
        return this.city_;
    }

    public final void I0(String str) {
        str.getClass();
        this.email_ = str;
    }

    public final String J() {
        return this.cityId_;
    }

    public final void J0(int i) {
        this.favorites_ = i;
    }

    public final int K() {
        return this.completed_;
    }

    public final void K0(String str) {
        str.getClass();
        this.firstName_ = str;
    }

    public final String L() {
        return this.country_;
    }

    public final void L0(int i) {
        this.followers_ = i;
    }

    public final String M() {
        return this.createdDate_;
    }

    public final void M0(int i) {
        this.following_ = i;
    }

    public final void N0(String str) {
        str.getClass();
        this.identityServiceAuthToken_ = str;
    }

    public final awg O() {
        return this.deviceConnections_;
    }

    public final void O0(long j) {
        this.identityServiceAuthTokenExpiry_ = j;
    }

    public final boolean P() {
        return this.displaySpeed_;
    }

    public final void P0(String str) {
        str.getClass();
        this.identityServiceRefreshToken_ = str;
    }

    public final String Q() {
        return this.email_;
    }

    public final void Q0(boolean z) {
        this.isPlusToPeakDiscountEligible_ = z;
    }

    public final int R() {
        return this.favorites_;
    }

    public final void R0(boolean z) {
        this.isPro_ = z;
    }

    public final awg S() {
        return this.featureAudiences_;
    }

    public final void S0(boolean z) {
        this.isPromoEligible_ = z;
    }

    public final awg T() {
        return this.featureEntitlements_;
    }

    public final void T0(boolean z) {
        this.isUnsubscribed_ = z;
    }

    public final String U() {
        return this.firstName_;
    }

    public final void U0(String str) {
        str.getClass();
        this.lastName_ = str;
    }

    public final int V() {
        return this.followers_;
    }

    public final void V0(int i) {
        this.lists_ = i;
    }

    public final int W() {
        return this.following_;
    }

    public final void W0(int i) {
        this.maps_ = i;
    }

    public final String X() {
        return this.identityServiceAuthToken_;
    }

    public final void X0(String str) {
        str.getClass();
        this.marketingLanguage_ = str;
    }

    public final long Y() {
        return this.identityServiceAuthTokenExpiry_;
    }

    public final void Y0(boolean z) {
        this.metric_ = z;
    }

    public final String Z() {
        return this.identityServiceRefreshToken_;
    }

    public final void Z0(String str) {
        this.phoneNumber_ = str;
    }

    public final boolean a0() {
        return this.isPlusToPeakDiscountEligible_;
    }

    public final void a1(int i) {
        this.photos_ = i;
    }

    public final boolean b0() {
        return this.isPro_;
    }

    public final void b1(String str) {
        str.getClass();
        this.referralCode_ = str;
    }

    public final boolean c0() {
        return this.isPromoEligible_;
    }

    public final void c1(String str) {
        str.getClass();
        this.region_ = str;
    }

    public final boolean d0() {
        return this.isUnsubscribed_;
    }

    public final void d1(long j) {
        this.reiMemberId_ = j;
    }

    public final String e0() {
        return this.lastName_;
    }

    public final void e1(int i) {
        this.reputation_ = i;
    }

    public final int f0() {
        return this.lists_;
    }

    public final void f1(int i) {
        this.reviews_ = i;
    }

    public final int g0() {
        return this.maps_;
    }

    public final void g1(String str) {
        str.getClass();
        this.slug_ = str;
    }

    public final String h0() {
        return this.marketingLanguage_;
    }

    public final void h1(String str) {
        str.getClass();
        this.subscriptionTier_ = str;
    }

    public final boolean i0() {
        return this.metric_;
    }

    public final void i1(int i) {
        this.tracks_ = i;
    }

    public final String j0() {
        return this.phoneNumber_;
    }

    public final void j1(long j) {
        this.userLocalId_ = j;
    }

    @Override // com.google.protobuf.d
    public final Object k(whe wheVar) {
        epp pheVar;
        switch (at10.a[wheVar.ordinal()]) {
            case 1:
                return new ct10();
            case 2:
                return new bt10(DEFAULT_INSTANCE);
            case 3:
                return new hzr(DEFAULT_INSTANCE, "\u0000+\u0000\u0000\u0001++\u0000\u0004\u0000\u0001\u0002\u0002\u0002\u0003Ȉ\u0004Ȉ\u0005Ȉ\u0006Ȉ\u0007Ȉ\b\u0004\t\u0007\n\u0007\u000bȈ\fȈ\rȈ\u000e\u0007\u000f\u0007\u0010Ȉ\u0011\u0004\u0012\u0004\u0013\u0004\u0014\u0004\u0015\u0004\u0016\u0004\u0017\u0004\u0018\u0004\u0019\u0004\u001aȈ\u001b\u0007\u001cȈ\u001dȚ\u001eȈ\u001fȈ Ȉ!Ȉ\"\u0002#Ț$Ț%Ȉ&\u0007'\u0007(\u0002)\u001b*Ȉ+Ȉ", new Object[]{"userRemoteId_", "userLocalId_", "firstName_", "lastName_", "email_", "city_", "region_", "reputation_", "isPro_", "isPromoEligible_", "authType_", "authToken_", "country_", "metric_", "isUnsubscribed_", "slug_", "reviews_", "completed_", "following_", "followers_", "tracks_", "maps_", "lists_", "photos_", "favorites_", "cityId_", "displaySpeed_", "marketingLanguage_", "featureAudiences_", "referralCode_", "createdDate_", "identityServiceAuthToken_", "identityServiceRefreshToken_", "identityServiceAuthTokenExpiry_", "featureEntitlements_", "serverPreviewableFeatures_", "subscriptionTier_", "isPlusToPeakDiscountEligible_", "canPurchaseNewSubscription_", "reiMemberId_", "deviceConnections_", ma9.class, "phoneNumber_", "uuid_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                epp eppVar = PARSER;
                if (eppVar != null) {
                    return eppVar;
                }
                synchronized (ct10.class) {
                    try {
                        pheVar = PARSER;
                        if (pheVar == null) {
                            pheVar = new phe(DEFAULT_INSTANCE);
                            PARSER = pheVar;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return pheVar;
            case 6:
                return (byte) 1;
            default:
                lr6.p();
            case 7:
                return null;
        }
    }

    public final int k0() {
        return this.photos_;
    }

    public final void k1(long j) {
        this.userRemoteId_ = j;
    }

    public final String l0() {
        return this.referralCode_;
    }

    public final void l1(String str) {
        this.uuid_ = str;
    }

    public final String m0() {
        return this.region_;
    }

    public final long n0() {
        return this.reiMemberId_;
    }

    public final int o0() {
        return this.reputation_;
    }

    public final int p0() {
        return this.reviews_;
    }

    public final awg q0() {
        return this.serverPreviewableFeatures_;
    }

    public final String r0() {
        return this.slug_;
    }

    public final String s0() {
        return this.subscriptionTier_;
    }

    public final int t0() {
        return this.tracks_;
    }

    public final long u0() {
        return this.userLocalId_;
    }

    public final long v0() {
        return this.userRemoteId_;
    }

    public final void w(ArrayList arrayList) {
        awg awgVarQ = this.deviceConnections_;
        if (!((h5) awgVarQ).b) {
            awgVarQ = d.q(awgVarQ);
            this.deviceConnections_ = awgVarQ;
        }
        lhe.h(awgVarQ, arrayList);
    }

    public final String w0() {
        return this.uuid_;
    }

    public final void x(Iterable iterable) {
        awg awgVarQ = this.featureAudiences_;
        if (!((h5) awgVarQ).b) {
            awgVarQ = d.q(awgVarQ);
            this.featureAudiences_ = awgVarQ;
        }
        lhe.h(awgVarQ, iterable);
    }

    public final void y(Iterable iterable) {
        awg awgVarQ = this.featureEntitlements_;
        if (!((h5) awgVarQ).b) {
            awgVarQ = d.q(awgVarQ);
            this.featureEntitlements_ = awgVarQ;
        }
        lhe.h(awgVarQ, iterable);
    }

    public final void z(Iterable iterable) {
        awg awgVarQ = this.serverPreviewableFeatures_;
        if (!((h5) awgVarQ).b) {
            awgVarQ = d.q(awgVarQ);
            this.serverPreviewableFeatures_ = awgVarQ;
        }
        lhe.h(awgVarQ, iterable);
    }

    public final void z0(String str) {
        str.getClass();
        this.authToken_ = str;
    }
}
