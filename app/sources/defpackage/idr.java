package defpackage;

import android.content.Context;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class idr implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Context c;

    public /* synthetic */ idr(Context context, byte b) {
        this.b = b;
        this.c = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        byte b2 = 1;
        Context context = this.c;
        switch (b) {
            case 0:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new idr(context, b2));
                break;
            default:
                vbh.j0(context, new lz1((byte) 1), vbh.d, false);
                break;
        }
    }
}
