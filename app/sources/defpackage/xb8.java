package defpackage;

import ch.qos.logback.core.joran.action.Action;
import io.ktor.client.plugins.DefaultRequest;
import io.ktor.http.URLBuilder;
import io.ktor.network.sockets.DatagramSendChannelKt;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class xb8 implements Function1 {
    public final /* synthetic */ byte b;

    public /* synthetic */ xb8(ed8 ed8Var) {
        this.b = (byte) 10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        Long lValueOf;
        String str;
        String strH0;
        String str2 = null;
        switch (this.b) {
            case 0:
                ofu ofuVar = (ofu) obj;
                ofuVar.getClass();
                ufu ufuVarI1 = ofuVar.i1("\n                SELECT parks.*,\n                       COUNT(views.park_canonical_id) AS park_views\n                FROM table_park_bounds parks\n                LEFT JOIN table_welcome_to_park_views views ON parks.park_canonical_id = views.park_canonical_id\n                GROUP BY parks.park_canonical_id\n                ORDER BY parks.name\n            ");
                try {
                    int iG = syi.G(ufuVarI1, "park_canonical_id");
                    int iG2 = syi.G(ufuVarI1, "name");
                    int iG3 = syi.G(ufuVarI1, "latitude");
                    int iG4 = syi.G(ufuVarI1, "longitude");
                    int iG5 = syi.G(ufuVarI1, "radius");
                    int iG6 = syi.G(ufuVarI1, "asset_name");
                    int iG7 = syi.G(ufuVarI1, "park_views");
                    ArrayList arrayList = new ArrayList();
                    while (ufuVarI1.g1()) {
                        arrayList.add(new p6p(new wqa(ufuVarI1.getLong(iG), ufuVarI1.Q0(iG2), ufuVarI1.getDouble(iG3), ufuVarI1.getDouble(iG4), ufuVarI1.getDouble(iG5), ufuVarI1.isNull(iG6) ? null : ufuVarI1.Q0(iG6)), (int) ufuVarI1.getLong(iG7)));
                        break;
                    }
                    return arrayList;
                } finally {
                    ufuVarI1.close();
                }
            case 1:
                ofu ofuVar2 = (ofu) obj;
                ofuVar2.getClass();
                ufu ufuVarI2 = ofuVar2.i1("DELETE FROM table_route_directions");
                try {
                    ufuVarI2.g1();
                    return Unit.a;
                } finally {
                    ufuVarI2.close();
                }
            case 2:
                ofu ofuVar3 = (ofu) obj;
                ofuVar3.getClass();
                ufu ufuVarI3 = ofuVar3.i1("\n                DELETE FROM table_park_stamp\n            ");
                try {
                    ufuVarI3.g1();
                    return Unit.a;
                } finally {
                    ufuVarI3.close();
                }
            case 3:
                ofu ofuVar4 = (ofu) obj;
                ofuVar4.getClass();
                ufu ufuVarI4 = ofuVar4.i1("\n                UPDATE table_observation SET default_name = NULL\n                WHERE canonical_id IS NOT NULL\n            ");
                try {
                    ufuVarI4.g1();
                    return Integer.valueOf(swi.z(ofuVar4));
                } finally {
                    ufuVarI4.close();
                }
            case 4:
                ofu ofuVar5 = (ofu) obj;
                ofuVar5.getClass();
                ufu ufuVarI5 = ofuVar5.i1("\n                 DELETE FROM table_observation\n                 WHERE canonical_id IS NOT NULL\n             ");
                try {
                    ufuVarI5.g1();
                    return Unit.a;
                } finally {
                    ufuVarI5.close();
                }
            case 5:
                ofu ofuVar6 = (ofu) obj;
                ofuVar6.getClass();
                ufu ufuVarI6 = ofuVar6.i1("DELETE FROM table_park_bounds");
                try {
                    ufuVarI6.g1();
                    return Unit.a;
                } finally {
                    ufuVarI6.close();
                }
            case 6:
                ofu ofuVar7 = (ofu) obj;
                ofuVar7.getClass();
                ufu ufuVarI7 = ofuVar7.i1("SELECT * FROM table_park_bounds ORDER BY name");
                try {
                    int iG8 = syi.G(ufuVarI7, "park_canonical_id");
                    int iG9 = syi.G(ufuVarI7, "name");
                    int iG10 = syi.G(ufuVarI7, "latitude");
                    int iG11 = syi.G(ufuVarI7, "longitude");
                    int iG12 = syi.G(ufuVarI7, "radius");
                    int iG13 = syi.G(ufuVarI7, "asset_name");
                    ArrayList arrayList2 = new ArrayList();
                    while (ufuVarI7.g1()) {
                        arrayList2.add(new wqa(ufuVarI7.getLong(iG8), ufuVarI7.Q0(iG9), ufuVarI7.getDouble(iG10), ufuVarI7.getDouble(iG11), ufuVarI7.getDouble(iG12), ufuVarI7.isNull(iG13) ? null : ufuVarI7.Q0(iG13)));
                        break;
                    }
                    return arrayList2;
                } finally {
                    ufuVarI7.close();
                }
            case 7:
                ofu ofuVar8 = (ofu) obj;
                ofuVar8.getClass();
                ufu ufuVarI8 = ofuVar8.i1("\n                SELECT * FROM table_smart_download ORDER BY lastAccessedTimestamp DESC\n            ");
                try {
                    int iG14 = syi.G(ufuVarI8, "canonicalTrailId");
                    int iG15 = syi.G(ufuVarI8, "lastAccessedTimestamp");
                    ArrayList arrayList3 = new ArrayList();
                    while (ufuVarI8.g1()) {
                        arrayList3.add(new hc8(ufuVarI8.getLong(iG14), ufuVarI8.getLong(iG15)));
                    }
                    ufuVarI8.close();
                    return arrayList3;
                } catch (Throwable th) {
                    ufuVarI8.close();
                    throw th;
                }
            case 8:
                ofu ofuVar9 = (ofu) obj;
                ofuVar9.getClass();
                ufu ufuVarI9 = ofuVar9.i1("\n            SELECT _rowId\n            FROM table_area_download_request\n            ORDER BY _rowId DESC\n            LIMIT 1\n            ");
                try {
                    if (ufuVarI9.g1() && !ufuVarI9.isNull(0)) {
                        lValueOf = Long.valueOf(ufuVarI9.getLong(0));
                        break;
                    } else {
                        lValueOf = null;
                    }
                    return lValueOf;
                } finally {
                    ufuVarI9.close();
                }
            case 9:
                ofu ofuVar10 = (ofu) obj;
                ofuVar10.getClass();
                ufu ufuVarI10 = ofuVar10.i1("\n                SELECT * FROM table_smart_download ORDER BY lastAccessedTimestamp DESC\n            ");
                try {
                    int iG16 = syi.G(ufuVarI10, "canonicalTrailId");
                    int iG17 = syi.G(ufuVarI10, "lastAccessedTimestamp");
                    ArrayList arrayList4 = new ArrayList();
                    while (ufuVarI10.g1()) {
                        arrayList4.add(new hc8(ufuVarI10.getLong(iG16), ufuVarI10.getLong(iG17)));
                    }
                    ufuVarI10.close();
                    return arrayList4;
                } catch (Throwable th2) {
                    ufuVarI10.close();
                    throw th2;
                }
            case 10:
                ws10 ws10Var = (ws10) obj;
                ws10Var.getClass();
                bqj bqjVar = new bqj();
                m930 m930Var = ws10Var.a;
                bqjVar.put("user.logged_in", String.valueOf(ws10Var.t()));
                if (ws10Var.t()) {
                    bqjVar.put("user.id", String.valueOf(ws10Var.p()));
                    onx onxVar = ws10Var.i().a;
                    if (Intrinsics.f(onxVar, jnx.INSTANCE)) {
                        str = "free";
                    } else if (Intrinsics.f(onxVar, mnx.INSTANCE)) {
                        str = "pro";
                    } else {
                        if (!Intrinsics.f(onxVar, lnx.INSTANCE)) {
                            k530.a();
                            return null;
                        }
                        str = "peak";
                    }
                    bqjVar.put("user.type", str);
                    bqjVar.put("user.auth_type", ws10Var.b());
                    bqjVar.put("user.uses_metric", String.valueOf(ws10Var.u()));
                    String strK = ws10Var.k();
                    if (strK == null || StringsKt.T(strK)) {
                        strK = null;
                    }
                    bqjVar.put("user.country", strK);
                    ct10 ct10VarI = m930Var.i();
                    String strM0 = ct10VarI != null ? ct10VarI.m0() : null;
                    if (strM0 == null || StringsKt.T(strM0)) {
                        strM0 = null;
                    }
                    bqjVar.put("user.region", strM0);
                    ct10 ct10VarI2 = m930Var.i();
                    if (ct10VarI2 == null || (strH0 = ct10VarI2.h0()) == null) {
                        strH0 = "";
                    }
                } else {
                    bqjVar.put("user.id", null);
                    bqjVar.put("user.type", null);
                    bqjVar.put("user.auth_type", null);
                    bqjVar.put("user.uses_metric", null);
                    bqjVar.put("user.country", null);
                    bqjVar.put("user.region", null);
                }
                return bqjVar.b();
            case 11:
                ofu ofuVar11 = (ofu) obj;
                ofuVar11.getClass();
                ufu ufuVarI11 = ofuVar11.i1("DELETE FROM table_log_property WHERE scope = 'session' AND sessionId NOT IN (SELECT sessionId FROM table_log_session)");
                try {
                    ufuVarI11.g1();
                    return Integer.valueOf(swi.z(ofuVar11));
                } finally {
                    ufuVarI11.close();
                }
            case 12:
                ofu ofuVar12 = (ofu) obj;
                ofuVar12.getClass();
                ufu ufuVarI12 = ofuVar12.i1("DELETE FROM table_log_property WHERE scope = 'process' AND processId NOT IN (SELECT processId FROM table_log_session)");
                try {
                    ufuVarI12.g1();
                    return Integer.valueOf(swi.z(ofuVar12));
                } finally {
                    ufuVarI12.close();
                }
            case 13:
                ofu ofuVar13 = (ofu) obj;
                ofuVar13.getClass();
                ufu ufuVarI13 = ofuVar13.i1("SELECT * FROM table_log_property");
                try {
                    int iG18 = syi.G(ufuVarI13, "_rowId");
                    int iG19 = syi.G(ufuVarI13, "timestamp");
                    int iG20 = syi.G(ufuVarI13, Action.KEY_ATTRIBUTE);
                    int iG21 = syi.G(ufuVarI13, "value");
                    int iG22 = syi.G(ufuVarI13, "subsystem");
                    int iG23 = syi.G(ufuVarI13, "category");
                    int iG24 = syi.G(ufuVarI13, Action.SCOPE_ATTRIBUTE);
                    int iG25 = syi.G(ufuVarI13, "sessionId");
                    int iG26 = syi.G(ufuVarI13, "processId");
                    int iG27 = syi.G(ufuVarI13, "threadId");
                    int iG28 = syi.G(ufuVarI13, "sourceInfo_file");
                    int iG29 = syi.G(ufuVarI13, "sourceInfo_function");
                    int iG30 = syi.G(ufuVarI13, "sourceInfo_line");
                    ArrayList arrayList5 = new ArrayList();
                    while (ufuVarI13.g1()) {
                        int i = iG18;
                        int i2 = iG19;
                        int i3 = iG20;
                        arrayList5.add(new bqa(ufuVarI13.getLong(iG18), ufuVarI13.getLong(iG19), ufuVarI13.Q0(iG20), ufuVarI13.isNull(iG21) ? str2 : ufuVarI13.Q0(iG21), ufuVarI13.Q0(iG22), ufuVarI13.Q0(iG23), new pe8(ufuVarI13.Q0(iG28), ufuVarI13.Q0(iG29), (int) ufuVarI13.getLong(iG30)), ufuVarI13.Q0(iG24), ufuVarI13.isNull(iG25) ? str2 : Long.valueOf(ufuVarI13.getLong(iG25)), ufuVarI13.isNull(iG26) ? str2 : ufuVarI13.Q0(iG26), ufuVarI13.isNull(iG27) ? str2 : ufuVarI13.Q0(iG27)));
                        iG18 = i;
                        iG19 = i2;
                        iG20 = i3;
                        str2 = null;
                        break;
                    }
                    return arrayList5;
                } finally {
                    ufuVarI13.close();
                }
            case 14:
                return DatagramSendChannelKt.CLOSED$lambda$0((Throwable) obj);
            case 15:
                return DatagramSendChannelKt.CLOSED_INVOKED$lambda$1((Throwable) obj);
            case 16:
                ((Exception) obj).getClass();
                return Unit.a;
            case 17:
                ((IOException) obj).getClass();
                return Unit.a;
            case 18:
                m0i m0iVar = (m0i) obj;
                m0iVar.getClass();
                Iterator it = new IntRange(1, 7, 1).iterator();
                while (((oug) it).d) {
                    m0i.e(m0iVar, Integer.valueOf(((hug) it).nextInt()), null, cm60.b, 2);
                }
                return Unit.a;
            case 19:
                ((bt9) obj).getClass();
                return Unit.a;
            case 20:
                kf8 kf8Var = (kf8) obj;
                kf8Var.getClass();
                return kf8Var.b();
            case 21:
                bt9 bt9Var = (bt9) obj;
                bt9Var.getClass();
                cf8 cf8Var = cf8.b;
                ((nqw) cf8.f).setValue(bt9Var);
                return Unit.a;
            case 22:
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                String str3 = gi8.a.contains(entry.getKey()) ? "[REDACTED]" : (String) entry.getValue();
                return entry.getKey() + " : " + str3;
            case 23:
                mj8 mj8Var = (mj8) obj;
                mj8Var.getClass();
                return mj8Var.a();
            case 24:
                mj8 mj8Var2 = (mj8) obj;
                mj8Var2.getClass();
                return mj8Var2.a();
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                List list = (List) obj;
                Object obj2 = list.get(0);
                obj2.getClass();
                int iIntValue = ((Integer) obj2).intValue();
                Object obj3 = list.get(1);
                obj3.getClass();
                return new yp8(iIntValue, ((Float) obj3).floatValue(), new xp8(list, (byte) 0));
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return DefaultRequest.DefaultRequestBuilder.url$lambda$0((URLBuilder) obj);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                List list2 = (List) obj;
                list2.getClass();
                return list2;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                l8 l8Var = (l8) obj;
                l8Var.getClass();
                switch (a39.a[l8Var.ordinal()]) {
                    case 1:
                    case 10:
                        return "Close";
                    case 2:
                        return "Collapse";
                    case 3:
                        return "Dismiss";
                    case 4:
                        return "Drag Handle";
                    case 5:
                        return "Expand";
                    case 6:
                        return "Half expand";
                    case 7:
                        return "Expand Contextual Action Menu";
                    case 8:
                        return "More options";
                    case 9:
                        return "See more options";
                    case 11:
                        return "Close the popover";
                    case 12:
                        return "Clear";
                    case 13:
                        return "Clear the search box";
                    case 14:
                        return "End Value";
                    case 15:
                        return "Start Value";
                    case 16:
                        return "View Password";
                    case 17:
                        return "Change password visibility";
                    case 18:
                        return "Bar Graph";
                    case 19:
                        return "Line Graph";
                    default:
                        k530.a();
                        return null;
                }
            default:
                return Unit.a;
        }
    }

    public /* synthetic */ xb8(byte b) {
        this.b = b;
    }
}
