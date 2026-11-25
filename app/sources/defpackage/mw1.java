package defpackage;

import android.graphics.Bitmap;
import android.view.PixelCopy;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class mw1 implements PixelCopy.OnPixelCopyFinishedListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Bitmap b;
    public final /* synthetic */ Function1 c;

    public /* synthetic */ mw1(Function1 function1, Bitmap bitmap, byte b) {
        this.a = b;
        this.c = function1;
        this.b = bitmap;
    }

    @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
    public final void onPixelCopyFinished(int i) {
        byte b = this.a;
        Bitmap bitmap = this.b;
        Function1 function1 = this.c;
        switch (b) {
            case 0:
                qq qqVar = (qq) function1;
                if (i != 0) {
                    qqVar.invoke(null);
                } else {
                    qqVar.invoke(bitmap);
                }
                break;
            case 1:
                if (i != 0) {
                    y.h("LaunchSurfaceRecorder", "PixelCopy error " + i);
                } else {
                    function1.invoke(bitmap);
                    bitmap.recycle();
                }
                break;
            default:
                mng mngVar = (mng) function1;
                if (i == 0) {
                    bitmap.getClass();
                    mngVar.invoke(new ucg(bitmap));
                } else if (i == 2) {
                    mngVar.invoke(new scg(new Exception("A timeout occurred while trying to acquire a buffer from the source to copy from.")));
                } else if (i == 3) {
                    mngVar.invoke(new scg(new Exception("The source has nothing to copy from. When the source is a Surface this means that no buffers have been queued yet. Wait for the source to produce a frame and try again.")));
                } else if (i == 4) {
                    mngVar.invoke(new scg(new Exception("It is not possible to copy from the source. This can happen if the source is hardware-protected or destroyed.")));
                } else if (i == 5) {
                    mngVar.invoke(new scg(new Exception("The destination isn't a valid copy target. If the destination is a bitmap this can occur if the bitmap is too large for the hardware to copy to. It can also occur if the destination has been destroyed")));
                } else {
                    mngVar.invoke(new scg(new Exception("The pixel copy request failed with an unknown error.")));
                }
                break;
        }
    }
}
