package defpackage;

import ch.qos.logback.classic.Level;
import com.qazaqtour.infra.parks.downloads.worker.ParkDownloadContentWorker;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class u9p implements v600 {
    public final /* synthetic */ ParkDownloadContentWorker a;

    public u9p(ParkDownloadContentWorker parkDownloadContentWorker) {
        this.a = parkDownloadContentWorker;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(nea.a.b bVar, yk6 yk6Var) {
        t9p t9pVar;
        int i;
        if (yk6Var instanceof t9p) {
            t9pVar = (t9p) yk6Var;
            int i2 = t9pVar.k;
            if ((i2 & Level.ALL_INT) != 0) {
                t9pVar.k = i2 - Level.ALL_INT;
            } else {
                t9pVar = new t9p(this, yk6Var);
            }
        } else {
            t9pVar = new t9p(this, yk6Var);
        }
        Object obj = t9pVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = t9pVar.k;
        ParkDownloadContentWorker parkDownloadContentWorker = this.a;
        if (i3 == 0) {
            hzg.W(obj);
            Integer itemCount = bVar.getItemCount();
            int iIntValue = itemCount != null ? itemCount.intValue() : 0;
            cap capVar = parkDownloadContentWorker.z;
            Integer totalItemCount = bVar.getTotalItemCount();
            t9pVar.h = iIntValue;
            t9pVar.k = 1;
            if (capVar.e(iIntValue, totalItemCount, t9pVar) == vo6Var) {
                return vo6Var;
            }
            i = iIntValue;
        } else {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = t9pVar.h;
            hzg.W(obj);
        }
        tfj.b(parkDownloadContentWorker.r.a(), "ParkDownloadContentWorker", d6e.h(i, "Downloaded ", " trails"), null, 12);
        parkDownloadContentWorker.b();
        return Unit.a;
    }
}
