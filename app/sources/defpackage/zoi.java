package defpackage;

import com.qazaqtour.qazaqtour.apiclient.IQazaqTourMapCreationService;
import com.qazaqtour.model.rpc.response.TileCacheAreaCollectionResponse;
import java.time.Instant;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class zoi implements pe5 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ zoi(jpi jpiVar, long j, long j2, r020.b bVar, Long l) {
        this.e = jpiVar;
        this.c = j;
        this.d = j2;
        this.f = bVar;
        this.g = l;
    }

    @Override // defpackage.pe5
    public final void d(ee5 ee5Var) {
        byte b = this.b;
        Object obj = this.g;
        Object obj2 = this.f;
        Object obj3 = this.e;
        switch (b) {
            case 0:
                jpi jpiVar = (jpi) obj3;
                r020.b bVar = (r020.b) obj2;
                Long l = (Long) obj;
                v78 v78Var = jpiVar.s;
                bvt bvtVar = ((a120) v78Var.d.U()).a;
                long j = this.c;
                long j2 = this.d;
                r020 r020Var = (r020) khg.x0(bvtVar, true, false, new lb8((byte) 6, j, j2));
                if (r020Var != null) {
                    if (r020Var.getMarkedForDeletion()) {
                        r020 r020VarCopy = r020Var.copy((1791 & 1) != 0 ? r020Var.id : 0L, (1791 & 2) != 0 ? r020Var.remoteId : null, (1791 & 4) != 0 ? r020Var.listLocalId : 0L, (1791 & 8) != 0 ? r020Var.type : null, (1791 & 16) != 0 ? r020Var.itemRemoteId : null, (1791 & 32) != 0 ? r020Var.itemLocalId : null, (1791 & 64) != 0 ? r020Var.sortOrder : 0L, (1791 & 128) != 0 ? r020Var.markedForSync : true, (1791 & 256) != 0 ? r020Var.markedForDeletion : false, (1791 & 512) != 0 ? r020Var.createdAt : null, (1791 & 1024) != 0 ? r020Var.updatedAt : null);
                        r020VarCopy.getClass();
                        qoi qoiVar = new qoi(jpiVar, r020VarCopy, (byte) 0);
                        try {
                            ihn ihnVar = new ihn(szr.w("ListWorker"));
                            try {
                                qoiVar.f(ihnVar);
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
                    } else {
                        y.e("ListWorker", "Attempting to add item when an undeleted list item already exists " + r020Var);
                    }
                    break;
                } else {
                    qoi qoiVar2 = new qoi(jpiVar, new r020(0L, null, j, bVar, Long.valueOf(j2), l, ((Number) khg.x0(((a120) v78Var.d.U()).a, true, false, new ny10(j, (byte) 7))).longValue() + 1, true, false, Instant.now(), Instant.now(), 256, null), (byte) 0);
                    try {
                        ihn ihnVar2 = new ihn(szr.w("ListWorker"));
                        try {
                            qoiVar2.f(ihnVar2);
                        } catch (Throwable th3) {
                            hvo.K(th3);
                            ihnVar2.b(th3);
                        }
                    } catch (NullPointerException e2) {
                        throw e2;
                    } catch (Throwable th4) {
                        hvo.K(th4);
                        eo1.E(th4);
                        NullPointerException nullPointerException2 = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
                        nullPointerException2.initCause(th4);
                        throw nullPointerException2;
                    }
                    break;
                }
                ee5Var.a();
                return;
            default:
                egk egkVar = (egk) obj;
                IQazaqTourMapCreationService.TileCacheAreaRequest tileCacheAreaRequest = new IQazaqTourMapCreationService.TileCacheAreaRequest();
                tileCacheAreaRequest.tileLayerUid = (String) obj3;
                tileCacheAreaRequest.boundsPolyline = (String) obj2;
                qgn<TileCacheAreaCollectionResponse> qgnVarCreateTileCacheArea = egkVar.b.createTileCacheArea(this.c, tileCacheAreaRequest, syx.a);
                qgnVarCreateTileCacheArea.getClass();
                cn1.k0(ln1.l0(qgnVarCreateTileCacheArea), new bgk(egkVar, ee5Var, (byte) 0), null, new cgk(egkVar, this.d, ee5Var, (byte) 0), 2);
                return;
        }
    }

    public /* synthetic */ zoi(String str, String str2, egk egkVar, long j, long j2) {
        this.e = str;
        this.f = str2;
        this.g = egkVar;
        this.c = j;
        this.d = j2;
    }
}
