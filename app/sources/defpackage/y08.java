package defpackage;

import android.content.res.Resources;
import android.net.ConnectivityManager;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.BasePhotoUploadFragment;
import com.alltrails.alltrails.StartActivity;
import com.alltrails.alltrails.apiclient.IAllTrailsMapCreationService;
import com.alltrails.alltrails.community.feed.singlepost.SingleCommunityFeedPostActivity;
import com.alltrails.alltrails.community.page.CommunityActivity;
import com.alltrails.alltrails.component.ConfirmationDialogFragment;
import com.alltrails.alltrails.component.ProgressDialogFragment;
import com.alltrails.alltrails.track.recorder.LiveShareNotificationService;
import com.alltrails.alltrails.track.service.TrackRecorderService;
import com.alltrails.alltrails.ui.FullscreenActivity;
import com.alltrails.alltrails.ui.activityMap.ActivityMapActivity;
import com.alltrails.alltrails.ui.ads.InterstitialAdActivity;
import com.alltrails.alltrails.ui.areas.AreaTrailListActivity;
import com.alltrails.alltrails.ui.authentication.AuthActivity;
import com.alltrails.alltrails.ui.authentication.authbottomsheet.AuthBottomSheetFragment;
import com.alltrails.alltrails.ui.dialog.AttributeSelectionDialog;
import com.alltrails.alltrails.ui.dialog.ChoosePhotoTypeDialog;
import com.alltrails.alltrails.ui.dialog.ErrorDialog;
import com.alltrails.alltrails.ui.dialog.ItemSelectionDialog;
import com.alltrails.alltrails.ui.guides.GuideActivity;
import com.alltrails.alltrails.ui.guides.GuidesLandingPageActivity;
import com.alltrails.alltrails.ui.hiketogether.HikeTogetherEventActivity;
import com.alltrails.alltrails.ui.homepage.HomepageActivity;
import com.alltrails.alltrails.ui.list.bottomsheet.SaveToListBottomSheetFragment;
import com.alltrails.alltrails.ui.list.createactivity.CreateListActivity;
import com.alltrails.alltrails.ui.map.EditWaypointActivity;
import com.alltrails.alltrails.ui.map.EditWaypointFragment;
import com.alltrails.alltrails.ui.map.TrackingSaveTrailSelectionListActivity;
import com.alltrails.alltrails.ui.map.layermenu.MapLayerMenuSheetFragment;
import com.alltrails.alltrails.ui.map.mapviewcontrols.gallery.GalleryPagerActivity;
import com.alltrails.alltrails.ui.map.util.MapDisplayFragment;
import com.alltrails.alltrails.ui.map.util.MapPhotoUploadMenuFragment;
import com.alltrails.alltrails.ui.map.util.mapcontrols.MapControlsFragment;
import com.alltrails.alltrails.ui.memories.ShareMemoriesActivity;
import com.alltrails.alltrails.ui.navigator.NavigatorActivity;
import com.alltrails.alltrails.ui.navigator.NavigatorComposeFragment;
import com.alltrails.alltrails.ui.navigator.a;
import com.alltrails.alltrails.ui.navigator.listdetails.ListDetailsFragment;
import com.alltrails.alltrails.ui.navigator.listselection.ListSelectionFragment;
import com.alltrails.alltrails.ui.navigator.overflowmenu.settings.SettingsFragment;
import com.alltrails.alltrails.ui.navigator.overflowmenu.settings.units.UnitsFragment;
import com.alltrails.alltrails.ui.observations.ObservationsActivity;
import com.alltrails.alltrails.ui.parkdownloadeducation.ParkDownloadEducationActivity;
import com.alltrails.alltrails.ui.parks.ParkActivity;
import com.alltrails.alltrails.ui.parks.ParkDetailsActivity;
import com.alltrails.alltrails.ui.passport.StampBookActivity;
import com.alltrails.alltrails.ui.photo.PhotoGalleryActivity;
import com.alltrails.alltrails.ui.photo.TrailPhotoEditActivity;
import com.alltrails.alltrails.ui.photo.TrailPhotoEditFragment;
import com.alltrails.alltrails.ui.record.liveshare.LiveShareSettingsFragment;
import com.alltrails.alltrails.ui.record.telemetry.RecordingTelemetryFragment;
import com.alltrails.alltrails.ui.recordingdetail.RecordingDetailActivity;
import com.alltrails.alltrails.ui.recordingdetail.edit.RecordingEditActivity;
import com.alltrails.alltrails.ui.recordingdetail.splits.SplitsBottomSheetFragment;
import com.alltrails.alltrails.ui.recordingshare.RecordingShareActivity;
import com.alltrails.alltrails.ui.referral.ReferralActivity;
import com.alltrails.alltrails.ui.report.issue.ReportIssueActivity;
import com.alltrails.alltrails.ui.reviews.RecentReviewsDialogFragment;
import com.alltrails.alltrails.ui.saved.SavedActivity;
import com.alltrails.alltrails.ui.settings.AllTrailsSettingsActivity;
import com.alltrails.alltrails.ui.settings.advanced.opensource.OpenSourceAttributionFragment;
import com.alltrails.alltrails.ui.settings.privacy.chooser.PrivacyPreferenceChooserBottomSheetFragment;
import com.alltrails.alltrails.ui.sharing.MapShareFragment;
import com.alltrails.alltrails.ui.sharing.ShareActivity;
import com.alltrails.alltrails.ui.trail.recordings.RecordingExtendedListActivity;
import com.alltrails.alltrails.ui.trail.reviews.TrailAddReviewActivity;
import com.alltrails.alltrails.ui.trail.reviews.TrailAddReviewFragment;
import com.alltrails.alltrails.ui.trail.reviews.TrailReviewEditBottomSheet;
import com.alltrails.alltrails.ui.user.CalorieInfoActivity;
import com.alltrails.alltrails.ui.user.CalorieInfoFragment;
import com.alltrails.alltrails.ui.user.contentlist.UserContentListActivity;
import com.alltrails.alltrails.ui.user.editprofile.EditProfileActivity;
import com.alltrails.alltrails.ui.user.profile.ProfileActivity;
import com.alltrails.alltrails.ui.user.stats.v2.UserStatsV2Activity;
import com.alltrails.alltrails.ui.util.LocationPromptFragment;
import com.alltrails.alltrails.ui.waypoints.bottomsheet.WaypointListBottomSheetFragment;
import com.alltrails.alltrails.util.debugdrawer.ToolboxActivity;
import com.alltrails.braze.AllTrailsBrazeMessagingService;
import com.alltrails.byot.ui.CustomRouteEditorActivity;
import com.alltrails.crop.recording.ui.CropRecordingActivity;
import com.alltrails.custom.route.details.ui.CustomRouteDetailsActivity;
import com.alltrails.feature.subscription.mgmt.ui.SubscriptionManagementActivity;
import com.alltrails.feature.sunset.UpgradeRequiredActivity;
import com.alltrails.feature.trip.assistant.ui.TripAssistantActivity;
import com.alltrails.growth.plus.upsell.ui.modular.ModularUpsellFragment;
import com.alltrails.growth.plus.upsell.ui.modular.ProUpgradeActivity;
import com.alltrails.infra.wear.datalayer.AllTrailsWearableListenerService;
import com.alltrails.inspiration.content.ui.InspirationalContentActivity;
import com.alltrails.map.data.service.MapLayerDownloadService;
import com.alltrails.navigator.liveshare.ui.LiveShareIntroScreen;
import com.alltrails.navigator.ui.changeroute.ChangeRouteFragment;
import com.alltrails.onboarding.ui.education.PlusEducationHubActivity;
import com.alltrails.onboarding.ui.welcome.PlusWelcomeActivity;
import com.alltrails.onboarding.ui.welcome.PlusWelcomeFragment;
import com.alltrails.outdoor.lens.ui.OutdoorLensActivity;
import com.alltrails.parks.download.alert.UiAlertParkDownloadStartedSnackbarFragment;
import com.alltrails.report.conditions.ui.ReportConditionsActivity;
import com.alltrails.shared.custom.route.gallery.ui.CustomRoutePhotoTourActivity;
import com.alltrails.shared.offline.ui.smartdownloads.SmartDownloadActivity;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class y08 implements p61 {
    public final dor A;
    public final dor A1;
    public final dor A2;
    public final dor B;
    public final x08 B1;
    public final dor B2;
    public final dor C;
    public final x08 C1;
    public final dor C2;
    public final dor D;
    public final dor D1;
    public final dor D2;
    public final dor E;
    public final dor E1;
    public final dor E2;
    public final x08 F;
    public final dor F1;
    public final dor F2;
    public final dor G;
    public final dor G1;
    public final dor G2;
    public final dor H;
    public final dor H1;
    public final dor H2;
    public final x08 I;
    public final dor I1;
    public final dor I2;
    public final x08 J;
    public final dor J1;
    public final x08 J2;
    public final x08 K;
    public final dor K1;
    public final dor K2;
    public final x08 L;
    public final dor L1;
    public final x08 L2;
    public final dor M;
    public final dor M1;
    public final x08 M2;
    public final x08 N;
    public final dor N1;
    public final x08 N2;
    public final x08 O;
    public final dor O1;
    public final x08 O2;
    public final dor P;
    public final dor P1;
    public final dor P2;
    public final dor Q;
    public final dor Q1;
    public final dor Q2;
    public final dor R;
    public final dor R1;
    public final x08 R2;
    public final dor S;
    public final dor S1;
    public final dor S2;
    public final dor T;
    public final dor T1;
    public final dor T2;
    public final x08 U;
    public final dor U1;
    public final dor U2;
    public final dor V;
    public final dor V1;
    public final dor V2;
    public final dor W;
    public final dor W1;
    public final dor W2;
    public final dor X;
    public final x08 X1;
    public final dor X2;
    public final x08 Y;
    public final dor Y1;
    public final dor Y2;
    public final dor Z;
    public final dor Z1;
    public final dor Z2;
    public final x08 a2;
    public final dor a3;
    public final mr5 b;
    public final dor b2;
    public final dor b3;
    public final NavigatorActivity c;
    public final dor c2;
    public final dor c3;
    public final mr5 d;
    public final dor d2;
    public final dor d3;
    public final ir5 e;
    public final dor e2;
    public final dor e3;
    public final fv5 f;
    public final x08 f2;
    public final dor f3;
    public final vo5 g;
    public final dor g2;
    public final dor g3;
    public final gsv h;
    public final dor h2;
    public final p28 i;
    public final x08 i1;
    public final dor i2;
    public final x08 j;
    public final dor j2;
    public final x08 k;
    public final dor k2;
    public final x08 l;
    public final dor l2;
    public final x08 m;
    public final dor m2;
    public final x08 n;
    public final dor n2;
    public final x08 o;
    public final dor o2;
    public final x08 p;
    public final dor p2;
    public final x08 q;
    public final dor q2;
    public final x08 r;
    public final dor r2;
    public final dor s;
    public final dor s2;
    public final dor t;
    public final dor t2;
    public final dor u;
    public final dor u2;
    public final dor v;
    public final dor v2;
    public final dor w;
    public final dor w2;
    public final dor x;
    public final dor x2;
    public final dor y;
    public final dor y1;
    public final dor y2;
    public final dor z;
    public final dor z1;
    public final dor z2;

    public y08(p28 p28Var, mr5 mr5Var, ir5 ir5Var, mr5 mr5Var2, gsv gsvVar, vo5 vo5Var, fv5 fv5Var, NavigatorActivity navigatorActivity) {
        this.i = p28Var;
        this.b = mr5Var;
        this.c = navigatorActivity;
        this.d = mr5Var2;
        this.e = ir5Var;
        this.f = fv5Var;
        this.g = vo5Var;
        this.h = gsvVar;
        this.j = new x08(p28Var, this, 0);
        this.k = new x08(p28Var, this, 1);
        this.l = new x08(p28Var, this, 2);
        this.m = new x08(p28Var, this, 3);
        this.n = new x08(p28Var, this, 4);
        this.o = new x08(p28Var, this, 5);
        this.p = new x08(p28Var, this, 6);
        this.q = new x08(p28Var, this, 7);
        this.r = new x08(p28Var, this, 8);
        this.s = sh5.m(p28Var, this, 11);
        this.t = il9.b(new x08(p28Var, this, 13));
        this.u = sh5.m(p28Var, this, 14);
        this.v = il9.b(new x08(p28Var, this, 15));
        this.w = il9.b(new x08(p28Var, this, 16));
        this.x = sh5.m(p28Var, this, 18);
        this.y = sh5.m(p28Var, this, 19);
        this.z = sh5.m(p28Var, this, 20);
        this.A = sh5.m(p28Var, this, 21);
        this.B = sh5.m(p28Var, this, 22);
        this.C = sh5.m(p28Var, this, 23);
        this.D = sh5.m(p28Var, this, 24);
        this.E = sh5.m(p28Var, this, 25);
        this.F = new x08(p28Var, this, 17);
        this.G = sh5.m(p28Var, this, 27);
        this.H = sh5.m(p28Var, this, 28);
        this.I = new x08(p28Var, this, 26);
        this.J = new x08(p28Var, this, 29);
        this.K = new x08(p28Var, this, 30);
        this.L = new x08(p28Var, this, 31);
        this.M = sh5.m(p28Var, this, 33);
        this.N = new x08(p28Var, this, 32);
        this.O = new x08(p28Var, this, 34);
        this.P = gdw.a(new x08(p28Var, this, 36));
        this.Q = gdw.a(new x08(p28Var, this, 37));
        this.R = gdw.a(new x08(p28Var, this, 38));
        this.S = gdw.a(new x08(p28Var, this, 39));
        this.T = gdw.a(new x08(p28Var, this, 40));
        this.U = new x08(p28Var, this, 35);
        this.V = il9.b(new x08(p28Var, this, 42));
        this.W = sh5.m(p28Var, this, 43);
        this.X = gdw.a(new x08(p28Var, this, 44));
        this.Y = new x08(p28Var, this, 41);
        this.Z = sh5.m(p28Var, this, 46);
        this.i1 = new x08(p28Var, this, 45);
        this.y1 = gdw.a(new x08(p28Var, this, 49));
        this.z1 = gdw.a(p28Var.C9);
        this.A1 = sh5.m(p28Var, this, 48);
        this.B1 = new x08(p28Var, this, 47);
        this.C1 = new x08(p28Var, this, 50);
        this.D1 = sh5.m(p28Var, this, 54);
        this.E1 = sh5.m(p28Var, this, 55);
        this.F1 = sh5.m(p28Var, this, 53);
        this.G1 = sh5.m(p28Var, this, 58);
        this.H1 = sh5.m(p28Var, this, 57);
        this.I1 = sh5.m(p28Var, this, 56);
        this.J1 = sh5.m(p28Var, this, 59);
        this.K1 = sh5.m(p28Var, this, 60);
        this.L1 = gdw.a(new x08(p28Var, this, 62));
        this.M1 = sh5.m(p28Var, this, 63);
        this.N1 = sh5.m(p28Var, this, 61);
        this.O1 = sh5.m(p28Var, this, 64);
        this.P1 = sh5.m(p28Var, this, 66);
        this.Q1 = sh5.m(p28Var, this, 65);
        this.R1 = sh5.m(p28Var, this, 68);
        this.S1 = sh5.m(p28Var, this, 67);
        this.T1 = sh5.m(p28Var, this, 69);
        this.U1 = sh5.m(p28Var, this, 70);
        this.V1 = sh5.m(p28Var, this, 52);
        this.W1 = sh5.m(p28Var, this, 71);
        this.X1 = new x08(p28Var, this, 51);
        this.Y1 = sh5.m(p28Var, this, 74);
        this.Z1 = gdw.a(new x08(p28Var, this, 73));
        this.a2 = new x08(p28Var, this, 72);
        this.b2 = il9.b(new x08(p28Var, this, 77));
        this.c2 = il9.b(new x08(p28Var, this, 78));
        this.d2 = il9.b(new x08(p28Var, this, 76));
        this.e2 = sh5.m(p28Var, this, 79);
        this.f2 = new x08(p28Var, this, 75);
        this.g2 = sh5.m(p28Var, this, 83);
        this.h2 = sh5.m(p28Var, this, 84);
        this.i2 = sh5.m(p28Var, this, 82);
        this.j2 = sh5.m(p28Var, this, 81);
        this.k2 = sh5.m(p28Var, this, 85);
        this.l2 = sh5.m(p28Var, this, 86);
        this.m2 = sh5.m(p28Var, this, 88);
        this.n2 = sh5.m(p28Var, this, 87);
        this.o2 = sh5.m(p28Var, this, 89);
        this.p2 = sh5.m(p28Var, this, 90);
        this.q2 = sh5.m(p28Var, this, 92);
        this.r2 = sh5.m(p28Var, this, 91);
        this.s2 = sh5.m(p28Var, this, 93);
        this.t2 = sh5.m(p28Var, this, 94);
        this.u2 = sh5.m(p28Var, this, 95);
        this.v2 = il9.b(new x08(p28Var, this, 98));
        this.w2 = il9.b(new x08(p28Var, this, 97));
        this.x2 = il9.b(new x08(p28Var, this, 96));
        this.y2 = gdw.a(new x08(p28Var, this, 99));
        this.z2 = il9.b(new x08(p28Var, this, 100));
        this.A2 = sh5.m(p28Var, this, 101);
        this.B2 = il9.b(new x08(p28Var, this, 102));
        this.C2 = sh5.m(p28Var, this, 106);
        this.D2 = sh5.m(p28Var, this, 105);
        this.E2 = sh5.m(p28Var, this, 107);
        this.F2 = sh5.m(p28Var, this, 108);
        this.G2 = sh5.m(p28Var, this, SyslogConstants.LOG_AUDIT);
        this.H2 = gdw.a(new x08(p28Var, this, 103));
        this.I2 = sh5.m(p28Var, this, 109);
        this.J2 = new x08(p28Var, this, 80);
        this.K2 = gdw.a(new x08(p28Var, this, 111));
        this.L2 = new x08(p28Var, this, 110);
        this.M2 = new x08(p28Var, this, SyslogConstants.LOG_ALERT);
        this.N2 = new x08(p28Var, this, 113);
        this.O2 = new x08(p28Var, this, 114);
        this.P2 = il9.b(new x08(p28Var, this, 116));
        this.Q2 = il9.b(new x08(p28Var, this, 117));
        this.R2 = new x08(p28Var, this, 115);
        this.S2 = il9.b(new x08(p28Var, this, 12));
        this.T2 = il9.b(new x08(p28Var, this, 118));
        this.U2 = sh5.m(p28Var, this, 10);
        this.V2 = il9.b(new x08(p28Var, this, SyslogConstants.LOG_CLOCK));
        this.W2 = sh5.m(p28Var, this, 119);
        this.X2 = sh5.m(p28Var, this, 9);
        this.Y2 = gdw.a(new x08(p28Var, this, 123));
        this.Z2 = gdw.a(new x08(p28Var, this, 124));
        this.a3 = sh5.m(p28Var, this, 122);
        this.b3 = sh5.m(p28Var, this, 121);
        this.c3 = il9.b(new x08(p28Var, this, 125));
        this.d3 = il9.b(new x08(p28Var, this, 126));
        this.e3 = sh5.m(p28Var, this, 128);
        this.f3 = sh5.m(p28Var, this, ModuleDescriptor.MODULE_VERSION);
        this.g3 = il9.b(new x08(p28Var, this, 129));
    }

    public final qdf A() {
        return new qdf((hz0) this.i.T2.get(), (byte) 4);
    }

    public final g2k B() {
        p28 p28Var = this.i;
        return new g2k((k98) p28Var.o3.get(), (tfj) p28Var.D2.get());
    }

    public final Map C() {
        return xfg.g(a.class, (y62) this.U2.get(), uad.class, (y62) this.W2.get());
    }

    public final iib D() {
        return new iib((j6b) this.i.r3.get(), (byte) 1);
    }

    public final ofm E() {
        wvh wvhVarA = il9.a(this.P2);
        wvhVarA.getClass();
        if (this.c.I()) {
            return d4n.a;
        }
        Object obj = wvhVarA.get();
        obj.getClass();
        return (ofm) obj;
    }

    public final qfm F() {
        wvh wvhVarA = il9.a(this.P2);
        wvhVarA.getClass();
        if (this.c.I()) {
            return d4n.a;
        }
        Object obj = wvhVarA.get();
        obj.getClass();
        return (qfm) obj;
    }

    public final chm G() {
        p28 p28Var = this.i;
        return new chm((ozq) p28Var.u3.get(), new jc3((Resources) p28Var.J2.get(), (byte) 1));
    }

    public final sb60 H() {
        return new sb60((yza) this.i.y4.get(), (sca) this.x.get(), (tfa) this.y.get(), (lna) this.z.get(), (wca) this.A.get(), (nga) this.B.get());
    }

    public final ki8 I() {
        return new ki8((hgc) this.i.r3.get(), (byte) 2);
    }

    public final zdk J() {
        return new zdk((yza) this.i.y4.get(), (sda) this.C.get(), (uma) this.D.get(), (cna) this.E.get());
    }

    public final tgs K() {
        p28 p28Var = this.i;
        return new tgs((Resources) p28Var.J2.get(), (xak) p28Var.la.get());
    }

    public final ki8 L() {
        return new ki8((hgc) this.i.r3.get(), (byte) 3);
    }

    public final u8t M() {
        p28 p28Var = this.i;
        dc8 dc8Var = (dc8) p28Var.D4.get();
        xyb xybVar = (xyb) p28Var.ea.get();
        xybVar.getClass();
        return new u8t(dc8Var, xybVar, (io6) p28Var.M2.get());
    }

    public final c0u N() {
        cma cmaVar = (cma) this.k2.get();
        p28 p28Var = this.i;
        return new c0u(cmaVar, (yza) p28Var.y4.get(), (tfj) p28Var.D2.get(), (dc8) this.l2.get(), (to6) p28Var.L2.get(), (io6) p28Var.M2.get(), (g4y) p28Var.I3.get());
    }

    public final hys O() {
        p28 p28Var = this.i;
        return new hys((hz0) p28Var.T2.get(), (s9) p28Var.V2.get(), (ofy) p28Var.c3.get());
    }

    public final tnt P() {
        p28 p28Var = this.i;
        return new tnt((s9) p28Var.V2.get(), (ofy) p28Var.c3.get(), kf60.B(p28Var.c.b));
    }

    public final el20 Q() {
        pl1 pl1VarA = xfg.a(19);
        pl1VarA.g(g5q.class, this.F);
        pl1VarA.g(ihs.class, this.I);
        pl1VarA.g(iet.class, this.J);
        pl1VarA.g(mgt.class, this.K);
        pl1VarA.g(art.class, this.L);
        pl1VarA.g(net.class, this.N);
        pl1VarA.g(xcp.class, this.O);
        pl1VarA.g(b9y.class, this.U);
        pl1VarA.g(gyi.class, this.Y);
        pl1VarA.g(g0k.class, this.i1);
        pl1VarA.g(f7k.class, this.B1);
        pl1VarA.g(zum.class, this.C1);
        pl1VarA.g(lg4.class, this.X1);
        pl1VarA.g(s7f.class, this.a2);
        pl1VarA.g(gxj.class, this.f2);
        pl1VarA.g(aum.class, this.J2);
        pl1VarA.g(blv.class, this.L2);
        pl1VarA.g(vjv.class, this.M2);
        pl1VarA.g(nz5.class, this.N2);
        return new el20(pl1VarA.d(true));
    }

    public final id a() {
        p28 p28Var = this.i;
        return new id(new gzn(p28Var.k0(), (yif) p28Var.y7.get(), (zoe) this.V1.get()), new phm(new anc(p28Var.d1(), (hm2) p28Var.U2.get()), (s9) p28Var.V2.get()), new ecf((Object) new p9b(p28Var.k0(), p28Var.p0(), (byte) 9), (byte) 14));
    }

    public final ho3 b() {
        return new ho3(this.i.c.b, (byte) 1);
    }

    public final xu6 c() {
        p28 p28Var = this.i;
        return new xu6((IAllTrailsMapCreationService) p28Var.v5.get(), (s9) p28Var.V2.get(), (su6) p28Var.h3.get(), (sfk) p28Var.E5.get(), (tfj) p28Var.D2.get());
    }

    public final ko40 d() {
        p28 p28Var = this.i;
        return new ko40((IAllTrailsMapCreationService) p28Var.v5.get(), (sfk) p28Var.E5.get(), (tfj) p28Var.D2.get());
    }

    public final qi9 e() {
        pl1 pl1VarA = xfg.a(99);
        p28 p28Var = this.i;
        pl1VarA.g(ModularUpsellFragment.class, p28Var.N0);
        pl1VarA.g(ProUpgradeActivity.class, p28Var.O0);
        pl1VarA.g(z13.class, p28Var.P0);
        pl1VarA.g(v23.class, p28Var.Q0);
        pl1VarA.g(CalorieInfoActivity.class, p28Var.R0);
        pl1VarA.g(EditWaypointActivity.class, p28Var.S0);
        pl1VarA.g(ShareActivity.class, p28Var.T0);
        pl1VarA.g(StartActivity.class, p28Var.U0);
        pl1VarA.g(TrackingSaveTrailSelectionListActivity.class, p28Var.V0);
        pl1VarA.g(TrailAddReviewActivity.class, p28Var.W0);
        pl1VarA.g(TrailPhotoEditActivity.class, p28Var.X0);
        pl1VarA.g(PlusWelcomeActivity.class, p28Var.Y0);
        pl1VarA.g(FullscreenActivity.class, p28Var.Z0);
        pl1VarA.g(UpgradeRequiredActivity.class, p28Var.a1);
        pl1VarA.g(AreaTrailListActivity.class, p28Var.b1);
        pl1VarA.g(AuthActivity.class, p28Var.c1);
        pl1VarA.g(AuthBottomSheetFragment.class, p28Var.d1);
        pl1VarA.g(LiveShareNotificationService.class, p28Var.e1);
        pl1VarA.g(CommunityActivity.class, p28Var.f1);
        pl1VarA.g(CreateListActivity.class, p28Var.g1);
        pl1VarA.g(EditProfileActivity.class, p28Var.h1);
        pl1VarA.g(LocationPromptFragment.class, p28Var.i1);
        pl1VarA.g(AttributeSelectionDialog.class, p28Var.j1);
        pl1VarA.g(BasePhotoUploadFragment.class, p28Var.k1);
        pl1VarA.g(CalorieInfoFragment.class, p28Var.l1);
        pl1VarA.g(ChoosePhotoTypeDialog.class, p28Var.m1);
        pl1VarA.g(ConfirmationDialogFragment.class, p28Var.n1);
        pl1VarA.g(EditWaypointFragment.class, p28Var.o1);
        pl1VarA.g(ErrorDialog.class, p28Var.p1);
        pl1VarA.g(ItemSelectionDialog.class, p28Var.q1);
        pl1VarA.g(MapPhotoUploadMenuFragment.class, p28Var.r1);
        pl1VarA.g(MapShareFragment.class, p28Var.s1);
        pl1VarA.g(ProgressDialogFragment.class, p28Var.t1);
        pl1VarA.g(RecordingTelemetryFragment.class, p28Var.u1);
        pl1VarA.g(SplitsBottomSheetFragment.class, p28Var.v1);
        pl1VarA.g(TrailAddReviewFragment.class, p28Var.w1);
        pl1VarA.g(TrailPhotoEditFragment.class, p28Var.x1);
        pl1VarA.g(TrailReviewEditBottomSheet.class, p28Var.y1);
        pl1VarA.g(RecentReviewsDialogFragment.class, p28Var.z1);
        pl1VarA.g(UiAlertParkDownloadStartedSnackbarFragment.class, p28Var.A1);
        pl1VarA.g(GalleryPagerActivity.class, p28Var.B1);
        pl1VarA.g(GuideActivity.class, p28Var.C1);
        pl1VarA.g(GuidesLandingPageActivity.class, p28Var.D1);
        pl1VarA.g(HomepageActivity.class, p28Var.E1);
        pl1VarA.g(HikeTogetherEventActivity.class, p28Var.F1);
        pl1VarA.g(InterstitialAdActivity.class, p28Var.G1);
        pl1VarA.g(MapControlsFragment.class, p28Var.H1);
        pl1VarA.g(NavigatorActivity.class, p28Var.I1);
        pl1VarA.g(OpenSourceAttributionFragment.class, p28Var.J1);
        pl1VarA.g(ParkActivity.class, p28Var.K1);
        pl1VarA.g(ParkDetailsActivity.class, p28Var.L1);
        pl1VarA.g(ParkDownloadEducationActivity.class, p28Var.M1);
        pl1VarA.g(PlusEducationHubActivity.class, p28Var.N1);
        pl1VarA.g(PhotoGalleryActivity.class, p28Var.O1);
        pl1VarA.g(PrivacyPreferenceChooserBottomSheetFragment.class, p28Var.P1);
        pl1VarA.g(PlusWelcomeFragment.class, p28Var.Q1);
        pl1VarA.g(ProfileActivity.class, p28Var.R1);
        pl1VarA.g(RecordingDetailActivity.class, p28Var.S1);
        pl1VarA.g(RecordingEditActivity.class, p28Var.T1);
        pl1VarA.g(RecordingExtendedListActivity.class, p28Var.U1);
        pl1VarA.g(RecordingShareActivity.class, p28Var.V1);
        pl1VarA.g(ReferralActivity.class, p28Var.W1);
        pl1VarA.g(SavedActivity.class, p28Var.X1);
        pl1VarA.g(TrackRecorderService.class, p28Var.Y1);
        pl1VarA.g(MapLayerDownloadService.class, p28Var.Z1);
        pl1VarA.g(AllTrailsWearableListenerService.class, p28Var.a2);
        pl1VarA.g(AllTrailsBrazeMessagingService.class, p28Var.b2);
        pl1VarA.g(ShareMemoriesActivity.class, p28Var.c2);
        pl1VarA.g(AllTrailsSettingsActivity.class, p28Var.d2);
        pl1VarA.g(SingleCommunityFeedPostActivity.class, p28Var.e2);
        pl1VarA.g(StampBookActivity.class, p28Var.f2);
        pl1VarA.g(UserContentListActivity.class, p28Var.g2);
        pl1VarA.g(UserStatsV2Activity.class, p28Var.h2);
        pl1VarA.g(WaypointListBottomSheetFragment.class, p28Var.i2);
        pl1VarA.g(ReportIssueActivity.class, p28Var.j2);
        pl1VarA.g(MapLayerMenuSheetFragment.class, p28Var.k2);
        pl1VarA.g(ToolboxActivity.class, p28Var.l2);
        pl1VarA.g(CustomRouteDetailsActivity.class, p28Var.m2);
        pl1VarA.g(CustomRouteEditorActivity.class, p28Var.n2);
        pl1VarA.g(CustomRoutePhotoTourActivity.class, p28Var.o2);
        pl1VarA.g(LiveShareIntroScreen.class, p28Var.p2);
        pl1VarA.g(ObservationsActivity.class, p28Var.q2);
        pl1VarA.g(OutdoorLensActivity.class, p28Var.r2);
        pl1VarA.g(CropRecordingActivity.class, p28Var.s2);
        pl1VarA.g(SubscriptionManagementActivity.class, p28Var.t2);
        pl1VarA.g(ReportConditionsActivity.class, p28Var.u2);
        pl1VarA.g(TripAssistantActivity.class, p28Var.v2);
        pl1VarA.g(ActivityMapActivity.class, p28Var.w2);
        pl1VarA.g(InspirationalContentActivity.class, p28Var.x2);
        pl1VarA.g(SmartDownloadActivity.class, p28Var.y2);
        pl1VarA.g(NavigatorComposeFragment.class, this.j);
        pl1VarA.g(ListDetailsFragment.class, this.k);
        pl1VarA.g(ListSelectionFragment.class, this.l);
        pl1VarA.g(SettingsFragment.class, this.m);
        pl1VarA.g(UnitsFragment.class, this.n);
        pl1VarA.g(ChangeRouteFragment.class, this.o);
        pl1VarA.g(SaveToListBottomSheetFragment.class, this.p);
        pl1VarA.g(MapDisplayFragment.class, this.q);
        pl1VarA.g(LiveShareSettingsFragment.class, this.r);
        return new qi9(pl1VarA.d(true));
    }

    public final zk60 f() {
        p28 p28Var = this.i;
        return new zk60(new qf4((hgc) p28Var.r3.get(), (byte) 7), (s9) p28Var.V2.get());
    }

    public final iee g() {
        return new iee((ozq) this.i.u3.get());
    }

    public final kx50 h() {
        return new kx50((Object) this.i.h0(), (byte) 26);
    }

    public final ga6 i() {
        p28 p28Var = this.i;
        return new ga6((h2r) p28Var.s4.get(), (g4y) p28Var.I3.get(), new xg8((ozq) p28Var.u3.get()));
    }

    public final opv j() {
        itj itjVar = (itj) this.d2.get();
        p28 p28Var = this.i;
        jp8 jp8VarG = p28Var.G();
        chm chmVarG = G();
        io6 io6Var = (io6) p28Var.M2.get();
        io6Var.getClass();
        return new opv(itjVar, (xse) new yse(chmVarG, jp8VarG, io6Var), (ya30) p28Var.Z4.get(), new xi50((ybp) p28Var.E7.get()));
    }

    public final dse k() {
        p28 p28Var = this.i;
        return new dse((r7s) p28Var.d7.get(), (pcz) p28Var.Q7.get(), (sfk) p28Var.E5.get(), (gvi) p28Var.a7.get(), (io6) p28Var.M2.get());
    }

    public final un8 l() {
        return new un8((vse) this.e2.get());
    }

    public final s6f m() {
        iib iibVarD = D();
        p28 p28Var = this.i;
        return new s6f(iibVarD, p28Var.P1(), (s0o) p28Var.N3.get());
    }

    public final uql n() {
        itj itjVar = (itj) this.d2.get();
        p28 p28Var = this.i;
        pxm pxmVar = new pxm((tfj) p28Var.D2.get());
        faj fajVar = (faj) p28Var.oa.get();
        zt9 zt9VarP1 = p28Var.P1();
        io6 io6Var = (io6) p28Var.l3.get();
        dor dorVar = this.u2;
        p7o p7oVar = (p7o) dorVar.get();
        eql eqlVar = new eql(new zk60((ofy) p28Var.c3.get(), (p7o) dorVar.get()), (p7o) dorVar.get(), new anc((o220) p28Var.da.get(), (s9) p28Var.V2.get()), (g4y) p28Var.I3.get(), (ofy) p28Var.c3.get());
        ti00 ti00Var = (ti00) p28Var.r5.get();
        s9 s9Var = (s9) p28Var.V2.get();
        ti00Var.getClass();
        s9Var.getClass();
        ijc ijcVar = new ijc();
        ijcVar.b = ti00Var;
        ijcVar.c = s9Var;
        return new uql(itjVar, pxmVar, fajVar, zt9VarP1, io6Var, p7oVar, eqlVar, ijcVar, new tuc((o220) p28Var.da.get(), (s9) p28Var.V2.get(), (ofy) p28Var.c3.get()), (ofy) p28Var.c3.get(), (s9) p28Var.V2.get(), (hz0) p28Var.T2.get(), new qf4((hgc) p28Var.r3.get(), (byte) 4), new wv((hgc) p28Var.r3.get(), (byte) 2), (und) p28Var.c7.get());
    }

    public final vhi o() {
        p28 p28Var = this.i;
        return new vhi((faj) p28Var.oa.get(), p28Var.P1(), (ofy) p28Var.c3.get(), (s9) p28Var.V2.get(), (io6) p28Var.M2.get(), new ntd((hgc) p28Var.r3.get(), (byte) 2), (g4y) p28Var.I3.get());
    }

    public final kbm p() {
        p28 p28Var = this.i;
        return new kbm((ybp) p28Var.E7.get(), (om9) this.x2.get(), new skd((itj) this.d2.get(), (azj) this.c2.get(), (mlw) p28Var.H5.get(), (io6) p28Var.M2.get()), (s0o) p28Var.N3.get(), (yif) p28Var.y7.get(), new tab((haj) p28Var.V6.get(), (egd) p28Var.h9.get()), (toe) this.y2.get(), p28Var.m1(), (und) p28Var.c7.get(), (io6) p28Var.l3.get());
    }

    public final kwl q() {
        p28 p28Var = this.i;
        p28Var.getClass();
        return new kwl(new mfm((ozq) p28Var.u3.get()), new mum((ozq) p28Var.u3.get()), p28Var.u1(), p28Var.s1(), new ntd((hgc) p28Var.r3.get(), (byte) 3), p28Var.y2(), new lng((tfj) p28Var.D2.get(), p28Var.c.b), new mq50(new of8((ozq) p28Var.u3.get(), (byte) 1), (yif) p28Var.y7.get(), (r110) p28Var.lc.get()), (io6) p28Var.l3.get());
    }

    public final ddy r() {
        p28 p28Var = this.i;
        unm unmVar = new unm((ti00) p28Var.r5.get(), p28Var.m1());
        yif yifVar = (yif) p28Var.y7.get();
        s0o s0oVar = (s0o) p28Var.N3.get();
        anc ancVarM0 = p28Var.m0();
        dor dorVar = this.H2;
        may mayVar = (may) dorVar.get();
        ofy ofyVar = (ofy) p28Var.c3.get();
        io6 io6Var = (io6) p28Var.M2.get();
        yifVar.getClass();
        s0oVar.getClass();
        mayVar.getClass();
        ofyVar.getClass();
        io6Var.getClass();
        m45 m45Var = new m45();
        m45Var.b = yifVar;
        m45Var.c = s0oVar;
        m45Var.d = ancVarM0;
        m45Var.e = mayVar;
        m45Var.f = ofyVar;
        m45Var.g = io6Var;
        return new ddy(unmVar, m45Var, new zxm(p28Var.L(), (kpe) this.D1.get()), (s0o) p28Var.N3.get(), p28Var.m0(), (yif) p28Var.y7.get(), (itj) this.d2.get(), new x9y((may) dorVar.get(), new l9y((ozq) p28Var.u3.get(), (byte) 0), (s7s) p28Var.d7.get(), p28Var.P1(), (ofy) p28Var.c3.get()), (s7s) p28Var.d7.get(), new i550((Object) D(), (Object) p28Var.P1(), (byte) 12), (Resources) p28Var.J2.get(), (io6) p28Var.l3.get(), (io6) p28Var.M2.get());
    }

    public final vim s() {
        skd skdVarW = w();
        p28 p28Var = this.i;
        return new vim(skdVarW, (zct) p28Var.Sa.get(), (ene) p28Var.u4.get(), p28Var.B2(), (s9) p28Var.V2.get(), (hz0) p28Var.T2.get(), (ype) p28Var.Y2.get(), (zd8) this.I2.get(), new aa9((hz0) p28Var.T2.get(), (byte) 1));
    }

    @Override // defpackage.p61
    public final void t(Object obj) {
        NavigatorActivity navigatorActivity = (NavigatorActivity) obj;
        p28 p28Var = this.i;
        navigatorActivity.h = (ast) p28Var.n6.get();
        navigatorActivity.k = (ofy) p28Var.c3.get();
        navigatorActivity.l = (ConnectivityManager) p28Var.W2.get();
        navigatorActivity.m = (s0o) p28Var.N3.get();
        navigatorActivity.n = e();
        navigatorActivity.q = (xo1) p28Var.J9.get();
        navigatorActivity.r = (ofy) p28Var.c3.get();
        hki.a(this.b);
        al6.O(y44.CLASSIC);
        navigatorActivity.s = (aqu) this.X2.get();
        navigatorActivity.t = Q();
        navigatorActivity.u = il9.a(this.u);
        navigatorActivity.v = il9.a(p28Var.D2);
        navigatorActivity.y = (fbr) this.b3.get();
        navigatorActivity.z = il9.a(this.R2);
        navigatorActivity.A = new tnl((hgc) p28Var.r3.get(), (ozq) p28Var.u3.get());
    }

    public final ka0 u() {
        p28 p28Var = this.i;
        return new ka0(new w17((hgc) p28Var.r3.get(), (byte) 5), (yif) p28Var.y7.get(), (io6) p28Var.M2.get());
    }

    public final anc v() {
        p28 p28Var = this.i;
        return new anc(p28Var.k1(), (xry) p28Var.Db.get());
    }

    public final skd w() {
        p28 p28Var = this.i;
        return new skd((yif) p28Var.y7.get(), (s0o) p28Var.N3.get(), p28Var.m(), p28Var.U0());
    }

    public final zt9 x() {
        p28 p28Var = this.i;
        return new zt9((gvi) p28Var.a7.get(), (s0o) p28Var.N3.get(), (ysi) this.X.get(), (to6) p28Var.L2.get(), (ofy) p28Var.c3.get());
    }

    public final c66 y() {
        return new c66((hz0) this.i.T2.get());
    }

    public final g7 z() {
        l24 l24VarA = hki.a(this.b);
        p28 p28Var = this.i;
        return new g7(l24VarA, (Resources) p28Var.J2.get(), (ofy) p28Var.c3.get(), p28Var.m0());
    }
}
