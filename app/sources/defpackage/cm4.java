package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import java.security.MessageDigest;
import java.util.concurrent.locks.Lock;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class cm4 extends zc3 {
    public static final byte[] b = "com.bumptech.glide.load.resource.bitmap.CircleCrop.1".getBytes(wgh.a);

    @Override // defpackage.wgh
    public final void b(MessageDigest messageDigest) {
        messageDigest.update(b);
    }

    @Override // defpackage.zc3
    public final Bitmap c(xc3 xc3Var, Bitmap bitmap, int i, int i2) {
        Paint paint = so00.a;
        int iMin = Math.min(i, i2);
        float f = iMin;
        float f2 = f / 2.0f;
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        float fMax = Math.max(f / width, f / height);
        float f3 = width * fMax;
        float f4 = fMax * height;
        float f5 = (f - f3) / 2.0f;
        float f6 = (f - f4) / 2.0f;
        RectF rectF = new RectF(f5, f6, f3 + f5, f4 + f6);
        Bitmap bitmapC = so00.c(xc3Var, bitmap);
        Bitmap.Config config = Bitmap.Config.RGBA_F16;
        if (!config.equals(bitmap.getConfig())) {
            config = Bitmap.Config.ARGB_8888;
        }
        Bitmap bitmapK = xc3Var.k(iMin, iMin, config);
        bitmapK.setHasAlpha(true);
        Lock lock = so00.d;
        lock.lock();
        try {
            Canvas canvas = new Canvas(bitmapK);
            canvas.drawCircle(f2, f2, f2, so00.b);
            canvas.drawBitmap(bitmapC, (Rect) null, rectF, so00.c);
            canvas.setBitmap(null);
            lock.unlock();
            if (!bitmapC.equals(bitmap)) {
                xc3Var.g(bitmapC);
            }
            return bitmapK;
        } catch (Throwable th) {
            lock.unlock();
            throw th;
        }
    }

    @Override // defpackage.wgh
    public final boolean equals(Object obj) {
        return obj instanceof cm4;
    }

    @Override // defpackage.wgh
    public final int hashCode() {
        return 1101716364;
    }
}
