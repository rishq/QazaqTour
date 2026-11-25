package defpackage;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ud implements ThreadFactory {
    public final /* synthetic */ byte b;

    public /* synthetic */ ud(byte b) {
        this.b = b;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.b) {
            case 0:
                return new Thread(new td(runnable, (byte) 0), "glide-active-resources");
            case 1:
                return new g0f(runnable);
            case 2:
                return new g0f(runnable, "fonts-androidx");
            case 3:
                int i = vi50.a;
                return new Thread(runnable, "ExoPlayer:Loader:ProgressiveMediaPeriod");
            default:
                int i2 = vi50.a;
                return new Thread(runnable, "ExoPlayer:AudioTrackReleaseThread");
        }
    }
}
