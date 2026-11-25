package defpackage;

import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ImageView;
import android.widget.OverScroller;
import com.github.chrisbanes.photoview.PhotoView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class vbq implements View.OnTouchListener, View.OnLayoutChangeListener {
    public final PhotoView i;
    public final GestureDetector j;
    public final c57 k;
    public b6o q;
    public View.OnClickListener r;
    public View.OnLongClickListener s;
    public cw7 t;
    public final ykg y;
    public final AccelerateDecelerateInterpolator b = new AccelerateDecelerateInterpolator();
    public int c = 200;
    public float d = 1.0f;
    public float e = 1.75f;
    public float f = 3.0f;
    public boolean g = true;
    public boolean h = false;
    public final Matrix l = new Matrix();
    public final Matrix m = new Matrix();
    public final Matrix n = new Matrix();
    public final RectF o = new RectF();
    public final float[] p = new float[9];
    public int u = 2;
    public int v = 2;
    public boolean w = true;
    public ImageView.ScaleType x = ImageView.ScaleType.FIT_CENTER;

    public vbq(PhotoView photoView) {
        ykg ykgVar = new ykg((Object) this, (byte) 15);
        this.y = ykgVar;
        this.i = photoView;
        photoView.setOnTouchListener(this);
        photoView.addOnLayoutChangeListener(this);
        if (photoView.isInEditMode()) {
            return;
        }
        this.k = new c57(photoView.getContext(), ykgVar);
        GestureDetector gestureDetector = new GestureDetector(photoView.getContext(), new kke(this, (byte) 1));
        this.j = gestureDetector;
        gestureDetector.setOnDoubleTapListener(new sbq(this));
    }

    public final void b() {
        if (c()) {
            this.i.setImageMatrix(f());
        }
    }

    public final boolean c() {
        RectF rectF;
        float f;
        Matrix matrixF = f();
        PhotoView photoView = this.i;
        Drawable drawable = photoView.getDrawable();
        float f2 = 0.0f;
        if (drawable != null) {
            float intrinsicWidth = drawable.getIntrinsicWidth();
            float intrinsicHeight = drawable.getIntrinsicHeight();
            rectF = this.o;
            rectF.set(0.0f, 0.0f, intrinsicWidth, intrinsicHeight);
            matrixF.mapRect(rectF);
        } else {
            rectF = null;
        }
        if (rectF == null) {
            return false;
        }
        float fHeight = rectF.height();
        float fWidth = rectF.width();
        float height = (photoView.getHeight() - photoView.getPaddingTop()) - photoView.getPaddingBottom();
        if (fHeight <= height) {
            int i = tbq.a[this.x.ordinal()];
            float f3 = rectF.top;
            if (i != 2) {
                f = (i != 3 ? (height - fHeight) / 2.0f : height - fHeight) - f3;
            } else {
                f = -f3;
            }
            this.v = 2;
        } else {
            float f4 = rectF.top;
            if (f4 > 0.0f) {
                this.v = 0;
                f = -f4;
            } else {
                float f5 = rectF.bottom;
                if (f5 < height) {
                    this.v = 1;
                    f = height - f5;
                } else {
                    this.v = -1;
                    f = 0.0f;
                }
            }
        }
        float width = (photoView.getWidth() - photoView.getPaddingLeft()) - photoView.getPaddingRight();
        if (fWidth <= width) {
            int i2 = tbq.a[this.x.ordinal()];
            float f6 = rectF.left;
            if (i2 != 2) {
                f2 = (i2 != 3 ? (width - fWidth) / 2.0f : width - fWidth) - f6;
            } else {
                f2 = -f6;
            }
            this.u = 2;
        } else {
            float f7 = rectF.left;
            if (f7 > 0.0f) {
                this.u = 0;
                f2 = -f7;
            } else {
                float f8 = rectF.right;
                if (f8 < width) {
                    f2 = width - f8;
                    this.u = 1;
                } else {
                    this.u = -1;
                }
            }
        }
        this.n.postTranslate(f2, f);
        return true;
    }

    public final Matrix f() {
        Matrix matrix = this.l;
        Matrix matrix2 = this.m;
        matrix2.set(matrix);
        matrix2.postConcat(this.n);
        return matrix2;
    }

    public final float g() {
        Matrix matrix = this.n;
        float[] fArr = this.p;
        matrix.getValues(fArr);
        float fPow = (float) Math.pow(fArr[0], 2.0d);
        matrix.getValues(fArr);
        return (float) Math.sqrt(fPow + ((float) Math.pow(fArr[3], 2.0d)));
    }

    public final void i(float f, float f2, float f3, boolean z) {
        if (f < this.d || f > this.f) {
            k530.l("Scale must be within the range of minScale and maxScale");
        } else if (z) {
            this.i.post(new ubq(this, g(), f, f2, f3));
        } else {
            this.n.setScale(f, f, f2, f3);
            b();
        }
    }

    public final void k() {
        boolean z = this.w;
        PhotoView photoView = this.i;
        if (z) {
            l(photoView.getDrawable());
            return;
        }
        Matrix matrix = this.n;
        matrix.reset();
        matrix.postRotate(0.0f);
        b();
        photoView.setImageMatrix(f());
        c();
    }

    public final void l(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        PhotoView photoView = this.i;
        float width = (photoView.getWidth() - photoView.getPaddingLeft()) - photoView.getPaddingRight();
        float height = (photoView.getHeight() - photoView.getPaddingTop()) - photoView.getPaddingBottom();
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        Matrix matrix = this.l;
        matrix.reset();
        float f = intrinsicWidth;
        float f2 = width / f;
        float f3 = intrinsicHeight;
        float f4 = height / f3;
        ImageView.ScaleType scaleType = this.x;
        if (scaleType == ImageView.ScaleType.CENTER) {
            matrix.postTranslate((width - f) / 2.0f, (height - f3) / 2.0f);
        } else if (scaleType == ImageView.ScaleType.CENTER_CROP) {
            float fMax = Math.max(f2, f4);
            matrix.postScale(fMax, fMax);
            matrix.postTranslate((width - (f * fMax)) / 2.0f, rr4.a(f3, fMax, height, 2.0f));
        } else if (scaleType == ImageView.ScaleType.CENTER_INSIDE) {
            float fMin = Math.min(1.0f, Math.min(f2, f4));
            matrix.postScale(fMin, fMin);
            matrix.postTranslate((width - (f * fMin)) / 2.0f, rr4.a(f3, fMin, height, 2.0f));
        } else {
            RectF rectF = new RectF(0.0f, 0.0f, f, f3);
            RectF rectF2 = new RectF(0.0f, 0.0f, width, height);
            int i = tbq.a[this.x.ordinal()];
            if (i == 1) {
                matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
            } else if (i == 2) {
                matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.START);
            } else if (i == 3) {
                matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.END);
            } else if (i == 4) {
                matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.FILL);
            }
        }
        Matrix matrix2 = this.n;
        matrix2.reset();
        matrix2.postRotate(0.0f);
        b();
        photoView.setImageMatrix(f());
        c();
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (i == i5 && i2 == i6 && i3 == i7 && i4 == i8) {
            return;
        }
        l(this.i.getDrawable());
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:42:0x00de  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e7  */
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z;
        c57 c57Var;
        GestureDetector gestureDetector;
        ScaleGestureDetector scaleGestureDetector;
        boolean zIsInProgress;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5 = false;
        if (!this.w || ((ImageView) view).getDrawable() == null) {
            return false;
        }
        int action = motionEvent.getAction();
        RectF rectF = null;
        if (action != 0) {
            if (action == 1 || action == 3) {
                float fG = g();
                float f = this.d;
                PhotoView photoView = this.i;
                RectF rectF2 = this.o;
                if (fG < f) {
                    c();
                    Matrix matrixF = f();
                    Drawable drawable = photoView.getDrawable();
                    if (drawable != null) {
                        rectF2.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
                        matrixF.mapRect(rectF2);
                        rectF = rectF2;
                    }
                    if (rectF != null) {
                        RectF rectF3 = rectF;
                        view.post(new ubq(this, g(), this.d, rectF3.centerX(), rectF3.centerY()));
                        z = true;
                    }
                } else if (g() > this.f) {
                    c();
                    Matrix matrixF2 = f();
                    Drawable drawable2 = photoView.getDrawable();
                    if (drawable2 != null) {
                        rectF2.set(0.0f, 0.0f, drawable2.getIntrinsicWidth(), drawable2.getIntrinsicHeight());
                        matrixF2.mapRect(rectF2);
                        rectF = rectF2;
                    }
                    if (rectF != null) {
                        RectF rectF4 = rectF;
                        view.post(new ubq(this, g(), this.f, rectF4.centerX(), rectF4.centerY()));
                        z = true;
                    }
                }
            }
            c57Var = this.k;
            if (c57Var != null) {
                scaleGestureDetector = c57Var.c;
                zIsInProgress = scaleGestureDetector.isInProgress();
                z2 = c57Var.e;
                try {
                    scaleGestureDetector.onTouchEvent(motionEvent);
                    c57Var.a(motionEvent);
                } catch (IllegalArgumentException unused) {
                }
                if (!zIsInProgress || scaleGestureDetector.isInProgress()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (!z2 || c57Var.e) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                if (z3 && z4) {
                    z5 = true;
                }
                this.h = z5;
                z = true;
            }
            gestureDetector = this.j;
            if (gestureDetector == null && gestureDetector.onTouchEvent(motionEvent)) {
                return true;
            }
            return z;
        }
        ViewParent parent = view.getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        cw7 cw7Var = this.t;
        if (cw7Var != null) {
            ((OverScroller) cw7Var.e).forceFinished(true);
            this.t = null;
        }
        z = false;
        c57Var = this.k;
        if (c57Var != null) {
            scaleGestureDetector = c57Var.c;
            zIsInProgress = scaleGestureDetector.isInProgress();
            z2 = c57Var.e;
            scaleGestureDetector.onTouchEvent(motionEvent);
            c57Var.a(motionEvent);
            if (zIsInProgress) {
                z3 = false;
            } else {
                z3 = false;
            }
            if (z2) {
                z4 = false;
            } else {
                z4 = false;
            }
            if (z3) {
                z5 = true;
            }
            this.h = z5;
            z = true;
        }
        gestureDetector = this.j;
        if (gestureDetector == null) {
        }
        return z;
    }
}
