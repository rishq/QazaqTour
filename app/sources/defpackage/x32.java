package defpackage;

import android.content.Context;
import android.widget.TextView;
import com.qazaqtour.qazaqtour.apiclient.EndpointReorderLists;
import com.qazaqtour.qazaqtour.apiclient.EndpointUpdateReview;
import com.qazaqtour.infra.map.data.offline.DatabaseOfflineTileCache;
import com.qazaqtour.model.rpc.ErrorCollection;
import com.qazaqtour.model.rpc.response.BaseResponse;
import com.qazaqtour.model.rpc.response.SyncStatusResponse;
import io.ktor.utils.io.ByteReadChannelOperations_jvmKt;
import io.netty.handler.codec.http.HttpConstants;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class x32 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ x32(long j, Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = j;
        this.d = obj;
        this.e = obj2;
    }

    private final Object a(Object obj) {
        String uid;
        kqt kqtVar = (kqt) this.d;
        ihn ihnVar = (ihn) this.e;
        long j = this.c;
        lvw lvwVar = (lvw) obj;
        lvwVar.getClass();
        hyx hyxVar = kqtVar.n;
        iqt iqtVar = kqtVar.m;
        gzx gzxVar = kqtVar.p;
        try {
            ast astVar = iqtVar.a;
            astVar.getClass();
            List<fet> list = (List) cn1.j(new cgu(new yrt(astVar, j, null, (byte) 1)), h.b).e(null);
            mqt.g.getClass();
            hvp hvpVar = new hvp(lqt.b, "syncDeviceToServer");
            lvwVar.g(Integer.valueOf(list.size()), "reviews_to_sync");
            hvpVar.e(list.size() + " items to sync");
            for (fet fetVar : list) {
                if (fetVar.getRemoteId() > 0) {
                    boolean zIsMarkedForDeletion = fetVar.isMarkedForDeletion();
                    syx syxVar = syx.a;
                    if (zIsMarkedForDeletion) {
                        wq10 user = fetVar.getUser();
                        lbt lbtVar = (lbt) ((iyx) hyxVar).a.deleteReview(user != null ? user.getRemoteId() : 0L, fetVar.getRemoteId(), syxVar).d();
                        if (lbtVar.a.b()) {
                            Object obj2 = lbtVar.b;
                            obj2.getClass();
                            BaseResponse baseResponse = (BaseResponse) obj2;
                            v2y v2yVar = s0y.a;
                            s0y s0yVarY = s9j.y(baseResponse, gzxVar);
                            if (s0yVarY != null) {
                                ErrorCollection errors = baseResponse.getErrors();
                                gzxVar.getClass();
                                Iterator it = gzx.b(errors).iterator();
                                while (it.hasNext()) {
                                    kqtVar.B((String) it.next());
                                }
                                kvw kvwVar = lvwVar.d;
                                mqt.g.getClass();
                                tfj.k(kvwVar, lqt.b, rr4.l("Unable to delete review: error code ", s0yVarY.a()), new RuntimeException(rr4.l("Unable to delete review: error code ", s0yVarY.a())), null, null, 24);
                            }
                        } else {
                            try {
                                gzxVar.getClass();
                                if (gzx.c(lbtVar)) {
                                    hvpVar.e("Review deleted on server - deleting locally");
                                    jq6.o0(iqtVar.a.a0(fetVar.getLocalId()), mqt.h());
                                }
                            } catch (Exception e) {
                                mqt.q(lvwVar, lbtVar, e);
                            }
                        }
                    } else {
                        if (fetVar.getUser() == null) {
                            long localId = fetVar.getLocalId();
                            long remoteId = fetVar.getRemoteId();
                            kvw kvwVar2 = lvwVar.d;
                            mqt.g.getClass();
                            tfj.h(kvwVar2, lqt.b, d6e.r(fbu.p(localId, "Error uploading review - Review ", " - "), " has no user", remoteId), null, null, null, 28);
                        }
                        if (fetVar.getActivity() != null) {
                            ggz activity = fetVar.getActivity();
                            activity.getClass();
                            uid = activity.getUid();
                        } else {
                            uid = null;
                        }
                        List<ggz> obstacles = fetVar.getObstacles();
                        obstacles.getClass();
                        ArrayList arrayList = new ArrayList();
                        Iterator<T> it2 = obstacles.iterator();
                        while (it2.hasNext()) {
                            String uid2 = ((ggz) it2.next()).getUid();
                            if (uid2 != null) {
                                arrayList.add(uid2);
                            }
                        }
                        List<iyr> ratingAttributes = fetVar.getRatingAttributes();
                        ratingAttributes.getClass();
                        ArrayList arrayList2 = new ArrayList();
                        Iterator<T> it3 = ratingAttributes.iterator();
                        while (it3.hasNext()) {
                            String str = ((iyr) it3.next()).a;
                            if (str != null) {
                                arrayList2.add(str);
                            }
                        }
                        List<rnp> infoAttributes = fetVar.getInfoAttributes();
                        infoAttributes.getClass();
                        ArrayList arrayList3 = new ArrayList();
                        Iterator<T> it4 = infoAttributes.iterator();
                        while (it4.hasNext()) {
                            String str2 = ((rnp) it4.next()).a;
                            if (str2 != null) {
                                arrayList3.add(str2);
                            }
                        }
                        int rating = fetVar.getRating();
                        String comment = fetVar.getComment();
                        i2l metadata = fetVar.getMetadata();
                        String createdAt = metadata != null ? metadata.getCreatedAt() : null;
                        Integer numValueOf = Integer.valueOf(fetVar.getDifficulty());
                        List<String> difficultyReasonUids = fetVar.getDifficultyReasonUids();
                        hvpVar.e("Updating server for review");
                        wq10 user2 = fetVar.getUser();
                        long remoteId2 = user2 != null ? user2.getRemoteId() : 0L;
                        long remoteId3 = fetVar.getRemoteId();
                        iyx iyxVar = (iyx) hyxVar;
                        iyxVar.getClass();
                        lbt lbtVar2 = (lbt) iyxVar.a.updateReview(remoteId2, remoteId3, new EndpointUpdateReview.ReviewRequest(rating, uid, comment, arrayList, createdAt, arrayList2, arrayList3, numValueOf, difficultyReasonUids), syxVar).d();
                        if (lbtVar2.a.b()) {
                            Object obj3 = lbtVar2.b;
                            obj3.getClass();
                            BaseResponse baseResponse2 = (BaseResponse) obj3;
                            v2y v2yVar2 = s0y.a;
                            s0y s0yVarY2 = s9j.y(baseResponse2, gzxVar);
                            if (s0yVarY2 != null) {
                                ErrorCollection errors2 = baseResponse2.getErrors();
                                gzxVar.getClass();
                                Iterator it5 = gzx.b(errors2).iterator();
                                while (it5.hasNext()) {
                                    kqtVar.B((String) it5.next());
                                }
                                kvw kvwVar3 = lvwVar.d;
                                mqt.g.getClass();
                                tfj.k(kvwVar3, lqt.b, rr4.l("Unable to update review: error code ", s0yVarY2.a()), new RuntimeException(rr4.l("Unable to update review: error code ", s0yVarY2.a())), null, null, 24);
                            }
                        } else {
                            try {
                                gzxVar.getClass();
                                if (gzx.c(lbtVar2)) {
                                    hvpVar.e("Updated review deleted on server - deleting locally");
                                    jq6.o0(iqtVar.a.a0(fetVar.getLocalId()), mqt.h());
                                }
                            } catch (Exception e2) {
                                mqt.q(lvwVar, lbtVar2, e2);
                            }
                        }
                    }
                    ihnVar.b(e);
                    return Unit.a;
                }
                if (fetVar.isMarkedForDeletion()) {
                    hvpVar.e("Review marked for deletion and never uploaded");
                    jq6.o0(iqtVar.a.a0(fetVar.getLocalId()), mqt.h());
                } else {
                    ast astVar2 = iqtVar.a;
                    astVar2.getClass();
                    new de5(new rew(new tr8(astVar2, fetVar, hvpVar, true, (byte) 2), (byte) 0).l(tvu.a), (byte) 3).d();
                }
            }
            hvpVar.b("");
            ihnVar.a();
        } catch (Exception e3) {
            ihnVar.b(e3);
        }
        return Unit.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        Object objK;
        byte b = this.b;
        syx syxVar = syx.a;
        byte b2 = 0;
        Object craVar = null;
        long j = this.c;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                a42 a42Var = (a42) obj3;
                elv elvVar = a42Var.g;
                b42 b42Var = (b42) a42Var.c.U4();
                k22 k22Var = ((l22) obj2).a;
                elvVar.getClass();
                b42Var.getClass();
                String str = k22Var.b;
                int i = k22Var.d;
                pn9 pn9Var = pn9.a;
                return b42.c(b42Var, null, this.c, new b32(str, i, new pm9(pn9Var, pn9Var)), null, null, null, 121);
            case 1:
                xh xhVar = (xh) obj3;
                ihn ihnVar = (ihn) obj2;
                lvw lvwVar = (lvw) obj;
                lvwVar.getClass();
                nyx nyxVar = ((a2y) xhVar.c).a;
                nyxVar.getClass();
                long j2 = this.c;
                Object objE = new vf3(new n63((Object) nyxVar, j2, (byte) 4), (byte) 2).e(0L);
                objE.getClass();
                long jLongValue = ((Number) objE).longValue();
                if (jLongValue < 0) {
                    jLongValue = 0;
                }
                boolean z = jLongValue == 0;
                tnv.O0.getClass();
                lvwVar.g(Boolean.valueOf(z), "user_photos_is_initial_sync");
                tfj.i(((lvw) xhVar.g).d, ke00.a, "makeSyncRequest", null, 12);
                qgn<SyncStatusResponse> qgnVarSyncUserPhotos = ((iyx) ((je00) xhVar.h).m).a.syncUserPhotos(hyg.d(jLongValue, TimeZone.getTimeZone("UTC")), syxVar);
                k63 k63Var = new k63(xhVar, lvwVar, j2, (byte) 0);
                w13 w13Var = new w13(xhVar, lvwVar, ihnVar);
                g5e g5eVar = cn1.e;
                qgnVarSyncUserPhotos.getClass();
                qgnVarSyncUserPhotos.b(new vnh(k63Var, w13Var, g5eVar));
                ihnVar.a();
                return Unit.a;
            case 2:
                bl3 bl3Var = (bl3) obj3;
                String strConcat = (String) obj2;
                ufy ufyVar = (ufy) obj;
                ufyVar.getClass();
                if (strConcat.length() >= 256) {
                    bl3Var.h.c("breadcrumb_message", vq1.TRUNCATE_STRING);
                    strConcat = sdx.J(253, strConcat).concat("...");
                }
                return Boolean.valueOf(ufyVar.b(new nwu(strConcat), j));
            case 3:
                return ByteReadChannelOperations_jvmKt.copyTo$lambda$3(j, (dls) obj3, (WritableByteChannel) obj2, (ByteBuffer) obj);
            case 4:
                dc8 dc8Var = (dc8) obj3;
                bra braVar = (bra) obj2;
                ofu ofuVar = (ofu) obj;
                ofuVar.getClass();
                ufu ufuVarI1 = ofuVar.i1("SELECT * FROM table_park_visitor_info_page WHERE canonicalParkId = ? AND resourceType = ?");
                try {
                    ufuVarI1.p(1, j);
                    dc8Var.getClass();
                    ufuVarI1.I(2, dc8.b(braVar));
                    int iG = syi.G(ufuVarI1, "_rowId");
                    int iG2 = syi.G(ufuVarI1, "canonicalParkId");
                    int iG3 = syi.G(ufuVarI1, "expirationId");
                    int iG4 = syi.G(ufuVarI1, "resourceType");
                    int iG5 = syi.G(ufuVarI1, "schemaVersion");
                    int iG6 = syi.G(ufuVarI1, "parkVisitorInfoContentJsonString");
                    if (ufuVarI1.g1()) {
                        craVar = new cra(ufuVarI1.getLong(iG), ufuVarI1.getLong(iG2), ufuVarI1.isNull(iG3) ? null : Long.valueOf(ufuVarI1.getLong(iG3)), ufuVarI1.isNull(iG4) ? null : dc8.c(ufuVarI1.Q0(iG4)), (int) ufuVarI1.getLong(iG5), ufuVarI1.isNull(iG6) ? null : ufuVarI1.Q0(iG6));
                    }
                    return craVar;
                } finally {
                    ufuVarI1.close();
                }
            case 5:
                List list = (List) obj2;
                ofu ofuVar2 = (ofu) obj;
                ofuVar2.getClass();
                ufu ufuVarI2 = ofuVar2.i1((String) obj3);
                try {
                    ufuVarI2.p(1, j);
                    Iterator it = list.iterator();
                    int i2 = 2;
                    while (it.hasNext()) {
                        ufuVarI2.p(i2, ((Number) it.next()).longValue());
                        i2++;
                    }
                    ufuVarI2.g1();
                    return Unit.a;
                } finally {
                    ufuVarI2.close();
                }
            case 6:
                rd8 rd8Var = (rd8) obj3;
                ((ofu) obj).getClass();
                rd8Var.getClass();
                List listE = rd8Var.e((ArrayList) obj2);
                ArrayList arrayList = new ArrayList(jz4.q(10, listE));
                Iterator it2 = listE.iterator();
                while (it2.hasNext()) {
                    arrayList.add(new z7h(j, ((Number) it2.next()).longValue()));
                }
                khg.x0(rd8Var.a, false, true, new od8(rd8Var, arrayList, b2));
                return Unit.a;
            case 7:
                String str2 = (String) obj3;
                opv opvVar = (opv) obj2;
                s0k s0kVar = (s0k) obj;
                s0kVar.getClass();
                int i3 = s0kVar.e;
                StringBuilder sbS = rr4.s(j, "dMLD -> get: ", " -> ", str2);
                sbS.append(" -> ");
                sbS.append(i3);
                y.a("DeleteMapLayerDownloadTilesAndDatabaseEntry", sbS.toString());
                ((co9) opvVar.c).a(s0kVar.a, null, true);
                zd5 zd5VarA = ((qty) ((ya30) opvVar.b)).a(j, str2);
                if (i3 == r0k.MAPBOX.getDatabaseValue() && s0kVar.b == j) {
                    rgk rgkVar = (rgk) opvVar.d;
                    List listC = a.c(s0kVar);
                    listC.getClass();
                    objK = new de5(new rw7(rgkVar, listC, (byte) 1), (byte) 2).k(rgkVar.a);
                } else {
                    objK = he5.b;
                }
                return new zd5(zd5VarA, objK, b2);
            case 8:
                TextView textView = (TextView) obj;
                textView.getClass();
                Context context = textView.getContext();
                context.getClass();
                textView.setText(sm30.F((String) obj3, context, uq50.g0(j), (Function2) obj2));
                return Unit.a;
            case 9:
                e1i e1iVar = (e1i) obj3;
                w5x w5xVar = (w5x) obj2;
                dvh dvhVar = (dvh) obj;
                dvhVar.getClass();
                dvhVar.a();
                m74 m74Var = dvhVar.b;
                t0i t0iVar = (t0i) CollectionsKt.firstOrNull(e1iVar.h().k);
                if ((t0iVar != null ? Integer.valueOf(t0iVar.a) : null) != null) {
                    yr9.t0(dvhVar, this.c, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (m74Var.e() >> 32)) - dvhVar.x0(4.0f))) << 32) | (((long) Float.floatToRawIntBits(e1iVar.e.e())) & 4294967295L), (((long) Float.floatToRawIntBits(dvhVar.x0(4.0f))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (m74Var.e() & 4294967295L)) / 4.0f)) & 4294967295L), (((long) Float.floatToRawIntBits(dvhVar.x0(4.0f) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits(dvhVar.x0(4.0f) / 2.0f)) & 4294967295L), null, ((Number) w5xVar.getValue()).floatValue(), 208);
                }
                return Unit.a;
            case 10:
                wni wniVar = (wni) obj3;
                ihn ihnVar2 = (ihn) obj2;
                lvw lvwVar2 = (lvw) obj;
                lvwVar2.getClass();
                kvw kvwVar = lvwVar2.d;
                xyx xyxVar = wniVar.q;
                gzx gzxVar = wniVar.r;
                try {
                    dqi dqiVar = eqi.c;
                    dqiVar.getClass();
                    String str3 = dqi.b;
                    tfj.i(kvwVar, str3, "syncListOrderDeviceToServer", null, 12);
                    if (xyxVar.a.a.getBoolean("LIST_ORDER_CHANGED", false)) {
                        jpi jpiVar = ((nni) wniVar.n).a;
                        jpiVar.getClass();
                        Object objE2 = jpiVar.h0(j, fy10.b.USER_CUSTOM).e(null);
                        objE2.getClass();
                        List list2 = (List) objE2;
                        if (!list2.isEmpty()) {
                            Collections.reverse(list2);
                            List list3 = (List) new qin(qgn.t(list2), new qni(new y5i(HttpConstants.CR), (byte) 2), (byte) 0).I().d();
                            int size = list3.size();
                            lvwVar2.g(Integer.valueOf(size), "lists_to_reorder");
                            dqiVar.getClass();
                            tfj.c(kvwVar, str3, size + " lists to reorder to server", null, 12);
                            qgn<BaseResponse> qgnVarReorderLists = ((iyx) wniVar.m).a.reorderLists(new EndpointReorderLists.ListReorderRequest(list3), syxVar);
                            qni qniVar = new qni(new oni(wniVar, (byte) 3), (byte) 5);
                            qgnVarReorderLists.getClass();
                            BaseResponse baseResponse = (BaseResponse) new qin(qgnVarReorderLists, qniVar, (byte) 1).e(null);
                            gzxVar.getClass();
                            if (cn3.Y(baseResponse)) {
                                Iterator it3 = gzx.b(baseResponse.getErrors()).iterator();
                                while (it3.hasNext()) {
                                    wniVar.B((String) it3.next());
                                }
                                eqi.c.getClass();
                                gzx.d(dqi.b, "Error reordering lists", baseResponse);
                            } else {
                                xyxVar.a.h("LIST_ORDER_CHANGED", false);
                            }
                        }
                        ihnVar2.a();
                    } else {
                        ihnVar2.a();
                    }
                } catch (Exception e) {
                    ihnVar2.b(e);
                }
                return Unit.a;
            case 11:
                fy10 fy10Var = (fy10) obj3;
                ihn ihnVar3 = (ihn) obj2;
                fy10 fy10Var2 = (fy10) obj;
                fy10Var2.getClass();
                if (fy10Var != null) {
                    fy10Var2.setLocalId(fy10Var.getLocalId());
                }
                fy10Var2.setUserId(j);
                ihnVar3.c(fy10Var2);
                return Unit.a;
            case 12:
                tuc tucVar = (tuc) obj3;
                String str4 = (String) obj2;
                DatabaseOfflineTileCache databaseOfflineTileCache = (DatabaseOfflineTileCache) obj;
                tucVar.getClass();
                o58 o58VarB = databaseOfflineTileCache.B();
                o58VarB.getClass();
                str4.getClass();
                bvt bvtVar = o58VarB.a;
                long j3 = this.c;
                khg.x0(bvtVar, false, true, new n58(j3, str4, b2));
                Map map = (Map) khg.x0(databaseOfflineTileCache.B().a, true, false, new n9(j3, (byte) 11));
                s0k s0kVar2 = (s0k) CollectionsKt.V(map.keySet());
                List list4 = (List) CollectionsKt.V(map.values());
                c1k c1kVar = list4 != null ? (c1k) CollectionsKt.firstOrNull(list4) : null;
                long epochSecond = c1kVar != null ? c1kVar.c : Instant.now().getEpochSecond();
                long j4 = c1kVar != null ? c1kVar.b : 0L;
                hz0 hz0Var = (hz0) tucVar.d;
                long jLongValue2 = (s0kVar2 != null ? s0kVar2.l : null) != null ? s0kVar2.l.longValue() : -1L;
                String strValueOf = String.valueOf(j4);
                String strValueOf2 = String.valueOf(epochSecond);
                vu9 vu9Var = wu9.c;
                l1k l1kVar = new l1k(wu9.q(bb20.H0(epochSecond - j4, cv9.SECONDS), cv9.HOURS), strValueOf, jLongValue2, str4, j3, strValueOf2);
                y.e("MarkDownloadedMapAsViewed", l1kVar.toString());
                hz0Var.b(l1kVar);
                return Unit.a;
            case 13:
                ufy ufyVar2 = (ufy) obj;
                ufyVar2.getClass();
                ((azm) obj3).j = zti.T(ufyVar2, new owu(((e36) obj2).getTypeName()), this.c, null, null, null, 124);
                return Unit.a;
            case 14:
                thg thgVar = (thg) obj2;
                Throwable th = (Throwable) obj;
                th.getClass();
                y.b("OutboundConnectionWorker", "suggest patch error", th);
                ((cdo) obj3).l.g(Long.valueOf(j));
                if (thgVar != null) {
                    thgVar.invoke(th);
                }
                return Unit.a;
            case 15:
                hnt hntVar = (hnt) obj3;
                hq00 hq00Var = (hq00) obj2;
                ((jnt) obj).getClass();
                vs5 vs5Var = hntVar.e;
                jnt jntVarU4 = hntVar.U4();
                vs5Var.getClass();
                jntVarU4.getClass();
                hq00Var.getClass();
                emt emtVar = (emt) jntVarU4.b.get(Long.valueOf(j));
                return emtVar == null ? jntVarU4 : vs5.l(jntVarU4, j, emt.a(emtVar, null, vkt.a(emtVar.n, null, hq00Var.a, null, b610.DisplayTranslatedText, false, 61), 516095));
            case 16:
                kqt kqtVar = (kqt) obj3;
                lvw lvwVar3 = (lvw) obj2;
                long jLongValue3 = ((Long) obj).longValue();
                if (jLongValue3 > 0) {
                    kvw kvwVar2 = lvwVar3.d;
                    mqt.g.getClass();
                    tfj.i(kvwVar2, lqt.b, d6e.i(jLongValue3, "Updating last sync timestamp to "), null, 12);
                    kqtVar.o.Q(this.c, jLongValue3, "reviews");
                }
                return Unit.a;
            case 17:
                return a(obj);
            case 18:
                Throwable th2 = (Throwable) obj;
                th2.getClass();
                ((p5w) obj3).p.b(new bzv(null, ys0.Map, Long.valueOf(j)));
                y.b("SharingWorker", "Error retrieving sharable link", th2);
                ((qew) obj2).a(th2);
                return Unit.a;
            case 19:
                ufy ufyVar3 = (ufy) obj;
                ufyVar3.getClass();
                ((zpy) obj3).k = zti.T(ufyVar3, new nwu(((Integer) obj2).intValue()), this.c, null, null, null, 124);
                return Unit.a;
            case 20:
                fqw fqwVar = (fqw) obj2;
                yr9 yr9Var = (yr9) obj;
                yr9Var.getClass();
                yr9.o0(yr9Var, vz4.c(j, ((o500) ((uhl) obj3).getValue()).f ? 1.0f : fqwVar.g()), 0L, 0L, 0.0f, null, null, 126);
                return Unit.a;
            default:
                ((ht20) obj).getClass();
                ht20 ht20VarU4 = ((gt20) obj3).U4();
                iq00 iq00Var = (iq00) ((kyi) ((qyi) obj2)).a;
                ht20VarU4.getClass();
                iq00Var.getClass();
                LinkedHashMap linkedHashMap = ht20VarU4.b;
                vs20 vs20Var = (vs20) linkedHashMap.get(Long.valueOf(j));
                if (vs20Var == null) {
                    return ht20VarU4;
                }
                linkedHashMap.put(Long.valueOf(j), vs20.a(vs20Var, su20.a(vs20Var.d, null, iq00Var.a, null, iq00Var.b, b610.DisplayTranslatedText, false, 21)));
                return ht20.c(ht20VarU4, linkedHashMap);
        }
    }

    public /* synthetic */ x32(Object obj, long j, Object obj2, byte b) {
        this.b = b;
        this.d = obj;
        this.c = j;
        this.e = obj2;
    }

    public /* synthetic */ x32(Object obj, Object obj2, long j, byte b) {
        this.b = b;
        this.d = obj;
        this.e = obj2;
        this.c = j;
    }
}
