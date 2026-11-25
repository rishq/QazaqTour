package defpackage;

import android.content.Context;
import androidx.work.WorkerParameters;
import com.alltrails.alltrails.sync.workmanager.liveshare.LiveShareMarkSafeWorker;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class xsi implements q73 {
    public final gvi a;
    public final ofy b;

    public xsi(gvi gviVar, ofy ofyVar) {
        this.a = gviVar;
        this.b = ofyVar;
    }

    @Override // defpackage.q73
    public final String a() {
        return "LiveShareMarkSafeWorker";
    }

    @Override // defpackage.q73
    public final qpi b(Context context, WorkerParameters workerParameters) {
        context.getClass();
        workerParameters.getClass();
        return new LiveShareMarkSafeWorker(context, workerParameters, this.a, this.b);
    }
}
