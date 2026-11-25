package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import java.util.BitSet;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class bmk extends Drawable implements uxv {
    public static final Paint x;
    public amk b;
    public final jxv[] c;
    public final jxv[] d;
    public final BitSet e;
    public boolean f;
    public final Matrix g;
    public final Path h;
    public final Path i;
    public final RectF j;
    public final RectF k;
    public final Region l;
    public final Region m;
    public swv n;
    public final Paint o;
    public final Paint p;
    public final hwv q;
    public final c6j r;
    public final hag s;
    public PorterDuffColorFilter t;
    public PorterDuffColorFilter u;
    public final RectF v;
    public boolean w;

    static {
        Paint paint = new Paint(1);
        x = paint;
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    public bmk(amk amkVar) {
        this.c = new jxv[4];
        this.d = new jxv[4];
        this.e = new BitSet(8);
        this.g = new Matrix();
        this.h = new Path();
        this.i = new Path();
        this.j = new RectF();
        this.k = new RectF();
        this.l = new Region();
        this.m = new Region();
        byte b = 1;
        Paint paint = new Paint(1);
        this.o = paint;
        Paint paint2 = new Paint(1);
        this.p = paint2;
        this.q = new hwv();
        this.s = Looper.getMainLooper().getThread() == Thread.currentThread() ? twv.a : new hag();
        this.v = new RectF();
        this.w = true;
        this.b = amkVar;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        q();
        p(getState());
        this.r = new c6j(this, b);
    }

    public final void b(RectF rectF, Path path) {
        amk amkVar = this.b;
        this.s.a(amkVar.a, amkVar.i, rectF, this.r, path);
        if (this.b.h != 1.0f) {
            Matrix matrix = this.g;
            matrix.reset();
            float f = this.b.h;
            matrix.setScale(f, f, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(matrix);
        }
        path.computeBounds(this.v, true);
    }

    public final int c(int i) {
        amk amkVar = this.b;
        float f = amkVar.m + 0.0f + amkVar.l;
        o2a o2aVar = amkVar.b;
        return o2aVar != null ? o2aVar.a(i, f) : i;
    }

    public final void d(Canvas canvas) {
        if (this.e.cardinality() > 0) {
            Log.w("bmk", "Compatibility shadow requested but can't be drawn for all operations in this shape.");
        }
        int i = this.b.o;
        Path path = this.h;
        hwv hwvVar = this.q;
        if (i != 0) {
            canvas.drawPath(path, hwvVar.a);
        }
        for (int i2 = 0; i2 < 4; i2++) {
            jxv jxvVar = this.c[i2];
            int i3 = this.b.n;
            Matrix matrix = jxv.a;
            jxvVar.a(matrix, hwvVar, i3, canvas);
            this.d[i2].a(matrix, hwvVar, this.b.n, canvas);
        }
        if (this.w) {
            int iSin = (int) (Math.sin(Math.toRadians(0.0d)) * ((double) this.b.o));
            int iCos = (int) (Math.cos(Math.toRadians(0.0d)) * ((double) this.b.o));
            canvas.translate(-iSin, -iCos);
            canvas.drawPath(path, x);
            canvas.translate(iSin, iCos);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        PorterDuffColorFilter porterDuffColorFilter = this.t;
        Paint paint = this.o;
        paint.setColorFilter(porterDuffColorFilter);
        int alpha = paint.getAlpha();
        int i = this.b.k;
        paint.setAlpha(((i + (i >>> 7)) * alpha) >>> 8);
        PorterDuffColorFilter porterDuffColorFilter2 = this.u;
        Paint paint2 = this.p;
        paint2.setColorFilter(porterDuffColorFilter2);
        paint2.setStrokeWidth(this.b.j);
        int alpha2 = paint2.getAlpha();
        int i2 = this.b.k;
        paint2.setAlpha(((i2 + (i2 >>> 7)) * alpha2) >>> 8);
        boolean z = this.f;
        Path path = this.h;
        if (z) {
            float f = -(i() ? paint2.getStrokeWidth() / 2.0f : 0.0f);
            swv swvVar = this.b.a;
            q6s q6sVarG = swvVar.g();
            tn6 wuVar = swvVar.e;
            if (!(wuVar instanceof xws)) {
                wuVar = new wu(f, wuVar);
            }
            q6sVarG.e = wuVar;
            tn6 wuVar2 = swvVar.f;
            if (!(wuVar2 instanceof xws)) {
                wuVar2 = new wu(f, wuVar2);
            }
            q6sVarG.f = wuVar2;
            tn6 wuVar3 = swvVar.h;
            if (!(wuVar3 instanceof xws)) {
                wuVar3 = new wu(f, wuVar3);
            }
            q6sVarG.h = wuVar3;
            tn6 wuVar4 = swvVar.g;
            if (!(wuVar4 instanceof xws)) {
                wuVar4 = new wu(f, wuVar4);
            }
            q6sVarG.g = wuVar4;
            swv swvVarA = q6sVarG.a();
            this.n = swvVarA;
            float f2 = this.b.i;
            RectF rectFG = g();
            RectF rectF = this.k;
            rectF.set(rectFG);
            float strokeWidth = i() ? paint2.getStrokeWidth() / 2.0f : 0.0f;
            rectF.inset(strokeWidth, strokeWidth);
            this.s.a(swvVarA, f2, rectF, null, this.i);
            b(g(), path);
            this.f = false;
        }
        amk amkVar = this.b;
        amkVar.getClass();
        if (amkVar.n > 0 && !k() && !path.isConvex() && Build.VERSION.SDK_INT < 29) {
            canvas.save();
            canvas.translate((int) (Math.sin(Math.toRadians(0.0d)) * ((double) this.b.o)), (int) (Math.cos(Math.toRadians(0.0d)) * ((double) this.b.o)));
            if (this.w) {
                RectF rectF2 = this.v;
                int iWidth = (int) (rectF2.width() - getBounds().width());
                int iHeight = (int) (rectF2.height() - getBounds().height());
                if (iWidth < 0 || iHeight < 0) {
                    k530.f("Invalid shadow bounds. Check that the treatments result in a valid path.");
                    return;
                }
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap((this.b.n * 2) + ((int) rectF2.width()) + iWidth, (this.b.n * 2) + ((int) rectF2.height()) + iHeight, Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(bitmapCreateBitmap);
                float f3 = (getBounds().left - this.b.n) - iWidth;
                float f4 = (getBounds().top - this.b.n) - iHeight;
                canvas2.translate(-f3, -f4);
                d(canvas2);
                canvas.drawBitmap(bitmapCreateBitmap, f3, f4, (Paint) null);
                bitmapCreateBitmap.recycle();
                canvas.restore();
            } else {
                d(canvas);
                canvas.restore();
            }
        }
        amk amkVar2 = this.b;
        Paint.Style style = amkVar2.p;
        if (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL) {
            e(canvas, paint, path, amkVar2.a, g());
        }
        if (i()) {
            f(canvas);
        }
        paint.setAlpha(alpha);
        paint2.setAlpha(alpha2);
    }

    public final void e(Canvas canvas, Paint paint, Path path, swv swvVar, RectF rectF) {
        if (!swvVar.f(rectF)) {
            canvas.drawPath(path, paint);
        } else {
            float fA = swvVar.f.a(rectF) * this.b.i;
            canvas.drawRoundRect(rectF, fA, fA, paint);
        }
    }

    public void f(Canvas canvas) {
        swv swvVar = this.n;
        RectF rectFG = g();
        RectF rectF = this.k;
        rectF.set(rectFG);
        boolean zI = i();
        Paint paint = this.p;
        float strokeWidth = zI ? paint.getStrokeWidth() / 2.0f : 0.0f;
        rectF.inset(strokeWidth, strokeWidth);
        e(canvas, paint, this.i, swvVar, rectF);
    }

    public final RectF g() {
        Rect bounds = getBounds();
        RectF rectF = this.j;
        rectF.set(bounds);
        return rectF;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.b.k;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.b;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        this.b.getClass();
        if (k()) {
            outline.setRoundRect(getBounds(), h() * this.b.i);
            return;
        }
        RectF rectFG = g();
        Path path = this.h;
        b(rectFG, path);
        if (path.isConvex() || Build.VERSION.SDK_INT >= 29) {
            try {
                outline.setConvexPath(path);
            } catch (IllegalArgumentException unused) {
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        Rect rect2 = this.b.g;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final Region getTransparentRegion() {
        Rect bounds = getBounds();
        Region region = this.l;
        region.set(bounds);
        RectF rectFG = g();
        Path path = this.h;
        b(rectFG, path);
        Region region2 = this.m;
        region2.setPath(path, region);
        region.op(region2, Region.Op.DIFFERENCE);
        return region;
    }

    public final float h() {
        return this.b.a.e.a(g());
    }

    public final boolean i() {
        Paint.Style style = this.b.p;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.p.getStrokeWidth() > 0.0f;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        this.f = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (super.isStateful()) {
            return true;
        }
        ColorStateList colorStateList = this.b.e;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        this.b.getClass();
        ColorStateList colorStateList2 = this.b.d;
        if (colorStateList2 != null && colorStateList2.isStateful()) {
            return true;
        }
        ColorStateList colorStateList3 = this.b.c;
        return colorStateList3 != null && colorStateList3.isStateful();
    }

    public final void j(Context context) {
        this.b.b = new o2a(context);
        r();
    }

    public final boolean k() {
        return this.b.a.f(g());
    }

    public final void l(float f) {
        amk amkVar = this.b;
        if (amkVar.m != f) {
            amkVar.m = f;
            r();
        }
    }

    public final void m(ColorStateList colorStateList) {
        amk amkVar = this.b;
        if (amkVar.c != colorStateList) {
            amkVar.c = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        amk amkVar = this.b;
        amk amkVar2 = new amk();
        amkVar2.c = null;
        amkVar2.d = null;
        amkVar2.e = null;
        amkVar2.f = PorterDuff.Mode.SRC_IN;
        amkVar2.g = null;
        amkVar2.h = 1.0f;
        amkVar2.i = 1.0f;
        amkVar2.k = 255;
        amkVar2.l = 0.0f;
        amkVar2.m = 0.0f;
        amkVar2.n = 0;
        amkVar2.o = 0;
        amkVar2.p = Paint.Style.FILL_AND_STROKE;
        amkVar2.a = amkVar.a;
        amkVar2.b = amkVar.b;
        amkVar2.j = amkVar.j;
        amkVar2.c = amkVar.c;
        amkVar2.d = amkVar.d;
        amkVar2.f = amkVar.f;
        amkVar2.e = amkVar.e;
        amkVar2.k = amkVar.k;
        amkVar2.h = amkVar.h;
        amkVar2.o = amkVar.o;
        amkVar2.i = amkVar.i;
        amkVar2.l = amkVar.l;
        amkVar2.m = amkVar.m;
        amkVar2.n = amkVar.n;
        amkVar2.p = amkVar.p;
        if (amkVar.g != null) {
            amkVar2.g = new Rect(amkVar.g);
        }
        this.b = amkVar2;
        return this;
    }

    public final void n(float f) {
        amk amkVar = this.b;
        if (amkVar.i != f) {
            amkVar.i = f;
            this.f = true;
            invalidateSelf();
        }
    }

    public final void o() {
        this.q.a(-12303292);
        this.b.getClass();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        this.f = true;
        super.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        boolean z = p(iArr) || q();
        if (z) {
            invalidateSelf();
        }
        return z;
    }

    public final boolean p(int[] iArr) {
        boolean z;
        Paint paint;
        int color;
        int colorForState;
        Paint paint2;
        int color2;
        int colorForState2;
        if (this.b.c == null || color2 == (colorForState2 = this.b.c.getColorForState(iArr, (color2 = (paint2 = this.o).getColor())))) {
            z = false;
        } else {
            paint2.setColor(colorForState2);
            z = true;
        }
        if (this.b.d == null || color == (colorForState = this.b.d.getColorForState(iArr, (color = (paint = this.p).getColor())))) {
            return z;
        }
        paint.setColor(colorForState);
        return true;
    }

    public final boolean q() {
        PorterDuffColorFilter porterDuffColorFilter;
        PorterDuffColorFilter porterDuffColorFilter2 = this.t;
        PorterDuffColorFilter porterDuffColorFilter3 = this.u;
        amk amkVar = this.b;
        ColorStateList colorStateList = amkVar.e;
        PorterDuff.Mode mode = amkVar.f;
        if (colorStateList == null || mode == null) {
            int color = this.o.getColor();
            int iC = c(color);
            porterDuffColorFilter = iC != color ? new PorterDuffColorFilter(iC, PorterDuff.Mode.SRC_IN) : null;
        } else {
            porterDuffColorFilter = new PorterDuffColorFilter(c(colorStateList.getColorForState(getState(), 0)), mode);
        }
        this.t = porterDuffColorFilter;
        this.b.getClass();
        this.u = null;
        this.b.getClass();
        return (Objects.equals(porterDuffColorFilter2, this.t) && Objects.equals(porterDuffColorFilter3, this.u)) ? false : true;
    }

    public final void r() {
        amk amkVar = this.b;
        float f = amkVar.m + 0.0f;
        amkVar.n = (int) Math.ceil(0.75f * f);
        this.b.o = (int) Math.ceil(f * 0.25f);
        q();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        amk amkVar = this.b;
        if (amkVar.k != i) {
            amkVar.k = i;
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.b.getClass();
        super.invalidateSelf();
    }

    @Override // defpackage.uxv
    public final void setShapeAppearanceModel(swv swvVar) {
        this.b.a = swvVar;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i) {
        setTintList(ColorStateList.valueOf(i));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.b.e = colorStateList;
        q();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        amk amkVar = this.b;
        if (amkVar.f != mode) {
            amkVar.f = mode;
            q();
            super.invalidateSelf();
        }
    }

    public bmk(Context context, AttributeSet attributeSet, int i, int i2) {
        this(swv.c(context, attributeSet, i, i2).a());
    }

    public bmk(swv swvVar) {
        amk amkVar = new amk();
        amkVar.c = null;
        amkVar.d = null;
        amkVar.e = null;
        amkVar.f = PorterDuff.Mode.SRC_IN;
        amkVar.g = null;
        amkVar.h = 1.0f;
        amkVar.i = 1.0f;
        amkVar.k = 255;
        amkVar.l = 0.0f;
        amkVar.m = 0.0f;
        amkVar.n = 0;
        amkVar.o = 0;
        amkVar.p = Paint.Style.FILL_AND_STROKE;
        amkVar.a = swvVar;
        amkVar.b = null;
        this(amkVar);
    }

    public bmk() {
        this(new swv());
    }
}
