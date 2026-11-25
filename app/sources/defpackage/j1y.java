package defpackage;

import android.content.Context;
import androidx.work.WorkerParameters;
import com.alltrails.alltrails.sync.task.SyncTaskWorker;
import com.alltrails.infra.video.upload.android.worker.VideoUploadWorker;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class j1y implements q73 {
    public final /* synthetic */ byte a = 1;
    public final ofy b;
    public final Object c;
    public final Object d;
    public final Object e;

    public j1y(ai10 ai10Var, g89 g89Var, vm6 vm6Var, ofy ofyVar) {
        ai10Var.getClass();
        g89Var.getClass();
        vm6Var.getClass();
        ofyVar.getClass();
        this.c = ai10Var;
        this.d = g89Var;
        this.e = vm6Var;
        this.b = ofyVar;
    }

    @Override // defpackage.q73
    public final String a() {
        switch (this.a) {
            case 0:
                return "SyncTaskWorker";
            default:
                return "VideoUploadWorker";
        }
    }

    @Override // defpackage.q73
    public final qpi b(Context context, WorkerParameters workerParameters) {
        byte b = this.a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                context.getClass();
                workerParameters.getClass();
                return new SyncTaskWorker(context, workerParameters, this.b, (io6) obj3, (xgw) obj2, (u1y) obj);
            default:
                context.getClass();
                workerParameters.getClass();
                return new VideoUploadWorker(context, workerParameters, (ai10) obj3, (g89) obj2, (vm6) obj, this.b);
        }
    }

    public j1y(ofy ofyVar, io6 io6Var, xgw xgwVar, u1y u1yVar) {
        this.b = ofyVar;
        this.c = io6Var;
        this.d = xgwVar;
        this.e = u1yVar;
    }
}
