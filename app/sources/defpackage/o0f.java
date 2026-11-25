package defpackage;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.widget.ImageView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class o0f extends tc3 {
    public final /* synthetic */ ImageView f;
    public final /* synthetic */ float g;
    public final /* synthetic */ int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0f(ImageView imageView, float f, int i) {
        super(imageView, (byte) 0);
        this.f = imageView;
        this.g = f;
        this.h = i;
    }

    @Override // defpackage.tc3
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final void f(Bitmap bitmap) {
        mwt mwtVar = null;
        ImageView imageView = this.f;
        if (bitmap != null) {
            Resources resources = imageView.getResources();
            float f = this.g;
            if (f > 0.0f) {
                int iCeil = (int) Math.ceil(2.0f * f);
                int width = bitmap.getWidth() / 2;
                int height = bitmap.getHeight() / 2;
                float fMin = Math.min(width, height);
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth() + iCeil, bitmap.getHeight() + iCeil, Bitmap.Config.ARGB_8888);
                bitmapCreateBitmap.getClass();
                float f2 = width + f;
                float f3 = height + f;
                Paint paint = new Paint();
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                canvas.drawARGB(0, 0, 0, 0);
                paint.setAntiAlias(true);
                paint.setStyle(Paint.Style.FILL);
                canvas.drawCircle(f2, f3, fMin, paint);
                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
                canvas.drawBitmap(bitmap, f, f, paint);
                paint.setXfermode(null);
                paint.setStyle(Paint.Style.STROKE);
                paint.setColor(this.h);
                paint.setStrokeWidth(iCeil);
                canvas.drawCircle(f2, f3, fMin + f, paint);
                bitmap = bitmapCreateBitmap;
            }
            mwtVar = new mwt(resources, bitmap);
            mwtVar.j = true;
            mwtVar.i = true;
            mwtVar.f = Math.min(mwtVar.l, mwtVar.k) / 2;
            mwtVar.c.setShader(mwtVar.d);
            mwtVar.invalidateSelf();
        }
        imageView.setImageDrawable(mwtVar);
    }
}
