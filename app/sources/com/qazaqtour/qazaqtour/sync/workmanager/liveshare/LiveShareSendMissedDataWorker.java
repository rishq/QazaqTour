package com.qazaqtour.qazaqtour.sync.workmanager.liveshare;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import ch.qos.logback.classic.Level;
import com.google.gson.JsonSyntaxException;
import defpackage.ect;
import defpackage.fct;
import defpackage.gct;
import defpackage.gvi;
import defpackage.h2f;
import defpackage.hzg;
import defpackage.io6;
import defpackage.jvi;
import defpackage.k530;
import defpackage.ln1;
import defpackage.npi;
import defpackage.ofy;
import defpackage.ppi;
import defpackage.tfj;
import defpackage.vo6;
import defpackage.yk6;
import defpackage.z58;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/qazaqtour/qazaqtour/sync/workmanager/liveshare/LiveShareSendMissedDataWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "params", "Lgvi;", "liveShareRepository", "Lofy;", "telemetry", "Lio6;", "ioDispatcher", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Lgvi;Lofy;Lio6;)V", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class LiveShareSendMissedDataWorker extends CoroutineWorker {
    public final WorkerParameters i;
    public final gvi j;
    public final ofy k;
    public final io6 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveShareSendMissedDataWorker(Context context, WorkerParameters workerParameters, gvi gviVar, ofy ofyVar, io6 io6Var) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        gviVar.getClass();
        ofyVar.getClass();
        io6Var.getClass();
        this.i = workerParameters;
        this.j = gviVar;
        this.k = ofyVar;
        this.l = io6Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // androidx.work.CoroutineWorker
    public final Object a(Continuation continuation) {
        jvi jviVar;
        Object fctVar;
        if (continuation instanceof jvi) {
            jviVar = (jvi) continuation;
            int i = jviVar.j;
            if ((i & Level.ALL_INT) != 0) {
                jviVar.j = i - Level.ALL_INT;
            } else {
                jviVar = new jvi(this, (yk6) continuation);
            }
        } else {
            jviVar = new jvi(this, (yk6) continuation);
        }
        Object obj = jviVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = jviVar.j;
        Continuation continuation2 = null;
        ofy ofyVar = this.k;
        try {
            if (i2 == 0) {
                hzg.W(obj);
                tfj.i(ofyVar.a(), "LiveShareSendMissedDataWorker", "doWork called", null, 12);
                ect ectVar = gct.c;
                io6 io6Var = this.l;
                h2f h2fVar = new h2f(this, continuation2, (byte) 24);
                jviVar.j = 1;
                if (ln1.K0(io6Var, h2fVar, jviVar) == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
            }
            fctVar = Unit.a;
            ect ectVar2 = gct.c;
        } catch (Throwable th) {
            ect ectVar3 = gct.c;
            fctVar = new fct(th);
        }
        Throwable thB = gct.b(fctVar);
        if (thB == null) {
            tfj.b(ofyVar.a(), "LiveShareSendMissedDataWorker", "Live share missed session data sent", null, 12);
            return ppi.a();
        }
        if (thB instanceof JsonSyntaxException) {
            tfj.k(ofyVar.a(), "LiveShareSendMissedDataWorker", "Malformed live share data; not retrying", thB, null, null, 24);
            String str = z58.b;
        }
        tfj.k(ofyVar.a(), "LiveShareSendMissedDataWorker", "Failed to send missed live share data, retrying", thB, null, null, 24);
        return new npi();
    }
}
