package defpackage;

import android.content.Context;
import androidx.work.WorkerParameters;
import com.qazaqtour.export.route.data.repository.cleanup.ExportRoutesCleanupWorker;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class o4c implements q73 {
    public final n4c a;
    public final ofy b;

    public o4c(n4c n4cVar, ofy ofyVar) {
        this.a = n4cVar;
        this.b = ofyVar;
    }

    @Override // defpackage.q73
    public final String a() {
        return "ExportRoutesCleanupWorker";
    }

    @Override // defpackage.q73
    public final qpi b(Context context, WorkerParameters workerParameters) {
        context.getClass();
        workerParameters.getClass();
        return new ExportRoutesCleanupWorker(context, workerParameters, this.a, this.b);
    }
}
