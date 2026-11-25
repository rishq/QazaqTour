package com.alltrails.infra.plus.upsell.domain;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import defpackage.afe;
import defpackage.age;
import defpackage.bge;
import defpackage.cfe;
import defpackage.d6e;
import defpackage.efe;
import defpackage.egh;
import defpackage.f2i;
import defpackage.ffe;
import defpackage.fj10;
import defpackage.gfe;
import defpackage.ggz;
import defpackage.hfe;
import defpackage.ife;
import defpackage.kfe;
import defpackage.lee;
import defpackage.lfe;
import defpackage.ll10;
import defpackage.lmv;
import defpackage.mee;
import defpackage.mfe;
import defpackage.mx0;
import defpackage.myh;
import defpackage.nee;
import defpackage.nfe;
import defpackage.nnx;
import defpackage.oee;
import defpackage.ofe;
import defpackage.pfe;
import defpackage.qee;
import defpackage.qfe;
import defpackage.ree;
import defpackage.tee;
import defpackage.tfe;
import defpackage.uee;
import defpackage.ufe;
import defpackage.v30;
import defpackage.vee;
import defpackage.waj;
import defpackage.wee;
import defpackage.wfe;
import defpackage.wra;
import defpackage.xfe;
import defpackage.xvh;
import defpackage.yee;
import defpackage.yfe;
import defpackage.yjx;
import defpackage.yra;
import defpackage.zee;
import defpackage.zfe;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u0000 \u00022\u00020\u0001:\u0007\u0003\u0004\u0005\u0006\u0007\b\t\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/alltrails/infra/plus/upsell/domain/UpsellTrigger;", "", "Companion", "Feature", "Behavioral", "BehavioralWithParams", "Generic", "GenericWithParams", "Unknown", "com/alltrails/infra/plus/upsell/domain/e", "Lcom/alltrails/infra/plus/upsell/domain/UpsellTrigger$Behavioral;", "Lcom/alltrails/infra/plus/upsell/domain/UpsellTrigger$BehavioralWithParams;", "Lcom/alltrails/infra/plus/upsell/domain/UpsellTrigger$Feature;", "Lcom/alltrails/infra/plus/upsell/domain/UpsellTrigger$Generic;", "Lcom/alltrails/infra/plus/upsell/domain/UpsellTrigger$GenericWithParams;", "Lcom/alltrails/infra/plus/upsell/domain/UpsellTrigger$Unknown;", "AllTrails.infra:infra-plus-upsell-domain"}, k = 1, mv = {2, 4, 0}, xi = 48)
@lmv
public interface UpsellTrigger {
    public static final e Companion = e.a;

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'SingleTrailViewedMultipleTimes' uses external variables
    	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0087\u0081\u0002\u0018\u0000 \u00152\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001\u0016R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\u000e\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0014\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!¨\u0006\""}, d2 = {"Lcom/alltrails/infra/plus/upsell/domain/UpsellTrigger$Behavioral;", "Lcom/alltrails/infra/plus/upsell/domain/UpsellTrigger;", "", "Lbge;", "b", "Lbge;", "getFeatureDisplayed", "()Lbge;", "featureDisplayed", "Lfj10;", "c", "Lfj10;", "getCooloff", "()Lfj10;", "cooloff", "Lmx0;", DateTokenConverter.CONVERTER_KEY, "Lmx0;", "getAnalyticsEnum", "()Lmx0;", "analyticsEnum", "Companion", "com/alltrails/infra/plus/upsell/domain/a", "MultipleDistinctTrailsViewed", "SingleTrailViewedMultipleTimes", "TrailAddedToSaved", "TrailAddedToSavedTDP", "BackpackingTrailSaved", "BackpackingTrailDownloaded", "DrivingDirectionsTapped", "TrailMapScreenshotDetected", "SecondPageView", "BackOnlineUpsell", "PostNavCachedOfflineMap", "AllTrails.infra:infra-plus-upsell-domain"}, k = 1, mv = {2, 4, 0}, xi = 48)
    @lmv
    public static final class Behavioral implements UpsellTrigger {
        public static final Behavioral BackOnlineUpsell;
        public static final Behavioral BackpackingTrailDownloaded;
        public static final Behavioral BackpackingTrailSaved;
        public static final a Companion;
        public static final Behavioral DrivingDirectionsTapped;
        public static final Behavioral MultipleDistinctTrailsViewed;
        public static final Behavioral PostNavCachedOfflineMap;
        public static final Behavioral SecondPageView;
        public static final Behavioral SingleTrailViewedMultipleTimes;
        public static final Behavioral TrailAddedToSaved;
        public static final Behavioral TrailAddedToSavedTDP;
        public static final Behavioral TrailMapScreenshotDetected;
        public static final xvh e;
        public static final /* synthetic */ Behavioral[] f;
        public static final /* synthetic */ yra g;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final bge featureDisplayed;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final fj10 cooloff;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final mx0 analyticsEnum;

        static {
            Behavioral behavioral = new Behavioral("MultipleDistinctTrailsViewed", 0, wfe.b, fj10.MultipleDistinctTrailsViewed, mx0.TrailDetailsWall3rdUniqueViewed);
            MultipleDistinctTrailsViewed = behavioral;
            afe afeVar = afe.b;
            Behavioral behavioral2 = new Behavioral("SingleTrailViewedMultipleTimes", 1, afeVar, fj10.SingleTrailViewedMultipleTimes, mx0.SameTrailThreeTimesIn24Hours);
            SingleTrailViewedMultipleTimes = behavioral2;
            fj10 fj10Var = fj10.TrailAddedToSaved;
            mx0 mx0Var = mx0.SaveTrail;
            Behavioral behavioral3 = new Behavioral("TrailAddedToSaved", 2, afeVar, fj10Var, mx0Var);
            TrailAddedToSaved = behavioral3;
            Behavioral behavioral4 = new Behavioral("TrailAddedToSavedTDP", 3, afeVar, fj10.TrailAddedToSavedTDP, mx0Var);
            TrailAddedToSavedTDP = behavioral4;
            Behavioral behavioral5 = new Behavioral("BackpackingTrailSaved", 4, null, fj10.BackpackingTrailSaved, mx0.PeakBackpackingSave);
            BackpackingTrailSaved = behavioral5;
            Behavioral behavioral6 = new Behavioral("BackpackingTrailDownloaded", 5, null, fj10.BackpackingTrailDownloaded, mx0.PeakBackpackingDownload);
            BackpackingTrailDownloaded = behavioral6;
            Behavioral behavioral7 = new Behavioral("DrivingDirectionsTapped", 6, afeVar, fj10.TrailDirectionsTapped, mx0.TrailDetailDirections);
            DrivingDirectionsTapped = behavioral7;
            Behavioral behavioral8 = new Behavioral("TrailMapScreenshotDetected", 7, afeVar, fj10.NavigatorTrailScreenshot, mx0.TrailDetailsMapViewScreenshot);
            TrailMapScreenshotDetected = behavioral8;
            Behavioral behavioral9 = new Behavioral("SecondPageView", 8, null, fj10.SecondPageView, mx0.SecondPageView);
            SecondPageView = behavioral9;
            qee qeeVar = qee.b;
            Behavioral behavioral10 = new Behavioral("BackOnlineUpsell", 9, qeeVar, fj10.BackOnlineUpsell, mx0.BackOnline);
            BackOnlineUpsell = behavioral10;
            Behavioral behavioral11 = new Behavioral("PostNavCachedOfflineMap", 10, qeeVar, fj10.PostNavCachedOfflineMap, mx0.PostNavOfflineSession);
            PostNavCachedOfflineMap = behavioral11;
            Behavioral[] behavioralArr = {behavioral, behavioral2, behavioral3, behavioral4, behavioral5, behavioral6, behavioral7, behavioral8, behavioral9, behavioral10, behavioral11};
            f = behavioralArr;
            g = new yra(behavioralArr);
            Companion = new a();
            e = myh.a(f2i.PUBLICATION, new ll10((byte) 7));
        }

        public Behavioral(String str, int i, bge bgeVar, fj10 fj10Var, mx0 mx0Var) {
            super(str, i);
            this.featureDisplayed = bgeVar;
            this.cooloff = fj10Var;
            this.analyticsEnum = mx0Var;
        }

        public static wra getEntries() {
            return g;
        }

        public static Behavioral valueOf(String str) {
            return (Behavioral) Enum.valueOf(Behavioral.class, str);
        }

        public static Behavioral[] values() {
            return (Behavioral[]) f.clone();
        }

        @Override // com.alltrails.infra.plus.upsell.domain.UpsellTrigger
        /* JADX INFO: renamed from: getAnalyticsEnum, reason: from getter */
        public mx0 getC() {
            return this.analyticsEnum;
        }

        public final fj10 getCooloff() {
            return this.cooloff;
        }

        public final bge getFeatureDisplayed() {
            return this.featureDisplayed;
        }
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v3 com.alltrails.infra.plus.upsell.domain.UpsellTrigger$Generic[], still in use, count: 1, list:
  (r0v3 com.alltrails.infra.plus.upsell.domain.UpsellTrigger$Generic[]) from 0x00ba: CONSTRUCTOR (r0v3 com.alltrails.infra.plus.upsell.domain.UpsellTrigger$Generic[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:187) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0087\u0081\u0002\u0018\u0000 \t2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001\nR\u001a\u0010\b\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018¨\u0006\u0019"}, d2 = {"Lcom/alltrails/infra/plus/upsell/domain/UpsellTrigger$Generic;", "Lcom/alltrails/infra/plus/upsell/domain/UpsellTrigger;", "", "Lmx0;", "b", "Lmx0;", "getAnalyticsEnum", "()Lmx0;", "analyticsEnum", "Companion", "com/alltrails/infra/plus/upsell/domain/s", "InterstitialAdUpsellCta", "ProfileUpgradeCta", "SettingsUpgradeCta", "PostAuth", "TdpInlineUpsellButton", "ForYouBannerCta", "TdpLiteUpgradeGlobalBanner", "TdpLiteBenefitsCard", "TdpLiteBlurredTopSights", "TdpLiteBlurredSurfaceType", "TdpLiteBlurredTrailTags", "TdpLiteReviewsSearch", "TdpLiteGallerySights", "TdpLiteGallerySeasons", "AllTrails.infra:infra-plus-upsell-domain"}, k = 1, mv = {2, 4, 0}, xi = 48)
    @lmv
    public static final class Generic implements UpsellTrigger {
        InterstitialAdUpsellCta(mx0.TapAdExplanation),
        ProfileUpgradeCta(mx0.TapProfileUpgradeCta),
        SettingsUpgradeCta(mx0.TapSettingsUpgradeCta),
        PostAuth(mx0.CompleteAuthentication),
        TdpInlineUpsellButton(mx0.TrailDetailsInlineUpsellCarousel),
        ForYouBannerCta(mx0.ForYouPageMembershipMessagingBanner),
        TdpLiteUpgradeGlobalBanner(mx0.TdpLiteGlobalBanner),
        TdpLiteBenefitsCard(mx0.TdpLiteFullTrailDetailsMembershipCard),
        TdpLiteBlurredTopSights(mx0.TdpLiteBlurredTopSights),
        TdpLiteBlurredSurfaceType(mx0.TdpLiteBlurredSurfaceType),
        TdpLiteBlurredTrailTags(mx0.TdpLiteBlurredTrailTags),
        TdpLiteReviewsSearch(mx0.TdpLiteBlurredReviewsSearchResults),
        TdpLiteGallerySights(mx0.GallerySightsTrailCard),
        TdpLiteGallerySeasons(mx0.GallerySeasonsTrailCard);

        public static final /* synthetic */ yra e;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final mx0 analyticsEnum;
        public static final s Companion = new s();
        public static final xvh c = myh.a(f2i.PUBLICATION, new ll10(15));

        static {
            e = new yra(new Generic[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13});
        }

        public Generic(mx0 mx0Var) {
            super(str, i);
            this.analyticsEnum = mx0Var;
        }

        public static wra getEntries() {
            return e;
        }

        public static Generic valueOf(String str) {
            return (Generic) Enum.valueOf(Generic.class, str);
        }

        public static Generic[] values() {
            return (Generic[]) d.clone();
        }

        @Override // com.alltrails.infra.plus.upsell.domain.UpsellTrigger
        /* JADX INFO: renamed from: getAnalyticsEnum, reason: from getter */
        public mx0 getC() {
            return this.analyticsEnum;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00000\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/alltrails/infra/plus/upsell/domain/UpsellTrigger$Unknown;", "Lcom/alltrails/infra/plus/upsell/domain/UpsellTrigger;", "<init>", "()V", "Legh;", "serializer", "()Legh;", "AllTrails.infra:infra-plus-upsell-domain"}, k = 1, mv = {2, 4, 0}, xi = 48)
    @lmv
    public static final /* data */ class Unknown implements UpsellTrigger {
        public static final Unknown INSTANCE = new Unknown();
        public static final mx0 b = mx0.Unknown;
        public static final /* synthetic */ xvh c = myh.a(f2i.PUBLICATION, new ll10(24));

        private Unknown() {
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Unknown);
        }

        @Override // com.alltrails.infra.plus.upsell.domain.UpsellTrigger
        /* JADX INFO: renamed from: getAnalyticsEnum */
        public final mx0 getC() {
            return b;
        }

        public final int hashCode() {
            return 1585816469;
        }

        public final egh serializer() {
            return (egh) c.getValue();
        }

        public final String toString() {
            return "Unknown";
        }
    }

    /* JADX INFO: renamed from: getAnalyticsEnum */
    mx0 getC();

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bw\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0004\u0082\u0001\u0001\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/alltrails/infra/plus/upsell/domain/UpsellTrigger$BehavioralWithParams;", "Lcom/alltrails/infra/plus/upsell/domain/UpsellTrigger;", "Companion", "PostNavCachedOfflineMap", "com/alltrails/infra/plus/upsell/domain/b", "Lcom/alltrails/infra/plus/upsell/domain/UpsellTrigger$BehavioralWithParams$PostNavCachedOfflineMap;", "AllTrails.infra:infra-plus-upsell-domain"}, k = 1, mv = {2, 4, 0}, xi = 48)
    @lmv
    public interface BehavioralWithParams extends UpsellTrigger {
        public static final b Companion = b.a;

        @Override // com.alltrails.infra.plus.upsell.domain.UpsellTrigger
        /* JADX INFO: renamed from: getAnalyticsEnum */
        default mx0 getC() {
            return ((PostNavCachedOfflineMap) this).c.getC();
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lcom/alltrails/infra/plus/upsell/domain/UpsellTrigger$BehavioralWithParams$PostNavCachedOfflineMap;", "Lcom/alltrails/infra/plus/upsell/domain/UpsellTrigger$BehavioralWithParams;", "Companion", "com/alltrails/infra/plus/upsell/domain/c", "com/alltrails/infra/plus/upsell/domain/d", "AllTrails.infra:infra-plus-upsell-domain"}, k = 1, mv = {2, 4, 0}, xi = 48)
        @lmv
        public static final /* data */ class PostNavCachedOfflineMap implements BehavioralWithParams {
            public static final d Companion = new d();
            public static final xvh[] d = {null, myh.a(f2i.PUBLICATION, new ll10(8))};
            public final boolean b;
            public final Behavioral c;

            public /* synthetic */ PostNavCachedOfflineMap(int i, boolean z, Behavioral behavioral) {
                if (1 != (i & 1)) {
                    waj.j0(i, 1, c.a.getDescriptor());
                    throw null;
                }
                this.b = z;
                if ((i & 2) == 0) {
                    this.c = Behavioral.PostNavCachedOfflineMap;
                } else {
                    this.c = behavioral;
                }
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof PostNavCachedOfflineMap)) {
                    return false;
                }
                PostNavCachedOfflineMap postNavCachedOfflineMap = (PostNavCachedOfflineMap) obj;
                return this.b == postNavCachedOfflineMap.b && this.c == postNavCachedOfflineMap.c;
            }

            public final int hashCode() {
                return this.c.hashCode() + (Boolean.hashCode(this.b) * 31);
            }

            public final String toString() {
                return "PostNavCachedOfflineMap(wentOffline=" + this.b + ", behavioralTrigger=" + this.c + ")";
            }

            public PostNavCachedOfflineMap(boolean z) {
                Behavioral behavioral = Behavioral.PostNavCachedOfflineMap;
                behavioral.getClass();
                this.b = z;
                this.c = behavioral;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u0000 \u00022\u00020\u0001:\u0007\u0003\u0004\u0005\u0006\u0007\b\t\u0082\u0001\u0002\n\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/alltrails/infra/plus/upsell/domain/UpsellTrigger$GenericWithParams;", "Lcom/alltrails/infra/plus/upsell/domain/UpsellTrigger;", "Companion", "TierPreSelect", "WithCustomOffers", "UpsellDeeplink", "SubscriptionManagement", "MembershipBenefitsCard", "ReiDiscountClaim", "com/alltrails/infra/plus/upsell/domain/t", "Lcom/alltrails/infra/plus/upsell/domain/UpsellTrigger$GenericWithParams$TierPreSelect;", "Lcom/alltrails/infra/plus/upsell/domain/UpsellTrigger$GenericWithParams$WithCustomOffers;", "AllTrails.infra:infra-plus-upsell-domain"}, k = 1, mv = {2, 4, 0}, xi = 48)
    @lmv
    public interface GenericWithParams extends UpsellTrigger {
        public static final t Companion = t.a;

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u0082\u0001\u0003\u0004\u0005\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/alltrails/infra/plus/upsell/domain/UpsellTrigger$GenericWithParams$TierPreSelect;", "Lcom/alltrails/infra/plus/upsell/domain/UpsellTrigger$GenericWithParams;", "Companion", "com/alltrails/infra/plus/upsell/domain/a0", "Lcom/alltrails/infra/plus/upsell/domain/UpsellTrigger$GenericWithParams$MembershipBenefitsCard;", "Lcom/alltrails/infra/plus/upsell/domain/UpsellTrigger$GenericWithParams$SubscriptionManagement;", "Lcom/alltrails/infra/plus/upsell/domain/UpsellTrigger$GenericWithParams$UpsellDeeplink;", "AllTrails.infra:infra-plus-upsell-domain"}, k = 1, mv = {2, 4, 0}, xi = 48)
        @lmv
        public interface TierPreSelect extends GenericWithParams {
            public static final a0 Companion = a0.a;

            /* JADX INFO: renamed from: a */
            nnx getB();
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u0082\u0001\u0001\u0004¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/alltrails/infra/plus/upsell/domain/UpsellTrigger$GenericWithParams$WithCustomOffers;", "Lcom/alltrails/infra/plus/upsell/domain/UpsellTrigger$GenericWithParams;", "Companion", "com/alltrails/infra/plus/upsell/domain/d0", "Lcom/alltrails/infra/plus/upsell/domain/UpsellTrigger$GenericWithParams$ReiDiscountClaim;", "AllTrails.infra:infra-plus-upsell-domain"}, k = 1, mv = {2, 4, 0}, xi = 48)
        @lmv
        public interface WithCustomOffers extends GenericWithParams {
            public static final d0 Companion = d0.a;
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lcom/alltrails/infra/plus/upsell/domain/UpsellTrigger$GenericWithParams$MembershipBenefitsCard;", "Lcom/alltrails/infra/plus/upsell/domain/UpsellTrigger$GenericWithParams$TierPreSelect;", "Companion", "com/alltrails/infra/plus/upsell/domain/u", "com/alltrails/infra/plus/upsell/domain/v", "AllTrails.infra:infra-plus-upsell-domain"}, k = 1, mv = {2, 4, 0}, xi = 48)
        @lmv
        public static final /* data */ class MembershipBenefitsCard implements TierPreSelect {
            public static final v Companion = new v();
            public static final xvh[] d;
            public final nnx b;
            public final mx0 c;

            static {
                f2i f2iVar = f2i.PUBLICATION;
                d = new xvh[]{myh.a(f2iVar, new ll10((byte) 16)), myh.a(f2iVar, new ll10((byte) 17))};
            }

            public /* synthetic */ MembershipBenefitsCard(int i, nnx nnxVar, mx0 mx0Var) {
                if (1 != (i & 1)) {
                    waj.j0(i, 1, u.a.getDescriptor());
                    throw null;
                }
                this.b = nnxVar;
                if ((i & 2) == 0) {
                    this.c = mx0.MembershipPageSubscriptionBenefitsCard;
                } else {
                    this.c = mx0Var;
                }
            }

            @Override // com.alltrails.infra.plus.upsell.domain.UpsellTrigger.GenericWithParams.TierPreSelect
            /* JADX INFO: renamed from: a, reason: from getter */
            public final nnx getB() {
                return this.b;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof MembershipBenefitsCard)) {
                    return false;
                }
                MembershipBenefitsCard membershipBenefitsCard = (MembershipBenefitsCard) obj;
                return Intrinsics.f(this.b, membershipBenefitsCard.b) && this.c == membershipBenefitsCard.c;
            }

            @Override // com.alltrails.infra.plus.upsell.domain.UpsellTrigger
            /* JADX INFO: renamed from: getAnalyticsEnum, reason: from getter */
            public final mx0 getC() {
                return this.c;
            }

            public final int hashCode() {
                return this.c.hashCode() + (this.b.hashCode() * 31);
            }

            public final String toString() {
                return "MembershipBenefitsCard(tierPreSelect=" + this.b + ", analyticsEnum=" + this.c + ")";
            }

            public MembershipBenefitsCard(nnx nnxVar, mx0 mx0Var) {
                nnxVar.getClass();
                mx0Var.getClass();
                this.b = nnxVar;
                this.c = mx0Var;
            }

            public /* synthetic */ MembershipBenefitsCard(nnx nnxVar) {
                this(nnxVar, mx0.MembershipPageSubscriptionBenefitsCard);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lcom/alltrails/infra/plus/upsell/domain/UpsellTrigger$GenericWithParams$ReiDiscountClaim;", "Lcom/alltrails/infra/plus/upsell/domain/UpsellTrigger$GenericWithParams$WithCustomOffers;", "Companion", "com/alltrails/infra/plus/upsell/domain/w", "com/alltrails/infra/plus/upsell/domain/x", "AllTrails.infra:infra-plus-upsell-domain"}, k = 1, mv = {2, 4, 0}, xi = 48)
        @lmv
        public static final /* data */ class ReiDiscountClaim implements WithCustomOffers {
            public static final x Companion = new x();
            public static final xvh[] d;
            public final List b;
            public final mx0 c;

            static {
                f2i f2iVar = f2i.PUBLICATION;
                d = new xvh[]{myh.a(f2iVar, new ll10((byte) 18)), myh.a(f2iVar, new ll10((byte) 19))};
            }

            public /* synthetic */ ReiDiscountClaim(int i, List list, mx0 mx0Var) {
                if (1 != (i & 1)) {
                    waj.j0(i, 1, w.a.getDescriptor());
                    throw null;
                }
                this.b = list;
                if ((i & 2) == 0) {
                    this.c = mx0.ReiDiscountClaim;
                } else {
                    this.c = mx0Var;
                }
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof ReiDiscountClaim) && Intrinsics.f(this.b, ((ReiDiscountClaim) obj).b);
            }

            @Override // com.alltrails.infra.plus.upsell.domain.UpsellTrigger
            /* JADX INFO: renamed from: getAnalyticsEnum, reason: from getter */
            public final mx0 getC() {
                return this.c;
            }

            public final int hashCode() {
                return this.b.hashCode();
            }

            public final String toString() {
                return yjx.j("ReiDiscountClaim(offers=", ")", this.b);
            }

            public ReiDiscountClaim(ArrayList arrayList) {
                this.b = arrayList;
                this.c = mx0.ReiDiscountClaim;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lcom/alltrails/infra/plus/upsell/domain/UpsellTrigger$GenericWithParams$SubscriptionManagement;", "Lcom/alltrails/infra/plus/upsell/domain/UpsellTrigger$GenericWithParams$TierPreSelect;", "Companion", "com/alltrails/infra/plus/upsell/domain/y", "com/alltrails/infra/plus/upsell/domain/z", "AllTrails.infra:infra-plus-upsell-domain"}, k = 1, mv = {2, 4, 0}, xi = 48)
        @lmv
        public static final /* data */ class SubscriptionManagement implements TierPreSelect {
            public static final z Companion = new z();
            public static final xvh[] d;
            public final nnx b;
            public final mx0 c;

            static {
                f2i f2iVar = f2i.PUBLICATION;
                d = new xvh[]{myh.a(f2iVar, new ll10((byte) 20)), myh.a(f2iVar, new ll10((byte) 21))};
            }

            public /* synthetic */ SubscriptionManagement(int i, nnx nnxVar, mx0 mx0Var) {
                if (1 != (i & 1)) {
                    waj.j0(i, 1, y.a.getDescriptor());
                    throw null;
                }
                this.b = nnxVar;
                if ((i & 2) == 0) {
                    this.c = mx0.SubscriptionManagement;
                } else {
                    this.c = mx0Var;
                }
            }

            @Override // com.alltrails.infra.plus.upsell.domain.UpsellTrigger.GenericWithParams.TierPreSelect
            /* JADX INFO: renamed from: a, reason: from getter */
            public final nnx getB() {
                return this.b;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof SubscriptionManagement) && Intrinsics.f(this.b, ((SubscriptionManagement) obj).b);
            }

            @Override // com.alltrails.infra.plus.upsell.domain.UpsellTrigger
            /* JADX INFO: renamed from: getAnalyticsEnum, reason: from getter */
            public final mx0 getC() {
                return this.c;
            }

            public final int hashCode() {
                nnx nnxVar = this.b;
                if (nnxVar == null) {
                    return 0;
                }
                return nnxVar.hashCode();
            }

            public final String toString() {
                return "SubscriptionManagement(tierPreSelect=" + this.b + ")";
            }

            public SubscriptionManagement(nnx nnxVar) {
                this.b = nnxVar;
                this.c = mx0.SubscriptionManagement;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lcom/alltrails/infra/plus/upsell/domain/UpsellTrigger$GenericWithParams$UpsellDeeplink;", "Lcom/alltrails/infra/plus/upsell/domain/UpsellTrigger$GenericWithParams$TierPreSelect;", "Companion", "com/alltrails/infra/plus/upsell/domain/b0", "com/alltrails/infra/plus/upsell/domain/c0", "AllTrails.infra:infra-plus-upsell-domain"}, k = 1, mv = {2, 4, 0}, xi = 48)
        @lmv
        public static final /* data */ class UpsellDeeplink implements TierPreSelect {
            public static final c0 Companion = new c0();
            public static final xvh[] d;
            public final nnx b;
            public final mx0 c;

            static {
                f2i f2iVar = f2i.PUBLICATION;
                d = new xvh[]{myh.a(f2iVar, new ll10((byte) 22)), myh.a(f2iVar, new ll10((byte) 23))};
            }

            public /* synthetic */ UpsellDeeplink(int i, nnx nnxVar, mx0 mx0Var) {
                if (1 != (i & 1)) {
                    waj.j0(i, 1, b0.a.getDescriptor());
                    throw null;
                }
                this.b = nnxVar;
                if ((i & 2) == 0) {
                    this.c = mx0.OpenDeepLink;
                } else {
                    this.c = mx0Var;
                }
            }

            @Override // com.alltrails.infra.plus.upsell.domain.UpsellTrigger.GenericWithParams.TierPreSelect
            /* JADX INFO: renamed from: a, reason: from getter */
            public final nnx getB() {
                return this.b;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof UpsellDeeplink) && Intrinsics.f(this.b, ((UpsellDeeplink) obj).b);
            }

            @Override // com.alltrails.infra.plus.upsell.domain.UpsellTrigger
            /* JADX INFO: renamed from: getAnalyticsEnum, reason: from getter */
            public final mx0 getC() {
                return this.c;
            }

            public final int hashCode() {
                nnx nnxVar = this.b;
                if (nnxVar == null) {
                    return 0;
                }
                return nnxVar.hashCode();
            }

            public final String toString() {
                return "UpsellDeeplink(tierPreSelect=" + this.b + ")";
            }

            public UpsellDeeplink(nnx nnxVar) {
                this.b = nnxVar;
                this.c = mx0.OpenDeepLink;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u0000 \u00022\u00020\u0001:\u0003\u0003\u0004\u0005\u0082\u0001\u0002\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/alltrails/infra/plus/upsell/domain/UpsellTrigger$Feature;", "Lcom/alltrails/infra/plus/upsell/domain/UpsellTrigger;", "Companion", "Paywall", "PaywallWithParams", "com/alltrails/infra/plus/upsell/domain/f", "Lcom/alltrails/infra/plus/upsell/domain/UpsellTrigger$Feature$Paywall;", "Lcom/alltrails/infra/plus/upsell/domain/UpsellTrigger$Feature$PaywallWithParams;", "AllTrails.infra:infra-plus-upsell-domain"}, k = 1, mv = {2, 4, 0}, xi = 48)
    @lmv
    public interface Feature extends UpsellTrigger {
        public static final f Companion = f.a;

        /* JADX WARN: Enum visitor error
        jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'AdvancedConditionsOverlaySelected' uses external variables
        	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
        	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
        	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
        	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
        	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
        	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
         */
        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\bc\b\u0087\u0081\u0002\u0018\u0000 \u000f2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001\u0010R\u001a\u0010\b\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\u000e\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rj\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<j\u0002\b=j\u0002\b>j\u0002\b?j\u0002\b@j\u0002\bAj\u0002\bBj\u0002\bCj\u0002\bDj\u0002\bEj\u0002\bFj\u0002\bGj\u0002\bHj\u0002\bIj\u0002\bJj\u0002\bKj\u0002\bLj\u0002\bMj\u0002\bNj\u0002\bOj\u0002\bPj\u0002\bQj\u0002\bRj\u0002\bSj\u0002\bTj\u0002\bUj\u0002\bVj\u0002\bWj\u0002\bXj\u0002\bYj\u0002\bZj\u0002\b[j\u0002\b\\j\u0002\b]j\u0002\b^j\u0002\b_j\u0002\b`j\u0002\baj\u0002\bbj\u0002\bcj\u0002\bdj\u0002\bej\u0002\bfj\u0002\bgj\u0002\bhj\u0002\bij\u0002\bjj\u0002\bk¨\u0006l"}, d2 = {"Lcom/alltrails/infra/plus/upsell/domain/UpsellTrigger$Feature$Paywall;", "Lcom/alltrails/infra/plus/upsell/domain/UpsellTrigger$Feature;", "", "Lbge;", "b", "Lbge;", "getFeature", "()Lbge;", ggz.FEATURE, "Lmx0;", "c", "Lmx0;", "getAnalyticsEnum", "()Lmx0;", "analyticsEnum", "Companion", "com/alltrails/infra/plus/upsell/domain/g", "TDPAdUpsellButton", "AdvancedConditionsOverlaySelected", "AdvancedConditionsTrailCardTapped", "AdvancedConditionsPreviewEnded", "AdvancedConditionsTrailCardPreviewEnded", "TdpLiteBlurredTrailConditions", "TdpLiteBlurredWeather", "NavigatorTrailInfoModalConditionsCta", "AreaMapDownload", "AreasSavedNullStateCta", "CustomRouteEditorExploreCta", "CustomRouteEditorNavigatorCta", "CustomRouteEditorSavedTabCta", "CustomRouteEditorTrailPageCta", "TrailDetailsBackpackingBannerCta", "CustomRouteEditorUnlockCta", "CustomRouteEditorPreviewEnded", "Map3DCta", "CustomRouteDetailsDownloadMap", "DownloadList", "ExploreOfflineNullStateCta", "GuidePageDownloadCta", "MapLayerSheetDownloadLayer", "MapLayerSheetOsGreatBritainLayer", "MapLayerSheetOsGreatBritainDownload", "NavigatorTrailInfoModalSpottyServiceCta", "OutdoorLensScreenMapDownload", "ObservationResultPageTrailCardDownload", "PoiTrailDownloadCta", "ParkPageTrailCardDownload", "ParkDetailsPageTrailCardDownload", "RecordingDetailDownloadLayer", "SavedDownloadsNullStateUpsellCta", "SavedTabTrailCardDownload", "SelectRouteUpsellCta", "TrailCardDownloadCta", "TrailMapTapDownloadNotification", "HeatmapsOverlaySelectedExplore", "HeatmapsOverlaySelectedNavigator", "LiveShareIntroPageCta", "LiveShareNavigatorCta", "RouteDirectionsNavigatorMenuCta", "RouteDirectionsNavigatorToggleCta", "RouteDirectionsTrailDetailsPageCta", "NavigatorTrailInfoModalManyTurnsCta", "RouteDirectionsWrongTurnAlert", "TapAnywhereMenuTakeMeThereCta", "TapAnywhereMenuBuildCustomRouteCta", "NavigatorSearchAlongTrailCta", "ClimbsAndSightsCta", "AudioAlertsNavigatorToggleCta", "AudioAlertsDeeplink", "ParkDownloadCta", "WelcomeToParkAutoDownload", "ParkDownloadEducationPageCta", "ParkCellCoverageCalloutCta", "ParksSavedNullStateCta", "ObservationIdLogbook", "ObservationIdCamera", "TDPGalleryUnlockTourParkCta", "TDPGalleryUnlockTourTrailCta", "PhotoTourParkPreviewEnded", "PhotoTourParkPreviewUnlockCta", "PhotoTourTrailPreviewEnded", "PhotoTourTrailPreviewUnlockCta", "SendToCorosCta", "SendToGarminCta", "TDPTrailVisitationCta", "TdpLiteBlurredPopularTimes", "PublicLandsOverlaySelectedExplore", "PublicLandsOverlaySelectedNavigator", "PublicLandsOverlaySelectedCustomRouteEditor", "PrivateLandsOverlaySelectedExplore", "PrivateLandsOverlaySelectedNavigator", "PrivateLandsOverlaySelectedCustomRouteEditor", "FallFoliageOverlaySelectedExplore", "FallFoliageOverlaySelectedTrail", "FallFoliageOverlaySelectedNavigator", "FallFoliageOverlaySelectedCustomRouteEditor", "SelectAdditionalMapOverlay", "SlopeAngleOverlaySelectedExplore", "SlopeAngleOverlaySelectedNavigator", "SlopeAngleOverlaySelectedCustomRouteEditor", "HillshadeOverlaySelectedExplore", "HillshadeOverlaySelectedNavigator", "HillshadeOverlaySelectedCustomRouteEditor", "FlyoversPreview", "TripAssistantCreateCta", "ShareElevationAssetUnlockCta", "PermitDetailsCta", "GroundReportsOverlaySelected", "AllTrails.infra:infra-plus-upsell-domain"}, k = 1, mv = {2, 4, 0}, xi = 48)
        @lmv
        public static final class Paywall implements Feature {
            public static final Paywall AdvancedConditionsOverlaySelected;
            public static final Paywall AdvancedConditionsPreviewEnded;
            public static final Paywall AdvancedConditionsTrailCardPreviewEnded;
            public static final Paywall AdvancedConditionsTrailCardTapped;
            public static final Paywall AreaMapDownload;
            public static final Paywall AreasSavedNullStateCta;
            public static final Paywall AudioAlertsDeeplink;
            public static final Paywall AudioAlertsNavigatorToggleCta;
            public static final Paywall ClimbsAndSightsCta;
            public static final g Companion;
            public static final Paywall CustomRouteDetailsDownloadMap;
            public static final Paywall CustomRouteEditorExploreCta;
            public static final Paywall CustomRouteEditorNavigatorCta;
            public static final Paywall CustomRouteEditorPreviewEnded;
            public static final Paywall CustomRouteEditorSavedTabCta;
            public static final Paywall CustomRouteEditorTrailPageCta;
            public static final Paywall CustomRouteEditorUnlockCta;
            public static final Paywall DownloadList;
            public static final Paywall ExploreOfflineNullStateCta;
            public static final Paywall FallFoliageOverlaySelectedCustomRouteEditor;
            public static final Paywall FallFoliageOverlaySelectedExplore;
            public static final Paywall FallFoliageOverlaySelectedNavigator;
            public static final Paywall FallFoliageOverlaySelectedTrail;
            public static final Paywall FlyoversPreview;
            public static final Paywall GroundReportsOverlaySelected;
            public static final Paywall GuidePageDownloadCta;
            public static final Paywall HeatmapsOverlaySelectedExplore;
            public static final Paywall HeatmapsOverlaySelectedNavigator;
            public static final Paywall HillshadeOverlaySelectedCustomRouteEditor;
            public static final Paywall HillshadeOverlaySelectedExplore;
            public static final Paywall HillshadeOverlaySelectedNavigator;
            public static final Paywall LiveShareIntroPageCta;
            public static final Paywall LiveShareNavigatorCta;
            public static final Paywall Map3DCta;
            public static final Paywall MapLayerSheetDownloadLayer;
            public static final Paywall MapLayerSheetOsGreatBritainDownload;
            public static final Paywall MapLayerSheetOsGreatBritainLayer;
            public static final Paywall NavigatorSearchAlongTrailCta;
            public static final Paywall NavigatorTrailInfoModalConditionsCta;
            public static final Paywall NavigatorTrailInfoModalManyTurnsCta;
            public static final Paywall NavigatorTrailInfoModalSpottyServiceCta;
            public static final Paywall ObservationIdCamera;
            public static final Paywall ObservationIdLogbook;
            public static final Paywall ObservationResultPageTrailCardDownload;
            public static final Paywall OutdoorLensScreenMapDownload;
            public static final Paywall ParkCellCoverageCalloutCta;
            public static final Paywall ParkDetailsPageTrailCardDownload;
            public static final Paywall ParkDownloadCta;
            public static final Paywall ParkDownloadEducationPageCta;
            public static final Paywall ParkPageTrailCardDownload;
            public static final Paywall ParksSavedNullStateCta;
            public static final Paywall PermitDetailsCta;
            public static final Paywall PhotoTourParkPreviewEnded;
            public static final Paywall PhotoTourParkPreviewUnlockCta;
            public static final Paywall PhotoTourTrailPreviewEnded;
            public static final Paywall PhotoTourTrailPreviewUnlockCta;
            public static final Paywall PoiTrailDownloadCta;
            public static final Paywall PrivateLandsOverlaySelectedCustomRouteEditor;
            public static final Paywall PrivateLandsOverlaySelectedExplore;
            public static final Paywall PrivateLandsOverlaySelectedNavigator;
            public static final Paywall PublicLandsOverlaySelectedCustomRouteEditor;
            public static final Paywall PublicLandsOverlaySelectedExplore;
            public static final Paywall PublicLandsOverlaySelectedNavigator;
            public static final Paywall RecordingDetailDownloadLayer;
            public static final Paywall RouteDirectionsNavigatorMenuCta;
            public static final Paywall RouteDirectionsNavigatorToggleCta;
            public static final Paywall RouteDirectionsTrailDetailsPageCta;
            public static final Paywall RouteDirectionsWrongTurnAlert;
            public static final Paywall SavedDownloadsNullStateUpsellCta;
            public static final Paywall SavedTabTrailCardDownload;
            public static final Paywall SelectAdditionalMapOverlay;
            public static final Paywall SelectRouteUpsellCta;
            public static final Paywall SendToCorosCta;
            public static final Paywall SendToGarminCta;
            public static final Paywall ShareElevationAssetUnlockCta;
            public static final Paywall SlopeAngleOverlaySelectedCustomRouteEditor;
            public static final Paywall SlopeAngleOverlaySelectedExplore;
            public static final Paywall SlopeAngleOverlaySelectedNavigator;
            public static final Paywall TDPAdUpsellButton;
            public static final Paywall TDPGalleryUnlockTourParkCta;
            public static final Paywall TDPGalleryUnlockTourTrailCta;
            public static final Paywall TDPTrailVisitationCta;
            public static final Paywall TapAnywhereMenuBuildCustomRouteCta;
            public static final Paywall TapAnywhereMenuTakeMeThereCta;
            public static final Paywall TdpLiteBlurredPopularTimes;
            public static final Paywall TdpLiteBlurredTrailConditions;
            public static final Paywall TdpLiteBlurredWeather;
            public static final Paywall TrailCardDownloadCta;
            public static final Paywall TrailDetailsBackpackingBannerCta;
            public static final Paywall TrailMapTapDownloadNotification;
            public static final Paywall TripAssistantCreateCta;
            public static final Paywall WelcomeToParkAutoDownload;
            public static final xvh d;
            public static final /* synthetic */ Paywall[] e;
            public static final /* synthetic */ yra f;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            public final bge feature;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            public final mx0 analyticsEnum;

            static {
                Paywall paywall = new Paywall("TDPAdUpsellButton", 0, lee.b, mx0.TapAdExplanation);
                TDPAdUpsellButton = paywall;
                mee meeVar = mee.b;
                Paywall paywall2 = new Paywall("AdvancedConditionsOverlaySelected", 1, meeVar, mx0.AdvancedConditionsLayerTapped);
                AdvancedConditionsOverlaySelected = paywall2;
                Paywall paywall3 = new Paywall("AdvancedConditionsTrailCardTapped", 2, meeVar, mx0.AdvancedConditionsTrailPageCardTapped);
                AdvancedConditionsTrailCardTapped = paywall3;
                Paywall paywall4 = new Paywall("AdvancedConditionsPreviewEnded", 3, meeVar, mx0.AdvancedConditionsPreviewFromTrailPageEnded);
                AdvancedConditionsPreviewEnded = paywall4;
                Paywall paywall5 = new Paywall("AdvancedConditionsTrailCardPreviewEnded", 4, meeVar, mx0.AdvancedConditionsPreviewEnded);
                AdvancedConditionsTrailCardPreviewEnded = paywall5;
                Paywall paywall6 = new Paywall("TdpLiteBlurredTrailConditions", 5, meeVar, mx0.TdpLiteBlurredTrailConditions);
                TdpLiteBlurredTrailConditions = paywall6;
                Paywall paywall7 = new Paywall("TdpLiteBlurredWeather", 6, meeVar, mx0.TdpLiteBlurredWeather);
                TdpLiteBlurredWeather = paywall7;
                Paywall paywall8 = new Paywall("NavigatorTrailInfoModalConditionsCta", 7, meeVar, mx0.NavigatorConditions);
                NavigatorTrailInfoModalConditionsCta = paywall8;
                nee neeVar = nee.b;
                Paywall paywall9 = new Paywall("AreaMapDownload", 8, neeVar, mx0.DownloadAreaMap);
                AreaMapDownload = paywall9;
                Paywall paywall10 = new Paywall("AreasSavedNullStateCta", 9, neeVar, mx0.DownloadAreaEmptyState);
                AreasSavedNullStateCta = paywall10;
                tee teeVar = tee.b;
                Paywall paywall11 = new Paywall("CustomRouteEditorExploreCta", 10, teeVar, mx0.CustomRoutesExploreCtaTapped);
                CustomRouteEditorExploreCta = paywall11;
                Paywall paywall12 = new Paywall("CustomRouteEditorNavigatorCta", 11, teeVar, mx0.CustomRoutesNavigatorCtaTapped);
                CustomRouteEditorNavigatorCta = paywall12;
                Paywall paywall13 = new Paywall("CustomRouteEditorSavedTabCta", 12, teeVar, mx0.CustomRoutesSavedCtaTapped);
                CustomRouteEditorSavedTabCta = paywall13;
                Paywall paywall14 = new Paywall("CustomRouteEditorTrailPageCta", 13, teeVar, mx0.CustomRoutesTrailPageCtaTapped);
                CustomRouteEditorTrailPageCta = paywall14;
                Paywall paywall15 = new Paywall("TrailDetailsBackpackingBannerCta", 14, teeVar, mx0.TrailDetailsBackpackingBannerTapped);
                TrailDetailsBackpackingBannerCta = paywall15;
                Paywall paywall16 = new Paywall("CustomRouteEditorUnlockCta", 15, teeVar, mx0.CustomRoutesIntroCtaTapped);
                CustomRouteEditorUnlockCta = paywall16;
                Paywall paywall17 = new Paywall("CustomRouteEditorPreviewEnded", 16, teeVar, mx0.CustomRoutesPreviewEnded);
                CustomRouteEditorPreviewEnded = paywall17;
                Paywall paywall18 = new Paywall("Map3DCta", 17, ufe.b, mx0.ThreeDMapsTapped);
                Map3DCta = paywall18;
                afe afeVar = afe.b;
                Paywall paywall19 = new Paywall("CustomRouteDetailsDownloadMap", 18, afeVar, mx0.MapViewDownloadCta);
                CustomRouteDetailsDownloadMap = paywall19;
                Paywall paywall20 = new Paywall("DownloadList", 19, afeVar, mx0.ListDownloadButtonTapped);
                DownloadList = paywall20;
                Paywall paywall21 = new Paywall("ExploreOfflineNullStateCta", 20, afeVar, mx0.ExploreNullState);
                ExploreOfflineNullStateCta = paywall21;
                mx0 mx0Var = mx0.DownloadMapLayer;
                Paywall paywall22 = new Paywall("GuidePageDownloadCta", 21, afeVar, mx0Var);
                GuidePageDownloadCta = paywall22;
                Paywall paywall23 = new Paywall("MapLayerSheetDownloadLayer", 22, afeVar, mx0Var);
                MapLayerSheetDownloadLayer = paywall23;
                efe efeVar = efe.b;
                mx0 mx0Var2 = mx0.OsGreatBritainMaps;
                Paywall paywall24 = new Paywall("MapLayerSheetOsGreatBritainLayer", 23, efeVar, mx0Var2);
                MapLayerSheetOsGreatBritainLayer = paywall24;
                Paywall paywall25 = new Paywall("MapLayerSheetOsGreatBritainDownload", 24, efeVar, mx0Var2);
                MapLayerSheetOsGreatBritainDownload = paywall25;
                Paywall paywall26 = new Paywall("NavigatorTrailInfoModalSpottyServiceCta", 25, afeVar, mx0.NavigatorSpottyService);
                NavigatorTrailInfoModalSpottyServiceCta = paywall26;
                Paywall paywall27 = new Paywall("OutdoorLensScreenMapDownload", 26, afeVar, mx0Var);
                OutdoorLensScreenMapDownload = paywall27;
                mx0 mx0Var3 = mx0.TrailCardDownload;
                Paywall paywall28 = new Paywall("ObservationResultPageTrailCardDownload", 27, afeVar, mx0Var3);
                ObservationResultPageTrailCardDownload = paywall28;
                Paywall paywall29 = new Paywall("PoiTrailDownloadCta", 28, afeVar, mx0.PoiTrailDownload);
                PoiTrailDownloadCta = paywall29;
                Paywall paywall30 = new Paywall("ParkPageTrailCardDownload", 29, afeVar, mx0Var3);
                ParkPageTrailCardDownload = paywall30;
                Paywall paywall31 = new Paywall("ParkDetailsPageTrailCardDownload", 30, afeVar, mx0Var3);
                ParkDetailsPageTrailCardDownload = paywall31;
                Paywall paywall32 = new Paywall("RecordingDetailDownloadLayer", 31, afeVar, mx0Var);
                RecordingDetailDownloadLayer = paywall32;
                Paywall paywall33 = new Paywall("SavedDownloadsNullStateUpsellCta", 32, afeVar, mx0.SavedDownloadsNullStateGetProCta);
                SavedDownloadsNullStateUpsellCta = paywall33;
                Paywall paywall34 = new Paywall("SavedTabTrailCardDownload", 33, afeVar, mx0Var3);
                SavedTabTrailCardDownload = paywall34;
                Paywall paywall35 = new Paywall("SelectRouteUpsellCta", 34, afeVar, mx0.SelectRoute);
                SelectRouteUpsellCta = paywall35;
                Paywall paywall36 = new Paywall("TrailCardDownloadCta", 35, afeVar, mx0Var3);
                TrailCardDownloadCta = paywall36;
                Paywall paywall37 = new Paywall("TrailMapTapDownloadNotification", 36, afeVar, mx0.TapMapDownloadNotification);
                TrailMapTapDownloadNotification = paywall37;
                ree reeVar = ree.b;
                Paywall paywall38 = new Paywall("HeatmapsOverlaySelectedExplore", 37, reeVar, mx0.CommunityHeatmapsLayerTappedExploreMap);
                HeatmapsOverlaySelectedExplore = paywall38;
                Paywall paywall39 = new Paywall("HeatmapsOverlaySelectedNavigator", 38, reeVar, mx0.CommunityHeatmapsLayerTappedNavigatorMap);
                HeatmapsOverlaySelectedNavigator = paywall39;
                zee zeeVar = zee.b;
                Paywall paywall40 = new Paywall("LiveShareIntroPageCta", 39, zeeVar, mx0.LiveShareIntroScreen);
                LiveShareIntroPageCta = paywall40;
                Paywall paywall41 = new Paywall("LiveShareNavigatorCta", 40, zeeVar, mx0.LiveShare);
                LiveShareNavigatorCta = paywall41;
                lfe lfeVar = lfe.b;
                mx0 mx0Var4 = mx0.TurnByTurnTapped;
                Paywall paywall42 = new Paywall("RouteDirectionsNavigatorMenuCta", 41, lfeVar, mx0Var4);
                RouteDirectionsNavigatorMenuCta = paywall42;
                Paywall paywall43 = new Paywall("RouteDirectionsNavigatorToggleCta", 42, lfeVar, mx0Var4);
                RouteDirectionsNavigatorToggleCta = paywall43;
                Paywall paywall44 = new Paywall("RouteDirectionsTrailDetailsPageCta", 43, lfeVar, mx0Var4);
                RouteDirectionsTrailDetailsPageCta = paywall44;
                age ageVar = age.b;
                Paywall paywall45 = new Paywall("NavigatorTrailInfoModalManyTurnsCta", 44, ageVar, mx0.NavigatorWrongTurnAlerts);
                NavigatorTrailInfoModalManyTurnsCta = paywall45;
                Paywall paywall46 = new Paywall("RouteDirectionsWrongTurnAlert", 45, ageVar, mx0.WrongTurnAlertBannerEnabled);
                RouteDirectionsWrongTurnAlert = paywall46;
                Paywall paywall47 = new Paywall("TapAnywhereMenuTakeMeThereCta", 46, tfe.b, mx0.NavigatorTapAnywhereMenuTakeMeThereTapped);
                TapAnywhereMenuTakeMeThereCta = paywall47;
                Paywall paywall48 = new Paywall("TapAnywhereMenuBuildCustomRouteCta", 47, teeVar, mx0.NavigatorTapAnywhereMenuCustomRoutesTapped);
                TapAnywhereMenuBuildCustomRouteCta = paywall48;
                Paywall paywall49 = new Paywall("NavigatorSearchAlongTrailCta", 48, mfe.b, mx0.SearchAlongTrail);
                NavigatorSearchAlongTrailCta = paywall49;
                Paywall paywall50 = new Paywall("ClimbsAndSightsCta", 49, uee.b, mx0.NavigatorSightsAndClimbsLockCard);
                ClimbsAndSightsCta = paywall50;
                oee oeeVar = oee.b;
                mx0 mx0Var5 = mx0.AudioAlerts;
                Paywall paywall51 = new Paywall("AudioAlertsNavigatorToggleCta", 50, oeeVar, mx0Var5);
                AudioAlertsNavigatorToggleCta = paywall51;
                Paywall paywall52 = new Paywall("AudioAlertsDeeplink", 51, oeeVar, mx0Var5);
                AudioAlertsDeeplink = paywall52;
                ffe ffeVar = ffe.b;
                mx0 mx0Var6 = mx0.ParkDownload;
                Paywall paywall53 = new Paywall("ParkDownloadCta", 52, ffeVar, mx0Var6);
                ParkDownloadCta = paywall53;
                Paywall paywall54 = new Paywall("WelcomeToParkAutoDownload", 53, ffeVar, mx0.ParkWelcomeModalDownloadCta);
                WelcomeToParkAutoDownload = paywall54;
                Paywall paywall55 = new Paywall("ParkDownloadEducationPageCta", 54, ffeVar, mx0Var6);
                ParkDownloadEducationPageCta = paywall55;
                Paywall paywall56 = new Paywall("ParkCellCoverageCalloutCta", 55, ffeVar, mx0.ParkCellCoverageCallout);
                ParkCellCoverageCalloutCta = paywall56;
                Paywall paywall57 = new Paywall("ParksSavedNullStateCta", 56, ffeVar, mx0Var6);
                ParksSavedNullStateCta = paywall57;
                ife ifeVar = ife.b;
                Paywall paywall58 = new Paywall("ObservationIdLogbook", 57, ifeVar, mx0.ObservationIdLogbook);
                ObservationIdLogbook = paywall58;
                Paywall paywall59 = new Paywall("ObservationIdCamera", 58, ifeVar, mx0.ObservationIdCamera);
                ObservationIdCamera = paywall59;
                hfe hfeVar = hfe.b;
                mx0 mx0Var7 = mx0.GalleryTourParks;
                Paywall paywall60 = new Paywall("TDPGalleryUnlockTourParkCta", 59, hfeVar, mx0Var7);
                TDPGalleryUnlockTourParkCta = paywall60;
                mx0 mx0Var8 = mx0.GalleryTourTrailCard;
                Paywall paywall61 = new Paywall("TDPGalleryUnlockTourTrailCta", 60, hfeVar, mx0Var8);
                TDPGalleryUnlockTourTrailCta = paywall61;
                Paywall paywall62 = new Paywall("PhotoTourParkPreviewEnded", 61, hfeVar, mx0Var7);
                PhotoTourParkPreviewEnded = paywall62;
                Paywall paywall63 = new Paywall("PhotoTourParkPreviewUnlockCta", 62, hfeVar, mx0Var7);
                PhotoTourParkPreviewUnlockCta = paywall63;
                Paywall paywall64 = new Paywall("PhotoTourTrailPreviewEnded", 63, hfeVar, mx0Var8);
                PhotoTourTrailPreviewEnded = paywall64;
                Paywall paywall65 = new Paywall("PhotoTourTrailPreviewUnlockCta", 64, hfeVar, mx0Var8);
                PhotoTourTrailPreviewUnlockCta = paywall65;
                Paywall paywall66 = new Paywall("SendToCorosCta", 65, nfe.b, mx0.SendRoutesToCoros);
                SendToCorosCta = paywall66;
                Paywall paywall67 = new Paywall("SendToGarminCta", 66, ofe.b, mx0.SendRoutesToGarmin);
                SendToGarminCta = paywall67;
                xfe xfeVar = xfe.b;
                Paywall paywall68 = new Paywall("TDPTrailVisitationCta", 67, xfeVar, mx0.VisitationShowMore);
                TDPTrailVisitationCta = paywall68;
                Paywall paywall69 = new Paywall("TdpLiteBlurredPopularTimes", 68, xfeVar, mx0.TdpLiteBlurredPopularTimes);
                TdpLiteBlurredPopularTimes = paywall69;
                zfe zfeVar = zfe.b;
                mx0 mx0Var9 = mx0.SelectLandBoundariesOverlay;
                Paywall paywall70 = new Paywall("PublicLandsOverlaySelectedExplore", 69, zfeVar, mx0Var9);
                PublicLandsOverlaySelectedExplore = paywall70;
                Paywall paywall71 = new Paywall("PublicLandsOverlaySelectedNavigator", 70, zfeVar, mx0Var9);
                PublicLandsOverlaySelectedNavigator = paywall71;
                Paywall paywall72 = new Paywall("PublicLandsOverlaySelectedCustomRouteEditor", 71, zfeVar, mx0Var9);
                PublicLandsOverlaySelectedCustomRouteEditor = paywall72;
                kfe kfeVar = kfe.b;
                mx0 mx0Var10 = mx0.SelectMapOverlay;
                Paywall paywall73 = new Paywall("PrivateLandsOverlaySelectedExplore", 72, kfeVar, mx0Var10);
                PrivateLandsOverlaySelectedExplore = paywall73;
                Paywall paywall74 = new Paywall("PrivateLandsOverlaySelectedNavigator", 73, kfeVar, mx0Var10);
                PrivateLandsOverlaySelectedNavigator = paywall74;
                Paywall paywall75 = new Paywall("PrivateLandsOverlaySelectedCustomRouteEditor", 74, kfeVar, mx0Var10);
                PrivateLandsOverlaySelectedCustomRouteEditor = paywall75;
                vee veeVar = vee.b;
                mx0 mx0Var11 = mx0.SelectFallFoliageOverlay;
                Paywall paywall76 = new Paywall("FallFoliageOverlaySelectedExplore", 75, veeVar, mx0Var11);
                FallFoliageOverlaySelectedExplore = paywall76;
                Paywall paywall77 = new Paywall("FallFoliageOverlaySelectedTrail", 76, veeVar, mx0Var11);
                FallFoliageOverlaySelectedTrail = paywall77;
                Paywall paywall78 = new Paywall("FallFoliageOverlaySelectedNavigator", 77, veeVar, mx0Var10);
                FallFoliageOverlaySelectedNavigator = paywall78;
                Paywall paywall79 = new Paywall("FallFoliageOverlaySelectedCustomRouteEditor", 78, veeVar, mx0Var11);
                FallFoliageOverlaySelectedCustomRouteEditor = paywall79;
                Paywall paywall80 = new Paywall("SelectAdditionalMapOverlay", 79, cfe.b, mx0.SelectAdditionalMapOverlay);
                SelectAdditionalMapOverlay = paywall80;
                qfe qfeVar = qfe.b;
                mx0 mx0Var12 = mx0.SelectSlopeAngleOverlay;
                Paywall paywall81 = new Paywall("SlopeAngleOverlaySelectedExplore", 80, qfeVar, mx0Var12);
                SlopeAngleOverlaySelectedExplore = paywall81;
                Paywall paywall82 = new Paywall("SlopeAngleOverlaySelectedNavigator", 81, qfeVar, mx0Var12);
                SlopeAngleOverlaySelectedNavigator = paywall82;
                Paywall paywall83 = new Paywall("SlopeAngleOverlaySelectedCustomRouteEditor", 82, qfeVar, mx0Var12);
                SlopeAngleOverlaySelectedCustomRouteEditor = paywall83;
                yee yeeVar = yee.b;
                mx0 mx0Var13 = mx0.SelectLidarHillshadeOverlay;
                Paywall paywall84 = new Paywall("HillshadeOverlaySelectedExplore", 83, yeeVar, mx0Var13);
                HillshadeOverlaySelectedExplore = paywall84;
                Paywall paywall85 = new Paywall("HillshadeOverlaySelectedNavigator", 84, yeeVar, mx0Var13);
                HillshadeOverlaySelectedNavigator = paywall85;
                Paywall paywall86 = new Paywall("HillshadeOverlaySelectedCustomRouteEditor", 85, yeeVar, mx0Var13);
                HillshadeOverlaySelectedCustomRouteEditor = paywall86;
                Paywall paywall87 = new Paywall("FlyoversPreview", 86, wfe.b, mx0.Flyover);
                FlyoversPreview = paywall87;
                Paywall paywall88 = new Paywall("TripAssistantCreateCta", 87, yfe.b, mx0.TripPlanner);
                TripAssistantCreateCta = paywall88;
                Paywall paywall89 = new Paywall("ShareElevationAssetUnlockCta", 88, pfe.b, mx0.ShareElevationAsset);
                ShareElevationAssetUnlockCta = paywall89;
                Paywall paywall90 = new Paywall("PermitDetailsCta", 89, gfe.b, mx0.Unknown);
                PermitDetailsCta = paywall90;
                Paywall paywall91 = new Paywall("GroundReportsOverlaySelected", 90, wee.b, mx0.GroundReportsLayer);
                GroundReportsOverlaySelected = paywall91;
                Paywall[] paywallArr = {paywall, paywall2, paywall3, paywall4, paywall5, paywall6, paywall7, paywall8, paywall9, paywall10, paywall11, paywall12, paywall13, paywall14, paywall15, paywall16, paywall17, paywall18, paywall19, paywall20, paywall21, paywall22, paywall23, paywall24, paywall25, paywall26, paywall27, paywall28, paywall29, paywall30, paywall31, paywall32, paywall33, paywall34, paywall35, paywall36, paywall37, paywall38, paywall39, paywall40, paywall41, paywall42, paywall43, paywall44, paywall45, paywall46, paywall47, paywall48, paywall49, paywall50, paywall51, paywall52, paywall53, paywall54, paywall55, paywall56, paywall57, paywall58, paywall59, paywall60, paywall61, paywall62, paywall63, paywall64, paywall65, paywall66, paywall67, paywall68, paywall69, paywall70, paywall71, paywall72, paywall73, paywall74, paywall75, paywall76, paywall77, paywall78, paywall79, paywall80, paywall81, paywall82, paywall83, paywall84, paywall85, paywall86, paywall87, paywall88, paywall89, paywall90, paywall91};
                e = paywallArr;
                f = new yra(paywallArr);
                Companion = new g();
                d = myh.a(f2i.PUBLICATION, new ll10((byte) 9));
            }

            public Paywall(String str, int i, bge bgeVar, mx0 mx0Var) {
                super(str, i);
                this.feature = bgeVar;
                this.analyticsEnum = mx0Var;
            }

            public static wra getEntries() {
                return f;
            }

            public static Paywall valueOf(String str) {
                return (Paywall) Enum.valueOf(Paywall.class, str);
            }

            public static Paywall[] values() {
                return (Paywall[]) e.clone();
            }

            @Override // com.alltrails.infra.plus.upsell.domain.UpsellTrigger
            /* JADX INFO: renamed from: getAnalyticsEnum, reason: from getter */
            public mx0 getC() {
                return this.analyticsEnum;
            }

            @Override // com.alltrails.infra.plus.upsell.domain.UpsellTrigger.Feature
            /* JADX INFO: renamed from: getFeature, reason: from getter */
            public bge getB() {
                return this.feature;
            }
        }

        /* JADX INFO: renamed from: getFeature */
        bge getB();

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u0000 \u00022\u00020\u0001:\u0006\u0003\u0004\u0005\u0006\u0007\b\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/alltrails/infra/plus/upsell/domain/UpsellTrigger$Feature$PaywallWithParams;", "Lcom/alltrails/infra/plus/upsell/domain/UpsellTrigger$Feature;", "Companion", "RouteDirectionsEndOfActivityCta", "TrailPageDownloadCta", "TrailCardLowCellServiceCta", "MapViewDownloadCta", "UpsellDeeplink", "com/alltrails/infra/plus/upsell/domain/h", "Lcom/alltrails/infra/plus/upsell/domain/UpsellTrigger$Feature$PaywallWithParams$MapViewDownloadCta;", "Lcom/alltrails/infra/plus/upsell/domain/UpsellTrigger$Feature$PaywallWithParams$RouteDirectionsEndOfActivityCta;", "Lcom/alltrails/infra/plus/upsell/domain/UpsellTrigger$Feature$PaywallWithParams$TrailCardLowCellServiceCta;", "Lcom/alltrails/infra/plus/upsell/domain/UpsellTrigger$Feature$PaywallWithParams$TrailPageDownloadCta;", "Lcom/alltrails/infra/plus/upsell/domain/UpsellTrigger$Feature$PaywallWithParams$UpsellDeeplink;", "AllTrails.infra:infra-plus-upsell-domain"}, k = 1, mv = {2, 4, 0}, xi = 48)
        @lmv
        public interface PaywallWithParams extends Feature {
            public static final h Companion = h.a;

            /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lcom/alltrails/infra/plus/upsell/domain/UpsellTrigger$Feature$PaywallWithParams$UpsellDeeplink;", "Lcom/alltrails/infra/plus/upsell/domain/UpsellTrigger$Feature$PaywallWithParams;", "Companion", "com/alltrails/infra/plus/upsell/domain/q", "com/alltrails/infra/plus/upsell/domain/r", "AllTrails.infra:infra-plus-upsell-domain"}, k = 1, mv = {2, 4, 0}, xi = 48)
            @lmv
            public static final /* data */ class UpsellDeeplink implements PaywallWithParams {
                public static final r Companion = new r();
                public static final xvh[] e = {null, null, myh.a(f2i.PUBLICATION, new ll10(14))};
                public final bge b;
                public final v30 c;
                public final mx0 d;

                public /* synthetic */ UpsellDeeplink(int i, v30 v30Var, mx0 mx0Var, bge bgeVar) {
                    if (1 != (i & 1)) {
                        waj.j0(i, 1, q.a.getDescriptor());
                        throw null;
                    }
                    this.b = bgeVar;
                    if ((i & 2) == 0) {
                        this.c = null;
                    } else {
                        this.c = v30Var;
                    }
                    if ((i & 4) == 0) {
                        this.d = mx0.OpenDeepLink;
                    } else {
                        this.d = mx0Var;
                    }
                }

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof UpsellDeeplink) && Intrinsics.f(this.b, ((UpsellDeeplink) obj).b);
                }

                @Override // com.alltrails.infra.plus.upsell.domain.UpsellTrigger
                /* JADX INFO: renamed from: getAnalyticsEnum, reason: from getter */
                public final mx0 getC() {
                    return this.d;
                }

                @Override // com.alltrails.infra.plus.upsell.domain.UpsellTrigger.Feature
                /* JADX INFO: renamed from: getFeature, reason: from getter */
                public final bge getB() {
                    return this.b;
                }

                public final int hashCode() {
                    return this.b.hashCode();
                }

                public final String toString() {
                    return "UpsellDeeplink(feature=" + this.b + ")";
                }

                public UpsellDeeplink(bge bgeVar) {
                    this.b = bgeVar;
                    this.d = mx0.OpenDeepLink;
                }
            }

            /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lcom/alltrails/infra/plus/upsell/domain/UpsellTrigger$Feature$PaywallWithParams$MapViewDownloadCta;", "Lcom/alltrails/infra/plus/upsell/domain/UpsellTrigger$Feature$PaywallWithParams;", "Companion", "com/alltrails/infra/plus/upsell/domain/i", "com/alltrails/infra/plus/upsell/domain/j", "AllTrails.infra:infra-plus-upsell-domain"}, k = 1, mv = {2, 4, 0}, xi = 48)
            @lmv
            public static final /* data */ class MapViewDownloadCta implements PaywallWithParams {
                public static final j Companion = new j();
                public static final xvh[] e = {null, null, myh.a(f2i.PUBLICATION, new ll10(10))};
                public final v30 b;
                public final bge c;
                public final mx0 d;

                public /* synthetic */ MapViewDownloadCta(int i, v30 v30Var, mx0 mx0Var, bge bgeVar) {
                    if (1 != (i & 1)) {
                        waj.j0(i, 1, i.a.getDescriptor());
                        throw null;
                    }
                    this.b = v30Var;
                    if ((i & 2) == 0) {
                        this.c = nee.b;
                    } else {
                        this.c = bgeVar;
                    }
                    if ((i & 4) == 0) {
                        this.d = mx0.MapViewDownloadCta;
                    } else {
                        this.d = mx0Var;
                    }
                }

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof MapViewDownloadCta) && Intrinsics.f(this.b, ((MapViewDownloadCta) obj).b);
                }

                @Override // com.alltrails.infra.plus.upsell.domain.UpsellTrigger
                /* JADX INFO: renamed from: getAnalyticsEnum, reason: from getter */
                public final mx0 getC() {
                    return this.d;
                }

                @Override // com.alltrails.infra.plus.upsell.domain.UpsellTrigger.Feature
                /* JADX INFO: renamed from: getFeature, reason: from getter */
                public final bge getB() {
                    return this.c;
                }

                public final int hashCode() {
                    v30 v30Var = this.b;
                    if (v30Var == null) {
                        return 0;
                    }
                    return Long.hashCode(v30Var.a);
                }

                public final String toString() {
                    return "MapViewDownloadCta(trailId=" + this.b + ")";
                }

                public MapViewDownloadCta(v30 v30Var) {
                    this.b = v30Var;
                    this.c = nee.b;
                    this.d = mx0.MapViewDownloadCta;
                }
            }

            /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lcom/alltrails/infra/plus/upsell/domain/UpsellTrigger$Feature$PaywallWithParams$RouteDirectionsEndOfActivityCta;", "Lcom/alltrails/infra/plus/upsell/domain/UpsellTrigger$Feature$PaywallWithParams;", "Companion", "com/alltrails/infra/plus/upsell/domain/k", "com/alltrails/infra/plus/upsell/domain/l", "AllTrails.infra:infra-plus-upsell-domain"}, k = 1, mv = {2, 4, 0}, xi = 48)
            @lmv
            public static final /* data */ class RouteDirectionsEndOfActivityCta implements PaywallWithParams {
                public static final l Companion = new l();
                public static final xvh[] f = {null, null, null, myh.a(f2i.PUBLICATION, new ll10(11))};
                public final v30 b;
                public final Boolean c;
                public final bge d;
                public final mx0 e;

                public /* synthetic */ RouteDirectionsEndOfActivityCta(int i, v30 v30Var, Boolean bool, bge bgeVar, mx0 mx0Var) {
                    if ((i & 1) == 0) {
                        this.b = null;
                    } else {
                        this.b = v30Var;
                    }
                    if ((i & 2) == 0) {
                        this.c = null;
                    } else {
                        this.c = bool;
                    }
                    if ((i & 4) == 0) {
                        this.d = lfe.b;
                    } else {
                        this.d = bgeVar;
                    }
                    if ((i & 8) == 0) {
                        this.e = mx0.PostNavModal;
                    } else {
                        this.e = mx0Var;
                    }
                }

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof RouteDirectionsEndOfActivityCta)) {
                        return false;
                    }
                    RouteDirectionsEndOfActivityCta routeDirectionsEndOfActivityCta = (RouteDirectionsEndOfActivityCta) obj;
                    return Intrinsics.f(this.b, routeDirectionsEndOfActivityCta.b) && Intrinsics.f(this.c, routeDirectionsEndOfActivityCta.c);
                }

                @Override // com.alltrails.infra.plus.upsell.domain.UpsellTrigger
                /* JADX INFO: renamed from: getAnalyticsEnum, reason: from getter */
                public final mx0 getC() {
                    return this.e;
                }

                @Override // com.alltrails.infra.plus.upsell.domain.UpsellTrigger.Feature
                /* JADX INFO: renamed from: getFeature, reason: from getter */
                public final bge getB() {
                    return this.d;
                }

                public final int hashCode() {
                    v30 v30Var = this.b;
                    int iHashCode = (v30Var == null ? 0 : Long.hashCode(v30Var.a)) * 31;
                    Boolean bool = this.c;
                    return iHashCode + (bool != null ? bool.hashCode() : 0);
                }

                public final String toString() {
                    return "RouteDirectionsEndOfActivityCta(trailId=" + this.b + ", wentOffline=" + this.c + ")";
                }

                public RouteDirectionsEndOfActivityCta(int i, Boolean bool) {
                    bool = (i & 2) != 0 ? null : bool;
                    this.b = null;
                    this.c = bool;
                    this.d = lfe.b;
                    this.e = mx0.PostNavModal;
                }
            }

            /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lcom/alltrails/infra/plus/upsell/domain/UpsellTrigger$Feature$PaywallWithParams$TrailCardLowCellServiceCta;", "Lcom/alltrails/infra/plus/upsell/domain/UpsellTrigger$Feature$PaywallWithParams;", "Companion", "com/alltrails/infra/plus/upsell/domain/m", "com/alltrails/infra/plus/upsell/domain/n", "AllTrails.infra:infra-plus-upsell-domain"}, k = 1, mv = {2, 4, 0}, xi = 48)
            @lmv
            public static final /* data */ class TrailCardLowCellServiceCta implements PaywallWithParams {
                public static final n Companion = new n();
                public static final xvh[] e = {null, null, myh.a(f2i.PUBLICATION, new ll10(12))};
                public final long b;
                public final bge c;
                public final mx0 d;

                public /* synthetic */ TrailCardLowCellServiceCta(int i, v30 v30Var, mx0 mx0Var, bge bgeVar) {
                    if (1 != (i & 1)) {
                        waj.j0(i, 1, m.a.getDescriptor());
                        throw null;
                    }
                    this.b = v30Var.a;
                    if ((i & 2) == 0) {
                        this.c = afe.b;
                    } else {
                        this.c = bgeVar;
                    }
                    if ((i & 4) == 0) {
                        this.d = mx0.CellCoverageCallout;
                    } else {
                        this.d = mx0Var;
                    }
                }

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof TrailCardLowCellServiceCta) && v30.b(this.b, ((TrailCardLowCellServiceCta) obj).b);
                }

                @Override // com.alltrails.infra.plus.upsell.domain.UpsellTrigger
                /* JADX INFO: renamed from: getAnalyticsEnum, reason: from getter */
                public final mx0 getC() {
                    return this.d;
                }

                @Override // com.alltrails.infra.plus.upsell.domain.UpsellTrigger.Feature
                /* JADX INFO: renamed from: getFeature, reason: from getter */
                public final bge getB() {
                    return this.c;
                }

                public final int hashCode() {
                    return Long.hashCode(this.b);
                }

                public final String toString() {
                    return d6e.B("TrailCardLowCellServiceCta(trailId=", v30.d(this.b), ")");
                }

                public TrailCardLowCellServiceCta(long j) {
                    this.b = j;
                    this.c = afe.b;
                    this.d = mx0.CellCoverageCallout;
                }
            }

            /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u00022\u00020\u0001:\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lcom/alltrails/infra/plus/upsell/domain/UpsellTrigger$Feature$PaywallWithParams$TrailPageDownloadCta;", "Lcom/alltrails/infra/plus/upsell/domain/UpsellTrigger$Feature$PaywallWithParams;", "Companion", "com/alltrails/infra/plus/upsell/domain/o", "com/alltrails/infra/plus/upsell/domain/p", "AllTrails.infra:infra-plus-upsell-domain"}, k = 1, mv = {2, 4, 0}, xi = 48)
            @lmv
            public static final /* data */ class TrailPageDownloadCta implements PaywallWithParams {
                public static final p Companion = new p();
                public static final xvh[] e = {null, null, myh.a(f2i.PUBLICATION, new ll10(HttpConstants.CR))};
                public final long b;
                public final bge c;
                public final mx0 d;

                public /* synthetic */ TrailPageDownloadCta(int i, v30 v30Var, mx0 mx0Var, bge bgeVar) {
                    if (1 != (i & 1)) {
                        waj.j0(i, 1, o.a.getDescriptor());
                        throw null;
                    }
                    this.b = v30Var.a;
                    if ((i & 2) == 0) {
                        this.c = afe.b;
                    } else {
                        this.c = bgeVar;
                    }
                    if ((i & 4) == 0) {
                        this.d = mx0.TrailDetailDownload;
                    } else {
                        this.d = mx0Var;
                    }
                }

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof TrailPageDownloadCta) && v30.b(this.b, ((TrailPageDownloadCta) obj).b);
                }

                @Override // com.alltrails.infra.plus.upsell.domain.UpsellTrigger
                /* JADX INFO: renamed from: getAnalyticsEnum, reason: from getter */
                public final mx0 getC() {
                    return this.d;
                }

                @Override // com.alltrails.infra.plus.upsell.domain.UpsellTrigger.Feature
                /* JADX INFO: renamed from: getFeature, reason: from getter */
                public final bge getB() {
                    return this.c;
                }

                public final int hashCode() {
                    return Long.hashCode(this.b);
                }

                public final String toString() {
                    return d6e.B("TrailPageDownloadCta(trailId=", v30.d(this.b), ")");
                }

                public TrailPageDownloadCta(long j) {
                    this.b = j;
                    this.c = afe.b;
                    this.d = mx0.TrailDetailDownload;
                }
            }
        }
    }
}
