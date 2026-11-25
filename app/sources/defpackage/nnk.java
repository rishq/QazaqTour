package defpackage;

import com.alltrails.model.rpc.request.UpdateProfileRequest;
import com.alltrails.model.rpc.response.BaseResponse;
import com.alltrails.model.rpc.response.UserCollectionResponse;
import io.netty.handler.codec.http.HttpConstants;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class nnk implements uin {
    public final /* synthetic */ byte b;
    public final /* synthetic */ qnk c;

    public /* synthetic */ nnk(qnk qnkVar, byte b) {
        this.b = b;
        this.c = qnkVar;
    }

    @Override // defpackage.uin
    public final void f(ihn ihnVar) {
        byte b = this.b;
        final qnk qnkVar = this.c;
        switch (b) {
            case 0:
                ofy ofyVar = qnkVar.h;
                ofyVar.a().a(qnk.q, "syncServerToDevice", Collections.EMPTY_MAP, Collections.EMPTY_SET);
                try {
                    qnkVar.o.c().k(tvu.b).g(tvu.c).d();
                    ihnVar.a();
                } catch (Exception e) {
                    ofyVar.a().e(qnk.q, "syncServerToDevice Failed", e, Collections.EMPTY_MAP, Collections.EMPTY_SET);
                    ihnVar.b(e);
                    return;
                }
                break;
            default:
                p920 p920Var = qnkVar.o;
                ofy ofyVar2 = qnkVar.h;
                hm2 hm2Var = qnkVar.m.a;
                xyx xyxVar = qnkVar.p;
                try {
                    tfj tfjVarA = ofyVar2.a();
                    String str = qnk.q;
                    Map map = Collections.EMPTY_MAP;
                    Set set = Collections.EMPTY_SET;
                    tfjVarA.a(str, "syncDeviceToServer", map, set);
                    vf3 vf3VarA = p920Var.a();
                    q0b q0bVar = tvu.a;
                    final byte b2 = 1;
                    wq10 wq10Var = (wq10) new qin(vf3VarA.E(q0bVar), new lnk(qnkVar), (byte) 1).e(null);
                    if (wq10Var != null) {
                        ofyVar2.a().l(str, String.format("Syncing user to server: %d - isMetric %s - displaySpeed %s", Long.valueOf(wq10Var.getRemoteId()), Boolean.valueOf(wq10Var.isMetric()), Boolean.valueOf(xyxVar.a())), map, set);
                        UpdateProfileRequest updateProfileRequest = new UpdateProfileRequest(wq10Var.getFirstName(), wq10Var.getLastName(), (String) new bek((byte) 14).invoke(hm2Var.k), (String) new bek((byte) 15).invoke(hm2Var.k), String.valueOf(wq10Var.isMetric()), String.valueOf(xyxVar.c()), xyxVar.a(), xyxVar.b(), null, wq10Var.getCalorieInfo() != null ? new UpdateProfileRequest.UpdateCalorieRequest(wq10Var.getCalorieInfo()) : null, p920Var.b(), null, (String) new bek(HttpConstants.CR).invoke(hm2Var.k));
                        final byte b3 = 0;
                        jq6.n0(new phn(((iyx) qnkVar.n).c(updateProfileRequest).E(q0bVar), new r96() { // from class: mnk
                            @Override // defpackage.r96
                            public final void accept(Object obj) {
                                byte b4 = b3;
                                qnk qnkVar2 = qnkVar;
                                switch (b4) {
                                    case 0:
                                        lbt lbtVar = (lbt) obj;
                                        kbt kbtVar = lbtVar.a;
                                        Object obj2 = lbtVar.b;
                                        if (kbtVar.b() && obj2 != null && cn3.Y((BaseResponse) obj2)) {
                                            Iterator it = gzx.b(((UserCollectionResponse) obj2).getErrors()).iterator();
                                            while (it.hasNext()) {
                                                qnkVar2.B((String) it.next());
                                            }
                                            break;
                                        }
                                        break;
                                    default:
                                        Throwable th = (Throwable) obj;
                                        qnkVar2.h.a().e(qnk.q, "update profile error", th, Collections.EMPTY_MAP, Collections.EMPTY_SET);
                                        qnkVar2.B(th.getClass().getSimpleName() + ": " + th.getMessage());
                                        break;
                                }
                            }
                        }, cn1.f, cn1.e).o(new r96() { // from class: mnk
                            @Override // defpackage.r96
                            public final void accept(Object obj) {
                                byte b4 = b2;
                                qnk qnkVar2 = qnkVar;
                                switch (b4) {
                                    case 0:
                                        lbt lbtVar = (lbt) obj;
                                        kbt kbtVar = lbtVar.a;
                                        Object obj2 = lbtVar.b;
                                        if (kbtVar.b() && obj2 != null && cn3.Y((BaseResponse) obj2)) {
                                            Iterator it = gzx.b(((UserCollectionResponse) obj2).getErrors()).iterator();
                                            while (it.hasNext()) {
                                                qnkVar2.B((String) it.next());
                                            }
                                            break;
                                        }
                                        break;
                                    default:
                                        Throwable th = (Throwable) obj;
                                        qnkVar2.h.a().e(qnk.q, "update profile error", th, Collections.EMPTY_MAP, Collections.EMPTY_SET);
                                        qnkVar2.B(th.getClass().getSimpleName() + ": " + th.getMessage());
                                        break;
                                }
                            }
                        }).y(whn.b));
                    } else {
                        ofyVar2.a().l(str, "No user marked for sync", map, set);
                    }
                    ihnVar.a();
                } catch (Exception e2) {
                    ihnVar.b(e2);
                }
                break;
        }
    }
}
