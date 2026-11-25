package defpackage;

import android.os.HandlerThread;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j82 implements zrx {
    public final /* synthetic */ byte b;
    public final /* synthetic */ int c;

    public /* synthetic */ j82(int i, byte b) {
        this.b = b;
        this.c = i;
    }

    @Override // defpackage.zrx
    public final Object get() {
        byte b = this.b;
        int i = this.c;
        switch (b) {
            case 0:
                return new HandlerThread(k82.I(i, "ExoPlayer:MediaCodecAsyncAdapter:"));
            default:
                return new HandlerThread(k82.I(i, "ExoPlayer:MediaCodecQueueingThread:"));
        }
    }
}
