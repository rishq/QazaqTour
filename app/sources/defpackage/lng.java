package defpackage;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.ImageDecoder;
import android.graphics.Matrix;
import android.graphics.Shader;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.net.Uri;
import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.AbsSeekBar;
import androidx.camera.core.impl.DeferrableSurface$SurfaceClosedException;
import ch.qos.logback.core.CoreConstants;
import com.alltrails.alltrails.BasePhotoUploadFragment;
import com.alltrails.alltrails.StartActivity;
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
import com.alltrails.alltrails.ui.list.createactivity.CreateListActivity;
import com.alltrails.alltrails.ui.map.EditWaypointActivity;
import com.alltrails.alltrails.ui.map.EditWaypointFragment;
import com.alltrails.alltrails.ui.map.TrackingSaveTrailSelectionListActivity;
import com.alltrails.alltrails.ui.map.layermenu.MapLayerMenuSheetFragment;
import com.alltrails.alltrails.ui.map.mapviewcontrols.gallery.GalleryPagerActivity;
import com.alltrails.alltrails.ui.map.util.MapPhotoUploadMenuFragment;
import com.alltrails.alltrails.ui.map.util.mapcontrols.MapControlsFragment;
import com.alltrails.alltrails.ui.memories.ShareMemoriesActivity;
import com.alltrails.alltrails.ui.navigator.NavigatorActivity;
import com.alltrails.alltrails.ui.navigator.overflowmenu.settings.units.UnitsFragment;
import com.alltrails.alltrails.ui.observations.ObservationsActivity;
import com.alltrails.alltrails.ui.parkdownloadeducation.ParkDownloadEducationActivity;
import com.alltrails.alltrails.ui.parks.ParkActivity;
import com.alltrails.alltrails.ui.parks.ParkDetailsActivity;
import com.alltrails.alltrails.ui.passport.StampBookActivity;
import com.alltrails.alltrails.ui.photo.PhotoGalleryActivity;
import com.alltrails.alltrails.ui.photo.TrailPhotoEditActivity;
import com.alltrails.alltrails.ui.photo.TrailPhotoEditFragment;
import com.alltrails.alltrails.ui.record.telemetry.RecordingTelemetryFragment;
import com.alltrails.alltrails.ui.recordingdetail.RecordingDetailActivity;
import com.alltrails.alltrails.ui.recordingdetail.edit.RecordingEditActivity;
import com.alltrails.alltrails.ui.recordingdetail.reviewedit.RecordingReviewEditBottomSheet;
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
import com.alltrails.alltrails.ui.trail.flyovers.ui.FlyoverFragment;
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
import com.alltrails.cmty.collab.lists.ui.collaboratorsdrawer.CollaboratorsDrawerFragment;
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
import com.alltrails.onboarding.ui.education.PlusEducationHubActivity;
import com.alltrails.onboarding.ui.welcome.PlusWelcomeActivity;
import com.alltrails.onboarding.ui.welcome.PlusWelcomeFragment;
import com.alltrails.outdoor.lens.ui.OutdoorLensActivity;
import com.alltrails.parks.download.alert.UiAlertParkDownloadStartedSnackbarFragment;
import com.alltrails.report.conditions.ui.ReportConditionsActivity;
import com.alltrails.shared.custom.route.gallery.ui.CustomRoutePhotoTourActivity;
import com.alltrails.shared.offline.ui.smartdownloads.SmartDownloadActivity;
import com.android.billingclient.api.Purchase;
import com.mapbox.geojson.Point;
import com.mapbox.maps.CameraOptions;
import com.mapbox.maps.CameraState;
import com.mapbox.maps.EdgeInsets;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.ScreenCoordinate;
import com.mapbox.maps.threading.AnimationThreadController;
import com.mapbox.maps.util.MathUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class lng implements bsr, sv3, t5e, bnv, iyo, p61, iw3, qcg {
    public static final int[] e = {R.attr.indeterminateDrawable, R.attr.progressDrawable};
    public static final lng f;
    public final /* synthetic */ byte b;
    public final Object c;
    public Object d;

    static {
        Object obj = null;
        f = new lng(obj, obj, (byte) 2);
    }

    public lng(nfh nfhVar, c6d c6dVar) {
        this.b = (byte) 9;
        this.c = nfhVar;
        this.d = c6dVar;
        if (c6dVar.b == 1 && c6dVar.c == 1) {
            return;
        }
        wg3.l(cy3.k("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c6dVar, " was passed"));
        throw null;
    }

    public static x1a F(tmm tmmVar) {
        int i = z1a.a[tmmVar.ordinal()];
        if (i == 1) {
            return x1a.Moderate;
        }
        if (i == 2) {
            return x1a.Steep;
        }
        if (i == 3) {
            return x1a.Steep;
        }
        k530.a();
        return null;
    }

    public static lng c(lng lngVar, w4n w4nVar, eny enyVar, int i) {
        guh guhVar = w4nVar;
        if ((i & 1) != 0) {
            guhVar = (guh) lngVar.c;
        }
        byte b = 2;
        if ((i & 2) != 0) {
            enyVar = (eny) lngVar.d;
        }
        lngVar.getClass();
        return new lng(guhVar, enyVar, b);
    }

    public static zc1 e(ImageDecoder.Source source, int i, int i2, bbo bboVar) throws IOException {
        Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(source, new vp8(i, i2, bboVar));
        if (drawableDecodeDrawable instanceof AnimatedImageDrawable) {
            return new zc1((AnimatedImageDrawable) drawableDecodeDrawable, (byte) 0);
        }
        k530.e(drawableDecodeDrawable, "Received unexpected drawable type for animated image, failing: ");
        return null;
    }

    public static void y(lng lngVar, t76 t76Var, float f2, int i) {
        if ((i & 2) != 0) {
            f2 = 0.0f;
        }
        lngVar.x(t76Var, f2);
    }

    public i90 A(xmm xmmVar, int i, n3l n3lVar, mx10 mx10Var) {
        cpy cpyVarG;
        umm ummVar = xmmVar.e;
        phm phmVar = (phm) this.c;
        n90 n90Var = null;
        n3l n3lVar2 = n3lVar != null ? new n3l(ummVar.b - n3lVar.a) : null;
        if (mx10Var != mx10.Backward) {
            if (n3lVar2 == null) {
                cpy cpyVarG2 = g(new n3l(ummVar.b));
                if (cpyVarG2 != null) {
                    n90Var = new n90(cpyVarG2);
                }
            } else if (n3lVar2.a >= 0.0d && (cpyVarG = g(n3lVar2)) != null) {
                n90Var = new n90(cpyVarG);
            }
        }
        return new i90(ummVar.b, n90Var, xmmVar.a, F(xmmVar.b), dpy.e(com.alltrails.alltrails.R.string.climb_number, dpy.f(String.valueOf(i))), phmVar.C(new n3l(xmmVar.c)), phm.E(phmVar, new n3l(xmmVar.d)));
    }

    public k54 B(rs8 rs8Var) {
        Unit unit;
        AnimatorSet animatorSetA;
        ScreenCoordinate screenCoordinate;
        long j;
        long jHypot;
        long j2;
        long j3;
        CameraOptions cameraOptions = (CameraOptions) this.c;
        els elsVar = rs8Var.a;
        g7 g7Var = rs8Var.b;
        LinkedHashSet linkedHashSet = rs8Var.c;
        CameraState cameraState = rs8Var.d;
        zks zksVar = rs8Var.e;
        zks zksVar2 = rs8Var.f;
        do20 do20Var = rs8Var.g;
        MapboxMap mapboxMap = (MapboxMap) g7Var.d;
        cameraState.getClass();
        cameraOptions.getClass();
        AnimatorSet animatorSet = (AnimatorSet) elsVar.b;
        if (animatorSet != null) {
            ArrayList<Animator> childAnimations = animatorSet.getChildAnimations();
            childAnimations.getClass();
            for (Animator animator : childAnimations) {
                animator.getClass();
                e14 e14Var = (e14) animator;
                switch (ts8.a[e14Var.k().ordinal()]) {
                    case 2:
                        if (linkedHashSet.contains(g14.BEARING)) {
                            CameraOptions.Builder builder = new CameraOptions.Builder();
                            builder.bearing(cameraOptions.getBearing());
                            CameraOptions cameraOptionsBuild = builder.build();
                            cameraOptionsBuild.getClass();
                            mapboxMap.setCamera(cameraOptionsBuild);
                        } else {
                            Double bearing = cameraOptions.getBearing();
                            if (bearing != null) {
                                Double[] dArrQ = t52.q(MathUtils.INSTANCE.prepareOptimalBearingPath(new double[]{cameraState.getBearing(), bearing.doubleValue()}));
                                e14Var.setObjectValues(Arrays.copyOf(dArrQ, dArrQ.length));
                            }
                        }
                        break;
                    case 3:
                        if (linkedHashSet.contains(g14.CENTER)) {
                            CameraOptions.Builder builder2 = new CameraOptions.Builder();
                            builder2.center(cameraOptions.getCenter());
                            CameraOptions cameraOptionsBuild2 = builder2.build();
                            cameraOptionsBuild2.getClass();
                            mapboxMap.setCamera(cameraOptionsBuild2);
                        } else {
                            e14Var.setObjectValues(cameraState.getCenter(), cameraOptions.getCenter());
                        }
                        break;
                    case 4:
                        if (linkedHashSet.contains(g14.ZOOM)) {
                            CameraOptions.Builder builder3 = new CameraOptions.Builder();
                            builder3.zoom(cameraOptions.getZoom());
                            CameraOptions cameraOptionsBuild3 = builder3.build();
                            cameraOptionsBuild3.getClass();
                            mapboxMap.setCamera(cameraOptionsBuild3);
                        } else {
                            e14Var.setObjectValues(Double.valueOf(cameraState.getZoom()), cameraOptions.getZoom());
                        }
                        break;
                    case 5:
                        if (linkedHashSet.contains(g14.PITCH)) {
                            CameraOptions.Builder builder4 = new CameraOptions.Builder();
                            builder4.pitch(cameraOptions.getPitch());
                            CameraOptions cameraOptionsBuild4 = builder4.build();
                            cameraOptionsBuild4.getClass();
                            mapboxMap.setCamera(cameraOptionsBuild4);
                        } else {
                            e14Var.setObjectValues(Double.valueOf(cameraState.getPitch()), cameraOptions.getPitch());
                        }
                        break;
                    case 6:
                        if (linkedHashSet.contains(g14.PADDING)) {
                            CameraOptions.Builder builder5 = new CameraOptions.Builder();
                            builder5.padding(cameraOptions.getPadding());
                            CameraOptions cameraOptionsBuild5 = builder5.build();
                            cameraOptionsBuild5.getClass();
                            mapboxMap.setCamera(cameraOptionsBuild5);
                        } else {
                            e14Var.setObjectValues(cameraState.getPadding(), cameraOptions.getPadding());
                        }
                        break;
                }
            }
            unit = Unit.a;
        } else {
            unit = null;
        }
        if (unit == null) {
            double zoom = mapboxMap.getCameraState().getZoom();
            kjk kjkVar = (kjk) g7Var.b;
            MapboxMap mapboxMap2 = kjkVar.a;
            Double zoom2 = cameraOptions.getZoom();
            if (zoom2 == null) {
                zoom2 = Double.valueOf(zoom);
            }
            if (zoom < zoom2.doubleValue()) {
                ArrayList arrayList = new ArrayList();
                CameraState cameraState2 = mapboxMap2.getCameraState();
                Point center = cameraOptions.getCenter();
                if (center != null) {
                    j = 0;
                    Point center2 = cameraState2.getCenter();
                    center2.getClass();
                    ScreenCoordinate screenCoordinatePixelForCoordinate = mapboxMap2.pixelForCoordinate(center2);
                    ScreenCoordinate screenCoordinatePixelForCoordinate2 = mapboxMap2.pixelForCoordinate(center);
                    jHypot = (long) ((Math.hypot(screenCoordinatePixelForCoordinate.getX() - screenCoordinatePixelForCoordinate2.getX(), screenCoordinatePixelForCoordinate.getY() - screenCoordinatePixelForCoordinate2.getY()) / 500.0d) * 1000.0d);
                    if (jHypot > 3000) {
                        jHypot = 3000;
                    }
                    arrayList.add(kjk.b(kjkVar, center, jHypot, 10));
                } else {
                    j = 0;
                    jHypot = 0;
                }
                Double zoom3 = cameraOptions.getZoom();
                if (zoom3 != null) {
                    j2 = jHypot / 2;
                    long jAbs = (long) ((Math.abs(zoom3.doubleValue() - cameraState2.getZoom()) / 2.2d) * 1000.0d);
                    long j4 = jAbs > 3000 ? 3000L : jAbs;
                    arrayList.add(kjk.e(kjkVar, zoom3.doubleValue(), j2, j4, 8));
                    j3 = j4;
                } else {
                    j2 = j;
                    j3 = j2;
                }
                Double bearing2 = cameraOptions.getBearing();
                if (bearing2 != null) {
                    long j5 = (j2 + j3) - 1800;
                    arrayList.add(kjk.a(kjkVar, z7j.R(cameraState2.getBearing(), bearing2.doubleValue()), j5 < j ? j : j5, 1800L));
                }
                long j6 = (j2 + j3) - 1100;
                long j7 = j6 < j ? j : j6;
                Double pitch = cameraOptions.getPitch();
                if (pitch != null) {
                    arrayList.add(kjk.d(kjkVar, pitch.doubleValue(), j7, 1200L, 8));
                }
                EdgeInsets padding = cameraOptions.getPadding();
                if (padding != null) {
                    arrayList.add(kjk.c(kjkVar, padding, j7, 8));
                }
                animatorSetA = z7j.A(arrayList);
                z7j.y(animatorSetA);
            } else {
                zksVar = zksVar;
                zksVar2 = zksVar2;
                linkedHashSet = linkedHashSet;
                ArrayList arrayList2 = new ArrayList();
                CameraState cameraState3 = mapboxMap2.getCameraState();
                Point center3 = cameraOptions.getCenter();
                if (center3 != null) {
                    arrayList2.add(kjk.b(kjkVar, center3, 1000L, 8));
                }
                Double zoom4 = cameraOptions.getZoom();
                if (zoom4 != null) {
                    arrayList2.add(kjk.e(kjkVar, zoom4.doubleValue(), 0L, 1800L, 10));
                }
                Double bearing3 = cameraOptions.getBearing();
                if (bearing3 != null) {
                    arrayList2.add(kjk.a(kjkVar, z7j.R(cameraState3.getBearing(), bearing3.doubleValue()), 600L, 1200L));
                }
                Double pitch2 = cameraOptions.getPitch();
                if (pitch2 != null) {
                    arrayList2.add(kjk.d(kjkVar, pitch2.doubleValue(), 0L, 1000L, 10));
                }
                EdgeInsets padding2 = cameraOptions.getPadding();
                if (padding2 != null) {
                    arrayList2.add(kjk.c(kjkVar, padding2, 0L, 10));
                }
                animatorSetA = z7j.A(arrayList2);
                z7j.y(animatorSetA);
            }
            AnimatorSet animatorSet2 = animatorSetA;
            zksVar = zksVar;
            animatorSet2.addListener(new ws8(zksVar, zksVar2, do20Var, g7Var, animatorSet2));
            ArrayList<Animator> childAnimations2 = animatorSet2.getChildAnimations();
            childAnimations2.getClass();
            for (Animator animator2 : childAnimations2) {
                animator2.getClass();
                e14 e14Var2 = (e14) animator2;
                e14Var2.addListener(new vs8(linkedHashSet, e14Var2));
            }
            AnimatorSet animatorSet3 = (AnimatorSet) g7Var.e;
            if (animatorSet3 != null) {
                AnimationThreadController.INSTANCE.postOnAnimatorThread(new us8(animatorSet3, g7Var, (byte) 0));
                screenCoordinate = null;
                g7Var.e = null;
            } else {
                screenCoordinate = null;
            }
            z04 z04Var = (z04) ((m04) g7Var.c);
            g7Var.f = z04Var.h();
            z04Var.l(screenCoordinate);
            ArrayList<Animator> childAnimations3 = animatorSet2.getChildAnimations();
            childAnimations3.getClass();
            for (Animator animator3 : childAnimations3) {
                animator3.getClass();
                z04Var.k((ValueAnimator) animator3);
            }
            AnimationThreadController.INSTANCE.postOnAnimatorThread(new us8(animatorSet2, g7Var, (byte) 1));
            elsVar.b = animatorSet2;
        }
        boolean z = zksVar.b;
        return new k54();
    }

    @Override // defpackage.iyo
    public u7f C(Object obj) {
        kg6 kg6Var = (kg6) obj;
        kg6Var.getClass();
        return ((xe6) this.c).a(kg6Var, ((ene) this.d).a(), false);
    }

    public void D(db3 db3Var, List list) {
        ArrayList arrayList;
        ecf ecfVar = (ecf) this.d;
        mgq mgqVar = (mgq) ecfVar.c;
        db3Var.getClass();
        ofy ofyVar = (ofy) this.c;
        Continuation continuation = null;
        tfj.b(ofyVar.a(), "BillingClientPurchaseUpdateListener", "onPurchasesUpdated - " + db3Var.a + " - " + list, null, 12);
        int i = db3Var.a;
        if (i == 0) {
            if (list != null) {
                arrayList = new ArrayList();
                for (Object obj : list) {
                    if (!((Purchase) obj).b().isEmpty()) {
                        arrayList.add(obj);
                    }
                }
            } else {
                arrayList = null;
            }
            if (arrayList != null && !arrayList.isEmpty()) {
                ln1.f0(mgqVar.a, mgqVar.b, null, new xko((Object) mgqVar, (Object) arrayList, continuation, (byte) 29), 2);
                return;
            } else {
                tfj.k(ofyVar.a(), "BillingClientPurchaseUpdateListener", "Missing purchase information from billing result", null, null, null, 28);
                ecfVar.m(i);
                return;
            }
        }
        if (i != 1) {
            tfj.k(ofyVar.a(), "BillingClientPurchaseUpdateListener", "Error with result: " + db3Var, null, null, null, 28);
            ecfVar.m(i);
            return;
        }
        tfj.b(ofyVar.a(), "BillingClientPurchaseUpdateListener", "User canceled purchase", null, 12);
        Iterator it = mgqVar.h.iterator();
        while (it.hasNext()) {
            zrr zrrVar = ((xrr) it.next()).a;
            vrr vrrVar = zrrVar.h;
            if (vrrVar != null) {
                vrrVar.A();
            }
            zrrVar.b();
        }
    }

    public Drawable E(Drawable drawable, boolean z) {
        if (!(drawable instanceof LayerDrawable)) {
            if (!(drawable instanceof BitmapDrawable)) {
                return drawable;
            }
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            Bitmap bitmap = bitmapDrawable.getBitmap();
            if (((Bitmap) this.d) == null) {
                this.d = bitmap;
            }
            ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f}, null, null));
            shapeDrawable.getPaint().setShader(new BitmapShader(bitmap, Shader.TileMode.REPEAT, Shader.TileMode.CLAMP));
            shapeDrawable.getPaint().setColorFilter(bitmapDrawable.getPaint().getColorFilter());
            return z ? new ClipDrawable(shapeDrawable, 3, 1) : shapeDrawable;
        }
        LayerDrawable layerDrawable = (LayerDrawable) drawable;
        int numberOfLayers = layerDrawable.getNumberOfLayers();
        Drawable[] drawableArr = new Drawable[numberOfLayers];
        for (int i = 0; i < numberOfLayers; i++) {
            int id = layerDrawable.getId(i);
            drawableArr[i] = E(layerDrawable.getDrawable(i), id == 16908301 || id == 16908303);
        }
        LayerDrawable layerDrawable2 = new LayerDrawable(drawableArr);
        for (int i2 = 0; i2 < numberOfLayers; i2++) {
            layerDrawable2.setId(i2, layerDrawable.getId(i2));
            layerDrawable2.setLayerGravity(i2, layerDrawable.getLayerGravity(i2));
            layerDrawable2.setLayerWidth(i2, layerDrawable.getLayerWidth(i2));
            layerDrawable2.setLayerHeight(i2, layerDrawable.getLayerHeight(i2));
            layerDrawable2.setLayerInsetLeft(i2, layerDrawable.getLayerInsetLeft(i2));
            layerDrawable2.setLayerInsetRight(i2, layerDrawable.getLayerInsetRight(i2));
            layerDrawable2.setLayerInsetTop(i2, layerDrawable.getLayerInsetTop(i2));
            layerDrawable2.setLayerInsetBottom(i2, layerDrawable.getLayerInsetBottom(i2));
            layerDrawable2.setLayerInsetStart(i2, layerDrawable.getLayerInsetStart(i2));
            layerDrawable2.setLayerInsetEnd(i2, layerDrawable.getLayerInsetEnd(i2));
        }
        return layerDrawable2;
    }

    public void G(View view, float[] fArr) {
        float[] fArr2 = (float[]) this.c;
        Object parent = view.getParent();
        if (parent instanceof View) {
            G((View) parent, fArr);
            float f2 = -view.getScrollX();
            float f3 = -view.getScrollY();
            hmk.d(fArr2);
            hmk.f(f2, f3, fArr2);
            o41.Q(fArr, fArr2);
            float left = view.getLeft();
            float top = view.getTop();
            hmk.d(fArr2);
            hmk.f(left, top, fArr2);
            o41.Q(fArr, fArr2);
        } else {
            int[] iArr = (int[]) this.d;
            view.getLocationInWindow(iArr);
            float f4 = -view.getScrollX();
            float f5 = -view.getScrollY();
            hmk.d(fArr2);
            hmk.f(f4, f5, fArr2);
            o41.Q(fArr, fArr2);
            float f6 = iArr[0];
            float f7 = iArr[1];
            hmk.d(fArr2);
            hmk.f(f6, f7, fArr2);
            o41.Q(fArr, fArr2);
        }
        Matrix matrix = view.getMatrix();
        if (matrix.isIdentity()) {
            return;
        }
        al6.S0(matrix, fArr2);
        o41.Q(fArr, fArr2);
    }

    @Override // defpackage.bnv
    public egh a(ceh cehVar) {
        Object objPutIfAbsent;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.d;
        Class clsE = vbh.E(cehVar);
        Object kt3Var = concurrentHashMap.get(clsE);
        if (kt3Var == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(clsE, (kt3Var = new kt3((egh) ((Function1) this.c).invoke(cehVar))))) != null) {
            kt3Var = objPutIfAbsent;
        }
        return ((kt3) kt3Var).a;
    }

    @Override // defpackage.sv3
    public void b(View view, float[] fArr) {
        hmk.d(fArr);
        G(view, fArr);
    }

    @Override // defpackage.iw3
    public void d(wv3 wv3Var, lbt lbtVar) {
        ((tl8) this.d).b.execute(new h1(this, (iw3) this.c, lbtVar, (byte) 10));
    }

    public qi9 f() {
        pl1 pl1VarA = xfg.a(91);
        p28 p28Var = (p28) this.c;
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
        pl1VarA.g(FlyoverFragment.class, (dz7) this.d);
        return new qi9(pl1VarA.d(true));
    }

    public cpy g(n3l n3lVar) {
        fgr fgrVar = (fgr) this.d;
        if (n3lVar.a < 0.0d) {
            n3lVar = null;
        }
        if (n3lVar == null) {
            n3lVar = new n3l(0.0d);
        }
        return fgrVar.a(n3lVar, true, dgr.a);
    }

    public InputMethodManager i() {
        return (InputMethodManager) ((xvh) this.d).getValue();
    }

    public String j() {
        return d6e.B("HealthData#", (String) this.c, "#androidx.health.ACTION_BIND_HEALTH_DATA_SERVICE");
    }

    public v71 k(int i, int i2) {
        eny enyVar = (eny) this.d;
        if (enyVar != null) {
            return enyVar.j(i, i2);
        }
        return null;
    }

    public boolean l() {
        eny enyVar = (eny) this.d;
        return (enyVar == null || enyVar.a.f == 3 || !enyVar.e()) ? false : true;
    }

    @Override // defpackage.qcg
    public void m(rcg rcgVar, eua euaVar) {
        Object obj = rcgVar.b;
        String str = obj instanceof String ? (String) obj : null;
        if (str != null) {
            ((Function1) this.c).invoke(str);
        }
    }

    public eny n() {
        return (eny) this.d;
    }

    @Override // defpackage.qcg
    public void o(rcg rcgVar, rox roxVar) {
        Object obj = rcgVar.b;
        String str = obj instanceof String ? (String) obj : null;
        if (str != null) {
            ((Function1) this.d).invoke(str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x006a  */
    /* JADX WARN: Code duplicated, block: B:22:0x0076  */
    @Override // defpackage.t5e
    public void onFailure(Throwable th) {
        bz3 bz3Var;
        ScheduledExecutorService scheduledExecutorServiceD;
        cqv cqvVar;
        gqv gqvVar = null;
        switch (this.b) {
            case 11:
                boolean z = th instanceof DeferrableSurface$SurfaceClosedException;
                bz3 bz3Var2 = (bz3) this.d;
                if (z) {
                    bt8 bt8Var = ((DeferrableSurface$SurfaceClosedException) th).b;
                    for (gqv gqvVar2 : bz3Var2.b.q()) {
                        if (gqvVar2.b().contains(bt8Var)) {
                            gqvVar = gqvVar2;
                            if (gqvVar != null) {
                                bz3Var = (bz3) this.d;
                                scheduledExecutorServiceD = doj.D();
                                cqvVar = gqvVar.f;
                                if (cqvVar != null) {
                                    bz3Var.u("Posting surface closed", new Throwable());
                                    ((dif) scheduledExecutorServiceD).execute(new s41(cqvVar, gqvVar, (byte) 19));
                                }
                            }
                            break;
                        }
                    }
                    if (gqvVar != null) {
                        bz3Var = (bz3) this.d;
                        scheduledExecutorServiceD = doj.D();
                        cqvVar = gqvVar.f;
                        if (cqvVar != null) {
                            bz3Var.u("Posting surface closed", new Throwable());
                            ((dif) scheduledExecutorServiceD).execute(new s41(cqvVar, gqvVar, (byte) 19));
                        }
                    }
                } else if (th instanceof CancellationException) {
                    bz3Var2.u("Unable to configure camera cancelled", null);
                } else {
                    xy3 xy3Var = bz3Var2.f;
                    xy3 xy3Var2 = xy3.OPENED;
                    if (xy3Var == xy3Var2) {
                        ((bz3) this.d).F(xy3Var2, new zq2(th, 4), true);
                    }
                    chj.G("Camera2CameraImpl", "Unable to configure camera " + ((bz3) this.d), th);
                    bz3 bz3Var3 = (bz3) this.d;
                    if (bz3Var3.n == ((o84) this.c)) {
                        bz3Var3.D();
                    }
                }
                break;
            default:
                egj.R();
                ubr ubrVar = (ubr) this.c;
                sb60 sb60Var = (sb60) this.d;
                if (ubrVar == ((ubr) sb60Var.c)) {
                    chj.c0("CaptureNode", "request aborted, id=" + ((ubr) sb60Var.c).a);
                    phm phmVar = (phm) sb60Var.h;
                    if (phmVar != null) {
                        phmVar.d = null;
                    }
                    sb60Var.c = null;
                }
                break;
        }
    }

    @Override // defpackage.t5e
    public void onSuccess(Object obj) {
        switch (this.b) {
            case 11:
                if (((bz3) this.d).u.b() == 2 && ((bz3) this.d).f == xy3.OPENED) {
                    ((bz3) this.d).E(xy3.CONFIGURED);
                    break;
                }
                break;
            default:
                break;
        }
    }

    public boolean p(Object obj, dgh dghVar) {
        dghVar.getClass();
        c6d c6dVar = (c6d) this.d;
        return ((((Number) ((nfh) this.c).get(obj)).intValue() >>> c6dVar.a) & ((1 << c6dVar.b) - 1)) == c6dVar.c;
    }

    public zd5 q(long j) {
        byte b = 4;
        return new zd5(new bfw(new rew(new ve((z340) this.c, b), (byte) 1), new mqe(new jc8(j, (byte) 15), b), (byte) 0), new au6(new bz0((Object) this, j, (byte) 6), (byte) 10), (byte) 2);
    }

    public Object r(yk6 yk6Var) {
        d74 d74Var = new d74(1, ozg.b(yk6Var));
        d74Var.q();
        Locale locale = Locale.getDefault();
        locale.getClass();
        els elsVar = new els();
        elsVar.b = new TextToSpeech((Context) this.c, new nc2(elsVar, locale, this, d74Var));
        Object objO = d74Var.o();
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        return objO;
    }

    @Override // defpackage.iyo
    public Object s(u7f u7fVar, Object obj) {
        ((kg6) obj).getClass();
        return null;
    }

    @Override // defpackage.p61
    public void t(Object obj) {
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 20:
                ((FullscreenActivity) obj).d = f();
                break;
            case 21:
                RecordingReviewEditBottomSheet recordingReviewEditBottomSheet = (RecordingReviewEditBottomSheet) obj;
                pl1 pl1VarA = xfg.a(9);
                w18 w18Var = (w18) obj2;
                pl1VarA.g(g5q.class, w18Var.s);
                pl1VarA.g(ihs.class, w18Var.v);
                pl1VarA.g(iet.class, w18Var.w);
                pl1VarA.g(mgt.class, w18Var.x);
                pl1VarA.g(art.class, w18Var.y);
                pl1VarA.g(net.class, w18Var.A);
                pl1VarA.g(xcp.class, w18Var.B);
                pl1VarA.g(b9y.class, w18Var.H);
                pl1VarA.g(dfs.class, w18Var.V);
                recordingReviewEditBottomSheet.r = new el20(pl1VarA.d(true));
                recordingReviewEditBottomSheet.s = (r18) ((dor) this.d).get();
                break;
            case 22:
                pl1 pl1VarA2 = xfg.a(20);
                y08 y08Var = (y08) obj2;
                pl1VarA2.g(g5q.class, y08Var.F);
                pl1VarA2.g(ihs.class, y08Var.I);
                pl1VarA2.g(iet.class, y08Var.J);
                pl1VarA2.g(mgt.class, y08Var.K);
                pl1VarA2.g(art.class, y08Var.L);
                pl1VarA2.g(net.class, y08Var.N);
                pl1VarA2.g(xcp.class, y08Var.O);
                pl1VarA2.g(b9y.class, y08Var.U);
                pl1VarA2.g(gyi.class, y08Var.Y);
                pl1VarA2.g(g0k.class, y08Var.i1);
                pl1VarA2.g(f7k.class, y08Var.B1);
                pl1VarA2.g(zum.class, y08Var.C1);
                pl1VarA2.g(lg4.class, y08Var.X1);
                pl1VarA2.g(s7f.class, y08Var.a2);
                pl1VarA2.g(gxj.class, y08Var.f2);
                pl1VarA2.g(aum.class, y08Var.J2);
                pl1VarA2.g(blv.class, y08Var.L2);
                pl1VarA2.g(vjv.class, y08Var.M2);
                pl1VarA2.g(nz5.class, y08Var.N2);
                pl1VarA2.g(ac10.class, (yx7) this.d);
                ((UnitsFragment) obj).b = new el20(pl1VarA2.d(true));
                break;
            default:
                pl1 pl1VarA3 = xfg.a(11);
                z28 z28Var = (z28) this.d;
                pl1VarA3.g(g5q.class, z28Var.C);
                pl1VarA3.g(ihs.class, z28Var.F);
                pl1VarA3.g(iet.class, z28Var.G);
                pl1VarA3.g(mgt.class, z28Var.H);
                pl1VarA3.g(art.class, z28Var.I);
                pl1VarA3.g(net.class, z28Var.K);
                pl1VarA3.g(xcp.class, z28Var.L);
                pl1VarA3.g(b9y.class, z28Var.R);
                pl1VarA3.g(gw4.class, z28Var.T);
                pl1VarA3.g(b020.class, z28Var.Z);
                pl1VarA3.g(bw4.class, z28Var.G1);
                ((CollaboratorsDrawerFragment) obj).r = new el20(pl1VarA3.d(true));
                break;
        }
    }

    public String toString() {
        switch (this.b) {
            case 12:
                return "CameraViewportState(targetCamera=" + ((CameraOptions) this.c) + CoreConstants.RIGHT_PARENTHESIS_CHAR;
            default:
                return super.toString();
        }
    }

    @Override // defpackage.iw3
    public void u(wv3 wv3Var, Throwable th) {
        ((tl8) this.d).b.execute(new h1(this, (iw3) this.c, th));
    }

    public void v(long j, sdi sdiVar, Function0 function0) {
        sdiVar.getClass();
        int i = zza.a[sdiVar.getRel().ordinal()];
        if (i == 1) {
            c06.b((c06) this.c, j, null, 6);
        } else if (i != 2) {
            function0.invoke();
        } else {
            ((c06) this.d).a(j, null, wdi.Unblock);
        }
    }

    public void w(Context context, Uri uri) {
        Intent intent = (Intent) this.c;
        intent.setData(uri);
        context.startActivity(intent, (Bundle) this.d);
    }

    public void x(t76 t76Var, float f2) {
        boolean z = t76Var.b;
        String str = "top";
        if (z) {
            if (!z) {
                Log.e("CCL", "horizontalAnchorIndexToAnchorName: Unknown horizontal index");
            } else {
                str = "bottom";
            }
        }
        ks3 ks3Var = new ks3(new char[0]);
        ks3Var.p(ss3.p(t76Var.a.toString()));
        ks3Var.p(ss3.p(str));
        ks3Var.p(new os3(f2));
        ks3Var.p(new os3(0.0f));
        ((qs3) this.c).E((String) this.d, ks3Var);
    }

    public void z(AttributeSet attributeSet, int i) {
        AbsSeekBar absSeekBar = (AbsSeekBar) this.c;
        c9j c9jVarQ = c9j.q(absSeekBar.getContext(), attributeSet, e, i);
        Drawable drawableO = c9jVarQ.o(0);
        if (drawableO != null) {
            if (drawableO instanceof AnimationDrawable) {
                AnimationDrawable animationDrawable = (AnimationDrawable) drawableO;
                int numberOfFrames = animationDrawable.getNumberOfFrames();
                AnimationDrawable animationDrawable2 = new AnimationDrawable();
                animationDrawable2.setOneShot(animationDrawable.isOneShot());
                for (int i2 = 0; i2 < numberOfFrames; i2++) {
                    Drawable drawableE = E(animationDrawable.getFrame(i2), true);
                    drawableE.setLevel(10000);
                    animationDrawable2.addFrame(drawableE, animationDrawable.getDuration(i2));
                }
                animationDrawable2.setLevel(10000);
                drawableO = animationDrawable2;
            }
            absSeekBar.setIndeterminateDrawable(drawableO);
        }
        Drawable drawableO2 = c9jVarQ.o(1);
        if (drawableO2 != null) {
            absSeekBar.setProgressDrawable(E(drawableO2, false));
        }
        c9jVarQ.u();
    }

    @Override // defpackage.qcg
    public void onCancel() {
    }

    public /* synthetic */ lng(Object obj, Object obj2, boolean z, byte b) {
        this.b = b;
        this.d = obj;
        this.c = obj2;
    }

    public lng(z340 z340Var, v1k v1kVar) {
        this.b = (byte) 25;
        v1kVar.getClass();
        this.c = z340Var;
        this.d = v1kVar;
    }

    public lng(hm2 hm2Var, qx4 qx4Var) {
        this.b = (byte) 26;
        hm2Var.getClass();
        qx4Var.getClass();
        this.c = hm2Var;
        this.d = qx4Var;
    }

    public lng(ofy ofyVar, ecf ecfVar) {
        this.b = (byte) 8;
        ofyVar.getClass();
        this.c = ofyVar;
        this.d = ecfVar;
    }

    public lng(tfj tfjVar, Context context) {
        this.b = (byte) 7;
        tfjVar.getClass();
        this.c = context;
        this.d = tfjVar;
    }

    public lng(u8h u8hVar, xp30 xp30Var) {
        this.b = (byte) 14;
        u8hVar.getClass();
        this.c = u8hVar;
        this.d = xp30Var;
    }

    public lng(phm phmVar, fgr fgrVar) {
        this.b = (byte) 27;
        fgrVar.getClass();
        this.c = phmVar;
        this.d = fgrVar;
    }

    public lng(n030 n030Var, Context context) {
        this.b = (byte) 3;
        context.getClass();
        this.c = context;
        this.d = n030Var;
    }

    public /* synthetic */ lng(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    public lng(AbsSeekBar absSeekBar) {
        this.b = (byte) 1;
        this.c = absSeekBar;
    }

    public lng(View view) {
        this.b = (byte) 0;
        this.c = view;
        this.d = myh.a(f2i.NONE, new s7c(this, (byte) 29));
    }

    public lng(qs3 qs3Var, int i) {
        this.b = (byte) 17;
        this.c = qs3Var;
        String str = "top";
        if (i != 0) {
            if (i != 1) {
                Log.e("CCL", "horizontalAnchorIndexToAnchorName: Unknown horizontal index");
            } else {
                str = "bottom";
            }
        }
        this.d = str;
    }

    public lng(elv elvVar, hz0 hz0Var) {
        this.b = (byte) 6;
        hz0Var.getClass();
        this.c = elvVar;
        this.d = hz0Var;
    }

    public lng(Function1 function1) {
        this.b = (byte) 15;
        this.c = function1;
        this.d = new ConcurrentHashMap();
    }

    public lng(CameraOptions cameraOptions, Function1 function1) {
        this.b = (byte) 12;
        cameraOptions.getClass();
        this.c = cameraOptions;
        this.d = function1;
    }

    public lng(float[] fArr) {
        this.b = (byte) 10;
        this.c = fArr;
        this.d = new int[2];
    }

    public lng(p28 p28Var) {
        this.b = (byte) 20;
        this.c = p28Var;
        this.d = new dz7(p28Var, this, (byte) 1);
    }

    public lng(p28 p28Var, y08 y08Var) {
        this.b = (byte) 22;
        this.c = y08Var;
        this.d = new yx7(p28Var, (byte) 6);
    }

    public lng(p28 p28Var, w18 w18Var) {
        this.b = (byte) 21;
        this.c = w18Var;
        this.d = gdw.a(new dz7(p28Var, w18Var, (byte) 6));
    }
}
