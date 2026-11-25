package defpackage;

import android.app.Activity;
import android.graphics.Rect;
import com.qazaqtour.qazaqtour.apiclient.IQazaqTourMapCreationService;
import com.qazaqtour.invalid.localmunity.service.privacy.a;
import com.qazaqtour.qazaqtour.ui.map.mapviewcontrols.bottomsheet.mapoptions.MapOptionsArgs;
import com.qazaqtour.qazaqtour.ui.map.mapviewcontrols.bottomsheet.mapoptions.MapOptionsConfirmationDialogFragment;
import com.qazaqtour.qazaqtour.ui.navigator.NavigatorComposeFragment;
import com.qazaqtour.qazaqtour.ui.sharing.MapShareFragment;
import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;
import com.qazaqtour.model.rpc.response.BaseResponse;
import com.qazaqtour.model.rpc.response.TileCacheAreaCollectionResponse;
import com.qazaqtour.model.rpc.response.WaypointCollectionResponse;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class v5k implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ v5k(hfl hflVar, qgl qglVar, lfv lfvVar) {
        this.b = (byte) 19;
        this.c = qglVar;
        this.d = lfvVar;
    }

    /* JADX WARN: Code duplicated, block: B:327:0x0202 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x01f8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x01fa A[LOOP:1: B:62:0x01c6->B:72:0x01fa, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v4, types: [kvk] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ihn ihnVar;
        kuj kujVar;
        double lat;
        double lng;
        jsy jsyVar;
        zis zisVar;
        np10 np10VarL;
        String str;
        enl enlVarC;
        byte b = this.b;
        byte b2 = 7;
        byte b3 = 8;
        byte b4 = 2;
        byte b5 = 3;
        byte b6 = 12;
        byte b7 = 0;
        byte b8 = 1;
        ?? kvkVar = 0;
        yi10Var = null;
        yi10 yi10Var = null;
        kvkVar = 0;
        kvkVar = 0;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                ofu ofuVar = (ofu) obj;
                ofuVar.getClass();
                ((w5k) obj3).b.D(ofuVar, (ArrayList) obj2);
                return Unit.a;
            case 1:
                MapOptionsConfirmationDialogFragment mapOptionsConfirmationDialogFragment = (MapOptionsConfirmationDialogFragment) obj;
                mapOptionsConfirmationDialogFragment.getClass();
                mapOptionsConfirmationDialogFragment.s = new v5k((x2k) obj3, mapOptionsConfirmationDialogFragment, b4);
                mapOptionsConfirmationDialogFragment.t = new v5k((y2k) obj2, mapOptionsConfirmationDialogFragment, b5);
                return Unit.a;
            case 2:
                MapOptionsConfirmationDialogFragment.Parameters parameters = (MapOptionsConfirmationDialogFragment.Parameters) obj;
                parameters.getClass();
                ((x2k) obj3).invoke(parameters);
                ((MapOptionsConfirmationDialogFragment) obj2).V(false, false);
                return Unit.a;
            case 3:
                MapOptionsConfirmationDialogFragment.Parameters parameters2 = (MapOptionsConfirmationDialogFragment.Parameters) obj;
                parameters2.getClass();
                ((y2k) obj3).invoke(parameters2);
                ((MapOptionsConfirmationDialogFragment) obj2).V(false, false);
                return Unit.a;
            case 4:
                g8k g8kVar = (g8k) obj3;
                ihn ihnVar2 = (ihn) obj2;
                lvw lvwVar = (lvw) obj;
                lvwVar.getClass();
                kvw kvwVar = lvwVar.d;
                h8k.e.getClass();
                String str2 = e3o.k;
                tfj.i(kvwVar, "NoFile-MapPhotoSyncTask", "performSyncObservable", null, 12);
                g8kVar.v();
                g8kVar.q.clear();
                g8kVar.m.c();
                qoi qoiVar = new qoi(g8kVar, lvwVar, (byte) 5);
                byte b9 = 0;
                vnh vnhVar = new vnh(new sni(), new e8k(g8kVar, lvwVar, ihnVar2, b9), new f8k(g8kVar, lvwVar, ihnVar2, b9));
                try {
                    ihn ihnVar3 = new ihn(vnhVar);
                    vnhVar.c(ihnVar3);
                    try {
                        qoiVar.f(ihnVar3);
                        break;
                    } catch (Throwable th) {
                        hvo.K(th);
                        ihnVar3.b(th);
                        break;
                    }
                    return Unit.a;
                } catch (NullPointerException e) {
                    throw e;
                } catch (Throwable th2) {
                    hvo.K(th2);
                    eo1.E(th2);
                    NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
                    nullPointerException.initCause(th2);
                    throw nullPointerException;
                }
            case 5:
                j8k j8kVar = (j8k) obj3;
                ihn ihnVar4 = (ihn) obj2;
                lvw lvwVar2 = (lvw) obj;
                lvwVar2.getClass();
                kvw kvwVar2 = lvwVar2.d;
                k8k.f.getClass();
                String str3 = ss4.o;
                tfj.i(kvwVar2, "NoFile-MapPhotoUpdateSyncTask", "performSyncObservable", null, 12);
                j8kVar.v();
                j8kVar.p = new HashMap();
                qoi qoiVar2 = new qoi(j8kVar, lvwVar2, b2);
                byte b10 = 1;
                vnh vnhVar2 = new vnh(new sni(), new e8k(j8kVar, lvwVar2, ihnVar4, b10), new f8k(j8kVar, lvwVar2, ihnVar4, b10));
                try {
                    ihn ihnVar5 = new ihn(vnhVar2);
                    vnhVar2.c(ihnVar5);
                    try {
                        qoiVar2.f(ihnVar5);
                        break;
                    } catch (Throwable th3) {
                        hvo.K(th3);
                        ihnVar5.b(th3);
                        break;
                    }
                    return Unit.a;
                } catch (NullPointerException e2) {
                    throw e2;
                } catch (Throwable th4) {
                    hvo.K(th4);
                    eo1.E(th4);
                    NullPointerException nullPointerException2 = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
                    nullPointerException2.initCause(th4);
                    throw nullPointerException2;
                }
            case 6:
                MapShareFragment mapShareFragment = (MapShareFragment) obj2;
                if (((r6r) obj3).c.isShareable()) {
                    mapShareFragment.o0();
                }
                return Unit.a;
            case 7:
                MapShareFragment mapShareFragment2 = (MapShareFragment) obj3;
                ln1.f0(vbh.B(mapShareFragment2.getLifecycle()), null, null, new ewj(mapShareFragment2, (a) obj2, kvkVar, HttpConstants.CR), 3);
                return Unit.a;
            case 8:
                ock ockVar = (ock) obj3;
                ihn ihnVar6 = (ihn) obj2;
                lvw lvwVar3 = (lvw) obj;
                kuj kujVar2 = ockVar.r;
                v78 v78Var = ockVar.n;
                try {
                    lvwVar3.getClass();
                    kvw kvwVar3 = lvwVar3.d;
                    String str4 = pck.a;
                    tfj.i(kvwVar3, str4, "syncWaypointsDeviceToServer", null, 12);
                    hvp hvpVar = new hvp(str4, "syncWaypointsDeviceToServer");
                    try {
                        ArrayList arrayListC = v78Var.C();
                        lvwVar3.g(Integer.valueOf(arrayListC.size()), "map_waypoints_to_update");
                        hvpVar.e(String.format("%d waypoints to update", Integer.valueOf(arrayListC.size())));
                        Iterator it = arrayListC.iterator();
                        while (true) {
                            boolean zHasNext = it.hasNext();
                            syx syxVar = syx.a;
                            if (!zHasNext) {
                                kuj kujVar3 = kujVar2;
                                hvp hvpVar2 = hvpVar;
                                ihnVar = ihnVar6;
                                ArrayList<zq20> arrayListB = v78Var.B();
                                lvwVar3.g(Integer.valueOf(arrayListB.size()), "map_waypoints_to_delete");
                                hvpVar2.e(String.format("%d waypoints to delete", Integer.valueOf(arrayListB.size())));
                                for (zq20 zq20Var : arrayListB) {
                                    qgn<BaseResponse> qgnVarDeleteWaypoint = ((luj) kujVar3).a.deleteWaypoint(v78Var.s(zq20Var.getMapLocalId(), false).getRemoteId(), zq20Var.getRemoteId(), syxVar);
                                    qgnVarDeleteWaypoint.getClass();
                                    jq6.o0(qgnVarDeleteWaypoint, szr.w(pck.a));
                                }
                                hvpVar2.e("Local cleanup complete");
                                hvpVar2.a();
                                ihnVar.a();
                                return Unit.a;
                            }
                            zq20 zq20Var2 = (zq20) it.next();
                            b40 b40VarS = v78Var.s(zq20Var2.getMapLocalId(), false);
                            if (zq20Var2.isValidRemoteId()) {
                                try {
                                    if (zq20Var2.getLocation() != null) {
                                        qgn<WaypointCollectionResponse> qgnVarUpdateWaypoint = ((luj) kujVar2).a.updateWaypoint(b40VarS.getRemoteId(), zq20Var2.getRemoteId(), zq20Var2.getName(), zq20Var2.getDescription(), zq20Var2.getLocation().getLat(), zq20Var2.getLocation().getLng(), zq20Var2.getWaypointDisplayProperty() != null ? zq20Var2.getWaypointDisplayProperty().getShowTitle() : false, zq20Var2.getWaypointCategoryId(), zq20Var2.getContentPrivacy(), zq20Var2.isGlobal(), syxVar);
                                        qgnVarUpdateWaypoint.getClass();
                                        jq6.o0(qgnVarUpdateWaypoint, szr.w(pck.a));
                                    }
                                } catch (Exception e3) {
                                    e = e3;
                                }
                            } else {
                                if (b40VarS.getRemoteId() > 0) {
                                    if (zq20Var2.getLocation() != null) {
                                        lat = zq20Var2.getLocation().getLat();
                                        lng = zq20Var2.getLocation().getLng();
                                    } else {
                                        lat = 0.0d;
                                        lng = 0.0d;
                                    }
                                    String name = zq20Var2.getName();
                                    String description = zq20Var2.getDescription();
                                    Long waypointCategoryId = zq20Var2.getWaypointCategoryId();
                                    String contentPrivacy = zq20Var2.getContentPrivacy();
                                    boolean zIsGlobal = zq20Var2.isGlobal();
                                    kujVar = kujVar2;
                                    long remoteId = b40VarS.getRemoteId();
                                    luj lujVar = (luj) kujVar;
                                    ihnVar = ihnVar6;
                                    try {
                                        IQazaqTourMapCreationService.WaypointCreationRequestApi waypointCreationRequestApi = new IQazaqTourMapCreationService.WaypointCreationRequestApi();
                                        waypointCreationRequestApi.name = name;
                                        waypointCreationRequestApi.description = description;
                                        waypointCreationRequestApi.latitude = lat;
                                        waypointCreationRequestApi.longitude = lng;
                                        waypointCreationRequestApi.waypointCategoryId = waypointCategoryId;
                                        waypointCreationRequestApi.contentPrivacy = contentPrivacy;
                                        waypointCreationRequestApi.isGlobal = zIsGlobal;
                                        qgn<WaypointCollectionResponse> qgnVarCreateWaypoint = lujVar.a.createWaypoint(remoteId, waypointCreationRequestApi, syxVar);
                                        qgnVarCreateWaypoint.getClass();
                                        jq6.o0(qgnVarCreateWaypoint, szr.w(pck.a));
                                    } catch (Exception e4) {
                                        e = e4;
                                    }
                                }
                                it = it;
                                hvpVar = hvpVar;
                                kujVar2 = kujVar;
                                ihnVar6 = ihnVar;
                            }
                            kujVar = kujVar2;
                            ihnVar = ihnVar6;
                            it = it;
                            hvpVar = hvpVar;
                            kujVar2 = kujVar;
                            ihnVar6 = ihnVar;
                            e = e4;
                            ihnVar6 = ihnVar;
                            ihnVar6.b(e);
                            return Unit.a;
                        }
                    } catch (Exception e5) {
                        e = e5;
                    }
                } catch (Exception e6) {
                    e = e6;
                    ihnVar = ihnVar6;
                }
                break;
            case 9:
                ock ockVar2 = (ock) obj3;
                v78 v78Var2 = (v78) obj2;
                lvw lvwVar4 = (lvw) obj;
                lvwVar4.getClass();
                kvw kvwVar4 = lvwVar4.d;
                tfj.i(kvwVar4, pck.a, " processTileCacheAreaToUploadFromDevice started", null, 12);
                rz1 rz1Var = v78Var2.y;
                rz1Var.getClass();
                osx osxVar = new osx("areas");
                osxVar.b = rz1.c;
                osxVar.c = "remote_id=0 OR is_marked_for_modification=1";
                osxVar.d = null;
                osxVar.b("1");
                ArrayList<c42> arrayListB2 = rz1.b(rz1Var.b.o(osxVar.a()));
                LinkedList<jsy> linkedList = new LinkedList();
                for (c42 c42Var : arrayListB2) {
                    if (c42Var != null) {
                        jsyVar = new jsy();
                        jsyVar.setLocalId(c42Var.a);
                        jsyVar.setRemoteId(c42Var.b);
                        jsyVar.setName(c42Var.c);
                        jsyVar.setPolyline(new stq(c42Var.h));
                        jsyVar.setGeoStats(new rtq(c42Var.i, c42Var.j));
                    } else {
                        jsyVar = null;
                    }
                    jsyVar.setLocation(c88.d(v78Var2.k.o(c42Var.f)));
                    jsyVar.setBounds(v78Var2.v.m(c42Var.g));
                    rsy rsyVar = new rsy();
                    rsyVar.setUid(c42Var.m);
                    jsyVar.setTileLayer(rsyVar);
                    linkedList.add(jsyVar);
                }
                int size = linkedList.size();
                lvwVar4.g(Integer.valueOf(size), "map_tile_cache_areas_to_upload");
                tfj.i(kvwVar4, pck.a, d6e.h(size, " processTileCacheAreaToUploadFromDevice attempting to upload ", " TCAs"), null, 12);
                for (jsy jsyVar2 : linkedList) {
                    c42 c42VarL = v78Var2.y.l(jsyVar2.getLocalId());
                    long j = c42VarL == null ? 0L : c42VarL.l;
                    final long jO = v78Var2.O(j);
                    if (jO != 0) {
                        boolean z = jsyVar2.getRemoteId() == 0;
                        final String uid = jsyVar2.getTileLayer() != null ? jsyVar2.getTileLayer().getUid() : null;
                        final String pointsData = jsyVar2.getPolyline().getPointsData();
                        tfj.i(kvwVar4, pck.a, d6e.i(j, " processTileCacheAreaToUploadFromDevice upload TCA for map "), null, 12);
                        final egk egkVar = ockVar2.s;
                        if (z) {
                            pointsData.getClass();
                            new de5(new zoi(uid, pointsData, egkVar, jO, j), (byte) 1).d();
                        } else {
                            final long j2 = j;
                            final long remoteId2 = jsyVar2.getRemoteId();
                            pointsData.getClass();
                            new de5(new pe5() { // from class: agk
                                @Override // defpackage.pe5
                                public final void d(ee5 ee5Var) {
                                    IQazaqTourMapCreationService.TileCacheAreaRequest tileCacheAreaRequest = new IQazaqTourMapCreationService.TileCacheAreaRequest();
                                    tileCacheAreaRequest.tileLayerUid = uid;
                                    tileCacheAreaRequest.boundsPolyline = pointsData;
                                    egk egkVar2 = egkVar;
                                    qgn<TileCacheAreaCollectionResponse> qgnVarUpdateTileCacheArea = egkVar2.b.updateTileCacheArea(jO, remoteId2, tileCacheAreaRequest, syx.a);
                                    qgnVarUpdateTileCacheArea.getClass();
                                    cn1.k0(ln1.l0(qgnVarUpdateTileCacheArea), new bgk(egkVar2, ee5Var, (byte) 1), null, new cgk(egkVar2, j2, ee5Var, (byte) 1), 2);
                                }
                            }, (byte) 1).d();
                        }
                    }
                }
                return Unit.a;
            case 10:
                els elsVar = (els) obj3;
                sfk sfkVar = (sfk) obj2;
                Pair pair = (Pair) obj;
                pair.getClass();
                List list = (List) pair.b;
                List list2 = (List) pair.c;
                if (!list2.isEmpty()) {
                    return new bfw(oo3.S(h.b, new pfk(sfkVar, kvkVar, b8)), new api(new ai((Object) list2, (Object) sfkVar, (Object) elsVar, (Object) list, (byte) 29), (byte) 26), b7);
                }
                Object obj4 = elsVar.b;
                if (obj4 != null) {
                    ((hvp) obj4).b("");
                    return ddw.f(list);
                }
                Intrinsics.l("performanceMonitor");
                throw null;
            case 11:
                ivk ivkVar = (ivk) obj2;
                hvk hvkVar = ivkVar.b;
                y20 y20Var = (y20) obj;
                ((ovk) obj3).getClass();
                if (y20Var != null) {
                    if (y20Var instanceof u20) {
                        return ovk.a(hvkVar);
                    }
                    if (y20Var instanceof x20) {
                        return ovk.a(ivkVar.c);
                    }
                    if (y20Var instanceof e20) {
                        hvk hvkVar2 = ivkVar.d;
                        e20 e20Var = (e20) y20Var;
                        Regex regex = jnv.a;
                        woy woyVarA = jnv.a(hvkVar2.a, e20Var);
                        woy woyVarA2 = jnv.a(hvkVar2.b, e20Var);
                        String str5 = hvkVar2.c;
                        woy woyVarA3 = str5 != null ? jnv.a(str5, e20Var) : null;
                        b7 = (str5 == null || woyVarA3 != null) ? (byte) 1 : (byte) 0;
                        if (woyVarA != null && woyVarA2 != null && b7 != 0) {
                            kvkVar = new kvk(woyVarA, woyVarA2, woyVarA3);
                        }
                        return kvkVar == 0 ? ovk.a(hvkVar) : kvkVar;
                    }
                }
                k530.a();
                return null;
            case 12:
                ((r8i) obj).getClass();
                ((rwk) obj3).f.a.b(new w((byte) 23));
                ((q5z) obj2).G6();
                return new ql((byte) 2);
            case 13:
                Activity activity = (Activity) obj3;
                xme xmeVar = (xme) obj2;
                qn10 qn10Var = (qn10) obj;
                qn10Var.getClass();
                if (activity != null) {
                    ((vvk) xmeVar.c).getClass();
                    if (qn10Var instanceof pn10) {
                        gn.d(activity);
                    }
                }
                return Unit.a;
            case 14:
                d6l d6lVar = (d6l) obj3;
                to6 to6Var = (to6) obj2;
                miv mivVar = (miv) obj;
                d21 d21Var = d6lVar.b;
                if (((nqw) d21Var.g).getValue() != e6l.Hidden) {
                    jiv.a(mivVar, new s5l(d6lVar, to6Var, b8));
                    Object value = ((nqw) d21Var.g).getValue();
                    e6l e6lVar = e6l.HalfExpanded;
                    if (value == e6lVar) {
                        mivVar.d(vhv.t, new j7(null, new s5l(d6lVar, to6Var, b4)));
                    } else if (d21Var.d().a.containsKey(e6lVar)) {
                        mivVar.d(vhv.u, new j7(null, new s5l(d6lVar, to6Var, b5)));
                    }
                }
                return Unit.a;
            case 15:
                ((fbi) obj3).d.m(null, Boolean.TRUE);
                ((xsq) obj2).b.setValue(Float.valueOf(Float.intBitsToFloat((int) (((z1o) obj).a >> 32))));
                return Unit.a;
            case 16:
                zv2 zv2Var = (zv2) obj3;
                ew2 ew2Var = (ew2) obj2;
                int i = ew2Var.d;
                and andVar = (and) obj;
                andVar.getClass();
                if (zv2Var != null) {
                    if (!andVar.isFocused() || (zisVar = ew2Var.b) == null) {
                        t21 t21Var = (t21) zv2Var;
                        t21Var.c.notifyViewExited(t21Var.a, i);
                    } else {
                        t21 t21Var2 = (t21) zv2Var;
                        t21Var2.c.notifyViewEntered(t21Var2.a, i, new Rect(Math.round(zisVar.a), Math.round(zisVar.b), Math.round(zisVar.c), Math.round(zisVar.d)));
                    }
                }
                return Unit.a;
            case 17:
                s9l s9lVar = (s9l) obj3;
                tp10 tp10Var = (tp10) obj2;
                ((tp10) obj).getClass();
                zdk zdkVar = s9lVar.e;
                tp10 tp10VarB6 = s9lVar.U4();
                tp10VarB6.getClass();
                tp10Var.getClass();
                sp10 sp10Var = tp10VarB6 instanceof sp10 ? (sp10) tp10VarB6 : null;
                if (sp10Var != null && (np10VarL = sp10Var.l()) != null) {
                    yi10Var = np10VarL.a;
                }
                return (!(tp10Var instanceof sp10) || yi10Var == null) ? tp10Var : zdk.I(tp10Var, yi10Var);
            case 18:
                hal halVar = (hal) obj3;
                va0 va0Var = halVar.e;
                String str6 = (String) obj2;
                ws10 ws10Var = (ws10) obj;
                ws10Var.getClass();
                if (ws10Var.t()) {
                    ur1 ur1Var = halVar.g;
                    v0s v0sVar = ur1Var.b;
                    va0Var.p(String.valueOf(ws10Var.p()));
                    halVar.c.getClass();
                    s39 s39Var = new s39((byte) 11);
                    onx onxVar = ws10Var.i().a;
                    onxVar.getClass();
                    if (onxVar.equals(jnx.INSTANCE)) {
                        str = "free";
                    } else if (onxVar.equals(mnx.INSTANCE)) {
                        str = "pro";
                    } else {
                        if (!onxVar.equals(lnx.INSTANCE)) {
                            k530.a();
                            return null;
                        }
                        str = "peak";
                    }
                    s39Var.M("user type", str);
                    s39Var.M("user privacy", "public");
                    if (str6 != null) {
                        s39Var.M("storefront_country", str6);
                    }
                    s39Var.M("is_community_beta_enabled", "true");
                    s39Var.N(iag.SET, "fontScale", Float.valueOf(halVar.f.fontScale));
                    s39Var.M("build_number_android", "60564");
                    String string = ((g0r) halVar.d.get()).a.getString("FIREBASE_APP_INSTANCE_ID", null);
                    if (string != null) {
                        s39Var.M("firebase_app_instance_id", string);
                    }
                    va0.h(va0Var, s39Var);
                    dgh[] dghVarArr = ur1.c;
                    String str7 = Intrinsics.f((String) v0sVar.getValue(ur1Var, dghVarArr[0]), "<none>") ? null : (String) v0sVar.getValue(ur1Var, dghVarArr[0]);
                    if (str7 != null) {
                        tfj.b(halVar.l.a(), "UserDataUpdater", "Mobile Web Device ID pulled from cache: ".concat(str7), null, 12);
                        halVar.h.a(str7);
                        ur1Var.a.d(np.d);
                    }
                }
                return Unit.a;
            case 19:
                bev bevVar = (bev) obj;
                hfl.m((qgl) obj3, (lfv) obj2, bevVar, 0, bevVar.f.a.a.c.length());
                return Unit.a;
            case 20:
                m0i m0iVar = (m0i) obj;
                m0iVar.getClass();
                ArrayList arrayList = ((f7v) obj3).a;
                m0iVar.f(arrayList.size(), null, new akb(arrayList, (byte) 1), new gh5(true, 802480018, new g01(arrayList, (Function1) obj2, b3)));
                return Unit.a;
            case 21:
                ((nfl) obj3).d.add(new kfl((yiv) obj2, obj));
                return Unit.a;
            case 22:
                nfl nflVar = (nfl) obj2;
                if (((Set) obj3).contains(obj)) {
                    nhl nhlVar = nflVar.c;
                    ohl ohlVar = nflVar.e;
                    Object objG = nhlVar.g(obj);
                    if (objG != null) {
                        if (objG instanceof ohl) {
                            ohl ohlVar2 = (ohl) objG;
                            Object[] objArr = ohlVar2.b;
                            long[] jArr = ohlVar2.a;
                            int length = jArr.length - 2;
                            if (length >= 0) {
                                int i2 = 0;
                                while (true) {
                                    long j3 = jArr[i2];
                                    if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i3 = 8 - ((~(i2 - length)) >>> 31);
                                        for (int i4 = 0; i4 < i3; i4++) {
                                            if ((255 & j3) < 128) {
                                                ohlVar.a((yiv) objArr[(i2 << 3) + i4]);
                                            }
                                            j3 >>= 8;
                                        }
                                        if (i3 == 8) {
                                            if (i2 != length) {
                                                i2++;
                                            }
                                        }
                                    } else if (i2 != length) {
                                        i2++;
                                    }
                                }
                            }
                        } else {
                            ohlVar.a((yiv) objG);
                        }
                    }
                }
                return Unit.a;
            case 23:
                enl enlVar = (enl) obj3;
                vml vmlVar = ((dol) obj2).b;
                ool oolVar = (ool) obj;
                oolVar.getClass();
                Unit unit = Unit.a;
                mol molVar = oolVar.a;
                molVar.i = 0;
                molVar.j = 0;
                molVar.k = -1;
                molVar.l = -1;
                if (enlVar instanceof unl) {
                    int i5 = enl.g;
                    for (enl enlVar2 : j740.D(enlVar)) {
                        enl enlVarK = vmlVar.k();
                        if (Intrinsics.f(enlVar2, enlVarK != null ? enlVarK.d : null)) {
                        }
                    }
                    int i6 = unl.i;
                    oolVar.a(((enl) zlv.n(vlv.e(vmlVar.l(), new t9l((byte) 17)))).c.g);
                    Unit unit2 = Unit.a;
                    oolVar.f = false;
                    oolVar.g = true;
                }
                return Unit.a;
            case 24:
                dol dolVar = (dol) obj3;
                l8i l8iVar = (l8i) obj2;
                dolVar.getClass();
                l8iVar.getClass();
                dolVar.b.R(l8iVar);
                return new j81((byte) 3);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new wx2((w5x) obj3, (qj5) obj2, b6);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                vwl vwlVar = (vwl) obj3;
                nol nolVar = (nol) obj2;
                nml nmlVar = (nml) obj;
                nmlVar.getClass();
                enl enlVar3 = nmlVar.c;
                ivf ivfVar = nmlVar.i;
                if (enlVar3 == null) {
                    enlVar3 = null;
                }
                if (enlVar3 == null || (enlVarC = vwlVar.c(enlVar3, ivfVar.b(), nolVar)) == null) {
                    return null;
                }
                if (enlVarC.equals(enlVar3)) {
                    return nmlVar;
                }
                return vwlVar.b().h.b.b(enlVarC, enlVarC.c.c(ivfVar.b()));
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                NavigatorComposeFragment navigatorComposeFragment = (NavigatorComposeFragment) obj3;
                qn10 qn10Var2 = (qn10) obj;
                qn10Var2.getClass();
                tfj.i(navigatorComposeFragment.getTelemetry().a(), "NavigatorComposeFragment", "Upsell result " + qn10Var2, null, 12);
                ((f7k) navigatorComposeFragment.S.getValue()).E6(new n6k((qlo) obj2, qn10Var2, navigatorComposeFragment.s0().j()));
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                NavigatorComposeFragment navigatorComposeFragment2 = (NavigatorComposeFragment) obj3;
                vnl vnlVar = (vnl) obj;
                vnlVar.getClass();
                uq50.t(vnlVar, "route-navigator", null, null, null, null, null, new gh5(true, 1915516371, new fr(navigatorComposeFragment2, (a9m) obj2, (byte) 10)), 254);
                uq50.t(vnlVar, "route-poi-image", null, null, null, null, null, new gh5(true, -1766051830, new zf(navigatorComposeFragment2, (byte) 4)), 254);
                return Unit.a;
            default:
                aum aumVar = (aum) obj3;
                tgm tgmVar = (tgm) obj2;
                qn10 qn10Var3 = (qn10) obj;
                qn10Var3.getClass();
                if (qn10Var3 instanceof pn10) {
                    UpsellTrigger upsellTrigger = ((pn10) qn10Var3).a;
                    if (Intrinsics.f(upsellTrigger, ta00.ManyTurns.getUpsellTrigger())) {
                        aumVar.R(ewl.b);
                    } else if (Intrinsics.f(upsellTrigger, ta00.RainyTrailCondition.getUpsellTrigger()) || Intrinsics.f(upsellTrigger, ta00.SnowyTrailCondition.getUpsellTrigger())) {
                        tgmVar.r(MapOptionsArgs.InitialTab.Conditions);
                    }
                }
                return Unit.a;
        }
    }

    public /* synthetic */ v5k(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }
}
