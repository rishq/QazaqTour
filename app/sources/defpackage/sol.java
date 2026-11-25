package defpackage;

import android.app.TaskStackBuilder;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.invalid.localmunity.feed.singlepost.SingleCommunityFeedPostActivity;
import com.qazaqtour.invalid.localmunity.page.CommunityActivity;
import com.qazaqtour.qazaqtour.ui.explore.TrailDetailsActivity;
import com.qazaqtour.qazaqtour.ui.explore.a;
import com.qazaqtour.qazaqtour.ui.explore.b;
import com.qazaqtour.qazaqtour.ui.foryou.ForYouActivity;
import com.qazaqtour.qazaqtour.ui.guides.GuideActivity;
import com.qazaqtour.qazaqtour.ui.guides.GuidesLandingPageActivity;
import com.qazaqtour.qazaqtour.ui.hiketogether.HikeTogetherEventActivity;
import com.qazaqtour.qazaqtour.ui.homepage.HomepageActivity;
import com.qazaqtour.qazaqtour.ui.navigator.NavigatorAction$EnsureRecordingOnLanding;
import com.qazaqtour.qazaqtour.ui.navigator.NavigatorAction$FromDeepLink;
import com.qazaqtour.qazaqtour.ui.navigator.NavigatorAction$PauseOnLanding;
import com.qazaqtour.qazaqtour.ui.navigator.NavigatorAction$ShowAudioAlertsUpsellOnLanding;
import com.qazaqtour.qazaqtour.ui.navigator.NavigatorAction$ShowRouteDirectionsUpsellOnLanding;
import com.qazaqtour.qazaqtour.ui.navigator.NavigatorAction$StartOnLanding;
import com.qazaqtour.qazaqtour.ui.navigator.NavigatorActivity;
import com.qazaqtour.qazaqtour.ui.observations.ObservationsActivity;
import com.qazaqtour.qazaqtour.ui.parks.ParkActivity;
import com.qazaqtour.qazaqtour.ui.passport.StampBookActivity;
import com.qazaqtour.qazaqtour.ui.recordingdetail.RecordingDetailActivity;
import com.qazaqtour.qazaqtour.ui.referral.ReferralActivity;
import com.qazaqtour.qazaqtour.ui.saved.SavedActivity;
import com.qazaqtour.qazaqtour.ui.settings.QazaqTourSettingsActivity;
import com.qazaqtour.qazaqtour.ui.user.contentlist.UserContentListActivity;
import com.qazaqtour.qazaqtour.ui.user.editprofile.EditProfileActivity;
import com.qazaqtour.qazaqtour.ui.user.profile.ProfileActivity;
import com.qazaqtour.qazaqtour.ui.user.stats.v2.UserStatsV2Activity;
import com.qazaqtour.byot.ui.CustomRouteEditorActivity;
import com.qazaqtour.crop.recording.ui.CropRecordingActivity;
import com.qazaqtour.custom.route.details.ui.CustomRouteDetailsActivity;
import com.qazaqtour.feature.subscription.mgmt.ui.SubscriptionManagementActivity;
import com.qazaqtour.feature.trip.assistant.ui.TripAssistantActivity;
import com.qazaqtour.feature.yearinreview.ui.YearInReviewActivity;
import com.qazaqtour.inspiration.content.ui.InspirationalContentActivity;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class sol {
    public final Context a;
    public final pul b;

    public sol(Context context, pul pulVar) {
        this.a = context;
        this.b = pulVar;
    }

    public final void a(rol rolVar) {
        rgx igxVar;
        Intent intentA;
        ot10 ot10Var;
        rolVar.getClass();
        TaskStackBuilder taskStackBuilderCreate = TaskStackBuilder.create(this.a);
        for (oul oulVar : rolVar.b) {
            taskStackBuilderCreate.getClass();
            pul pulVar = this.b;
            u8h u8hVar = pulVar.a;
            Context context = pulVar.b;
            oulVar.getClass();
            if (oulVar instanceof srl) {
                int i = HomepageActivity.O1;
                srl srlVar = (srl) oulVar;
                srl srlVarA = srl.a(srlVar, 14);
                v4x v4xVar = srlVar.b;
                u8hVar.getClass();
                intentA = new Intent(context, (Class<?>) HomepageActivity.class);
                nn1.C(intentA, u8hVar, srlVarA);
                if (v4xVar != null) {
                    intentA.putExtra("StartupDelayedUpsellKey", v4xVar.ordinal());
                }
                vib vibVar = srlVarA.d;
                if (vibVar instanceof rib) {
                    intentA.putExtra("ExploreLandingMapKey", true);
                    rib ribVar = (rib) vibVar;
                    intentA.putExtra("TOOLTIP_ID", ribVar.c);
                    intentA.putExtra("IamTypeKey", ribVar.b);
                } else if ((vibVar instanceof oib) || (vibVar instanceof uib)) {
                    intentA.putExtra("ExploreLandingMapKey", false);
                } else {
                    if (!Intrinsics.f(vibVar, kib.INSTANCE) && !Intrinsics.f(vibVar, lib.INSTANCE)) {
                        k530.a();
                        return;
                    }
                    Unit unit = Unit.a;
                }
            } else if (oulVar instanceof btl) {
                int i2 = ProfileActivity.O;
                btl btlVar = (btl) oulVar;
                u8hVar.getClass();
                intentA = new Intent(context, (Class<?>) ProfileActivity.class);
                intentA.putExtra("ProfileActivity.Key.UserRemoteId", btlVar.b);
                mb20 mb20Var = btlVar.e;
                if (mb20Var != null) {
                    intentA.putExtra("ProfileActivity.Key.UserUuid", mb20Var.toString());
                }
                int i3 = jcr.a[btlVar.c.ordinal()];
                if (i3 == 1) {
                    ot10Var = ot10.Feed;
                } else if (i3 == 2) {
                    ot10Var = ot10.Photos;
                } else if (i3 == 3) {
                    ot10Var = ot10.Reviews;
                } else if (i3 == 4) {
                    ot10Var = ot10.Activities;
                } else {
                    if (i3 != 5) {
                        k530.a();
                        return;
                    }
                    ot10Var = ot10.Completed;
                }
                intentA.putExtra("ProfileActivity.Key.UserDetailDeepLink", ot10Var.ordinal());
                nn1.C(intentA, u8hVar, btlVar);
            } else if (oulVar instanceof ltl) {
                int i4 = QazaqTourSettingsActivity.t;
                u8hVar.getClass();
                intentA = new Intent(context, (Class<?>) QazaqTourSettingsActivity.class);
                nn1.C(intentA, u8hVar, (ltl) oulVar);
            } else if (oulVar instanceof mul) {
                int i5 = UserStatsV2Activity.q;
                mul mulVar = (mul) oulVar;
                intentA = mbj.c0(context, mulVar.b, mulVar.d, mulVar.c);
            } else if (oulVar.equals(ftl.INSTANCE)) {
                int i6 = ReferralActivity.r;
                intentA = new Intent(context, (Class<?>) ReferralActivity.class);
            } else if (oulVar.equals(orl.INSTANCE)) {
                int i7 = EditProfileActivity.q;
                intentA = new Intent(context, (Class<?>) EditProfileActivity.class);
            } else if (oulVar.equals(wrl.INSTANCE)) {
                int i8 = ForYouActivity.M;
                intentA = tb20.F(context);
            } else if (oulVar instanceof nsl) {
                int i9 = ObservationsActivity.F;
                intentA = thj.L(context, ((nsl) oulVar).b);
            } else {
                mapLoaded = null;
                f0m mapLoaded = null;
                if (oulVar instanceof dul) {
                    dul dulVar = (dul) oulVar;
                    plz plzVar = dulVar.d;
                    String str = dulVar.c;
                    cul culVar = dulVar.b;
                    if (culVar != null) {
                        if (culVar instanceof ytl) {
                            long j = ((ytl) culVar).b;
                            intentA = new Intent(context, (Class<?>) TrailDetailsActivity.class);
                            intentA.putExtra("TRAIL_REMOTE_ID", j);
                            intentA.putExtra("TRAIL_ACTION", plzVar != null ? b.b(plzVar) : null);
                            intentA.putExtra("SHOW_CLOSE_NAV_ID", false);
                            intentA.putExtra("TOOLTIP_ID", str);
                        } else if (culVar instanceof bul) {
                            intentA = a.c(context, ((bul) culVar).b, plzVar, str, 24);
                        }
                    }
                    k530.a();
                    return;
                }
                if (oulVar instanceof itl) {
                    itl itlVar = (itl) oulVar;
                    int i10 = SavedActivity.y1;
                    intentA = sju.h(context, u8hVar, new itl(itlVar.b, itlVar.c));
                } else if (oulVar instanceof dsl) {
                    int i11 = HikeTogetherEventActivity.t;
                    String str2 = ((dsl) oulVar).b;
                    str2.getClass();
                    intentA = us5.f(context, str2, null, 12);
                } else if (oulVar instanceof drl) {
                    int i12 = CommunityActivity.N;
                    u8hVar.getClass();
                    intentA = new Intent(context, (Class<?>) CommunityActivity.class);
                    nn1.C(intentA, u8hVar, (drl) oulVar);
                } else if (oulVar instanceof xql) {
                    intentA = ((of2) pulVar.c).a(context, new fl2(((xql) oulVar).b));
                } else {
                    if (oulVar instanceof qsl) {
                        mep mepVar = ((qsl) oulVar).b;
                        if (mepVar != null) {
                            if (mepVar instanceof iep) {
                                int i13 = ParkActivity.L;
                                intentA = com.qazaqtour.qazaqtour.ui.parks.a.a(context, ((iep) mepVar).a, null, null, 12);
                            } else if (mepVar instanceof lep) {
                                int i14 = ParkActivity.L;
                                intentA = com.qazaqtour.qazaqtour.ui.parks.a.b(context, ((lep) mepVar).a);
                            }
                        }
                        k530.a();
                        return;
                    }
                    if (oulVar instanceof hrl) {
                        int i15 = CropRecordingActivity.i;
                        tcs tcsVar = ((hrl) oulVar).b;
                        tcsVar.getClass();
                        intentA = new Intent(context, (Class<?>) CropRecordingActivity.class);
                        intentA.putExtra("recording_id", tcsVar);
                    } else if (oulVar instanceof etl) {
                        int i16 = RecordingDetailActivity.B1;
                        etl etlVar = (etl) oulVar;
                        intentA = us5.d(context, etlVar.b, etlVar.c, etlVar.d, etlVar.e, etlVar.f, etlVar.g, etlVar.h, Boolean.valueOf(etlVar.i), etlVar.j, etlVar.k);
                    } else if (oulVar instanceof krl) {
                        int i17 = CustomRouteDetailsActivity.z;
                        krl krlVar = (krl) oulVar;
                        intentA = sx5.q(context, krlVar.b, krlVar.c, krlVar.e, krlVar.d);
                    } else if (oulVar instanceof otl) {
                        int i18 = SingleCommunityFeedPostActivity.s;
                        intentA = ghj.J(context, u8hVar, ((otl) oulVar).b);
                    } else if (oulVar instanceof ksl) {
                        ksl kslVar = (ksl) oulVar;
                        Long l = kslVar.c;
                        Long l2 = kslVar.f;
                        jsl jslVar = kslVar.b;
                        if (jslVar == jsl.START_ON_LANDING) {
                            mapLoaded = NavigatorAction$StartOnLanding.b;
                        } else if (jslVar == jsl.ENSURE_RECORDING_ON_LANDING) {
                            mapLoaded = new NavigatorAction$EnsureRecordingOnLanding(l);
                        } else if (jslVar == jsl.PAUSE_ON_LANDING) {
                            mapLoaded = NavigatorAction$PauseOnLanding.b;
                        } else if (jslVar == jsl.SHOW_ROUTE_DIRECTIONS_UPSELL_ON_LANDING) {
                            mapLoaded = NavigatorAction$ShowRouteDirectionsUpsellOnLanding.b;
                        } else if (jslVar == jsl.SHOW_AUDIO_ALERTS_UPSELL_ON_LANDING) {
                            mapLoaded = NavigatorAction$ShowAudioAlertsUpsellOnLanding.b;
                        } else if (jslVar == jsl.TRAIL_LOADED && l != null) {
                            mapLoaded = new NavigatorAction$FromDeepLink.TrailLoaded(l.longValue());
                        } else if (jslVar == jsl.MAP_LOADED && l2 != null) {
                            mapLoaded = new NavigatorAction$FromDeepLink.MapLoaded(l2.longValue());
                        }
                        f0m f0mVar = mapLoaded;
                        int i19 = NavigatorActivity.K;
                        intentA = vo5.e(context, f0mVar, kslVar.d, null, null, null, kslVar.e, null, SyslogConstants.LOG_LOCAL7);
                    } else {
                        if (oulVar instanceof jul) {
                            ss10 ss10Var = ((jul) oulVar).b;
                            if (ss10Var != null) {
                                if (ss10Var instanceof ns10) {
                                    int i20 = UserContentListActivity.Q;
                                    ns10 ns10Var = (ns10) ss10Var;
                                    String str3 = ns10Var.b;
                                    String str4 = ns10Var.c;
                                    str4.getClass();
                                    str3.getClass();
                                    intentA = new Intent(context, (Class<?>) UserContentListActivity.class);
                                    intentA.putExtra("UserContentListActivity.Args.ListSlug", str3);
                                    intentA.putExtra("UserContentListActivity.Args.InviteCode", str4);
                                } else if (ss10Var instanceof qs10) {
                                    int i21 = UserContentListActivity.Q;
                                    intentA = b3j.A(context, u8hVar, ((qs10) ss10Var).b);
                                }
                            }
                            k530.a();
                            return;
                        }
                        if (oulVar instanceof tsl) {
                            intentA = ((car) pulVar.d).b(context, ((tsl) oulVar).b);
                        } else if (oulVar instanceof nrl) {
                            int i22 = CustomRouteEditorActivity.z;
                            nrl nrlVar = (nrl) oulVar;
                            intentA = vs5.i(context, nrlVar.b, u8hVar, nrlVar.c, 16);
                        } else if (oulVar instanceof zrl) {
                            int i23 = GuideActivity.C;
                            intentA = fos.t(((zrl) oulVar).b, context, null);
                        } else if (oulVar instanceof gsl) {
                            int i24 = InspirationalContentActivity.f;
                            gsl gslVar = (gsl) oulVar;
                            intentA = us5.b(context, gslVar.b, gslVar.c, gslVar.d, false, 48);
                        } else if (oulVar instanceof arl) {
                            int i25 = InspirationalContentActivity.f;
                            arl arlVar = (arl) oulVar;
                            intentA = us5.a(context, bi6.ChallengeUi, arlVar.b, bpg.DeepLink, arlVar.c, arlVar.d);
                        } else if (oulVar.equals(asl.INSTANCE)) {
                            int i26 = GuidesLandingPageActivity.s;
                            intentA = pjf.z(context);
                        } else if (oulVar instanceof vrl) {
                            intentA = zi3.D(context, Uri.parse(((vrl) oulVar).b.a()));
                        } else if (oulVar instanceof ptl) {
                            int i27 = StampBookActivity.s;
                            intentA = new Intent(context, (Class<?>) StampBookActivity.class);
                        } else if (oulVar instanceof gul) {
                            int i28 = TripAssistantActivity.k;
                            String str5 = ((gul) oulVar).b;
                            intentA = kdw.j(context, str5 != null ? new ft00(ot00.SharedItinerary, (Long) null, 6) : null, str5);
                        } else {
                            if (!oulVar.equals(nul.INSTANCE)) {
                                if (!(oulVar instanceof stl)) {
                                    k530.a();
                                    return;
                                }
                                jlx jlxVar = SubscriptionManagementActivity.d;
                                ulx ulxVar = ((stl) oulVar).b;
                                if (ulxVar != null) {
                                    if (ulxVar instanceof qlx) {
                                        igxVar = new pgx(((qlx) ulxVar).a);
                                    } else if (ulxVar instanceof tlx) {
                                        igxVar = new igx(((tlx) ulxVar).a);
                                    }
                                    intentA = jlx.a(context, igxVar);
                                }
                                k530.a();
                                return;
                            }
                            int i29 = YearInReviewActivity.g;
                            intentA = new Intent(context, (Class<?>) YearInReviewActivity.class);
                        }
                    }
                }
            }
            if (intentA == null) {
                taskStackBuilderCreate.startActivities();
            } else {
                taskStackBuilderCreate.addNextIntent(intentA);
            }
        }
        taskStackBuilderCreate.startActivities();
    }
}
