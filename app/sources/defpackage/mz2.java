package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.qazaqtour.qazaqtour.R;
import com.google.android.material.badge.BadgeState$State;
import java.lang.ref.WeakReference;
import java.text.NumberFormat;
import java.util.WeakHashMap;
import org.slf4j.Marker;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class mz2 extends Drawable implements bky {
    public final WeakReference b;
    public final bmk c;
    public final cky d;
    public final Rect e;
    public final nz2 f;
    public float g;
    public float h;
    public final int i;
    public float j;
    public float k;
    public float l;
    public WeakReference m;
    public WeakReference n;

    public mz2(Context context, BadgeState$State badgeState$State) {
        hiy hiyVar;
        Context context2;
        WeakReference weakReference = new WeakReference(context);
        this.b = weakReference;
        isg.u(context, isg.h, "Theme.MaterialComponents");
        this.e = new Rect();
        bmk bmkVar = new bmk();
        this.c = bmkVar;
        cky ckyVar = new cky(this);
        this.d = ckyVar;
        ckyVar.b().setTextAlign(Paint.Align.CENTER);
        Context context3 = (Context) weakReference.get();
        if (context3 != null && ckyVar.a() != (hiyVar = new hiy(context3, R.style.TextAppearance_MaterialComponents_Badge)) && (context2 = (Context) weakReference.get()) != null) {
            ckyVar.d(hiyVar, context2);
            f();
        }
        nz2 nz2Var = new nz2(context, badgeState$State);
        this.f = nz2Var;
        this.i = ((int) Math.pow(10.0d, ((double) nz2Var.l()) - 1.0d)) - 1;
        ckyVar.e();
        f();
        invalidateSelf();
        ckyVar.e();
        f();
        invalidateSelf();
        ckyVar.b().setAlpha(nz2Var.c());
        invalidateSelf();
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(nz2Var.d());
        if (bmkVar.b.c != colorStateListValueOf) {
            bmkVar.m(colorStateListValueOf);
            invalidateSelf();
        }
        ckyVar.b().setColor(nz2Var.f());
        invalidateSelf();
        WeakReference weakReference2 = this.m;
        if (weakReference2 != null && weakReference2.get() != null) {
            View view = (View) this.m.get();
            WeakReference weakReference3 = this.n;
            e(view, weakReference3 != null ? (FrameLayout) weakReference3.get() : null);
        }
        f();
        setVisible(nz2Var.r(), false);
    }

    @Override // defpackage.bky
    public final void a() {
        invalidateSelf();
    }

    public final String b() {
        int iD = d();
        nz2 nz2Var = this.f;
        int i = this.i;
        if (iD <= i) {
            return NumberFormat.getInstance(nz2Var.n()).format(d());
        }
        Context context = (Context) this.b.get();
        return context == null ? "" : String.format(nz2Var.n(), context.getString(R.string.mtrl_exceed_max_badge_number_suffix), Integer.valueOf(i), Marker.ANY_NON_NULL_MARKER);
    }

    public final CharSequence c() {
        Context context;
        if (!isVisible()) {
            return null;
        }
        nz2 nz2Var = this.f;
        if (!nz2Var.q()) {
            return nz2Var.h();
        }
        if (nz2Var.i() == 0 || (context = (Context) this.b.get()) == null) {
            return null;
        }
        int iD = d();
        int i = this.i;
        return iD <= i ? context.getResources().getQuantityString(nz2Var.i(), d(), Integer.valueOf(d())) : context.getString(nz2Var.g(), Integer.valueOf(i));
    }

    public final int d() {
        nz2 nz2Var = this.f;
        if (nz2Var.q()) {
            return nz2Var.m();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (getBounds().isEmpty()) {
            return;
        }
        nz2 nz2Var = this.f;
        if (nz2Var.c() == 0 || !isVisible()) {
            return;
        }
        this.c.draw(canvas);
        if (nz2Var.q()) {
            Rect rect = new Rect();
            String strB = b();
            cky ckyVar = this.d;
            ckyVar.b().getTextBounds(strB, 0, strB.length(), rect);
            canvas.drawText(strB, this.g, this.h + (rect.height() / 2), ckyVar.b());
        }
    }

    public final void e(View view, FrameLayout frameLayout) {
        this.m = new WeakReference(view);
        this.n = new WeakReference(frameLayout);
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
        f();
        invalidateSelf();
    }

    public final void f() {
        float f;
        float f2;
        Context context = (Context) this.b.get();
        WeakReference weakReference = this.m;
        View view = weakReference != null ? (View) weakReference.get() : null;
        if (context == null || view == null) {
            return;
        }
        Rect rect = new Rect();
        Rect rect2 = this.e;
        rect.set(rect2);
        Rect rect3 = new Rect();
        view.getDrawingRect(rect3);
        WeakReference weakReference2 = this.n;
        FrameLayout frameLayout = weakReference2 != null ? (FrameLayout) weakReference2.get() : null;
        if (frameLayout != null) {
            frameLayout.offsetDescendantRectToMyCoords(view, rect3);
        }
        nz2 nz2Var = this.f;
        boolean zQ = nz2Var.q();
        float f3 = nz2Var.b;
        int iB = nz2Var.b() + (zQ ? nz2Var.o() : nz2Var.p());
        int iE = nz2Var.e();
        if (iE == 8388691 || iE == 8388693) {
            this.h = rect3.bottom - iB;
        } else {
            this.h = rect3.top + iB;
        }
        if (d() <= 9) {
            if (!nz2Var.q()) {
                f3 = nz2Var.a;
            }
            this.j = f3;
            this.l = f3;
            this.k = f3;
        } else {
            this.j = f3;
            this.l = f3;
            this.k = (this.d.c(b()) / 2.0f) + nz2Var.c;
        }
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(nz2Var.q() ? R.dimen.mtrl_badge_text_horizontal_edge_offset : R.dimen.mtrl_badge_horizontal_edge_offset);
        int iA = nz2Var.a() + (nz2Var.q() ? nz2Var.j() : nz2Var.k());
        int iE2 = nz2Var.e();
        if (iE2 == 8388659 || iE2 == 8388691) {
            WeakHashMap weakHashMap = tj20.a;
            if (view.getLayoutDirection() == 0) {
                float f4 = rect3.left;
                f = this.k;
                f2 = (f4 - f) + dimensionPixelSize + iA;
            } else {
                float f5 = rect3.right;
                f = this.k;
                f2 = ((f5 + f) - dimensionPixelSize) - iA;
            }
            this.g = f2;
        } else {
            WeakHashMap weakHashMap2 = tj20.a;
            if (view.getLayoutDirection() == 0) {
                float f6 = rect3.right;
                f = this.k;
                f2 = ((f6 + f) - dimensionPixelSize) - iA;
            } else {
                float f7 = rect3.left;
                f = this.k;
                f2 = (f7 - f) + dimensionPixelSize + iA;
            }
            this.g = f2;
        }
        zi3.W(rect2, f2, this.h, f, this.l);
        float f8 = this.j;
        bmk bmkVar = this.c;
        q6s q6sVarG = bmkVar.b.a.g();
        q6sVarG.e = new v0(f8);
        q6sVarG.f = new v0(f8);
        q6sVarG.g = new v0(f8);
        q6sVarG.h = new v0(f8);
        bmkVar.setShapeAppearanceModel(q6sVarG.a());
        if (rect.equals(rect2)) {
            return;
        }
        bmkVar.setBounds(rect2);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f.c();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.e.height();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.e.width();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return false;
    }

    @Override // android.graphics.drawable.Drawable, defpackage.bky
    public final boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        nz2 nz2Var = this.f;
        nz2Var.t(i);
        this.d.b().setAlpha(nz2Var.c());
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
