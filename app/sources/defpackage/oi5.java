package defpackage;

import com.alltrails.alltrails.community.connections.connectpage.ConnectionsFragment;
import io.ktor.http.cio.ConnectionOptions;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class oi5 implements Function1 {
    public final /* synthetic */ byte b;

    public /* synthetic */ oi5(byte b) {
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = 8;
        switch (this.b) {
            case 0:
                String str = (String) obj;
                str.getClass();
                y.a("BucketImage", "bestMatchSize: ".concat(str));
                return Unit.a;
            case 1:
                aub aubVar = (aub) obj;
                aubVar.getClass();
                return tos.a.b(aubVar.getClass());
            case 2:
                ((qc1) obj).getClass();
                return bpa.n(new oi5((byte) 9));
            case 3:
                ((qc1) obj).getClass();
                return w1b.b;
            case 4:
                ((qc1) obj).getClass();
                return bpa.n(new z9((byte) 6));
            case 5:
                ((qc1) obj).getClass();
                return bpa.r(new z9((byte) 6));
            case 6:
                ((qc1) obj).getClass();
                return bpa.n(new z9((byte) 6));
            case 7:
                ((qc1) obj).getClass();
                return bpa.r(new z9((byte) 6));
            case 8:
                return Integer.valueOf(-((Integer) obj).intValue());
            case 9:
                return Integer.valueOf(-((Integer) obj).intValue());
            case 10:
                ool oolVar = (ool) obj;
                oolVar.getClass();
                oolVar.b = true;
                return Unit.a;
            case 11:
                ool oolVar2 = (ool) obj;
                oolVar2.getClass();
                oolVar2.b = true;
                return Unit.a;
            case 12:
                ((qc1) obj).getClass();
                return ipa.b;
            case 13:
                ((qc1) obj).getClass();
                return bpa.r(new oi5(b));
            case 14:
                z36 z36Var = (z36) obj;
                z36Var.getClass();
                return yg8.t(z36Var);
            case 15:
                z36 z36Var2 = (z36) obj;
                z36Var2.getClass();
                return Boolean.valueOf(z36Var2.b());
            case 16:
                ((Throwable) obj).getClass();
                return z36.d;
            case 17:
                y36 y36Var = (y36) obj;
                y36Var.getClass();
                z36 z36Var3 = z36.c;
                return fos.x(y36Var);
            case 18:
                return Integer.valueOf(ConnectionOptions.knownTypes$lambda$1((Pair) obj));
            case 19:
                r26 r26Var = (r26) obj;
                r26Var.getClass();
                return r26Var.a;
            case 20:
                List list = (List) obj;
                list.getClass();
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list) {
                    d26 d26Var = (d26) obj2;
                    if (!d26Var.isLoading() && d26Var.getConnection().getConnectionStatuses().contains(u26.FollowRequestedBy)) {
                        arrayList.add(obj2);
                    }
                }
                return arrayList;
            case 21:
                List list2 = (List) obj;
                list2.getClass();
                return new n56(list2.size(), CollectionsKt.F0(8, list2));
            case 22:
                List list3 = (List) obj;
                list3.getClass();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj3 : list3) {
                    if (!((d26) obj3).isLoading()) {
                        arrayList2.add(obj3);
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                for (Object obj4 : arrayList2) {
                    if (((d26) obj4).getConnection().getConnectionStatuses().contains(u26.FollowRequestedBy)) {
                        arrayList3.add(obj4);
                    }
                }
                return arrayList3;
            case 23:
                qyi qyiVar = (qyi) obj;
                qyiVar.getClass();
                return new r26(qyiVar);
            case 24:
                Map map = (Map) obj;
                map.getClass();
                return CollectionsKt.M0(map.values());
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                Map map2 = (Map) obj;
                map2.getClass();
                return sjk.m(map2);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                Map map3 = (Map) obj;
                map3.getClass();
                return new q56(map3);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                List list4 = (List) obj;
                list4.getClass();
                List<d26> list5 = list4;
                ArrayList arrayList4 = new ArrayList(jz4.q(10, list5));
                for (d26 d26Var2 : list5) {
                    arrayList4.add(new Pair(Long.valueOf(d26Var2.getUserRemoteId()), d26Var2));
                }
                return sjk.l(arrayList4);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                b66 b66Var = (b66) obj;
                vs5 vs5Var = ConnectionsFragment.r;
                b66Var.getClass();
                return b66Var.d;
            default:
                b66 b66Var2 = (b66) obj;
                vs5 vs5Var2 = ConnectionsFragment.r;
                b66Var2.getClass();
                return b66Var2.c;
        }
    }
}
