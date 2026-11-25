package defpackage;

import android.view.Choreographer;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class nmy implements Executor {
    public final /* synthetic */ Choreographer b;

    @Override // java.util.concurrent.Executor
    public final void execute(final Runnable runnable) {
        this.b.postFrameCallback(new Choreographer.FrameCallback() { // from class: omy
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j) {
                runnable.run();
            }
        });
    }
}
