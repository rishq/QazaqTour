package defpackage;

import android.os.Handler;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class de2 implements Executor {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Handler c;

    public /* synthetic */ de2(Handler handler, byte b) {
        this.b = b;
        this.c = handler;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        byte b = this.b;
        this.c.post(runnable);
    }
}
