package defpackage;

import android.graphics.Bitmap;
import androidx.camera.core.ImageCaptureException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class au8 extends bbg {
    public final AtomicReference a;

    public au8(fbg fbgVar) {
        this.a = new AtomicReference(fbgVar);
    }

    @Override // defpackage.bbg
    public final void a() {
        bbg bbgVar = (bbg) this.a.get();
        if (bbgVar != null) {
            bbgVar.a();
        }
    }

    @Override // defpackage.bbg
    public final void b() {
        bbg bbgVar = (bbg) this.a.get();
        if (bbgVar != null) {
            bbgVar.b();
        }
    }

    @Override // defpackage.bbg
    public final void c(icg icgVar) throws Exception {
        icgVar.getClass();
        bbg bbgVar = (bbg) this.a.get();
        if (bbgVar != null) {
            bbgVar.c(icgVar);
        } else {
            icgVar.close();
        }
    }

    @Override // defpackage.bbg
    public final void d(ImageCaptureException imageCaptureException) {
        bbg bbgVar = (bbg) this.a.get();
        if (bbgVar != null) {
            bbgVar.d(imageCaptureException);
        }
    }

    @Override // defpackage.bbg
    public final void e(Bitmap bitmap) {
        bitmap.getClass();
        bbg bbgVar = (bbg) this.a.get();
        if (bbgVar != null) {
            bbgVar.e(bitmap);
        }
    }
}
