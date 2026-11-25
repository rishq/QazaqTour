package defpackage;

import com.alltrails.alltrails.apiclient.IAllTrailsService;
import com.alltrails.model.rpc.response.UserListCollectionResponse;
import com.alltrails.model.rpc.response.UserListItemCollectionResponse;
import io.ktor.sse.ServerSentEventKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class toi implements uin, pe5 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ jpi c;
    public final /* synthetic */ long d;

    public /* synthetic */ toi(long j, jpi jpiVar) {
        this.b = (byte) 4;
        this.d = j;
        this.c = jpiVar;
    }

    @Override // defpackage.pe5
    public void d(ee5 ee5Var) {
        ee5 ee5Var2;
        byte b = this.b;
        byte b2 = 6;
        long j = this.d;
        jpi jpiVar = this.c;
        byte b3 = 0;
        byte b4 = 1;
        switch (b) {
            case 2:
                v78 v78Var = jpiVar.s;
                r020 r020VarB = ((a120) v78Var.d.U()).b(j);
                if ((r020VarB != null ? r020VarB.getRemoteId() : null) == null) {
                    toi toiVar = new toi(jpiVar, j, (byte) 5);
                    try {
                        ihn ihnVar = new ihn(szr.w("ListWorker"));
                        try {
                            toiVar.f(ihnVar);
                        } catch (Throwable th) {
                            hvo.K(th);
                            ihnVar.b(th);
                        }
                    } catch (NullPointerException e) {
                        throw e;
                    } catch (Throwable th2) {
                        hvo.K(th2);
                        eo1.E(th2);
                        NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
                        nullPointerException.initCause(th2);
                        throw nullPointerException;
                    }
                    break;
                } else {
                    r020 r020VarCopy = r020VarB.copy((1791 & 1) != 0 ? r020VarB.id : 0L, (1791 & 2) != 0 ? r020VarB.remoteId : null, (1791 & 4) != 0 ? r020VarB.listLocalId : 0L, (1791 & 8) != 0 ? r020VarB.type : null, (1791 & 16) != 0 ? r020VarB.itemRemoteId : null, (1791 & 32) != 0 ? r020VarB.itemLocalId : null, (1791 & 64) != 0 ? r020VarB.sortOrder : 0L, (1791 & 128) != 0 ? r020VarB.markedForSync : false, (1791 & 256) != 0 ? r020VarB.markedForDeletion : true, (1791 & 512) != 0 ? r020VarB.createdAt : null, (1791 & 1024) != 0 ? r020VarB.updatedAt : null);
                    a120 a120Var = (a120) v78Var.d.U();
                    a120Var.getClass();
                    r020VarCopy.getClass();
                    ((Number) khg.x0(a120Var.a, false, true, new v020(a120Var, r020VarCopy, b3))).intValue();
                    r020VarB.getClass();
                    long listLocalId = r020VarB.getListLocalId();
                    r020.b type = r020VarB.getType();
                    long id = r020VarB.getId();
                    Long remoteId = r020VarB.getRemoteId();
                    jpiVar.Y(new dpi(listLocalId, 0L, type, id, remoteId != null ? remoteId.longValue() : 0L, 0L));
                }
                ee5Var.a();
                return;
            case 3:
                v78 v78Var2 = jpiVar.s;
                fy10 fy10VarA = v78Var2.m.a(j);
                if (fy10VarA == null) {
                    ee5Var.a();
                    return;
                }
                if (fy10VarA.getRemoteId() > 0) {
                    fy10VarA.setMarkedForDeletion(true);
                    v78Var2.m.e(fy10VarA);
                    ee5Var2 = ee5Var;
                } else {
                    y.e("ListWorker", "Deleted " + ((Number) khg.x0(((a120) v78Var2.d.U()).a, false, true, new ny10(j, b2))).intValue() + " items for list " + j);
                    ee5Var2 = ee5Var;
                    new zd5(new de5(new toi(jpiVar, j, (byte) 11), (byte) 1).k(jpiVar.z), new api(new woi(ee5Var2, (byte) 1), b3), b4).e();
                }
                ee5Var2.a();
                jpiVar.Y(new dpi(fy10VarA.getLocalId(), fy10VarA.getRemoteId(), null, 0L, 0L, fy10VarA.getUserId()));
                return;
            default:
                v78 v78Var3 = jpiVar.s;
                ((Number) khg.x0(((a120) v78Var3.d.U()).a, false, true, new ny10(j, b2))).intValue();
                ly10 ly10Var = v78Var3.m;
                if (j > 0) {
                    khg.x0(ly10Var.a.a, false, true, new ny10(j, (byte) 2));
                } else {
                    ly10Var.getClass();
                }
                ee5Var.a();
                return;
        }
    }

    @Override // defpackage.uin
    public void f(ihn ihnVar) {
        UserListItemCollectionResponse userListItemCollectionResponse;
        byte b = this.b;
        byte b2 = 3;
        whn whnVar = whn.b;
        byte b3 = 16;
        byte b4 = 4;
        byte b5 = 0;
        byte b6 = 1;
        long j = this.d;
        jpi jpiVar = this.c;
        switch (b) {
            case 0:
                ArrayList arrayList = new ArrayList();
                for (int i = 1; i <= 25; i++) {
                    IAllTrailsService iAllTrailsService = jpiVar.t;
                    if (i == 1) {
                        try {
                            userListItemCollectionResponse = (UserListItemCollectionResponse) iAllTrailsService.getListItems(j).d();
                        } catch (Exception e) {
                            ihnVar.b(e);
                            return;
                        }
                    } else {
                        userListItemCollectionResponse = (UserListItemCollectionResponse) iAllTrailsService.getListItems(j, i).d();
                    }
                    if (!userListItemCollectionResponse.getUserListItems().isEmpty()) {
                        arrayList.addAll(userListItemCollectionResponse.getUserListItems());
                        y.a("ListWorker", "Fetched page " + i + " with " + userListItemCollectionResponse.getUserListItems().size() + " items for list " + j);
                    }
                    if (userListItemCollectionResponse.getUserListItems().size() != 1000) {
                        y.e("ListWorker", "Total items fetched: " + arrayList.size() + " across " + (i - 1) + " pages for list " + j);
                        ihnVar.c(arrayList);
                        ihnVar.a();
                        return;
                    }
                }
                y.e("ListWorker", "Total items fetched: " + arrayList.size() + " across " + (i - 1) + " pages for list " + j);
                ihnVar.c(arrayList);
                ihnVar.a();
                return;
            case 1:
                fy10 fy10VarA = jpiVar.s.m.a(j);
                if (fy10VarA == null) {
                    ihnVar.a();
                    return;
                }
                ihnVar.c(fy10VarA);
                if (fy10VarA.getRemoteId() > 0) {
                    fy10VarA.getRemoteId();
                }
                ihnVar.a();
                return;
            case 2:
            case 3:
            default:
                hvp hvpVar = new hvp("ListWorker", "getUserListWithItemsByRemoteId - 1001");
                jpi jpiVar2 = this.c;
                try {
                    jpiVar2.g0(1001L, this.d, false).s(new qni(new roi(hvpVar, jpiVar2, b5), (byte) 15), Integer.MAX_VALUE).b(new xhn(new yuf(ihnVar, (byte) 22), new qni(new y5i((byte) 17), b3), (byte) 1));
                    return;
                } catch (NullPointerException e2) {
                    throw e2;
                } catch (Throwable th) {
                    hvo.K(th);
                    eo1.E(th);
                    NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
                    nullPointerException.initCause(th);
                    throw nullPointerException;
                }
            case 4:
                fy10.b bVar = fy10.b.USER_CUSTOM;
                hvp hvpVar2 = new hvp("ListWorker", "getCustomListsForUserWithCounts - " + j + ServerSentEventKt.SPACE + bVar);
                ArrayList arrayListB = jpiVar.s.m.b(j, bVar);
                hvpVar2.e("Data retrieved");
                Object obj = (List) new qin(qgn.t(arrayListB).q(new qni(new y5i((byte) 23), (byte) 27)), new qni(new loi(jpiVar, b2), (byte) 28), (byte) 0).I().d();
                hvpVar2.e("Items counted");
                ihnVar.c(obj);
                ihnVar.a();
                hvpVar2.b("");
                return;
            case 5:
                v78 v78Var = jpiVar.s;
                r020 r020VarB = ((a120) v78Var.d.U()).b(j);
                if (r020VarB != null) {
                    a120 a120Var = (a120) v78Var.d.U();
                    a120Var.getClass();
                    ((Number) khg.x0(a120Var.a, false, true, new v020(a120Var, r020VarB, b6))).intValue();
                    long listLocalId = r020VarB.getListLocalId();
                    r020.b type = r020VarB.getType();
                    long id = r020VarB.getId();
                    Long remoteId = r020VarB.getRemoteId();
                    jpiVar.Y(new dpi(listLocalId, 0L, type, id, remoteId != null ? remoteId.longValue() : 0L, 0L));
                }
                ihnVar.a();
                return;
            case 6:
                hvp hvpVar3 = new hvp("ListWorker", "getListsForUser");
                jpi jpiVar3 = this.c;
                IAllTrailsService iAllTrailsService2 = jpiVar3.t;
                long j2 = this.d;
                ehn ehnVarW = iAllTrailsService2.getListsForUser(j2).y(whnVar).E(jpiVar3.x).w(jpiVar3.y);
                UserListCollectionResponse userListCollectionResponse = UserListCollectionResponse.NONE;
                cn1.d0(userListCollectionResponse, "defaultItem is null");
                cn1.k0(new shn(ehnVarW, qgn.u(userListCollectionResponse), b6), new pni(ihnVar, (byte) 4), null, new soi(hvpVar3, ihnVar, jpiVar3, j2), 2);
                return;
            case 7:
                hvp hvpVar4 = new hvp("ListWorker", "getAllListsAndMatchingItemForUserRemoteId");
                qhn qhnVarH0 = jpiVar.h0(j, fy10.b.USER_CUSTOM);
                Iterable iterable = (Iterable) jpiVar.h0(j, fy10.b.USER_BUILT_IN).I().d();
                api apiVar = new api(new pbf(hvpVar4, b3), b6);
                cn1.d0(iterable, "other is null");
                cn1.j0(new yjn(qhnVarH0, iterable, apiVar), new pni(ihnVar, (byte) 5), new epi(0, ihnVar, vhn.class, "onComplete", "onComplete()V", 0), new voi(jpiVar, hvpVar4, ihnVar));
                return;
            case 8:
                jpiVar.s.Q(this.d, 0L, "lists");
                ihnVar.c(Unit.a);
                return;
            case 9:
                ehn ehnVarW2 = jpiVar.t.copyList(j).y(whnVar).E(jpiVar.x).w(jpiVar.y);
                UserListCollectionResponse userListCollectionResponse2 = UserListCollectionResponse.NONE;
                cn1.d0(userListCollectionResponse2, "defaultItem is null");
                oin oinVarU = qgn.u(userListCollectionResponse2);
                vnh vnhVar = new vnh(new moi(new nwh(jpiVar, ihnVar, b3), b2), new moi(new pni(ihnVar, (byte) 6), b4), cn1.e);
                try {
                    rc2 rc2Var = new rc2(vnhVar, oinVarU);
                    vnhVar.c((e74) rc2Var.e);
                    ehnVarW2.b(rc2Var);
                    return;
                } catch (NullPointerException e3) {
                    throw e3;
                } catch (Throwable th2) {
                    hvo.K(th2);
                    eo1.E(th2);
                    NullPointerException nullPointerException2 = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
                    nullPointerException2.initCause(th2);
                    throw nullPointerException2;
                }
            case 10:
                new qin(jpiVar.f0(j), new api(new loi(jpiVar, b4), b4), (byte) 0).b(new yuf(ihnVar, (byte) 22));
                return;
        }
    }

    public /* synthetic */ toi(jpi jpiVar, long j, byte b) {
        this.b = b;
        this.c = jpiVar;
        this.d = j;
    }
}
