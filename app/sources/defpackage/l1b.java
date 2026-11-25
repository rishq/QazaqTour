package defpackage;

import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class l1b implements qbg {
    @Override // defpackage.qbg
    public final int a(InputStream inputStream, lwh lwhVar) {
        int iF = new k1b(inputStream).f(1, "Orientation");
        if (iF == 0) {
            return -1;
        }
        return iF;
    }

    @Override // defpackage.qbg
    public final ImageHeaderParser$ImageType b(ByteBuffer byteBuffer) {
        return ImageHeaderParser$ImageType.UNKNOWN;
    }

    @Override // defpackage.qbg
    public final ImageHeaderParser$ImageType c(InputStream inputStream) {
        return ImageHeaderParser$ImageType.UNKNOWN;
    }

    @Override // defpackage.qbg
    public final int d(ByteBuffer byteBuffer, lwh lwhVar) {
        AtomicReference atomicReference = hr3.a;
        return a(new gr3(byteBuffer), lwhVar);
    }
}
