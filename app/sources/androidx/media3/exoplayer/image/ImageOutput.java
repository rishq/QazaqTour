package androidx.media3.exoplayer.image;

import android.graphics.Bitmap;
import defpackage.ccg;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public interface ImageOutput {
    public static final ccg a = new ccg();

    void a();

    void onImageAvailable(long j, Bitmap bitmap);
}
