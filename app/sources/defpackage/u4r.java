package defpackage;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.Looper;
import android.util.Rational;
import android.util.Size;
import android.view.Display;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.camera.view.internal.compat.quirk.SurfaceViewNotCroppedByParentQuirk;
import androidx.camera.view.internal.compat.quirk.SurfaceViewStretchedQuirk;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class u4r extends FrameLayout {
    public static final r4r n = r4r.PERFORMANCE;
    public r4r b;
    public v4r c;
    public final kxu d;
    public final p4r e;
    public boolean f;
    public final mgl g;
    public final AtomicReference h;
    public final w4r i;
    public i34 j;
    public final q4r k;
    public final b6q l;
    public final ymg m;

    public u4r(Context context) {
        super(context, null, 0, 0);
        r4r r4rVar = n;
        this.b = r4rVar;
        p4r p4rVar = new p4r();
        p4rVar.h = p4r.i;
        this.e = p4rVar;
        this.f = true;
        this.g = new mgl(t4r.IDLE);
        this.h = new AtomicReference();
        this.i = new w4r(p4rVar);
        this.k = new q4r(this, (byte) 0);
        this.l = new b6q(this, (byte) 3);
        this.m = new ymg((Object) this, (byte) 15);
        egj.R();
        Resources.Theme theme = context.getTheme();
        int[] iArr = ivr.a;
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(null, iArr, 0, 0);
        tj20.n(this, context, iArr, null, typedArrayObtainStyledAttributes, 0, 0);
        try {
            int integer = typedArrayObtainStyledAttributes.getInteger(1, p4rVar.h.b);
            for (s4r s4rVar : s4r.values()) {
                if (s4rVar.b == integer) {
                    setScaleType(s4rVar);
                    int integer2 = typedArrayObtainStyledAttributes.getInteger(0, r4rVar.b ? 1 : 0);
                    for (r4r r4rVar2 : r4r.values()) {
                        if (r4rVar2.b == integer2) {
                            setImplementationMode(r4rVar2);
                            typedArrayObtainStyledAttributes.recycle();
                            new usu(context, new ziq((byte) 7));
                            if (getBackground() == null) {
                                setBackgroundColor(getContext().getColor(R.color.black));
                            }
                            kxu kxuVar = new kxu(context, null, 0, 0);
                            kxuVar.setBackgroundColor(-1);
                            kxuVar.setAlpha(0.0f);
                            kxuVar.setElevation(Float.MAX_VALUE);
                            this.d = kxuVar;
                            kxuVar.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
                            return;
                        }
                    }
                    throw new IllegalArgumentException("Unknown implementation mode id " + integer2);
                }
            }
            throw new IllegalArgumentException("Unknown scale type id " + integer);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public static boolean b(cux cuxVar, r4r r4rVar) {
        boolean zEquals = cuxVar.d.g().o().equals("androidx.camera.camera2.legacy");
        boolean z = (kb9.a.d(SurfaceViewStretchedQuirk.class) == null && kb9.a.d(SurfaceViewNotCroppedByParentQuirk.class) == null) ? false : true;
        if (!zEquals && !z) {
            int iOrdinal = r4rVar.ordinal();
            if (iOrdinal == 0) {
                return false;
            }
            if (iOrdinal != 1) {
                i1f.i(r4rVar, "Invalid implementation mode: ");
                return false;
            }
        }
        return true;
    }

    private DisplayManager getDisplayManager() {
        Context context = getContext();
        if (context == null) {
            return null;
        }
        return (DisplayManager) context.getSystemService("display");
    }

    private cbg getScreenFlashInternal() {
        return this.d.getScreenFlash();
    }

    private int getViewPortScaleType() {
        int iOrdinal = getScaleType().ordinal();
        if (iOrdinal == 0) {
            return 0;
        }
        int i = 1;
        if (iOrdinal != 1) {
            i = 2;
            if (iOrdinal != 2) {
                i = 3;
                if (iOrdinal != 3 && iOrdinal != 4 && iOrdinal != 5) {
                    bwm.w(getScaleType(), "Unexpected scale type: ");
                    return 0;
                }
            }
        }
        return i;
    }

    private void setScreenFlashUiInfo(cbg cbgVar) {
        chj.D("PreviewView", "setScreenFlashUiInfo: mCameraController is null!");
    }

    public final void a() {
        Rect rect;
        Display defaultDisplay;
        i34 i34Var;
        egj.R();
        if (this.c != null) {
            if (this.f && (defaultDisplay = getDefaultDisplay()) != null && (i34Var = this.j) != null) {
                p4r p4rVar = this.e;
                int iP = i34Var.p(defaultDisplay.getRotation());
                int rotation = defaultDisplay.getRotation();
                if (p4rVar.g) {
                    p4rVar.c = iP;
                    p4rVar.e = rotation;
                }
            }
            this.c.f();
        }
        w4r w4rVar = this.i;
        Size size = new Size(getWidth(), getHeight());
        int layoutDirection = getLayoutDirection();
        w4rVar.getClass();
        egj.R();
        synchronized (w4rVar) {
            try {
                if (size.getWidth() != 0 && size.getHeight() != 0 && (rect = w4rVar.c) != null) {
                    w4rVar.d = w4rVar.b.a(size, layoutDirection, rect);
                    return;
                }
                w4rVar.d = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Bitmap getBitmap() {
        egj.R();
        v4r v4rVar = this.c;
        if (v4rVar == null) {
            return null;
        }
        FrameLayout frameLayout = v4rVar.b;
        Bitmap bitmapB = v4rVar.b();
        if (bitmapB == null) {
            return null;
        }
        p4r p4rVar = v4rVar.c;
        Size size = new Size(frameLayout.getWidth(), frameLayout.getHeight());
        int layoutDirection = frameLayout.getLayoutDirection();
        if (!p4rVar.f()) {
            return bitmapB;
        }
        Matrix matrixD = p4rVar.d();
        RectF rectFE = p4rVar.e(size, layoutDirection);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(size.getWidth(), size.getHeight(), bitmapB.getConfig());
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Matrix matrix = new Matrix();
        matrix.postConcat(matrixD);
        matrix.postScale(rectFE.width() / p4rVar.a.getWidth(), rectFE.height() / p4rVar.a.getHeight());
        matrix.postTranslate(rectFE.left, rectFE.top);
        canvas.drawBitmap(bitmapB, matrix, new Paint(7));
        return bitmapCreateBitmap;
    }

    public p24 getController() {
        egj.R();
        return null;
    }

    public Display getDefaultDisplay() {
        if (getDisplay() == null) {
            return null;
        }
        Display display = getDisplayManager().getDisplay(0);
        return display != null ? display : getDisplay();
    }

    public r4r getImplementationMode() {
        egj.R();
        return this.b;
    }

    public i3l getMeteringPointFactory() {
        egj.R();
        return this.i;
    }

    public zeo getOutputTransform() {
        Matrix matrixC;
        p4r p4rVar = this.e;
        egj.R();
        try {
            matrixC = p4rVar.c(new Size(getWidth(), getHeight()), getLayoutDirection());
        } catch (IllegalStateException unused) {
            matrixC = null;
        }
        Rect rect = p4rVar.b;
        if (matrixC == null || rect == null) {
            chj.D("PreviewView", "Transform info is not ready");
            return null;
        }
        RectF rectF = io00.a;
        RectF rectF2 = new RectF(rect);
        Matrix matrix = new Matrix();
        matrix.setRectToRect(io00.a, rectF2, Matrix.ScaleToFit.FILL);
        matrixC.preConcat(matrix);
        if (this.c instanceof tpy) {
            matrixC.postConcat(getMatrix());
        } else if (!getMatrix().isIdentity()) {
            chj.c0("PreviewView", "PreviewView needs to be in COMPATIBLE mode for the transform to work correctly.");
        }
        return new zeo(matrixC, new Size(rect.width(), rect.height()));
    }

    public xqi getPreviewStreamState() {
        return this.g;
    }

    public s4r getScaleType() {
        egj.R();
        return this.e.h;
    }

    public cbg getScreenFlash() {
        return getScreenFlashInternal();
    }

    public Matrix getSensorToViewTransform() {
        egj.R();
        if (getWidth() == 0 || getHeight() == 0) {
            return null;
        }
        Size size = new Size(getWidth(), getHeight());
        int layoutDirection = getLayoutDirection();
        p4r p4rVar = this.e;
        if (!p4rVar.f()) {
            return null;
        }
        Matrix matrix = new Matrix(p4rVar.d);
        matrix.postConcat(p4rVar.c(size, layoutDirection));
        return matrix;
    }

    public g4r getSurfaceProvider() {
        egj.R();
        return this.m;
    }

    public nm20 getViewPort() {
        egj.R();
        Display defaultDisplay = getDefaultDisplay();
        if (defaultDisplay == null) {
            return null;
        }
        defaultDisplay.getRotation();
        egj.R();
        if (getWidth() == 0 || getHeight() == 0) {
            return null;
        }
        new Rational(getWidth(), getHeight());
        getViewPortScaleType();
        getLayoutDirection();
        return new nm20();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        DisplayManager displayManager;
        super.onAttachedToWindow();
        if (!isInEditMode() && (displayManager = getDisplayManager()) != null) {
            displayManager.registerDisplayListener(this.k, new Handler(Looper.getMainLooper()));
        }
        addOnLayoutChangeListener(this.l);
        v4r v4rVar = this.c;
        if (v4rVar != null) {
            v4rVar.c();
        }
        egj.R();
        getViewPort();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        DisplayManager displayManager;
        super.onDetachedFromWindow();
        removeOnLayoutChangeListener(this.l);
        v4r v4rVar = this.c;
        if (v4rVar != null) {
            v4rVar.d();
        }
        if (isInEditMode() || (displayManager = getDisplayManager()) == null) {
            return;
        }
        displayManager.unregisterDisplayListener(this.k);
    }

    public void setController(p24 p24Var) {
        egj.R();
        egj.R();
        getViewPort();
        setScreenFlashUiInfo(getScreenFlashInternal());
    }

    public void setImplementationMode(r4r r4rVar) {
        egj.R();
        this.b = r4rVar;
    }

    public void setScaleType(s4r s4rVar) {
        egj.R();
        this.e.h = s4rVar;
        a();
        egj.R();
        getViewPort();
    }

    public void setScreenFlashOverlayColor(int i) {
        this.d.setBackgroundColor(i);
    }

    public void setScreenFlashWindow(Window window) {
        egj.R();
        this.d.setScreenFlashWindow(window);
        setScreenFlashUiInfo(getScreenFlashInternal());
    }
}
