package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import io.ktor.events.EventDefinition;
import io.ktor.events.Events;
import io.ktor.serialization.Configuration;
import io.ktor.serialization.ContentConverter;
import io.ktor.server.engine.internal.AutoReloadUtilsKt;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ij implements Function1 {
    public final /* synthetic */ byte b;

    public /* synthetic */ ij(byte b) {
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        long j;
        byte b = this.b;
        l7l l7lVar = l7l.b;
        switch (b) {
            case 0:
                Context context = (Context) obj;
                context.getClass();
                if (context instanceof ContextWrapper) {
                    return ((ContextWrapper) context).getBaseContext();
                }
                return null;
            case 1:
                nih nihVar = (nih) obj;
                nihVar.getClass();
                nihVar.a = (short) 2100;
                mih mihVarA = nihVar.a(800, Float.valueOf(1.0f));
                lr6 lr6Var = wx9.d;
                mihVarA.b = lr6Var;
                Float fValueOf = Float.valueOf(0.3f);
                nihVar.a(1300, fValueOf).b = lr6Var;
                nihVar.a(1600, fValueOf).b = lr6Var;
                return Unit.a;
            case 2:
                return Boolean.valueOf(!(((rf1) obj) instanceof n2p));
            case 3:
                return (l72) obj;
            case 4:
                obj.getClass();
                return Unit.a;
            case 5:
                return Unit.a;
            case 6:
                return AutoReloadUtilsKt.bestFunction$lambda$1((dfh) obj);
            case 7:
                return AutoReloadUtilsKt.bestFunction$lambda$3((dfh) obj);
            case 8:
                return AutoReloadUtilsKt.bestFunction$lambda$4((dfh) obj);
            case 9:
                mfy mfyVar = (mfy) obj;
                mfyVar.getClass();
                mfyVar.e();
                mfyVar.b();
                return mfyVar;
            case 10:
                return Unit.a;
            case 11:
                ofu ofuVar = (ofu) obj;
                ofuVar.getClass();
                ufu ufuVarI1 = ofuVar.i1("SELECT * FROM blocked_user_table");
                try {
                    int iT = iyi.t(ufuVarI1, "user_remote_id");
                    int iT2 = iyi.t(ufuVarI1, "requires_sync");
                    ArrayList arrayList = new ArrayList();
                    while (ufuVarI1.g1()) {
                        arrayList.add(new ye3(ufuVarI1.getLong(iT), ((int) ufuVarI1.getLong(iT2)) != 0));
                    }
                    ufuVarI1.close();
                    return arrayList;
                } catch (Throwable th) {
                    ufuVarI1.close();
                    throw th;
                }
            case 12:
                ofu ofuVar2 = (ofu) obj;
                ofuVar2.getClass();
                ufu ufuVarI2 = ofuVar2.i1("DELETE FROM blocked_user_table");
                try {
                    ufuVarI2.g1();
                    return Unit.a;
                } finally {
                    ufuVarI2.close();
                }
            case 13:
                return Unit.a;
            case 14:
                return Unit.a;
            case 15:
                jiv.k((miv) obj, 0);
                return Unit.a;
            case 16:
                wc5 wc5Var = (wc5) obj;
                wc5Var.getClass();
                return xc5.c(wc5Var);
            case 17:
                return Configuration.DefaultImpls.register$lambda$0((ContentConverter) obj);
            case 18:
                CoroutineContext.Element element = (CoroutineContext.Element) obj;
                if (element instanceof io6) {
                    return (io6) element;
                }
                return null;
            case 19:
                ofu ofuVar3 = (ofu) obj;
                ofuVar3.getClass();
                ufu ufuVarI3 = ofuVar3.i1("SELECT MAP_LAYER_DOWNLOAD.*, count(MAP_LAYER_DOWNLOAD_BUNDLE._id) as bundleCount FROM MAP_LAYER_DOWNLOAD LEFT JOIN MAP_LAYER_DOWNLOAD_BUNDLE ON MAP_LAYER_DOWNLOAD._id = MAP_LAYER_DOWNLOAD_BUNDLE.mapLayerDownloadId WHERE MAP_LAYER_DOWNLOAD.DOWNLOAD_STATUS != 2 AND MAP_LAYER_DOWNLOAD.DOWNLOAD_STATUS != 1 AND MAP_LAYER_DOWNLOAD.STORE_TYPE = 2 GROUP BY MAP_LAYER_DOWNLOAD._id");
                try {
                    int iT3 = iyi.t(ufuVarI3, "_id");
                    int iT4 = iyi.t(ufuVarI3, "MAP_LOCAL_ID");
                    int iT5 = iyi.t(ufuVarI3, "LAYER_UID");
                    int iT6 = iyi.t(ufuVarI3, "DOWNLOAD_STATUS");
                    int iT7 = iyi.t(ufuVarI3, "STORE_TYPE");
                    int iT8 = iyi.t(ufuVarI3, "TOP_LEFT_LATITUDE");
                    int iT9 = iyi.t(ufuVarI3, "TOP_LEFT_LONGITUDE");
                    int iT10 = iyi.t(ufuVarI3, "BOTTOM_RIGHT_LATITUDE");
                    int iT11 = iyi.t(ufuVarI3, "BOTTOM_RIGHT_LONGITUDE");
                    int iT12 = iyi.t(ufuVarI3, "analyticsDownloadId");
                    int iT13 = iyi.t(ufuVarI3, "attempts");
                    int iT14 = iyi.t(ufuVarI3, "mapRemoteId");
                    int iT15 = iyi.t(ufuVarI3, "mapboxStyleId");
                    int iT16 = iyi.t(ufuVarI3, "bundleCount");
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    while (ufuVarI3.g1()) {
                        long j2 = ufuVarI3.getLong(iT3);
                        long j3 = ufuVarI3.getLong(iT4);
                        String strQ0 = ufuVarI3.Q0(iT5);
                        int i = iT5;
                        int i2 = iT4;
                        int i3 = iT6;
                        int i4 = iT12;
                        int i5 = iT11;
                        s0k s0kVar = new s0k(j2, j3, strQ0, (int) ufuVarI3.getLong(iT6), (int) ufuVarI3.getLong(iT7), ufuVarI3.getDouble(iT8), ufuVarI3.getDouble(iT9), ufuVarI3.getDouble(iT10), ufuVarI3.getDouble(iT11), ufuVarI3.Q0(iT12), (int) ufuVarI3.getLong(iT13), ufuVarI3.isNull(iT14) ? null : Long.valueOf(ufuVarI3.getLong(iT14)), ufuVarI3.isNull(iT15) ? null : ufuVarI3.Q0(iT15));
                        if (ufuVarI3.isNull(iT16)) {
                            throw new IllegalStateException("The column(s) of the map value object of type 'Int' are NULL but the map's value type argument expect it to be NON-NULL");
                        }
                        int i6 = iT15;
                        int i7 = iT14;
                        int i8 = (int) ufuVarI3.getLong(iT16);
                        if (!linkedHashMap.containsKey(s0kVar)) {
                            linkedHashMap.put(s0kVar, Integer.valueOf(i8));
                        }
                        iT14 = i7;
                        iT15 = i6;
                        iT11 = i5;
                        iT6 = i3;
                        iT12 = i4;
                        iT4 = i2;
                        iT5 = i;
                    }
                    return linkedHashMap;
                } finally {
                    ufuVarI3.close();
                }
            case 20:
                ofu ofuVar4 = (ofu) obj;
                ofuVar4.getClass();
                ufu ufuVarI4 = ofuVar4.i1("SELECT * FROM MAP_LAYER_DOWNLOAD");
                try {
                    int iT17 = iyi.t(ufuVarI4, "_id");
                    int iT18 = iyi.t(ufuVarI4, "MAP_LOCAL_ID");
                    int iT19 = iyi.t(ufuVarI4, "LAYER_UID");
                    int iT20 = iyi.t(ufuVarI4, "DOWNLOAD_STATUS");
                    int iT21 = iyi.t(ufuVarI4, "STORE_TYPE");
                    int iT22 = iyi.t(ufuVarI4, "TOP_LEFT_LATITUDE");
                    int iT23 = iyi.t(ufuVarI4, "TOP_LEFT_LONGITUDE");
                    int iT24 = iyi.t(ufuVarI4, "BOTTOM_RIGHT_LATITUDE");
                    int iT25 = iyi.t(ufuVarI4, "BOTTOM_RIGHT_LONGITUDE");
                    int iT26 = iyi.t(ufuVarI4, "analyticsDownloadId");
                    int iT27 = iyi.t(ufuVarI4, "attempts");
                    int iT28 = iyi.t(ufuVarI4, "mapRemoteId");
                    int iT29 = iyi.t(ufuVarI4, "mapboxStyleId");
                    ArrayList arrayList2 = new ArrayList();
                    while (ufuVarI4.g1()) {
                        long j4 = ufuVarI4.getLong(iT17);
                        long j5 = ufuVarI4.getLong(iT18);
                        String strQ1 = ufuVarI4.Q0(iT19);
                        int i9 = iT19;
                        int i10 = iT18;
                        int i11 = iT20;
                        int i12 = iT26;
                        int i13 = iT25;
                        arrayList2.add(new s0k(j4, j5, strQ1, (int) ufuVarI4.getLong(iT20), (int) ufuVarI4.getLong(iT21), ufuVarI4.getDouble(iT22), ufuVarI4.getDouble(iT23), ufuVarI4.getDouble(iT24), ufuVarI4.getDouble(iT25), ufuVarI4.Q0(iT26), (int) ufuVarI4.getLong(iT27), ufuVarI4.isNull(iT28) ? null : Long.valueOf(ufuVarI4.getLong(iT28)), ufuVarI4.isNull(iT29) ? null : ufuVarI4.Q0(iT29)));
                        iT25 = i13;
                        iT20 = i11;
                        iT26 = i12;
                        iT18 = i10;
                        iT19 = i9;
                        break;
                    }
                    return arrayList2;
                } finally {
                    ufuVarI4.close();
                }
            case 21:
                ofu ofuVar5 = (ofu) obj;
                ofuVar5.getClass();
                ufu ufuVarI5 = ofuVar5.i1("SELECT COUNT(*) FROM STORE_TILE");
                try {
                    if (ufuVarI5.g1()) {
                        j = ufuVarI5.getLong(0);
                        break;
                    } else {
                        j = 0;
                    }
                    return Long.valueOf(j);
                } finally {
                    ufuVarI5.close();
                }
            case 22:
                ofu ofuVar6 = (ofu) obj;
                ofuVar6.getClass();
                ufu ufuVarI6 = ofuVar6.i1("DELETE FROM STORE_TILE\nWHERE NOT EXISTS( SELECT 1 FROM MAP_LAYER_DOWNLOAD_TILE WHERE MAP_LAYER_DOWNLOAD_TILE.TILE_LOCAL_ID = STORE_TILE._id)");
                try {
                    ufuVarI6.g1();
                    return Integer.valueOf(swi.z(ofuVar6));
                } finally {
                    ufuVarI6.close();
                }
            case 23:
                ((Context) obj).getClass();
                return y9a.b;
            case 24:
                return phw.g(phw.e(l7lVar, 1.0f), ((fp9) obj).b);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return phw.r(phw.c(l7lVar, 1.0f), ((fp9) obj).b);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return Boolean.TRUE;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return Boolean.TRUE;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return Unit.a;
            default:
                return Events.subscribe$lambda$0((EventDefinition) obj);
        }
    }
}
