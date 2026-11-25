package defpackage;

import android.content.Context;
import androidx.work.WorkerParameters;
import com.alltrails.alltrails.sync.workmanager.liveshare.LiveShareSendMissedDataWorker;
import com.alltrails.ar.finder.data.android.worker.ArPoiDownloadWorker;
import com.alltrails.infra.video.upload.android.worker.CreateVideoUploadWorker;
import com.alltrails.trails.data.legacy.EvacuateLegacyTrailsToContentDatabaseWorker;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ez1 implements q73 {
    public final /* synthetic */ byte a = 3;
    public final ofy b;
    public final Object c;
    public final Object d;

    public ez1(o28 o28Var, ofy ofyVar, io6 io6Var) {
        o28Var.getClass();
        ofyVar.getClass();
        io6Var.getClass();
        this.c = o28Var;
        this.b = ofyVar;
        this.d = io6Var;
    }

    @Override // defpackage.q73
    public final String a() {
        switch (this.a) {
            case 0:
                return "ArPoiDownloadWorker";
            case 1:
                return "CreateVideoUploadWorker";
            case 2:
                return "EvacuateLegacyTrailsToContentDatabaseWorker";
            default:
                return "LiveShareSendMissedDataWorker";
        }
    }

    @Override // defpackage.q73
    public final qpi b(Context context, WorkerParameters workerParameters) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                context.getClass();
                workerParameters.getClass();
                return new ArPoiDownloadWorker(context, workerParameters, this.b, (aw1) obj2, (wvh) obj);
            case 1:
                context.getClass();
                workerParameters.getClass();
                return new CreateVideoUploadWorker(context, workerParameters, (uv6) obj2, (vm6) obj, this.b);
            case 2:
                context.getClass();
                workerParameters.getClass();
                Object obj3 = ((eor) obj2).get();
                obj3.getClass();
                return new EvacuateLegacyTrailsToContentDatabaseWorker(context, workerParameters, (e6i) obj3, this.b, (io6) obj, null);
            default:
                context.getClass();
                workerParameters.getClass();
                return new LiveShareSendMissedDataWorker(context, workerParameters, (gvi) obj2, this.b, (io6) obj);
        }
    }

    public ez1(ofy ofyVar, aw1 aw1Var, wvh wvhVar) {
        this.b = ofyVar;
        this.c = aw1Var;
        this.d = wvhVar;
    }

    public ez1(gvi gviVar, ofy ofyVar, io6 io6Var) {
        this.c = gviVar;
        this.b = ofyVar;
        this.d = io6Var;
    }

    public ez1(uv6 uv6Var, vm6 vm6Var, ofy ofyVar) {
        uv6Var.getClass();
        vm6Var.getClass();
        ofyVar.getClass();
        this.c = uv6Var;
        this.d = vm6Var;
        this.b = ofyVar;
    }
}
