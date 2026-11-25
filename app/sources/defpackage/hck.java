package defpackage;

import com.alltrails.model.rpc.response.SyncStatusResponse;
import java.util.Iterator;
import java.util.TimeZone;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class hck implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ock c;
    public final /* synthetic */ long d;
    public final /* synthetic */ ihn e;

    public /* synthetic */ hck(ock ockVar, long j, ihn ihnVar, byte b) {
        this.b = b;
        this.c = ockVar;
        this.d = j;
        this.e = ihnVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        final byte b2 = 0;
        ihn ihnVar = this.e;
        byte b3 = 2;
        switch (b) {
            case 0:
                lvw lvwVar = (lvw) obj;
                lvwVar.getClass();
                tfj.i(lvwVar.d, pck.a, "performSyncObservable", null, 12);
                ock ockVar = this.c;
                ockVar.v();
                vf3 vf3Var = new vf3(new gck(ockVar, lvwVar), (byte) 2);
                long j = this.d;
                qgn qgnVarK = qgn.k(vf3Var, new vf3(new lck(ockVar, lvwVar, j, (byte) 0), (byte) 2));
                sni sniVar = new sni();
                ihn ihnVar2 = this.e;
                qgnVarK.b(new vnh(sniVar, new ick(ockVar, lvwVar, ihnVar2, b2), new jck(ockVar, lvwVar, ihnVar2, j, (byte) 0)));
                break;
            case 1:
                long j2 = this.d;
                lvw lvwVar2 = (lvw) obj;
                ock ockVar2 = this.c;
                v78 v78Var = ockVar2.n;
                try {
                    lvwVar2.getClass();
                    kvw kvwVar = lvwVar2.d;
                    String str = pck.a;
                    tfj.i(kvwVar, str, "syncMapsDeviceToServer", null, 12);
                    hvp hvpVar = new hvp(str, "syncMapsDeviceToServer");
                    iyi.S(lvwVar2, new v5k((Object) ockVar2, (Object) v78Var, (byte) 9));
                    hvpVar.e("TCA Upload complete");
                    iyi.Q(lvwVar2, new eck(ockVar2, v78Var, j2, (byte) 1));
                    hvpVar.e("Local cleanup complete");
                    iyi.R(lvwVar2, new eck(ockVar2, v78Var, j2, (byte) 0));
                    hvpVar.a();
                    ihnVar.a();
                } catch (Exception e) {
                    ihnVar.b(e);
                }
                break;
            default:
                lvw lvwVar3 = (lvw) obj;
                lvwVar3.getClass();
                kvw kvwVar2 = lvwVar3.d;
                String str2 = pck.a;
                long j3 = this.d;
                tfj.i(kvwVar2, str2, d6e.i(j3, "syncServerToDevice - from timestamp "), null, 12);
                final ock ockVar3 = this.c;
                hyx hyxVar = ockVar3.m;
                phn phnVar = new phn(((iyx) hyxVar).a.syncMaps(hyg.d(j3, TimeZone.getTimeZone("UTC")), syx.a).E(tvu.b), new r96() { // from class: nck
                    @Override // defpackage.r96
                    public final void accept(Object obj2) {
                        byte b4 = b2;
                        ock ockVar4 = ockVar3;
                        switch (b4) {
                            case 0:
                                SyncStatusResponse syncStatusResponse = (SyncStatusResponse) obj2;
                                if (cn3.Y(syncStatusResponse)) {
                                    Iterator it = gzx.b(syncStatusResponse.getErrors()).iterator();
                                    while (it.hasNext()) {
                                        ockVar4.B((String) it.next());
                                    }
                                }
                                break;
                            default:
                                Throwable th = (Throwable) obj2;
                                ockVar4.B(th.getClass().getSimpleName() + ": " + th.getMessage());
                                break;
                        }
                    }
                }, cn1.f, cn1.e);
                final byte b4 = 1;
                phnVar.o(new r96() { // from class: nck
                    @Override // defpackage.r96
                    public final void accept(Object obj2) {
                        byte b5 = b4;
                        ock ockVar4 = ockVar3;
                        switch (b5) {
                            case 0:
                                SyncStatusResponse syncStatusResponse = (SyncStatusResponse) obj2;
                                if (cn3.Y(syncStatusResponse)) {
                                    Iterator it = gzx.b(syncStatusResponse.getErrors()).iterator();
                                    while (it.hasNext()) {
                                        ockVar4.B((String) it.next());
                                    }
                                }
                                break;
                            default:
                                Throwable th = (Throwable) obj2;
                                ockVar4.B(th.getClass().getSimpleName() + ": " + th.getMessage());
                                break;
                        }
                    }
                }).y(whn.b).r(SyncStatusResponse.NONE).g(tvu.c).h(new ick(ockVar3, lvwVar3, ihnVar, b3), new r8k(ihnVar, (byte) 1));
                break;
        }
        return Unit.a;
    }
}
