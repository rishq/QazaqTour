package androidx.work;

import android.content.Context;
import defpackage.cud;
import defpackage.d660;
import defpackage.lpi;
import defpackage.ppi;
import defpackage.puv;
import defpackage.qpi;
import defpackage.v31;
import io.netty.handler.codec.http.HttpConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class Worker extends qpi {
    public puv f;

    public Worker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    public abstract ppi doWork();

    public cud getForegroundInfo() {
        throw new IllegalStateException("Expedited WorkRequests require a Worker to provide an implementation for \n `getForegroundInfo()`");
    }

    @Override // defpackage.qpi
    public lpi getForegroundInfoAsync() {
        puv puvVar = new puv();
        getBackgroundExecutor().execute(new d660(this, puvVar, false, HttpConstants.CR));
        return puvVar;
    }

    @Override // defpackage.qpi
    public final lpi startWork() {
        this.f = new puv();
        getBackgroundExecutor().execute(new v31(this, HttpConstants.CR));
        return this.f;
    }
}
