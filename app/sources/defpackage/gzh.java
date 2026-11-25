package defpackage;

import android.content.res.Resources;
import android.os.Bundle;
import android.os.HandlerThread;
import com.airbnb.lottie.LottieAnimationView;
import com.qazaqtour.qazaqtour.ui.contentlist.components.alertdialog.ListActionModalDialogFragment;
import com.qazaqtour.qazaqtour.ui.list.bottomsheet.ListItemIncompatiblePrivacyLevelDialog;
import com.qazaqtour.qazaqtour.ui.map.MapDownloadIndicatorView;
import com.qazaqtour.qazaqtour.ui.map.util.MapDisplayFragment;
import com.qazaqtour.qazaqtour.ui.navigator.listselection.ListSelectionFragment;
import com.qazaqtour.qazaqtour.ui.record.liveshare.LiveShareSettingsFragment;
import com.qazaqtour.model.rpc.response.MapCollectionResponse;
import com.qazaqtour.model.rpc.response.TrailIdCollectionResponse;
import com.qazaqtour.navigator.liveshare.ui.LiveShareExpiringLinkDialog;
import com.qazaqtour.navigator.liveshare.ui.LiveShareExtendEndTimeDialog;
import com.qazaqtour.navigator.liveshare.ui.LiveShareIntroScreen;
import com.mapbox.geojson.Feature;
import com.mapbox.geojson.FeatureCollection;
import com.mapbox.geojson.LineString;
import com.mapbox.maps.CameraOptions;
import com.mapbox.maps.MapView;
import io.ktor.server.routing.Routing;
import io.ktor.server.routing.RoutingBuilderKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gzh implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ gzh(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    /* JADX WARN: Code duplicated, block: B:109:0x0303  */
    /* JADX WARN: Code duplicated, block: B:27:0x0097  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        s0i s0iVar;
        Feature featureP;
        LineString lineStringDecodeToLineString;
        byte b = this.b;
        byte b2 = 9;
        s0i s0iVar2 = null;
        boolean z = false;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                return new ik((hzh) obj2, (byte) 12);
            case 1:
                q0i q0iVar = (q0i) obj2;
                return q0iVar.V1(((Integer) obj).intValue(), q0iVar.f);
            case 2:
                e1i e1iVar = (e1i) obj2;
                j3h j3hVar = e1iVar.r;
                go8 go8Var = e1iVar.a;
                boolean z2 = e1iVar.k;
                float f = -((Float) obj).floatValue();
                if ((f >= 0.0f || e1iVar.d()) && (f <= 0.0f || e1iVar.c())) {
                    if (Math.abs(e1iVar.h) > 0.5f) {
                        jmg.c("entered drag with non-zero pending scroll");
                    }
                    e1iVar.d = true;
                    float f2 = e1iVar.h + f;
                    e1iVar.h = f2;
                    if (Math.abs(f2) > 0.5f) {
                        float f3 = e1iVar.h;
                        int iRound = Math.round(f3);
                        s0i s0iVarE = ((s0i) ((nqw) e1iVar.f).getValue()).e(iRound, !e1iVar.b);
                        if (s0iVarE == null || (s0iVar = e1iVar.c) == null) {
                            s0iVar2 = s0iVarE;
                        } else {
                            s0i s0iVarE2 = s0iVar.e(iRound, true);
                            if (s0iVarE2 != null) {
                                e1iVar.c = s0iVarE2;
                                s0iVar2 = s0iVarE;
                            }
                        }
                        if (s0iVar2 != null) {
                            e1iVar.g(s0iVar2, e1iVar.b, true);
                            e1iVar.w.setValue(Unit.a);
                            float f4 = f3 - e1iVar.h;
                            if (z2) {
                                go8Var.c(j3hVar, f4, s0iVar2);
                            }
                        } else {
                            bvh bvhVar = e1iVar.l;
                            if (bvhVar != null) {
                                bvhVar.l();
                            }
                            float f5 = f3 - e1iVar.h;
                            s0i s0iVarH = e1iVar.h();
                            if (z2) {
                                go8Var.c(j3hVar, f5, s0iVarH);
                            }
                        }
                    }
                    if (Math.abs(e1iVar.h) > 0.5f) {
                        f -= e1iVar.h;
                        e1iVar.h = 0.0f;
                    }
                } else {
                    f = 0.0f;
                }
                return Float.valueOf(-f);
            case 3:
                iju ijuVar = (iju) obj2;
                return Boolean.valueOf(ijuVar != null ? ijuVar.d(obj) : true);
            case 4:
                o3i o3iVar = (o3i) obj2;
                Routing routing = (Routing) obj;
                RoutingBuilderKt.get(routing, "style/{styleName}", new l3i(o3iVar, null));
                RoutingBuilderKt.get(routing, "{layer}/{z}/{x}/{y}/{scale}.png", new m3i(o3iVar, null));
                return Unit.a;
            case 5:
                wje wjeVar = (wje) obj2;
                List<b40> maps = ((MapCollectionResponse) obj).getMaps();
                maps.getClass();
                List<b40> list = maps;
                ArrayList arrayList = new ArrayList(jz4.q(10, list));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((b40) it.next()).getTracks());
                }
                ArrayList arrayListR = jz4.r(arrayList);
                ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayListR));
                Iterator it2 = arrayListR.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((abz) it2.next()).getLineTimedSegments());
                }
                ArrayList<lci> arrayListR2 = jz4.r(arrayList2);
                ArrayList arrayList3 = new ArrayList();
                for (lci lciVar : arrayListR2) {
                    vtq polyline = lciVar.getPolyline();
                    if (mbj.h0(polyline != null ? polyline.getPointsData() : null)) {
                        vtq polyline2 = lciVar.getPolyline();
                        if (polyline2 == null || (lineStringDecodeToLineString = iuq.decodeToLineString(polyline2)) == null) {
                            featureP = null;
                        } else {
                            featureP = s7j.P(lineStringDecodeToLineString);
                        }
                    } else {
                        List<lbz> trackPointLocationList = lciVar.getTrackPointLocationList();
                        trackPointLocationList.getClass();
                        LineString lineString = mbz.toLineString(trackPointLocationList);
                        if (lineString != null) {
                            featureP = s7j.P(lineString);
                        } else {
                            featureP = null;
                        }
                    }
                    if (featureP != null) {
                        arrayList3.add(featureP);
                    }
                }
                FeatureCollection featureCollectionFromFeatures = FeatureCollection.fromFeatures(new ArrayList(CollectionsKt.M0(arrayList3)));
                featureCollectionFromFeatures.getClass();
                HandlerThread handlerThread = wje.j;
                wjeVar.g(featureCollectionFromFeatures, "");
                return Unit.a;
            case 6:
                return ((n54) obj2).m;
            case 7:
                ((gj9) obj).getClass();
                return new ik((fbi) obj2, (byte) 15);
            case 8:
                ListActionModalDialogFragment listActionModalDialogFragment = (ListActionModalDialogFragment) obj;
                listActionModalDialogFragment.getClass();
                listActionModalDialogFragment.s = (bp5) obj2;
                return Unit.a;
            case 9:
                ListItemIncompatiblePrivacyLevelDialog listItemIncompatiblePrivacyLevelDialog = (ListItemIncompatiblePrivacyLevelDialog) obj;
                listItemIncompatiblePrivacyLevelDialog.getClass();
                listItemIncompatiblePrivacyLevelDialog.s = (sfs) obj2;
                return Unit.a;
            case 10:
                yki ykiVar = (yki) obj;
                ykiVar.getClass();
                ((tki) obj2).D6(ykiVar);
                return Unit.a;
            case 11:
                ListSelectionFragment listSelectionFragment = (ListSelectionFragment) obj2;
                j5o j5oVar = (j5o) obj;
                j5oVar.getClass();
                ngv ngvVar = j5oVar.b;
                long j = j5oVar.a;
                Resources resources = listSelectionFragment.getResources();
                resources.getClass();
                Pair pairM = hvo.M(ngvVar, j, resources);
                Bundle arguments = listSelectionFragment.getArguments();
                hvo.F(j5oVar.c, listSelectionFragment, (String) pairM.b, (qzi) pairM.c, arguments != null ? arguments.getBoolean("arg:log_activation_analytics") : false);
                return Unit.a;
            case 12:
                List list2 = (List) obj;
                mgl mglVar = ((eni) obj2).h;
                Object objD = mglVar.d();
                if (objD != null) {
                    list2.getClass();
                    mglVar.k(new ini(list2));
                }
                return Unit.a;
            case 13:
                fy10 fy10Var = (fy10) obj2;
                ws10 ws10Var = (ws10) obj;
                ws10Var.getClass();
                return Boolean.valueOf(fy10Var.getUserId() == ws10Var.p() || fy10Var.getOwnerId() == ws10Var.p());
            case 14:
                h220 h220Var = (h220) obj;
                h220Var.getClass();
                return new d220(h220Var, ((TrailIdCollectionResponse) obj2).getPageInfo());
            case 15:
                LiveShareExpiringLinkDialog liveShareExpiringLinkDialog = (LiveShareExpiringLinkDialog) obj;
                liveShareExpiringLinkDialog.getClass();
                liveShareExpiringLinkDialog.s = (n7m) obj2;
                return Unit.a;
            case 16:
                LiveShareExtendEndTimeDialog liveShareExtendEndTimeDialog = (LiveShareExtendEndTimeDialog) obj;
                liveShareExtendEndTimeDialog.getClass();
                liveShareExtendEndTimeDialog.t = (eej) obj2;
                return Unit.a;
            case 17:
                LiveShareIntroScreen liveShareIntroScreen = (LiveShareIntroScreen) obj;
                liveShareIntroScreen.getClass();
                liveShareIntroScreen.t = (eej) obj2;
                return Unit.a;
            case 18:
                LiveShareSettingsFragment liveShareSettingsFragment = (LiveShareSettingsFragment) obj2;
                liveShareSettingsFragment.T().B6(wvi.b);
                liveShareSettingsFragment.T().B6(cwi.b);
                return Unit.a;
            case 19:
                Throwable th = (Throwable) obj;
                th.getClass();
                ((wwi) obj2).A(th);
                return Unit.a;
            case 20:
                ((daj) obj2).m.g(caj.None);
                return Unit.a;
            case 21:
                qaj qajVar = (qaj) obj2;
                k9j k9jVar = (k9j) obj;
                k9jVar.getClass();
                nbj nbjVar = qajVar.s;
                nbjVar.getClass();
                nbjVar.h = k9jVar;
                nbjVar.i = qajVar.m.c;
                return Unit.a;
            case 22:
                inj injVar = (inj) obj2;
                ufy ufyVar = (ufy) obj;
                ufyVar.getClass();
                sfy sfyVarT = zti.T(ufyVar, rwu.c, injVar.d.d(), null, null, null, 124);
                injVar.l = sfyVarT;
                return sfyVarT;
            case 23:
                ((Integer) obj).getClass();
                ((xrj) obj2).r();
                return Unit.a;
            case 24:
                nsy nsyVar = (nsy) obj;
                nsyVar.getClass();
                ((bsj) obj2).t.d(nsyVar.a, nsyVar.b, nsyVar.c);
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                rek rekVar = (rek) obj;
                rekVar.getClass();
                rekVar.a.mo44trySendJP2dKIU(new mng((CameraOptions) obj2, b2));
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                rek rekVar2 = (rek) obj;
                rekVar2.getClass();
                CameraOptions.Builder builder = new CameraOptions.Builder();
                builder.zoom(Double.valueOf(10.0d));
                builder.center(tsi.R((vie) obj2));
                Unit unit = Unit.a;
                CameraOptions cameraOptionsBuild = builder.build();
                cameraOptionsBuild.getClass();
                rekVar2.a.mo44trySendJP2dKIU(new mng(cameraOptionsBuild, b2));
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return MapDisplayFragment.Content$lambda$2$0$0((MapDisplayFragment) obj2, (MapView) obj);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                o9d o9dVar = (o9d) obj;
                o9dVar.getClass();
                return Boolean.valueOf(o9dVar.getClass().equals(((o9d) obj2).getClass()));
            default:
                lyj lyjVar = (lyj) obj2;
                oyj oyjVar = (oyj) obj;
                if (oyjVar == null) {
                    return Unit.a;
                }
                lyjVar.h++;
                kyj kyjVar = (kyj) lyjVar.c.d();
                kyj kyjVarA = oyjVar.a(false);
                uos uosVar = tos.a;
                List listJ = iz4.j(uosVar.b(iyj.class), uosVar.b(fyj.class));
                if (kyjVar != null && listJ.contains(uosVar.b(kyjVar.getClass())) && listJ.contains(uosVar.b(kyjVarA.getClass()))) {
                    z = true;
                }
                if (lyjVar.h >= 3 && !z && kyjVar != null && ((Boolean) kyjVar.b.getValue()).booleanValue()) {
                    MapDownloadIndicatorView mapDownloadIndicatorView = lyjVar.i;
                    int i = MapDownloadIndicatorView.n;
                    LottieAnimationView lottieAnimationViewE = mapDownloadIndicatorView.e(kyjVar);
                    if (lottieAnimationViewE == null || !lottieAnimationViewE.i.j() || ((Boolean) kyjVarA.c.getValue()).booleanValue()) {
                        lyjVar.b.k(kyjVarA);
                    }
                } else {
                    lyjVar.b.k(kyjVarA);
                }
                return Unit.a;
        }
    }
}
