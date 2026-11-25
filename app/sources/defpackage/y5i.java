package defpackage;

import com.alltrails.model.rpc.response.UserListCollectionResponse;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class y5i implements Function1 {
    public final /* synthetic */ byte b;

    public /* synthetic */ y5i(byte b) {
        this.b = b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        byte b = this.b;
        whn whnVar = whn.b;
        String str = "ListWorker";
        Object uriVar = null;
        byte b2 = 1;
        switch (b) {
            case 0:
                return Unit.a;
            case 1:
                return Unit.a;
            case 2:
                zi8 zi8Var = (zi8) obj;
                zi8Var.getClass();
                List listJ = iz4.j("list", "lists");
                listJ.getClass();
                zi8Var.c(new hj8("listPrefix", listJ), new ej8("listSlug"));
                List listJ2 = iz4.j("list", "lists");
                listJ2.getClass();
                zi8Var.d(new hj8("listPrefix", listJ2), new ej8("listSlug"));
                List listJ3 = iz4.j("list", "lists");
                listJ3.getClass();
                hj8 hj8Var = new hj8("listPrefix", listJ3);
                ej8 ej8Var = new ej8("listSlug");
                gj8 gj8Var = gj8.a;
                zi8Var.d(gj8Var, hj8Var, ej8Var);
                cj8 cj8Var = new cj8("explore");
                List listJ4 = iz4.j("list", "lists");
                listJ4.getClass();
                zi8Var.c(cj8Var, new hj8("listPrefix", listJ4), new ej8("listSlug"));
                cj8 cj8Var2 = new cj8("explore");
                List listJ5 = iz4.j("list", "lists");
                listJ5.getClass();
                zi8Var.d(cj8Var2, new hj8("listPrefix", listJ5), new ej8("listSlug"));
                cj8 cj8Var3 = new cj8("explore");
                List listJ6 = iz4.j("list", "lists");
                listJ6.getClass();
                zi8Var.d(gj8Var, cj8Var3, new hj8("listPrefix", listJ6), new ej8("listSlug"));
                return Unit.a;
            case 3:
                return Unit.a;
            case 4:
                return Unit.a;
            case 5:
                b40 b40Var = (b40) obj;
                if (b40Var != null) {
                    return b40Var.getRoutes();
                }
                return null;
            case 6:
                return ((xwt) obj).getLineSegments();
            case 7:
                vtq polyline = ((bci) obj).getPolyline();
                if (polyline != null) {
                    return polyline.toPolylineData();
                }
                return null;
            case 8:
                mfy mfyVar = (mfy) obj;
                mfyVar.getClass();
                mfyVar.c();
                mfyVar.d();
                mfyVar.f();
                mfyVar.a();
                mfyVar.e();
                return mfyVar;
            case 9:
                gwh gwhVar = (gwh) obj;
                gwhVar.getClass();
                gwh.g(gwhVar, 2, null, cvt.c, 14);
                return Unit.a;
            case 10:
                ((twh) obj).getClass();
                return new d5f(pjf.m(2));
            case 11:
                ((twh) obj).getClass();
                return new d5f(pjf.m(2));
            case 12:
                sli sliVar = (sli) obj;
                sliVar.getClass();
                return sliVar.b();
            case 13:
                fy10 fy10Var = (fy10) obj;
                fy10Var.getClass();
                return Long.valueOf(fy10Var.getRemoteId());
            case 14:
                UserListCollectionResponse.NetworkUserList networkUserList = (UserListCollectionResponse.NetworkUserList) obj;
                networkUserList.getClass();
                return Long.valueOf(networkUserList.getRemoteId());
            case 15:
                List list = (List) obj;
                list.getClass();
                return qgn.t(list);
            case 16:
                fy10 fy10Var2 = (fy10) obj;
                fy10Var2.getClass();
                Integer order = fy10Var2.getOrder();
                return Integer.valueOf(order != null ? order.intValue() : 0);
            case 17:
                h220 h220Var = (h220) obj;
                h220Var.getClass();
                return new d220(h220Var, null);
            case 18:
                Throwable th = (Throwable) obj;
                th.getClass();
                y.b("ListWorker", "Error getListByRemoteId for reconcileUserListWithTrailRemoteIds", th);
                return whnVar;
            case 19:
                Throwable th2 = (Throwable) obj;
                th2.getClass();
                new pnk(str, "Error iterating user list items", b2).accept(th2);
                return Unit.a;
            case 20:
                Throwable th3 = (Throwable) obj;
                th3.getClass();
                y.b("ListWorker", "Error getListByRemoteId for getCompletedListWithItemsByUserRemoteId", th3);
                return whnVar;
            case 21:
                fy10 fy10Var3 = (fy10) obj;
                fy10Var3.getClass();
                return Boolean.valueOf(!fy10Var3.getMarkedForDeletion());
            case 22:
                h220 h220Var2 = (h220) obj;
                h220Var2.getClass();
                h220Var2.a.getItemCountBreakdown().putAll(i220.b(h220Var2));
                return h220Var2;
            case 23:
                fy10 fy10Var4 = (fy10) obj;
                fy10Var4.getClass();
                return Boolean.valueOf(!fy10Var4.getMarkedForDeletion());
            case 24:
                y.b("ListWorker", "Error getCompletedListItemsForUserRemoteId for getCompletedListWithItemsByUserRemoteId", (Throwable) obj);
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return Integer.valueOf(((Boolean) obj).booleanValue() ? 0 : 8);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ofu ofuVar = (ofu) obj;
                ofuVar.getClass();
                ufu ufuVarI1 = ofuVar.i1("SELECT * FROM lifelines WHERE remoteId IS NOT NULL AND timeMarkedSafe IS NULL");
                try {
                    int iG = syi.G(ufuVarI1, "id");
                    int iG2 = syi.G(ufuVarI1, "dataUid");
                    int iG3 = syi.G(ufuVarI1, "remoteId");
                    int iG4 = syi.G(ufuVarI1, "mapRemoteId");
                    int iG5 = syi.G(ufuVarI1, "startTime");
                    int iG6 = syi.G(ufuVarI1, "endTime");
                    int iG7 = syi.G(ufuVarI1, "timeMarkedSafe");
                    int iG8 = syi.G(ufuVarI1, "activityUid");
                    int iG9 = syi.G(ufuVarI1, "sessionUrl");
                    if (ufuVarI1.g1()) {
                        uriVar = new uri(ufuVarI1.getLong(iG), ufuVarI1.Q0(iG2), ufuVarI1.isNull(iG3) ? null : Long.valueOf(ufuVarI1.getLong(iG3)), ufuVarI1.isNull(iG4) ? null : Long.valueOf(ufuVarI1.getLong(iG4)), ufuVarI1.Q0(iG5), ufuVarI1.isNull(iG6) ? null : ufuVarI1.Q0(iG6), ufuVarI1.isNull(iG7) ? null : ufuVarI1.Q0(iG7), ufuVarI1.Q0(iG8), ufuVarI1.isNull(iG9) ? null : ufuVarI1.Q0(iG9));
                    }
                    return uriVar;
                } finally {
                    ufuVarI1.close();
                }
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ofu ofuVar2 = (ofu) obj;
                ofuVar2.getClass();
                ufu ufuVarI2 = ofuVar2.i1("SELECT * FROM lifelines WHERE remoteId IS NOT NULL AND timeMarkedSafe IS NULL");
                try {
                    int iG10 = syi.G(ufuVarI2, "id");
                    int iG11 = syi.G(ufuVarI2, "dataUid");
                    int iG12 = syi.G(ufuVarI2, "remoteId");
                    int iG13 = syi.G(ufuVarI2, "mapRemoteId");
                    int iG14 = syi.G(ufuVarI2, "startTime");
                    int iG15 = syi.G(ufuVarI2, "endTime");
                    int iG16 = syi.G(ufuVarI2, "timeMarkedSafe");
                    int iG17 = syi.G(ufuVarI2, "activityUid");
                    int iG18 = syi.G(ufuVarI2, "sessionUrl");
                    ArrayList arrayList = new ArrayList();
                    while (ufuVarI2.g1()) {
                        arrayList.add(new uri(ufuVarI2.getLong(iG10), ufuVarI2.Q0(iG11), ufuVarI2.isNull(iG12) ? null : Long.valueOf(ufuVarI2.getLong(iG12)), ufuVarI2.isNull(iG13) ? null : Long.valueOf(ufuVarI2.getLong(iG13)), ufuVarI2.Q0(iG14), ufuVarI2.isNull(iG15) ? null : ufuVarI2.Q0(iG15), ufuVarI2.isNull(iG16) ? null : ufuVarI2.Q0(iG16), ufuVarI2.Q0(iG17), ufuVarI2.isNull(iG18) ? null : ufuVarI2.Q0(iG18)));
                        break;
                    }
                    return arrayList;
                } finally {
                    ufuVarI2.close();
                }
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ((v13) obj).getClass();
                return Unit.a;
            default:
                rdt rdtVar = (rdt) obj;
                rdtVar.getClass();
                rdtVar.r(180.0f);
                return Unit.a;
        }
    }
}
