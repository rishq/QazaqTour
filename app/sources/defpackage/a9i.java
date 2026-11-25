package defpackage;

import android.content.Context;
import android.os.Looper;
import com.mapbox.common.LifecycleUtils;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a9i implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ Looper d;
    public final /* synthetic */ Function1 e;

    public /* synthetic */ a9i(Context context, Looper looper, Function1 function1, byte b) {
        this.b = b;
        this.c = context;
        this.d = looper;
        this.e = function1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                LifecycleUtils.hasServiceRunningInForeground$lambda$15(this.c, this.d, this.e);
                break;
            default:
                LifecycleUtils.getLifecycleState$lambda$24(this.c, this.d, this.e);
                break;
        }
    }
}
