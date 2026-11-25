package com.alltrails.alltrails.sync.workmanager.liveshare;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import ch.qos.logback.classic.Level;
import defpackage.gct;
import defpackage.gvi;
import defpackage.hzg;
import defpackage.k530;
import defpackage.npi;
import defpackage.ofy;
import defpackage.ppi;
import defpackage.tfj;
import defpackage.vo6;
import defpackage.wsi;
import defpackage.yk6;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/alltrails/alltrails/sync/workmanager/liveshare/LiveShareMarkSafeWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "params", "Lgvi;", "liveShareRepository", "Lofy;", "telemetry", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Lgvi;Lofy;)V", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class LiveShareMarkSafeWorker extends CoroutineWorker {
    public final gvi i;
    public final ofy j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveShareMarkSafeWorker(Context context, WorkerParameters workerParameters, gvi gviVar, ofy ofyVar) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        gviVar.getClass();
        ofyVar.getClass();
        this.i = gviVar;
        this.j = ofyVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // androidx.work.CoroutineWorker
    public final Object a(Continuation continuation) {
        wsi wsiVar;
        Object objI;
        if (continuation instanceof wsi) {
            wsiVar = (wsi) continuation;
            int i = wsiVar.j;
            if ((i & Level.ALL_INT) != 0) {
                wsiVar.j = i - Level.ALL_INT;
            } else {
                wsiVar = new wsi(this, (yk6) continuation);
            }
        } else {
            wsiVar = new wsi(this, (yk6) continuation);
        }
        Object obj = wsiVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = wsiVar.j;
        ofy ofyVar = this.j;
        if (i2 == 0) {
            hzg.W(obj);
            tfj.i(ofyVar.a(), "LiveShareMarkSafeWorker", "doWork called", null, 12);
            wsiVar.j = 1;
            objI = this.i.i(wsiVar);
            if (objI == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            objI = ((gct) obj).b;
        }
        Throwable thB = gct.b(objI);
        if (thB != null) {
            tfj.k(ofyVar.a(), "LiveShareMarkSafeWorker", "Failed to mark live share safe", thB, null, null, 24);
            return new npi();
        }
        tfj.b(ofyVar.a(), "LiveShareMarkSafeWorker", "Live share marked safe in the background", null, 12);
        return ppi.a();
    }
}
