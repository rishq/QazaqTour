package com.qazaqtour.export.route.data.repository.cleanup;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import ch.qos.logback.core.CoreConstants;
import defpackage.caz;
import defpackage.daz;
import defpackage.eaz;
import defpackage.hvw;
import defpackage.laz;
import defpackage.lvw;
import defpackage.n4c;
import defpackage.nfy;
import defpackage.ofy;
import defpackage.ppi;
import defpackage.ruw;
import defpackage.s2l;
import defpackage.tfj;
import defpackage.w2l;
import defpackage.w52;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001:\u0001\fB'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/qazaqtour/export/route/data/repository/cleanup/ExportRoutesCleanupWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroidx/work/WorkerParameters;", "workerParams", "Ln4c;", "exportRoutesCleanupUseCase", "Lofy;", "telemetry", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Ln4c;Lofy;)V", "o4c", "export-route-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ExportRoutesCleanupWorker extends CoroutineWorker {
    public final n4c i;
    public final ofy j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExportRoutesCleanupWorker(Context context, WorkerParameters workerParameters, n4c n4cVar, ofy ofyVar) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        n4cVar.getClass();
        ofyVar.getClass();
        this.i = n4cVar;
        this.j = ofyVar;
    }

    @Override // androidx.work.CoroutineWorker
    public final Object a(Continuation continuation) throws Exception {
        daz dazVar = eaz.V0;
        Set setA0 = w52.a0(new nfy[]{s2l.u, w2l.t});
        dazVar.getClass();
        setA0.getClass();
        caz cazVar = new caz("ExportRoutesCleanupWorker", setA0);
        ofy ofyVar = this.j;
        ofyVar.f(cazVar);
        try {
            laz lazVar = new laz(ofyVar, cazVar);
            tfj.i(ofyVar.a(), "ExportRoutesCleanupWorker", "Cleaning up previously shared files", null, 12);
            ruw ruwVar = new ruw("exportRoutesCleanup.execute", lazVar.c);
            lvw lvwVar = new lvw(ofyVar, cazVar, ruwVar);
            ofyVar.o().n(cazVar, ruwVar, new hvw("exportRoutesCleanup.execute"));
            try {
                this.i.a();
                Unit unit = Unit.a;
                ofyVar.o().y(cazVar, ruwVar, new hvw("exportRoutesCleanup.execute"));
                tfj.i(ofyVar.a(), "ExportRoutesCleanupWorker", "Finished successfully", null, 12);
                ofyVar.c(cazVar);
                return ppi.a();
            } catch (Throwable th) {
                lazVar.a.o().y(lazVar.b, lvwVar.c, new hvw("exportRoutesCleanup.execute"));
                throw th;
            }
        } catch (Exception e) {
            ofyVar.e(cazVar);
            throw e;
        }
    }
}
