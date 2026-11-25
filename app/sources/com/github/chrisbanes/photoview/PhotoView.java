package com.github.chrisbanes.photoview;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import defpackage.b6o;
import defpackage.k530;
import defpackage.m6o;
import defpackage.qa20;
import defpackage.shj;
import defpackage.t5o;
import defpackage.vbq;
import defpackage.y7o;
import defpackage.z5o;
import defpackage.z6o;
import defpackage.z7o;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public class PhotoView extends AppCompatImageView {
    public final vbq e;
    public ImageView.ScaleType f;

    public PhotoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.e = new vbq(this);
        super.setScaleType(ImageView.ScaleType.MATRIX);
        ImageView.ScaleType scaleType = this.f;
        if (scaleType != null) {
            setScaleType(scaleType);
            this.f = null;
        }
    }

    public vbq getAttacher() {
        return this.e;
    }

    public RectF getDisplayRect() {
        vbq vbqVar = this.e;
        vbqVar.c();
        Matrix matrixF = vbqVar.f();
        RectF rectF = vbqVar.o;
        Drawable drawable = vbqVar.i.getDrawable();
        if (drawable == null) {
            return null;
        }
        rectF.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        matrixF.mapRect(rectF);
        return rectF;
    }

    @Override // android.widget.ImageView
    public Matrix getImageMatrix() {
        return this.e.m;
    }

    public float getMaximumScale() {
        return this.e.f;
    }

    public float getMediumScale() {
        return this.e.e;
    }

    public float getMinimumScale() {
        return this.e.d;
    }

    public float getScale() {
        return this.e.g();
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return this.e.x;
    }

    public void setAllowParentInterceptOnEdge(boolean z) {
        this.e.g = z;
    }

    @Override // android.widget.ImageView
    public final boolean setFrame(int i, int i2, int i3, int i4) {
        boolean frame = super.setFrame(i, i2, i3, i4);
        if (frame) {
            this.e.k();
        }
        return frame;
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        vbq vbqVar = this.e;
        if (vbqVar != null) {
            vbqVar.k();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i) {
        super.setImageResource(i);
        vbq vbqVar = this.e;
        if (vbqVar != null) {
            vbqVar.k();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        vbq vbqVar = this.e;
        if (vbqVar != null) {
            vbqVar.k();
        }
    }

    public void setMaximumScale(float f) {
        vbq vbqVar = this.e;
        shj.M(vbqVar.d, vbqVar.e, f);
        vbqVar.f = f;
    }

    public void setMediumScale(float f) {
        vbq vbqVar = this.e;
        shj.M(vbqVar.d, f, vbqVar.f);
        vbqVar.e = f;
    }

    public void setMinimumScale(float f) {
        vbq vbqVar = this.e;
        shj.M(f, vbqVar.e, vbqVar.f);
        vbqVar.d = f;
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.e.r = onClickListener;
    }

    public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener onDoubleTapListener) {
        this.e.j.setOnDoubleTapListener(onDoubleTapListener);
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.e.s = onLongClickListener;
    }

    public void setOnMatrixChangeListener(t5o t5oVar) {
        this.e.getClass();
    }

    public void setOnOutsidePhotoTapListener(z5o z5oVar) {
        this.e.getClass();
    }

    public void setOnPhotoTapListener(b6o b6oVar) {
        this.e.q = b6oVar;
    }

    public void setOnScaleChangeListener(m6o m6oVar) {
        this.e.getClass();
    }

    public void setOnSingleFlingListener(z6o z6oVar) {
        this.e.getClass();
    }

    public void setOnViewDragListener(y7o y7oVar) {
        this.e.getClass();
    }

    public void setOnViewTapListener(z7o z7oVar) {
        this.e.getClass();
    }

    public void setRotationBy(float f) {
        vbq vbqVar = this.e;
        vbqVar.n.postRotate(f % 360.0f);
        vbqVar.b();
    }

    public void setRotationTo(float f) {
        vbq vbqVar = this.e;
        vbqVar.n.setRotate(f % 360.0f);
        vbqVar.b();
    }

    public void setScale(float f) {
        vbq vbqVar = this.e;
        PhotoView photoView = vbqVar.i;
        vbqVar.i(f, photoView.getRight() / 2, photoView.getBottom() / 2, false);
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        vbq vbqVar = this.e;
        if (vbqVar == null) {
            this.f = scaleType;
            return;
        }
        vbqVar.getClass();
        if (scaleType == null) {
            return;
        }
        if (qa20.a[scaleType.ordinal()] == 1) {
            k530.f("Matrix scale type is not supported");
        } else if (scaleType != vbqVar.x) {
            vbqVar.x = scaleType;
            vbqVar.k();
        }
    }

    public void setZoomTransitionDuration(int i) {
        this.e.c = i;
    }

    public void setZoomable(boolean z) {
        vbq vbqVar = this.e;
        vbqVar.w = z;
        vbqVar.k();
    }

    public PhotoView(Context context) {
        this(context, null);
    }
}
