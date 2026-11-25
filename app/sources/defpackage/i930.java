package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class i930 implements iey {
    public final imv a;
    public final io6 b;
    public final Handler c = new Handler(Looper.getMainLooper());
    public final bif d = new bif(this, (byte) 2);

    public i930(ExecutorService executorService) {
        imv imvVar = new imv(executorService, (byte) 0);
        this.a = imvVar;
        this.b = oo3.J(imvVar);
    }
}
