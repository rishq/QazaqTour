package com.canhub.cropper;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.alltrails.alltrails.R;
import defpackage.ax6;
import defpackage.bx6;
import defpackage.cd3;
import defpackage.cx6;
import defpackage.dx6;
import defpackage.ex6;
import defpackage.gw;
import defpackage.hx6;
import defpackage.ix6;
import defpackage.kz2;
import defpackage.ln1;
import defpackage.pi9;
import defpackage.pvr;
import defpackage.rr4;
import defpackage.rw6;
import defpackage.uw6;
import defpackage.vc3;
import defpackage.ww6;
import defpackage.xw6;
import defpackage.xy6;
import defpackage.yw6;
import defpackage.zw6;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class CropImageView extends FrameLayout implements hx6 {
    public int A;
    public cx6 B;
    public yw6 C;
    public Uri D;
    public int E;
    public float F;
    public float G;
    public float H;
    public RectF I;
    public int J;
    public boolean K;
    public WeakReference L;
    public WeakReference M;
    public Uri N;
    public final ImageView b;
    public final CropOverlayView c;
    public final Matrix d;
    public final Matrix e;
    public final ProgressBar f;
    public final float[] g;
    public final float[] h;
    public rw6 i;
    public Bitmap j;
    public int k;
    public int l;
    public boolean m;
    public boolean n;
    public int o;
    public int p;
    public int q;
    public ex6 r;
    public boolean s;
    public boolean t;
    public boolean u;
    public String v;
    public float w;
    public int x;
    public boolean y;
    public boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code duplicated, block: B:17:0x0066 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x0068  */
    /* JADX WARN: Code duplicated, block: B:29:0x0240  */
    /* JADX WARN: Code duplicated, block: B:34:0x0261  */
    public CropImageView(Context context, AttributeSet attributeSet) {
        CropImageOptions cropImageOptions;
        TypedArray typedArrayObtainStyledAttributes;
        CropImageOptions cropImageOptions2;
        boolean z;
        Intent intent;
        Bundle bundleExtra;
        super(context, attributeSet);
        context.getClass();
        this.d = new Matrix();
        this.e = new Matrix();
        this.g = new float[8];
        this.h = new float[8];
        this.t = true;
        this.v = "";
        this.w = 20.0f;
        this.x = -1;
        this.y = true;
        this.z = true;
        this.E = 1;
        this.F = 1.0f;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null && (intent = activity.getIntent()) != null && (bundleExtra = intent.getBundleExtra("CROP_IMAGE_EXTRA_BUNDLE")) != null) {
            Parcelable parcelable = bundleExtra.getParcelable("CROP_IMAGE_EXTRA_OPTIONS");
            cropImageOptions = (CropImageOptions) (parcelable instanceof CropImageOptions ? parcelable : null);
            if (cropImageOptions == null) {
                if (attributeSet != null) {
                    typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, pvr.a, 0, 0);
                    typedArrayObtainStyledAttributes.getClass();
                    cropImageOptions2 = new CropImageOptions(null, null, 0.0f, 0.0f, 0.0f, null, null, false, false, false, false, false, false, 0, 0.0f, false, 0, 0, 0.0f, 0, 0.0f, 0.0f, 0.0f, 0, 0, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, false, false, 0.0f, 0, null, -1, -1);
                    this.s = typedArrayObtainStyledAttributes.getBoolean(29, this.s);
                    ex6 ex6Var = ex6.values()[typedArrayObtainStyledAttributes.getInt(30, cropImageOptions2.j.ordinal())];
                    ww6 ww6Var = ww6.values()[typedArrayObtainStyledAttributes.getInt(31, cropImageOptions2.d.ordinal())];
                    uw6 uw6Var = uw6.values()[typedArrayObtainStyledAttributes.getInt(0, cropImageOptions2.e.ordinal())];
                    xw6 xw6Var = xw6.values()[typedArrayObtainStyledAttributes.getInt(17, cropImageOptions2.i.ordinal())];
                    int integer = typedArrayObtainStyledAttributes.getInteger(1, cropImageOptions2.u);
                    int integer2 = typedArrayObtainStyledAttributes.getInteger(2, cropImageOptions2.v);
                    boolean z2 = typedArrayObtainStyledAttributes.getBoolean(3, cropImageOptions2.o);
                    boolean z3 = typedArrayObtainStyledAttributes.getBoolean(28, cropImageOptions2.p);
                    boolean z4 = typedArrayObtainStyledAttributes.getBoolean(11, cropImageOptions2.q);
                    float dimension = typedArrayObtainStyledAttributes.getDimension(13, cropImageOptions2.f);
                    float dimension2 = typedArrayObtainStyledAttributes.getDimension(35, cropImageOptions2.g);
                    float dimension3 = typedArrayObtainStyledAttributes.getDimension(36, cropImageOptions2.h);
                    float f = typedArrayObtainStyledAttributes.getFloat(20, cropImageOptions2.s);
                    int integer3 = typedArrayObtainStyledAttributes.getInteger(12, cropImageOptions2.C);
                    float dimension4 = typedArrayObtainStyledAttributes.getDimension(10, cropImageOptions2.w);
                    int integer4 = typedArrayObtainStyledAttributes.getInteger(9, cropImageOptions2.x);
                    float dimension5 = typedArrayObtainStyledAttributes.getDimension(8, cropImageOptions2.y);
                    float dimension6 = typedArrayObtainStyledAttributes.getDimension(7, cropImageOptions2.z);
                    float dimension7 = typedArrayObtainStyledAttributes.getDimension(6, cropImageOptions2.A);
                    int integer5 = typedArrayObtainStyledAttributes.getInteger(5, cropImageOptions2.B);
                    float dimension8 = typedArrayObtainStyledAttributes.getDimension(19, cropImageOptions2.D);
                    int integer6 = typedArrayObtainStyledAttributes.getInteger(18, cropImageOptions2.E);
                    int integer7 = typedArrayObtainStyledAttributes.getInteger(4, cropImageOptions2.F);
                    int dimension9 = (int) typedArrayObtainStyledAttributes.getDimension(27, cropImageOptions2.G);
                    int dimension10 = (int) typedArrayObtainStyledAttributes.getDimension(26, cropImageOptions2.H);
                    int i = (int) typedArrayObtainStyledAttributes.getFloat(25, cropImageOptions2.I);
                    int i2 = (int) typedArrayObtainStyledAttributes.getFloat(24, cropImageOptions2.J);
                    int i3 = (int) typedArrayObtainStyledAttributes.getFloat(22, cropImageOptions2.K);
                    int i4 = (int) typedArrayObtainStyledAttributes.getFloat(21, cropImageOptions2.L);
                    boolean z5 = typedArrayObtainStyledAttributes.getBoolean(15, cropImageOptions2.z1);
                    boolean z6 = typedArrayObtainStyledAttributes.getBoolean(15, cropImageOptions2.A1);
                    float dimension11 = typedArrayObtainStyledAttributes.getDimension(39, cropImageOptions2.H1);
                    int integer8 = typedArrayObtainStyledAttributes.getInteger(38, cropImageOptions2.I1);
                    boolean z7 = typedArrayObtainStyledAttributes.getBoolean(33, cropImageOptions2.l);
                    int integer9 = typedArrayObtainStyledAttributes.getInteger(23, cropImageOptions2.r);
                    boolean z8 = typedArrayObtainStyledAttributes.getBoolean(32, cropImageOptions2.k);
                    boolean z9 = typedArrayObtainStyledAttributes.getBoolean(34, cropImageOptions2.m);
                    String string = typedArrayObtainStyledAttributes.getString(37);
                    if (typedArrayObtainStyledAttributes.getBoolean(14, cropImageOptions2.t)) {
                        z = true;
                    } else {
                        z = true;
                    }
                    CropImageOptions cropImageOptions3 = new CropImageOptions(ww6Var, uw6Var, dimension, dimension2, dimension3, xw6Var, ex6Var, z8, z7, z9, z2, z3, z4, integer9, f, z, integer, integer2, dimension4, integer4, dimension5, dimension6, dimension7, integer5, integer3, dimension8, integer6, integer7, dimension9, dimension10, i, i2, i3, i4, z5, z6, dimension11, integer8, string, 4099, 530579424);
                    typedArrayObtainStyledAttributes.recycle();
                    cropImageOptions = cropImageOptions3;
                } else {
                    cropImageOptions = new CropImageOptions(null, null, 0.0f, 0.0f, 0.0f, null, null, false, false, false, false, false, false, 0, 0.0f, false, 0, 0, 0.0f, 0, 0.0f, 0.0f, 0.0f, 0, 0, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, false, false, 0.0f, 0, null, -1, -1);
                }
            }
        } else if (attributeSet != null) {
            typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, pvr.a, 0, 0);
            typedArrayObtainStyledAttributes.getClass();
            cropImageOptions2 = new CropImageOptions(null, null, 0.0f, 0.0f, 0.0f, null, null, false, false, false, false, false, false, 0, 0.0f, false, 0, 0, 0.0f, 0, 0.0f, 0.0f, 0.0f, 0, 0, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, false, false, 0.0f, 0, null, -1, -1);
            try {
                this.s = typedArrayObtainStyledAttributes.getBoolean(29, this.s);
                ex6 ex6Var2 = ex6.values()[typedArrayObtainStyledAttributes.getInt(30, cropImageOptions2.j.ordinal())];
                ww6 ww6Var2 = ww6.values()[typedArrayObtainStyledAttributes.getInt(31, cropImageOptions2.d.ordinal())];
                uw6 uw6Var2 = uw6.values()[typedArrayObtainStyledAttributes.getInt(0, cropImageOptions2.e.ordinal())];
                xw6 xw6Var2 = xw6.values()[typedArrayObtainStyledAttributes.getInt(17, cropImageOptions2.i.ordinal())];
                int integer10 = typedArrayObtainStyledAttributes.getInteger(1, cropImageOptions2.u);
                int integer11 = typedArrayObtainStyledAttributes.getInteger(2, cropImageOptions2.v);
                boolean z10 = typedArrayObtainStyledAttributes.getBoolean(3, cropImageOptions2.o);
                boolean z11 = typedArrayObtainStyledAttributes.getBoolean(28, cropImageOptions2.p);
                boolean z12 = typedArrayObtainStyledAttributes.getBoolean(11, cropImageOptions2.q);
                float dimension12 = typedArrayObtainStyledAttributes.getDimension(13, cropImageOptions2.f);
                float dimension13 = typedArrayObtainStyledAttributes.getDimension(35, cropImageOptions2.g);
                float dimension14 = typedArrayObtainStyledAttributes.getDimension(36, cropImageOptions2.h);
                float f2 = typedArrayObtainStyledAttributes.getFloat(20, cropImageOptions2.s);
                int integer12 = typedArrayObtainStyledAttributes.getInteger(12, cropImageOptions2.C);
                float dimension15 = typedArrayObtainStyledAttributes.getDimension(10, cropImageOptions2.w);
                int integer13 = typedArrayObtainStyledAttributes.getInteger(9, cropImageOptions2.x);
                float dimension16 = typedArrayObtainStyledAttributes.getDimension(8, cropImageOptions2.y);
                float dimension17 = typedArrayObtainStyledAttributes.getDimension(7, cropImageOptions2.z);
                float dimension18 = typedArrayObtainStyledAttributes.getDimension(6, cropImageOptions2.A);
                int integer14 = typedArrayObtainStyledAttributes.getInteger(5, cropImageOptions2.B);
                float dimension19 = typedArrayObtainStyledAttributes.getDimension(19, cropImageOptions2.D);
                int integer15 = typedArrayObtainStyledAttributes.getInteger(18, cropImageOptions2.E);
                int integer16 = typedArrayObtainStyledAttributes.getInteger(4, cropImageOptions2.F);
                int dimension20 = (int) typedArrayObtainStyledAttributes.getDimension(27, cropImageOptions2.G);
                int dimension110 = (int) typedArrayObtainStyledAttributes.getDimension(26, cropImageOptions2.H);
                int i5 = (int) typedArrayObtainStyledAttributes.getFloat(25, cropImageOptions2.I);
                int i6 = (int) typedArrayObtainStyledAttributes.getFloat(24, cropImageOptions2.J);
                int i7 = (int) typedArrayObtainStyledAttributes.getFloat(22, cropImageOptions2.K);
                int i8 = (int) typedArrayObtainStyledAttributes.getFloat(21, cropImageOptions2.L);
                boolean z13 = typedArrayObtainStyledAttributes.getBoolean(15, cropImageOptions2.z1);
                boolean z14 = typedArrayObtainStyledAttributes.getBoolean(15, cropImageOptions2.A1);
                float dimension111 = typedArrayObtainStyledAttributes.getDimension(39, cropImageOptions2.H1);
                int integer17 = typedArrayObtainStyledAttributes.getInteger(38, cropImageOptions2.I1);
                boolean z15 = typedArrayObtainStyledAttributes.getBoolean(33, cropImageOptions2.l);
                int integer18 = typedArrayObtainStyledAttributes.getInteger(23, cropImageOptions2.r);
                boolean z16 = typedArrayObtainStyledAttributes.getBoolean(32, cropImageOptions2.k);
                boolean z17 = typedArrayObtainStyledAttributes.getBoolean(34, cropImageOptions2.m);
                String string2 = typedArrayObtainStyledAttributes.getString(37);
                if (typedArrayObtainStyledAttributes.getBoolean(14, cropImageOptions2.t) || (typedArrayObtainStyledAttributes.hasValue(1) && typedArrayObtainStyledAttributes.hasValue(1))) {
                    z = true;
                } else {
                    z = false;
                }
                CropImageOptions cropImageOptions4 = new CropImageOptions(ww6Var2, uw6Var2, dimension12, dimension13, dimension14, xw6Var2, ex6Var2, z16, z15, z17, z10, z11, z12, integer18, f2, z, integer10, integer11, dimension15, integer13, dimension16, dimension17, dimension18, integer14, integer12, dimension19, integer15, integer16, dimension20, dimension110, i5, i6, i7, i8, z13, z14, dimension111, integer17, string2, 4099, 530579424);
                typedArrayObtainStyledAttributes.recycle();
                cropImageOptions = cropImageOptions4;
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        } else {
            cropImageOptions = new CropImageOptions(null, null, 0.0f, 0.0f, 0.0f, null, null, false, false, false, false, false, false, 0, 0.0f, false, 0, 0, 0.0f, 0, 0.0f, 0.0f, 0.0f, 0, 0, 0.0f, 0, 0, 0, 0, 0, 0, 0, 0, false, false, 0.0f, 0, null, -1, -1);
        }
        this.r = cropImageOptions.j;
        this.z = cropImageOptions.o;
        this.A = cropImageOptions.r;
        this.w = cropImageOptions.H1;
        this.u = cropImageOptions.l;
        this.t = cropImageOptions.k;
        this.y = cropImageOptions.m;
        this.m = cropImageOptions.z1;
        this.n = cropImageOptions.A1;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.crop_image_view, (ViewGroup) this, true);
        View viewFindViewById = viewInflate.findViewById(R.id.ImageView_image);
        viewFindViewById.getClass();
        ImageView imageView = (ImageView) viewFindViewById;
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.MATRIX);
        CropOverlayView cropOverlayView = (CropOverlayView) viewInflate.findViewById(R.id.CropOverlayView);
        this.c = cropOverlayView;
        cropOverlayView.setCropWindowChangeListener(this);
        cropOverlayView.setInitialAttributeValues(cropImageOptions);
        View viewFindViewById2 = viewInflate.findViewById(R.id.CropProgressBar);
        viewFindViewById2.getClass();
        ProgressBar progressBar = (ProgressBar) viewFindViewById2;
        this.f = progressBar;
        progressBar.setIndeterminateTintList(ColorStateList.valueOf(cropImageOptions.n));
        h();
    }

    public final void a(float f, float f2, boolean z, boolean z2) {
        Bitmap bitmap = this.j;
        if (bitmap != null) {
            float fMin = 0.0f;
            if (f <= 0.0f || f2 <= 0.0f) {
                return;
            }
            Matrix matrix = this.d;
            Matrix matrix2 = this.e;
            matrix.invert(matrix2);
            CropOverlayView cropOverlayView = this.c;
            cropOverlayView.getClass();
            RectF cropWindowRect = cropOverlayView.getCropWindowRect();
            matrix2.mapRect(cropWindowRect);
            matrix.reset();
            matrix.postTranslate((f - bitmap.getWidth()) / 2.0f, (f2 - bitmap.getHeight()) / 2.0f);
            d();
            int i = this.l;
            float[] fArr = this.g;
            if (i > 0) {
                Rect rect = cd3.a;
                fArr.getClass();
                matrix.postRotate(i, (cd3.n(fArr) + cd3.o(fArr)) / 2.0f, (cd3.p(fArr) + cd3.l(fArr)) / 2.0f);
                d();
            }
            Rect rect2 = cd3.a;
            fArr.getClass();
            float fMin2 = Math.min(f / (cd3.o(fArr) - cd3.n(fArr)), f2 / (cd3.l(fArr) - cd3.p(fArr)));
            ex6 ex6Var = this.r;
            if (ex6Var == ex6.FIT_CENTER || ((ex6Var == ex6.CENTER_INSIDE && fMin2 < 1.0f) || (fMin2 > 1.0f && this.z))) {
                matrix.postScale(fMin2, fMin2, (cd3.n(fArr) + cd3.o(fArr)) / 2.0f, (cd3.p(fArr) + cd3.l(fArr)) / 2.0f);
                d();
            } else if (ex6Var == ex6.CENTER_CROP) {
                this.F = Math.max(getWidth() / (cd3.o(fArr) - cd3.n(fArr)), getHeight() / (cd3.l(fArr) - cd3.p(fArr)));
            }
            boolean z3 = this.m;
            float f3 = this.F;
            float f4 = z3 ? -f3 : f3;
            if (this.n) {
                f3 = -f3;
            }
            matrix.postScale(f4, f3, (cd3.n(fArr) + cd3.o(fArr)) / 2.0f, (cd3.p(fArr) + cd3.l(fArr)) / 2.0f);
            d();
            matrix.mapRect(cropWindowRect);
            if (this.r == ex6.CENTER_CROP && z && !z2) {
                this.G = 0.0f;
                this.H = 0.0f;
            } else if (z) {
                this.G = f > cd3.o(fArr) - cd3.n(fArr) ? 0.0f : Math.max(Math.min((f / 2.0f) - cropWindowRect.centerX(), -cd3.n(fArr)), getWidth() - cd3.o(fArr)) / f4;
                fMin = f2 <= cd3.l(fArr) - cd3.p(fArr) ? Math.max(Math.min((f2 / 2.0f) - cropWindowRect.centerY(), -cd3.p(fArr)), getHeight() - cd3.l(fArr)) / f3 : 0.0f;
                this.H = fMin;
            } else {
                this.G = Math.min(Math.max(this.G * f4, -cropWindowRect.left), (-cropWindowRect.right) + f) / f4;
                fMin = Math.min(Math.max(this.H * f3, -cropWindowRect.top), (-cropWindowRect.bottom) + f2) / f3;
                this.H = fMin;
            }
            matrix.postTranslate(this.G * f4, fMin * f3);
            cropWindowRect.offset(this.G * f4, this.H * f3);
            cropOverlayView.setCropWindowRect(cropWindowRect);
            d();
            cropOverlayView.invalidate();
            ImageView imageView = this.b;
            if (z2) {
                rw6 rw6Var = this.i;
                rw6Var.getClass();
                System.arraycopy(fArr, 0, rw6Var.e, 0, 8);
                rw6Var.g.set(rw6Var.c.getCropWindowRect());
                matrix.getValues(rw6Var.i);
                imageView.startAnimation(this.i);
            } else {
                imageView.setImageMatrix(matrix);
            }
            i(false);
        }
    }

    public final void b() {
        Bitmap bitmap = this.j;
        if (bitmap != null && (this.q > 0 || this.D != null)) {
            bitmap.getClass();
            bitmap.recycle();
        }
        this.j = null;
        this.q = 0;
        this.D = null;
        this.E = 1;
        this.l = 0;
        this.F = 1.0f;
        this.G = 0.0f;
        this.H = 0.0f;
        this.d.reset();
        this.I = null;
        this.J = 0;
        this.b.setImageBitmap(null);
        g();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x008a  */
    public final void c(boolean z, boolean z2) {
        float fMax;
        int width = getWidth();
        int height = getHeight();
        if (this.j == null || width <= 0 || height <= 0) {
            return;
        }
        CropOverlayView cropOverlayView = this.c;
        cropOverlayView.getClass();
        RectF cropWindowRect = cropOverlayView.getCropWindowRect();
        if (z) {
            if (cropWindowRect.left < 0.0f || cropWindowRect.top < 0.0f || cropWindowRect.right > width || cropWindowRect.bottom > height) {
                a(width, height, false, false);
                return;
            }
            return;
        }
        if (this.z || this.F > 1.0f) {
            if (this.F < this.A) {
                float f = width;
                if (cropWindowRect.width() < f * 0.5f) {
                    float f2 = height;
                    if (cropWindowRect.height() < 0.5f * f2) {
                        fMax = Math.min(this.A, Math.min(f / ((cropWindowRect.width() / this.F) / 0.64f), f2 / ((cropWindowRect.height() / this.F) / 0.64f)));
                    } else {
                        fMax = 0.0f;
                    }
                } else {
                    fMax = 0.0f;
                }
            } else {
                fMax = 0.0f;
            }
            if (this.F > 1.0f) {
                float f3 = width;
                if (cropWindowRect.width() > f3 * 0.65f || cropWindowRect.height() > height * 0.65f) {
                    fMax = Math.max(1.0f, Math.min(f3 / ((cropWindowRect.width() / this.F) / 0.51f), height / ((cropWindowRect.height() / this.F) / 0.51f)));
                }
            }
            float f4 = this.z ? fMax : 1.0f;
            if (f4 <= 0.0f || f4 == this.F) {
                return;
            }
            if (z2) {
                rw6 rw6Var = this.i;
                if (rw6Var == null) {
                    rw6Var = new rw6(this.b, cropOverlayView);
                    this.i = rw6Var;
                }
                float[] fArr = this.g;
                fArr.getClass();
                Matrix matrix = this.d;
                matrix.getClass();
                rw6Var.reset();
                System.arraycopy(fArr, 0, rw6Var.d, 0, 8);
                rw6Var.f.set(rw6Var.c.getCropWindowRect());
                matrix.getValues(rw6Var.h);
            }
            this.F = f4;
            a(width, height, true, z2);
        }
    }

    public final void d() {
        float[] fArr = this.g;
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        Bitmap bitmap = this.j;
        bitmap.getClass();
        fArr[2] = bitmap.getWidth();
        fArr[3] = 0.0f;
        Bitmap bitmap2 = this.j;
        bitmap2.getClass();
        fArr[4] = bitmap2.getWidth();
        Bitmap bitmap3 = this.j;
        bitmap3.getClass();
        fArr[5] = bitmap3.getHeight();
        fArr[6] = 0.0f;
        Bitmap bitmap4 = this.j;
        bitmap4.getClass();
        fArr[7] = bitmap4.getHeight();
        Matrix matrix = this.d;
        matrix.mapPoints(fArr);
        float[] fArr2 = this.h;
        fArr2[0] = 0.0f;
        fArr2[1] = 0.0f;
        fArr2[2] = 100.0f;
        fArr2[3] = 0.0f;
        fArr2[4] = 100.0f;
        fArr2[5] = 100.0f;
        fArr2[6] = 0.0f;
        fArr2[7] = 100.0f;
        matrix.mapPoints(fArr2);
    }

    public final void e(int i) {
        if (this.j != null) {
            int i2 = i < 0 ? (i % 360) + 360 : i % 360;
            CropOverlayView cropOverlayView = this.c;
            cropOverlayView.getClass();
            boolean z = !cropOverlayView.A && ((46 <= i2 && i2 < 135) || (216 <= i2 && i2 < 305));
            RectF rectF = cd3.c;
            rectF.set(cropOverlayView.getCropWindowRect());
            float fHeight = (z ? rectF.height() : rectF.width()) / 2.0f;
            float fWidth = (z ? rectF.width() : rectF.height()) / 2.0f;
            if (z) {
                boolean z2 = this.m;
                this.m = this.n;
                this.n = z2;
            }
            Matrix matrix = this.d;
            Matrix matrix2 = this.e;
            matrix.invert(matrix2);
            float[] fArr = cd3.d;
            fArr[0] = rectF.centerX();
            fArr[1] = rectF.centerY();
            fArr[2] = 0.0f;
            fArr[3] = 0.0f;
            fArr[4] = 1.0f;
            fArr[5] = 0.0f;
            matrix2.mapPoints(fArr);
            this.l = (this.l + i2) % 360;
            a(getWidth(), getHeight(), true, false);
            float[] fArr2 = cd3.e;
            matrix.mapPoints(fArr2, fArr);
            float fSqrt = this.F / ((float) Math.sqrt(Math.pow(fArr2[5] - fArr2[3], 2.0d) + Math.pow(fArr2[4] - fArr2[2], 2.0d)));
            this.F = fSqrt;
            this.F = Math.max(fSqrt, 1.0f);
            a(getWidth(), getHeight(), true, false);
            matrix.mapPoints(fArr2, fArr);
            float fSqrt2 = (float) Math.sqrt(Math.pow(fArr2[5] - fArr2[3], 2.0d) + Math.pow(fArr2[4] - fArr2[2], 2.0d));
            float f = fHeight * fSqrt2;
            float f2 = fWidth * fSqrt2;
            float f3 = fArr2[0];
            float f4 = fArr2[1];
            rectF.set(f3 - f, f4 - f2, f3 + f, f4 + f2);
            cropOverlayView.g();
            cropOverlayView.setCropWindowRect(rectF);
            a(getWidth(), getHeight(), true, false);
            c(false, false);
            RectF cropWindowRect = cropOverlayView.getCropWindowRect();
            cropOverlayView.e(cropWindowRect);
            xy6 xy6Var = cropOverlayView.h;
            xy6Var.getClass();
            xy6Var.a.set(cropWindowRect);
        }
    }

    public final void f(Bitmap bitmap, int i, Uri uri, int i2, int i3) {
        Bitmap bitmap2 = this.j;
        if (bitmap2 == null || !Intrinsics.f(bitmap2, bitmap)) {
            b();
            this.j = bitmap;
            this.b.setImageBitmap(bitmap);
            this.D = uri;
            this.q = i;
            this.E = i2;
            this.l = i3;
            a(getWidth(), getHeight(), true, false);
            CropOverlayView cropOverlayView = this.c;
            if (cropOverlayView != null) {
                cropOverlayView.g();
                g();
            }
        }
    }

    public final void g() {
        CropOverlayView cropOverlayView = this.c;
        if (cropOverlayView != null) {
            cropOverlayView.setVisibility((!this.t || this.j == null) ? 4 : 0);
        }
    }

    public final Pair<Integer, Integer> getAspectRatio() {
        CropOverlayView cropOverlayView = this.c;
        cropOverlayView.getClass();
        return new Pair<>(Integer.valueOf(cropOverlayView.getAspectRatioX()), Integer.valueOf(cropOverlayView.getAspectRatioY()));
    }

    public final uw6 getCornerShape() {
        CropOverlayView cropOverlayView = this.c;
        cropOverlayView.getClass();
        return cropOverlayView.getCornerShape();
    }

    public final String getCropLabelText() {
        return this.v;
    }

    public final int getCropLabelTextColor() {
        return this.x;
    }

    public final float getCropLabelTextSize() {
        return this.w;
    }

    public final float[] getCropPoints() {
        CropOverlayView cropOverlayView = this.c;
        cropOverlayView.getClass();
        RectF cropWindowRect = cropOverlayView.getCropWindowRect();
        float f = cropWindowRect.left;
        float f2 = cropWindowRect.top;
        float f3 = cropWindowRect.right;
        float f4 = cropWindowRect.bottom;
        float[] fArr = {f, f2, f3, f2, f3, f4, f, f4};
        Matrix matrix = this.d;
        Matrix matrix2 = this.e;
        matrix.invert(matrix2);
        matrix2.mapPoints(fArr);
        float[] fArr2 = new float[8];
        for (int i = 0; i < 8; i++) {
            fArr2[i] = fArr[i] * this.E;
        }
        return fArr2;
    }

    public final Rect getCropRect() {
        int i = this.E;
        Bitmap bitmap = this.j;
        if (bitmap == null) {
            return null;
        }
        float[] cropPoints = getCropPoints();
        int width = bitmap.getWidth() * i;
        int height = i * bitmap.getHeight();
        Rect rect = cd3.a;
        CropOverlayView cropOverlayView = this.c;
        cropOverlayView.getClass();
        return cd3.m(cropPoints, width, height, cropOverlayView.A, cropOverlayView.getAspectRatioX(), cropOverlayView.getAspectRatioY());
    }

    public final ww6 getCropShape() {
        CropOverlayView cropOverlayView = this.c;
        cropOverlayView.getClass();
        return cropOverlayView.getCropShape();
    }

    public final RectF getCropWindowRect() {
        CropOverlayView cropOverlayView = this.c;
        if (cropOverlayView != null) {
            return cropOverlayView.getCropWindowRect();
        }
        return null;
    }

    public final Bitmap getCroppedImage() {
        kz2 kz2VarE;
        Rect rect = cd3.a;
        dx6 dx6Var = dx6.RESIZE_INSIDE;
        dx6Var.getClass();
        Bitmap bitmap = this.j;
        if (bitmap == null) {
            return null;
        }
        Uri uri = this.D;
        CropOverlayView cropOverlayView = this.c;
        if (uri == null || (this.E <= 1 && dx6Var != dx6.SAMPLING)) {
            float[] cropPoints = getCropPoints();
            int i = this.l;
            cropOverlayView.getClass();
            kz2VarE = cd3.e(bitmap, cropPoints, i, cropOverlayView.A, cropOverlayView.getAspectRatioX(), cropOverlayView.getAspectRatioY(), this.m, this.n);
        } else {
            Context context = getContext();
            context.getClass();
            Uri uri2 = this.D;
            float[] cropPoints2 = getCropPoints();
            int i2 = this.l;
            Bitmap bitmap2 = this.j;
            bitmap2.getClass();
            int width = bitmap2.getWidth() * this.E;
            Bitmap bitmap3 = this.j;
            bitmap3.getClass();
            int height = bitmap3.getHeight() * this.E;
            cropOverlayView.getClass();
            kz2VarE = cd3.c(context, uri2, cropPoints2, i2, width, height, cropOverlayView.A, cropOverlayView.getAspectRatioX(), cropOverlayView.getAspectRatioY(), 0, 0, this.m, this.n);
        }
        return cd3.r((Bitmap) kz2VarE.d, 0, 0, dx6Var);
    }

    public final Uri getCustomOutputUri() {
        return this.N;
    }

    public final xw6 getGuidelines() {
        CropOverlayView cropOverlayView = this.c;
        cropOverlayView.getClass();
        return cropOverlayView.getGuidelines();
    }

    public final int getImageResource() {
        return this.q;
    }

    public final Uri getImageUri() {
        return this.D;
    }

    public final int getMaxZoom() {
        return this.A;
    }

    public final int getRotatedDegrees() {
        return this.l;
    }

    public final ex6 getScaleType() {
        return this.r;
    }

    public final Rect getWholeImageRect() {
        int i = this.E;
        Bitmap bitmap = this.j;
        if (bitmap == null) {
            return null;
        }
        return new Rect(0, 0, bitmap.getWidth() * i, bitmap.getHeight() * i);
    }

    public final void h() {
        this.f.setVisibility(this.y && ((this.j == null && this.L != null) || this.M != null) ? 0 : 4);
    }

    public final void i(boolean z) {
        Bitmap bitmap = this.j;
        CropOverlayView cropOverlayView = this.c;
        if (bitmap != null && !z) {
            float f = this.E * 100.0f;
            Rect rect = cd3.a;
            float[] fArr = this.h;
            fArr.getClass();
            float fO = f / (cd3.o(fArr) - cd3.n(fArr));
            float fL = (this.E * 100.0f) / (cd3.l(fArr) - cd3.p(fArr));
            cropOverlayView.getClass();
            float width = getWidth();
            float height = getHeight();
            xy6 xy6Var = cropOverlayView.h;
            xy6Var.e = width;
            xy6Var.f = height;
            xy6Var.k = fO;
            xy6Var.l = fL;
        }
        cropOverlayView.getClass();
        cropOverlayView.h(getWidth(), getHeight(), z ? null : this.g);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.o <= 0 || this.p <= 0) {
            i(true);
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.width = this.o;
        layoutParams.height = this.p;
        setLayoutParams(layoutParams);
        if (this.j == null) {
            i(true);
            return;
        }
        float f = i3 - i;
        float f2 = i4 - i2;
        a(f, f2, true, false);
        RectF rectF = this.I;
        if (rectF == null) {
            if (this.K) {
                this.K = false;
                c(false, false);
                return;
            }
            return;
        }
        int i5 = this.J;
        if (i5 != this.k) {
            this.l = i5;
            a(f, f2, true, false);
            this.J = 0;
        }
        this.d.mapRect(this.I);
        CropOverlayView cropOverlayView = this.c;
        if (cropOverlayView != null) {
            cropOverlayView.setCropWindowRect(rectF);
        }
        c(false, false);
        if (cropOverlayView != null) {
            RectF cropWindowRect = cropOverlayView.getCropWindowRect();
            cropOverlayView.e(cropWindowRect);
            xy6 xy6Var = cropOverlayView.h;
            xy6Var.getClass();
            xy6Var.a.set(cropWindowRect);
        }
        this.I = null;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int width;
        int height;
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        Bitmap bitmap = this.j;
        if (bitmap == null) {
            setMeasuredDimension(size, size2);
            return;
        }
        if (size2 == 0) {
            size2 = bitmap.getHeight();
        }
        double width2 = size < bitmap.getWidth() ? ((double) size) / ((double) bitmap.getWidth()) : Double.POSITIVE_INFINITY;
        double height2 = size2 < bitmap.getHeight() ? ((double) size2) / ((double) bitmap.getHeight()) : Double.POSITIVE_INFINITY;
        if (width2 == Double.POSITIVE_INFINITY && height2 == Double.POSITIVE_INFINITY) {
            width = bitmap.getWidth();
            height = bitmap.getHeight();
        } else if (width2 <= height2) {
            height = (int) (((double) bitmap.getHeight()) * width2);
            width = size;
        } else {
            width = (int) (((double) bitmap.getWidth()) * height2);
            height = size2;
        }
        if (mode == Integer.MIN_VALUE) {
            size = Math.min(width, size);
        } else if (mode != 1073741824) {
            size = width;
        }
        if (mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(height, size2);
        } else if (mode2 != 1073741824) {
            size2 = height;
        }
        this.o = size;
        this.p = size2;
        setMeasuredDimension(size, size2);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0067  */
    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        CropImageView cropImageView;
        Bitmap bitmap;
        parcelable.getClass();
        if (!(parcelable instanceof Bundle)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        if (this.L == null && this.D == null && this.j == null && this.q == 0) {
            Bundle bundle = (Bundle) parcelable;
            Parcelable parcelable2 = bundle.getParcelable("LOADED_IMAGE_URI");
            if (!(parcelable2 instanceof Uri)) {
                parcelable2 = null;
            }
            Uri uri = (Uri) parcelable2;
            if (uri != null) {
                String string = bundle.getString("LOADED_IMAGE_STATE_BITMAP_KEY");
                if (string != null) {
                    Rect rect = cd3.a;
                    Pair pair = cd3.g;
                    if (pair != null) {
                        bitmap = Intrinsics.f(pair.first, string) ? (Bitmap) ((WeakReference) pair.second).get() : null;
                    } else {
                        bitmap = null;
                    }
                    cd3.g = null;
                    if (bitmap == null || bitmap.isRecycled()) {
                        cropImageView = this;
                    } else {
                        cropImageView = this;
                        cropImageView.f(bitmap, 0, uri, bundle.getInt("LOADED_SAMPLE_SIZE"), 0);
                    }
                } else {
                    cropImageView = this;
                }
                if (cropImageView.D == null) {
                    cropImageView.setImageUriAsync(uri);
                    Unit unit = Unit.a;
                }
            } else {
                cropImageView = this;
                int i = bundle.getInt("LOADED_IMAGE_RESOURCE");
                if (i > 0) {
                    cropImageView.setImageResource(i);
                } else {
                    Parcelable parcelable3 = bundle.getParcelable("LOADING_IMAGE_URI");
                    if (!(parcelable3 instanceof Uri)) {
                        parcelable3 = null;
                    }
                    Uri uri2 = (Uri) parcelable3;
                    if (uri2 != null) {
                        cropImageView.setImageUriAsync(uri2);
                    }
                }
            }
            int i2 = bundle.getInt("DEGREES_ROTATED");
            cropImageView.J = i2;
            cropImageView.l = i2;
            Parcelable parcelable4 = bundle.getParcelable("INITIAL_CROP_RECT");
            if (!(parcelable4 instanceof Rect)) {
                parcelable4 = null;
            }
            Rect rect2 = (Rect) parcelable4;
            CropOverlayView cropOverlayView = cropImageView.c;
            if (rect2 != null && (rect2.width() > 0 || rect2.height() > 0)) {
                cropOverlayView.getClass();
                cropOverlayView.setInitialCropWindowRect(rect2);
            }
            Parcelable parcelable5 = bundle.getParcelable("CROP_WINDOW_RECT");
            if (!(parcelable5 instanceof RectF)) {
                parcelable5 = null;
            }
            RectF rectF = (RectF) parcelable5;
            if (rectF != null && (rectF.width() > 0.0f || rectF.height() > 0.0f)) {
                cropImageView.I = rectF;
            }
            cropOverlayView.getClass();
            String string2 = bundle.getString("CROP_SHAPE");
            string2.getClass();
            cropOverlayView.setCropShape(ww6.valueOf(string2));
            cropImageView.z = bundle.getBoolean("CROP_AUTO_ZOOM_ENABLED");
            cropImageView.A = bundle.getInt("CROP_MAX_ZOOM");
            cropImageView.m = bundle.getBoolean("CROP_FLIP_HORIZONTALLY");
            cropImageView.n = bundle.getBoolean("CROP_FLIP_VERTICALLY");
            boolean z = bundle.getBoolean("SHOW_CROP_LABEL");
            cropImageView.u = z;
            cropOverlayView.setCropperTextLabelVisibility(z);
        } else {
            cropImageView = this;
        }
        Parcelable parcelable6 = ((Bundle) parcelable).getParcelable("instanceState");
        super.onRestoreInstanceState(parcelable6 != null ? parcelable6 : null);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() throws Throwable {
        Uri uriS;
        if (this.D == null && this.j == null && this.q < 1) {
            return super.onSaveInstanceState();
        }
        Bundle bundle = new Bundle();
        if (this.s && this.D == null && this.q < 1) {
            Rect rect = cd3.a;
            Context context = getContext();
            context.getClass();
            Bitmap bitmap = this.j;
            Uri uri = this.N;
            try {
                bitmap.getClass();
                uriS = cd3.s(context, bitmap, Bitmap.CompressFormat.JPEG, 95, uri);
            } catch (Exception e) {
                Log.w("AIC", "Failed to write bitmap to temp file for image-cropper save instance state", e);
                uriS = null;
            }
        } else {
            uriS = this.D;
        }
        if (uriS != null && this.j != null) {
            String strF = rr4.f();
            Rect rect2 = cd3.a;
            cd3.g = new Pair(strF, new WeakReference(this.j));
            bundle.putString("LOADED_IMAGE_STATE_BITMAP_KEY", strF);
        }
        WeakReference weakReference = this.L;
        vc3 vc3Var = weakReference != null ? (vc3) weakReference.get() : null;
        if (vc3Var != null) {
            bundle.putParcelable("LOADING_IMAGE_URI", vc3Var.c);
        }
        bundle.putParcelable("instanceState", super.onSaveInstanceState());
        bundle.putParcelable("LOADED_IMAGE_URI", uriS);
        bundle.putInt("LOADED_IMAGE_RESOURCE", this.q);
        bundle.putInt("LOADED_SAMPLE_SIZE", this.E);
        bundle.putInt("DEGREES_ROTATED", this.l);
        CropOverlayView cropOverlayView = this.c;
        cropOverlayView.getClass();
        bundle.putParcelable("INITIAL_CROP_RECT", cropOverlayView.getInitialCropWindowRect());
        RectF rectF = cd3.c;
        rectF.set(cropOverlayView.getCropWindowRect());
        Matrix matrix = this.d;
        Matrix matrix2 = this.e;
        matrix.invert(matrix2);
        matrix2.mapRect(rectF);
        bundle.putParcelable("CROP_WINDOW_RECT", rectF);
        ww6 cropShape = cropOverlayView.getCropShape();
        cropShape.getClass();
        bundle.putString("CROP_SHAPE", cropShape.name());
        bundle.putBoolean("CROP_AUTO_ZOOM_ENABLED", this.z);
        bundle.putInt("CROP_MAX_ZOOM", this.A);
        bundle.putBoolean("CROP_FLIP_HORIZONTALLY", this.m);
        bundle.putBoolean("CROP_FLIP_VERTICALLY", this.n);
        bundle.putBoolean("SHOW_CROP_LABEL", this.u);
        return bundle;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.K = i3 > 0 && i4 > 0;
    }

    public final void setAutoZoomEnabled(boolean z) {
        if (this.z != z) {
            this.z = z;
            c(false, false);
            CropOverlayView cropOverlayView = this.c;
            cropOverlayView.getClass();
            cropOverlayView.invalidate();
        }
    }

    public final void setCenterMoveEnabled(boolean z) {
        CropOverlayView cropOverlayView = this.c;
        cropOverlayView.getClass();
        if (cropOverlayView.g != z) {
            cropOverlayView.g = z;
            c(false, false);
            cropOverlayView.invalidate();
        }
    }

    public final void setCornerShape(uw6 uw6Var) {
        CropOverlayView cropOverlayView = this.c;
        cropOverlayView.getClass();
        uw6Var.getClass();
        cropOverlayView.setCropCornerShape(uw6Var);
    }

    public final void setCropLabelText(String str) {
        str.getClass();
        this.v = str;
        CropOverlayView cropOverlayView = this.c;
        if (cropOverlayView != null) {
            cropOverlayView.setCropLabelText(str);
        }
    }

    public final void setCropLabelTextColor(int i) {
        this.x = i;
        CropOverlayView cropOverlayView = this.c;
        if (cropOverlayView != null) {
            cropOverlayView.setCropLabelTextColor(i);
        }
    }

    public final void setCropLabelTextSize(float f) {
        this.w = getCropLabelTextSize();
        CropOverlayView cropOverlayView = this.c;
        if (cropOverlayView != null) {
            cropOverlayView.setCropLabelTextSize(f);
        }
    }

    public final void setCropRect(Rect rect) {
        CropOverlayView cropOverlayView = this.c;
        cropOverlayView.getClass();
        cropOverlayView.setInitialCropWindowRect(rect);
    }

    public final void setCropShape(ww6 ww6Var) {
        CropOverlayView cropOverlayView = this.c;
        cropOverlayView.getClass();
        ww6Var.getClass();
        cropOverlayView.setCropShape(ww6Var);
    }

    public final void setCustomOutputUri(Uri uri) {
        this.N = uri;
    }

    public final void setFixedAspectRatio(boolean z) {
        CropOverlayView cropOverlayView = this.c;
        cropOverlayView.getClass();
        cropOverlayView.setFixedAspectRatio(z);
    }

    public final void setFlippedHorizontally(boolean z) {
        if (this.m != z) {
            this.m = z;
            a(getWidth(), getHeight(), true, false);
        }
    }

    public final void setFlippedVertically(boolean z) {
        if (this.n != z) {
            this.n = z;
            a(getWidth(), getHeight(), true, false);
        }
    }

    public final void setGuidelines(xw6 xw6Var) {
        CropOverlayView cropOverlayView = this.c;
        cropOverlayView.getClass();
        xw6Var.getClass();
        cropOverlayView.setGuidelines(xw6Var);
    }

    public final void setImageBitmap(Bitmap bitmap) {
        CropOverlayView cropOverlayView = this.c;
        cropOverlayView.getClass();
        cropOverlayView.setInitialCropWindowRect(null);
        f(bitmap, 0, null, 1, 0);
    }

    public final void setImageCropOptions(CropImageOptions cropImageOptions) {
        cropImageOptions.getClass();
        ex6 ex6Var = cropImageOptions.j;
        boolean z = cropImageOptions.o;
        boolean z2 = cropImageOptions.m;
        boolean z3 = cropImageOptions.k;
        setScaleType(ex6Var);
        this.N = cropImageOptions.P;
        CropOverlayView cropOverlayView = this.c;
        if (cropOverlayView != null) {
            cropOverlayView.setInitialAttributeValues(cropImageOptions);
        }
        setMultiTouchEnabled(cropImageOptions.p);
        setCenterMoveEnabled(cropImageOptions.q);
        setShowCropOverlay(z3);
        setShowProgressBar(z2);
        setAutoZoomEnabled(z);
        setMaxZoom(cropImageOptions.r);
        setFlippedHorizontally(cropImageOptions.z1);
        setFlippedVertically(cropImageOptions.A1);
        this.z = z;
        this.t = z3;
        this.y = z2;
        this.f.setIndeterminateTintList(ColorStateList.valueOf(cropImageOptions.n));
    }

    public final void setImageResource(int i) {
        if (i != 0) {
            CropOverlayView cropOverlayView = this.c;
            cropOverlayView.getClass();
            cropOverlayView.setInitialCropWindowRect(null);
            f(BitmapFactory.decodeResource(getResources(), i), i, null, 1, 0);
        }
    }

    public final void setImageUriAsync(Uri uri) {
        vc3 vc3Var;
        if (uri != null) {
            WeakReference weakReference = this.L;
            Continuation continuation = null;
            if (weakReference != null && (vc3Var = (vc3) weakReference.get()) != null) {
                vc3Var.g.a(null);
            }
            b();
            CropOverlayView cropOverlayView = this.c;
            cropOverlayView.getClass();
            cropOverlayView.setInitialCropWindowRect(null);
            Context context = getContext();
            context.getClass();
            WeakReference weakReference2 = new WeakReference(new vc3(context, this, uri));
            this.L = weakReference2;
            vc3 vc3Var2 = (vc3) weakReference2.get();
            if (vc3Var2 != null) {
                vc3Var2.g = ln1.f0(vc3Var2, pi9.b, null, new gw(vc3Var2, continuation, (byte) 12), 2);
            }
            h();
        }
    }

    public final void setMaxZoom(int i) {
        if (this.A == i || i <= 0) {
            return;
        }
        this.A = i;
        c(false, false);
        CropOverlayView cropOverlayView = this.c;
        cropOverlayView.getClass();
        cropOverlayView.invalidate();
    }

    public final void setMultiTouchEnabled(boolean z) {
        CropOverlayView cropOverlayView = this.c;
        cropOverlayView.getClass();
        if (cropOverlayView.f != z) {
            cropOverlayView.f = z;
            if (z && cropOverlayView.e == null) {
                cropOverlayView.e = new ScaleGestureDetector(cropOverlayView.getContext(), new ix6(cropOverlayView));
            }
            c(false, false);
            cropOverlayView.invalidate();
        }
    }

    public final void setOnCropImageCompleteListener(yw6 yw6Var) {
        this.C = yw6Var;
    }

    public final void setOnSetImageUriCompleteListener(cx6 cx6Var) {
        this.B = cx6Var;
    }

    public final void setRotatedDegrees(int i) {
        int i2 = this.l;
        if (i2 != i) {
            e(i - i2);
        }
    }

    public final void setSaveBitmapToInstanceState(boolean z) {
        this.s = z;
    }

    public final void setScaleType(ex6 ex6Var) {
        ex6Var.getClass();
        if (ex6Var != this.r) {
            this.r = ex6Var;
            this.F = 1.0f;
            this.H = 0.0f;
            this.G = 0.0f;
            CropOverlayView cropOverlayView = this.c;
            if (cropOverlayView != null) {
                cropOverlayView.g();
            }
            requestLayout();
        }
    }

    public final void setShowCropLabel(boolean z) {
        if (this.u != z) {
            this.u = z;
            CropOverlayView cropOverlayView = this.c;
            if (cropOverlayView != null) {
                cropOverlayView.setCropperTextLabelVisibility(z);
            }
        }
    }

    public final void setShowCropOverlay(boolean z) {
        if (this.t != z) {
            this.t = z;
            g();
        }
    }

    public final void setShowProgressBar(boolean z) {
        if (this.y != z) {
            this.y = z;
            h();
        }
    }

    public final void setSnapRadius(float f) {
        if (f >= 0.0f) {
            CropOverlayView cropOverlayView = this.c;
            cropOverlayView.getClass();
            cropOverlayView.setSnapRadius(f);
        }
    }

    public final void setOnCropWindowChangedListener(bx6 bx6Var) {
    }

    public final void setOnSetCropOverlayMovedListener(zw6 zw6Var) {
    }

    public final void setOnSetCropOverlayReleasedListener(ax6 ax6Var) {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CropImageView(Context context) {
        this(context, null);
        context.getClass();
    }
}
