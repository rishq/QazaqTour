package androidx.media3.exoplayer.drm;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class DrmSession$DrmSessionException extends IOException {
    public final int b;

    public DrmSession$DrmSessionException(Throwable th, int i) {
        super(th);
        this.b = i;
    }
}
