package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import defpackage.cn1;
import defpackage.dwr;
import defpackage.mbg;
import defpackage.nbg;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class ImageFilterView extends AppCompatImageView {
    public final nbg e;
    public boolean f;
    public Drawable g;
    public Drawable h;
    public float i;
    public float j;
    public float k;
    public Path l;
    public ViewOutlineProvider m;
    public RectF n;
    public final Drawable[] o;
    public LayerDrawable p;
    public float q;
    public float r;
    public float s;
    public float t;

    public ImageFilterView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.e = new nbg();
        this.f = true;
        this.g = null;
        this.h = null;
        this.i = 0.0f;
        this.j = 0.0f;
        this.k = Float.NaN;
        Drawable[] drawableArr = new Drawable[2];
        this.o = drawableArr;
        this.q = Float.NaN;
        this.r = Float.NaN;
        this.s = Float.NaN;
        this.t = Float.NaN;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, dwr.e);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            this.g = typedArrayObtainStyledAttributes.getDrawable(0);
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == 4) {
                    this.i = typedArrayObtainStyledAttributes.getFloat(index, 0.0f);
                } else if (index == 13) {
                    setWarmth(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == 12) {
                    setSaturation(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == 3) {
                    setContrast(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == 2) {
                    setBrightness(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == 10) {
                    setRound(typedArrayObtainStyledAttributes.getDimension(index, 0.0f));
                } else if (index == 11) {
                    setRoundPercent(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == 9) {
                    setOverlay(typedArrayObtainStyledAttributes.getBoolean(index, this.f));
                } else if (index == 5) {
                    setImagePanX(typedArrayObtainStyledAttributes.getFloat(index, this.q));
                } else if (index == 6) {
                    setImagePanY(typedArrayObtainStyledAttributes.getFloat(index, this.r));
                } else if (index == 7) {
                    setImageRotate(typedArrayObtainStyledAttributes.getFloat(index, this.t));
                } else if (index == 8) {
                    setImageZoom(typedArrayObtainStyledAttributes.getFloat(index, this.s));
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            Drawable drawable = getDrawable();
            this.h = drawable;
            if (this.g == null || drawable == null) {
                Drawable drawable2 = getDrawable();
                this.h = drawable2;
                if (drawable2 != null) {
                    Drawable drawableMutate = drawable2.mutate();
                    this.h = drawableMutate;
                    drawableArr[0] = drawableMutate;
                    return;
                }
                return;
            }
            Drawable drawableMutate2 = getDrawable().mutate();
            this.h = drawableMutate2;
            drawableArr[0] = drawableMutate2;
            drawableArr[1] = this.g.mutate();
            LayerDrawable layerDrawable = new LayerDrawable(drawableArr);
            this.p = layerDrawable;
            layerDrawable.getDrawable(1).setAlpha((int) (this.i * 255.0f));
            if (!this.f) {
                this.p.getDrawable(0).setAlpha((int) ((1.0f - this.i) * 255.0f));
            }
            super.setImageDrawable(this.p);
        }
    }

    private void setOverlay(boolean z) {
        this.f = z;
    }

    public final void a() {
        if (Float.isNaN(this.q) && Float.isNaN(this.r) && Float.isNaN(this.s) && Float.isNaN(this.t)) {
            return;
        }
        float f = Float.isNaN(this.q) ? 0.0f : this.q;
        float f2 = Float.isNaN(this.r) ? 0.0f : this.r;
        float f3 = Float.isNaN(this.s) ? 1.0f : this.s;
        float f4 = Float.isNaN(this.t) ? 0.0f : this.t;
        Matrix matrix = new Matrix();
        matrix.reset();
        float intrinsicWidth = getDrawable().getIntrinsicWidth();
        float intrinsicHeight = getDrawable().getIntrinsicHeight();
        float width = getWidth();
        float height = getHeight();
        float f5 = f3 * (intrinsicWidth * height < intrinsicHeight * width ? width / intrinsicWidth : height / intrinsicHeight);
        matrix.postScale(f5, f5);
        float f6 = intrinsicWidth * f5;
        float f7 = f5 * intrinsicHeight;
        matrix.postTranslate(((((width - f6) * f) + width) - f6) * 0.5f, ((((height - f7) * f2) + height) - f7) * 0.5f);
        matrix.postRotate(f4, width / 2.0f, height / 2.0f);
        setImageMatrix(matrix);
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    public final void b() {
        if (Float.isNaN(this.q) && Float.isNaN(this.r) && Float.isNaN(this.s) && Float.isNaN(this.t)) {
            setScaleType(ImageView.ScaleType.FIT_CENTER);
        } else {
            a();
        }
    }

    public float getBrightness() {
        return this.e.d;
    }

    public float getContrast() {
        return this.e.f;
    }

    public float getCrossfade() {
        return this.i;
    }

    public float getImagePanX() {
        return this.q;
    }

    public float getImagePanY() {
        return this.r;
    }

    public float getImageRotate() {
        return this.t;
    }

    public float getImageZoom() {
        return this.s;
    }

    public float getRound() {
        return this.k;
    }

    public float getRoundPercent() {
        return this.j;
    }

    public float getSaturation() {
        return this.e.e;
    }

    public float getWarmth() {
        return this.e.g;
    }

    @Override // android.view.View
    public final void layout(int i, int i2, int i3, int i4) {
        super.layout(i, i2, i3, i4);
        a();
    }

    public void setAltImageDrawable(Drawable drawable) {
        Drawable drawableMutate = drawable.mutate();
        this.g = drawableMutate;
        Drawable drawable2 = this.h;
        Drawable[] drawableArr = this.o;
        drawableArr[0] = drawable2;
        drawableArr[1] = drawableMutate;
        LayerDrawable layerDrawable = new LayerDrawable(drawableArr);
        this.p = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.i);
    }

    public void setAltImageResource(int i) {
        Drawable drawableQ = cn1.Q(getContext(), i);
        this.g = drawableQ;
        setAltImageDrawable(drawableQ);
    }

    public void setBrightness(float f) {
        nbg nbgVar = this.e;
        nbgVar.d = f;
        nbgVar.a(this);
    }

    public void setContrast(float f) {
        nbg nbgVar = this.e;
        nbgVar.f = f;
        nbgVar.a(this);
    }

    public void setCrossfade(float f) {
        this.i = f;
        if (this.o != null) {
            if (!this.f) {
                this.p.getDrawable(0).setAlpha((int) ((1.0f - this.i) * 255.0f));
            }
            this.p.getDrawable(1).setAlpha((int) (this.i * 255.0f));
            super.setImageDrawable(this.p);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        if (this.g == null || drawable == null) {
            super.setImageDrawable(drawable);
            return;
        }
        Drawable drawableMutate = drawable.mutate();
        this.h = drawableMutate;
        Drawable[] drawableArr = this.o;
        drawableArr[0] = drawableMutate;
        drawableArr[1] = this.g;
        LayerDrawable layerDrawable = new LayerDrawable(drawableArr);
        this.p = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.i);
    }

    public void setImagePanX(float f) {
        this.q = f;
        b();
    }

    public void setImagePanY(float f) {
        this.r = f;
        b();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i) {
        if (this.g == null) {
            super.setImageResource(i);
            return;
        }
        Drawable drawableMutate = cn1.Q(getContext(), i).mutate();
        this.h = drawableMutate;
        Drawable[] drawableArr = this.o;
        drawableArr[0] = drawableMutate;
        drawableArr[1] = this.g;
        LayerDrawable layerDrawable = new LayerDrawable(drawableArr);
        this.p = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.i);
    }

    public void setImageRotate(float f) {
        this.t = f;
        b();
    }

    public void setImageZoom(float f) {
        this.s = f;
        b();
    }

    public void setRound(float f) {
        if (Float.isNaN(f)) {
            this.k = f;
            float f2 = this.j;
            this.j = -1.0f;
            setRoundPercent(f2);
            return;
        }
        boolean z = this.k != f;
        this.k = f;
        if (f != 0.0f) {
            if (this.l == null) {
                this.l = new Path();
            }
            if (this.n == null) {
                this.n = new RectF();
            }
            if (this.m == null) {
                mbg mbgVar = new mbg(this, (byte) 1);
                this.m = mbgVar;
                setOutlineProvider(mbgVar);
            }
            setClipToOutline(true);
            this.n.set(0.0f, 0.0f, getWidth(), getHeight());
            this.l.reset();
            Path path = this.l;
            RectF rectF = this.n;
            float f3 = this.k;
            path.addRoundRect(rectF, f3, f3, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z) {
            invalidateOutline();
        }
    }

    public void setRoundPercent(float f) {
        boolean z = this.j != f;
        this.j = f;
        if (f != 0.0f) {
            if (this.l == null) {
                this.l = new Path();
            }
            if (this.n == null) {
                this.n = new RectF();
            }
            if (this.m == null) {
                mbg mbgVar = new mbg(this, (byte) 0);
                this.m = mbgVar;
                setOutlineProvider(mbgVar);
            }
            setClipToOutline(true);
            int width = getWidth();
            int height = getHeight();
            float fMin = (Math.min(width, height) * this.j) / 2.0f;
            this.n.set(0.0f, 0.0f, width, height);
            this.l.reset();
            this.l.addRoundRect(this.n, fMin, fMin, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z) {
            invalidateOutline();
        }
    }

    public void setSaturation(float f) {
        nbg nbgVar = this.e;
        nbgVar.e = f;
        nbgVar.a(this);
    }

    public void setWarmth(float f) {
        nbg nbgVar = this.e;
        nbgVar.g = f;
        nbgVar.a(this);
    }

    public ImageFilterView(Context context) {
        super(context);
        this.e = new nbg();
        this.f = true;
        this.g = null;
        this.h = null;
        this.i = 0.0f;
        this.j = 0.0f;
        this.k = Float.NaN;
        this.o = new Drawable[2];
        this.q = Float.NaN;
        this.r = Float.NaN;
        this.s = Float.NaN;
        this.t = Float.NaN;
    }
}
