package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.Shader;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.concurrent.locks.Lock;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class rwt extends zc3 {
    public static final byte[] c = "com.bumptech.glide.load.resource.bitmap.RoundedCorners".getBytes(wgh.a);
    public final int b;

    public rwt(int i) {
        mcj.G("roundingRadius must be greater than 0.", i > 0);
        this.b = i;
    }

    @Override // defpackage.wgh
    public final void b(MessageDigest messageDigest) {
        messageDigest.update(c);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.b).array());
    }

    @Override // defpackage.zc3
    public final Bitmap c(xc3 xc3Var, Bitmap bitmap, int i, int i2) {
        Paint paint = so00.a;
        int i3 = this.b;
        mcj.G("roundingRadius must be greater than 0.", i3 > 0);
        Bitmap.Config config = Bitmap.Config.RGBA_F16;
        if (!config.equals(bitmap.getConfig())) {
            config = Bitmap.Config.ARGB_8888;
        }
        Bitmap bitmapC = so00.c(xc3Var, bitmap);
        Bitmap bitmapK = xc3Var.k(bitmapC.getWidth(), bitmapC.getHeight(), config);
        bitmapK.setHasAlpha(true);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmapC, tileMode, tileMode);
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setShader(bitmapShader);
        RectF rectF = new RectF(0.0f, 0.0f, bitmapK.getWidth(), bitmapK.getHeight());
        Lock lock = so00.d;
        lock.lock();
        try {
            Canvas canvas = new Canvas(bitmapK);
            canvas.drawColor(0, PorterDuff.Mode.CLEAR);
            float f = i3;
            canvas.drawRoundRect(rectF, f, f, paint2);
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
        return (obj instanceof rwt) && this.b == ((rwt) obj).b;
    }

    @Override // defpackage.wgh
    public final int hashCode() {
        return ta20.O(-569625254, ta20.O(this.b, 17));
    }
}
