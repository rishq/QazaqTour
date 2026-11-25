package defpackage;

import android.content.Context;
import androidx.work.WorkerParameters;
import com.alltrails.alltrails.track.service.ATWatchdog;
import com.alltrails.infra.image.precache.ImagePreCacheWorker;
import com.alltrails.infra.map.area.download.AreaImagePreCacheWorker;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class n0 implements q73 {
    public final /* synthetic */ byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public /* synthetic */ n0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    @Override // defpackage.q73
    public final String a() {
        switch (this.a) {
            case 0:
                return "ATWatchdog";
            case 1:
                return "AreaImagePreCacheWorker";
            default:
                return "ImagePreCacheWorker";
        }
    }

    @Override // defpackage.q73
    public final qpi b(Context context, WorkerParameters workerParameters) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        Object obj5 = this.b;
        switch (b) {
            case 0:
                context.getClass();
                workerParameters.getClass();
                return new ATWatchdog(context, workerParameters, (fza) obj5, (mze) obj3, (tfj) obj4, (c0) obj2, (sb3) obj);
            case 1:
                context.getClass();
                workerParameters.getClass();
                return new AreaImagePreCacheWorker(context, workerParameters, (ofy) obj5, (nme) obj4, (io6) obj3, (to6) obj2, (nt3) obj);
            default:
                context.getClass();
                workerParameters.getClass();
                return new ImagePreCacheWorker(context, workerParameters, (ofy) obj5, (to6) obj4, (io6) obj3, (mt3) obj2, (u8h) obj);
        }
    }
}
