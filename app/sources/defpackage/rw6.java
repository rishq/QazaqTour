package defpackage;

import android.graphics.RectF;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.widget.ImageView;
import com.canhub.cropper.CropOverlayView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class rw6 extends Animation implements Animation.AnimationListener {
    public final ImageView b;
    public final CropOverlayView c;
    public final float[] d;
    public final float[] e;
    public final RectF f;
    public final RectF g;
    public final float[] h;
    public final float[] i;

    public rw6(ImageView imageView, CropOverlayView cropOverlayView) {
        imageView.getClass();
        cropOverlayView.getClass();
        this.b = imageView;
        this.c = cropOverlayView;
        this.d = new float[8];
        this.e = new float[8];
        this.f = new RectF();
        this.g = new RectF();
        this.h = new float[9];
        this.i = new float[9];
        setDuration(300L);
        setFillAfter(true);
        setInterpolator(new AccelerateDecelerateInterpolator());
        setAnimationListener(this);
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        transformation.getClass();
        RectF rectF = new RectF();
        RectF rectF2 = this.f;
        float f2 = rectF2.left;
        RectF rectF3 = this.g;
        rectF.left = u.a(rectF3.left, f2, f, f2);
        float f3 = rectF2.top;
        rectF.top = u.a(rectF3.top, f3, f, f3);
        float f4 = rectF2.right;
        rectF.right = u.a(rectF3.right, f4, f, f4);
        float f5 = rectF2.bottom;
        rectF.bottom = u.a(rectF3.bottom, f5, f, f5);
        float[] fArr = new float[8];
        for (int i = 0; i < 8; i++) {
            float f6 = this.d[i];
            fArr[i] = u.a(this.e[i], f6, f, f6);
        }
        CropOverlayView cropOverlayView = this.c;
        cropOverlayView.setCropWindowRect(rectF);
        ImageView imageView = this.b;
        cropOverlayView.h(imageView.getWidth(), imageView.getHeight(), fArr);
        cropOverlayView.invalidate();
        float[] fArr2 = new float[9];
        for (int i2 = 0; i2 < 9; i2++) {
            float f7 = this.h[i2];
            fArr2[i2] = u.a(this.i[i2], f7, f, f7);
        }
        imageView.getImageMatrix().setValues(fArr2);
        imageView.invalidate();
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        animation.getClass();
        this.b.clearAnimation();
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
        animation.getClass();
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        animation.getClass();
    }
}
