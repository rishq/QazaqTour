package defpackage;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class s6c implements ThreadFactory {
    public final /* synthetic */ byte b;

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.b) {
            case 0:
                Thread threadNewThread = Executors.defaultThreadFactory().newThread(runnable);
                threadNewThread.setName("emb-otel-export");
                return threadNewThread;
            case 1:
                return new Thread(runnable, "ExoPlayer:AudioTrackReleaseThread");
            case 2:
                Thread thread = new Thread(runnable, "sprig-load-sim");
                thread.setDaemon(true);
                return thread;
            default:
                Thread thread2 = new Thread(runnable, "sprig-upload-queue");
                thread2.setDaemon(true);
                return thread2;
        }
    }
}
