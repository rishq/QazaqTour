package defpackage;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.AttributeSet;
import androidx.cardview.widget.CardView;
import com.alltrails.alltrails.R;
import com.google.android.material.card.MaterialCardView;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class klk {
    public static final double t = Math.cos(Math.toRadians(45.0d));
    public static final ColorDrawable u;
    public final MaterialCardView a;
    public final bmk c;
    public final bmk d;
    public int e;
    public int f;
    public int g;
    public int h;
    public Drawable i;
    public Drawable j;
    public ColorStateList k;
    public ColorStateList l;
    public swv m;
    public ColorStateList n;
    public RippleDrawable o;
    public LayerDrawable p;
    public bmk q;
    public boolean s;
    public final Rect b = new Rect();
    public boolean r = false;

    static {
        u = Build.VERSION.SDK_INT <= 28 ? new ColorDrawable() : null;
    }

    public klk(MaterialCardView materialCardView, AttributeSet attributeSet) {
        this.a = materialCardView;
        bmk bmkVar = new bmk(materialCardView.getContext(), attributeSet, R.attr.materialCardViewStyle, R.style.Widget_MaterialComponents_CardView);
        this.c = bmkVar;
        bmkVar.j(materialCardView.getContext());
        bmkVar.o();
        q6s q6sVarG = bmkVar.b.a.g();
        TypedArray typedArrayObtainStyledAttributes = materialCardView.getContext().obtainStyledAttributes(attributeSet, uvr.f, R.attr.materialCardViewStyle, R.style.CardView);
        if (typedArrayObtainStyledAttributes.hasValue(3)) {
            float dimension = typedArrayObtainStyledAttributes.getDimension(3, 0.0f);
            q6sVarG.e = new v0(dimension);
            q6sVarG.f = new v0(dimension);
            q6sVarG.g = new v0(dimension);
            q6sVarG.h = new v0(dimension);
        }
        this.d = new bmk();
        g(q6sVarG.a());
        typedArrayObtainStyledAttributes.recycle();
    }

    public static float b(ut3 ut3Var, float f) {
        if (ut3Var instanceof qwt) {
            return (float) ((1.0d - t) * ((double) f));
        }
        if (ut3Var instanceof lw7) {
            return f / 2.0f;
        }
        return 0.0f;
    }

    public final float a() {
        ut3 ut3Var = this.m.a;
        bmk bmkVar = this.c;
        return Math.max(Math.max(b(ut3Var, bmkVar.h()), b(this.m.b, bmkVar.b.a.f.a(bmkVar.g()))), Math.max(b(this.m.c, bmkVar.b.a.g.a(bmkVar.g())), b(this.m.d, bmkVar.b.a.h.a(bmkVar.g()))));
    }

    public final LayerDrawable c() {
        if (this.o == null) {
            this.q = new bmk(this.m);
            this.o = new RippleDrawable(this.k, null, this.q);
        }
        if (this.p == null) {
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{this.o, this.d, this.j});
            this.p = layerDrawable;
            layerDrawable.setId(2, R.id.mtrl_card_checked_layer_id);
        }
        return this.p;
    }

    public final jlk d(Drawable drawable) {
        int iCeil;
        int i;
        MaterialCardView materialCardView = this.a;
        if (materialCardView.getUseCompatPadding()) {
            int iCeil2 = (int) Math.ceil((materialCardView.getMaxCardElevation() * 1.5f) + (h() ? a() : 0.0f));
            iCeil = (int) Math.ceil(materialCardView.getMaxCardElevation() + (h() ? a() : 0.0f));
            i = iCeil2;
        } else {
            iCeil = 0;
            i = 0;
        }
        return new jlk(drawable, iCeil, i, iCeil, i);
    }

    public final void e(int i, int i2) {
        int iCeil;
        int iCeil2;
        int i3;
        int i4;
        if (this.p != null) {
            MaterialCardView materialCardView = this.a;
            if (materialCardView.getUseCompatPadding()) {
                iCeil = (int) Math.ceil(((materialCardView.getMaxCardElevation() * 1.5f) + (h() ? a() : 0.0f)) * 2.0f);
                iCeil2 = (int) Math.ceil((materialCardView.getMaxCardElevation() + (h() ? a() : 0.0f)) * 2.0f);
            } else {
                iCeil = 0;
                iCeil2 = 0;
            }
            int i5 = this.g;
            boolean z = (i5 & 8388613) == 8388613;
            int i6 = this.e;
            int i7 = z ? ((i - i6) - this.f) - iCeil2 : i6;
            int i8 = (i5 & 80) == 80 ? i6 : ((i2 - i6) - this.f) - iCeil;
            int i9 = (i5 & 8388613) == 8388613 ? i6 : ((i - i6) - this.f) - iCeil2;
            if ((i5 & 80) == 80) {
                i6 = ((i2 - i6) - this.f) - iCeil;
            }
            int i10 = i6;
            WeakHashMap weakHashMap = tj20.a;
            if (materialCardView.getLayoutDirection() == 1) {
                i4 = i9;
                i3 = i7;
            } else {
                i3 = i9;
                i4 = i7;
            }
            this.p.setLayerInset(2, i4, i10, i3, i8);
        }
    }

    public final void f(Drawable drawable) {
        if (drawable != null) {
            Drawable drawableMutate = drawable.mutate();
            this.j = drawableMutate;
            drawableMutate.setTintList(this.l);
            boolean z = this.a.j;
            Drawable drawable2 = this.j;
            if (drawable2 != null) {
                drawable2.setAlpha(z ? 255 : 0);
            }
        } else {
            this.j = u;
        }
        LayerDrawable layerDrawable = this.p;
        if (layerDrawable != null) {
            layerDrawable.setDrawableByLayerId(R.id.mtrl_card_checked_layer_id, this.j);
        }
    }

    public final void g(swv swvVar) {
        this.m = swvVar;
        bmk bmkVar = this.c;
        bmkVar.setShapeAppearanceModel(swvVar);
        bmkVar.w = !bmkVar.k();
        bmk bmkVar2 = this.d;
        if (bmkVar2 != null) {
            bmkVar2.setShapeAppearanceModel(swvVar);
        }
        bmk bmkVar3 = this.q;
        if (bmkVar3 != null) {
            bmkVar3.setShapeAppearanceModel(swvVar);
        }
    }

    public final boolean h() {
        MaterialCardView materialCardView = this.a;
        return materialCardView.getPreventCornerOverlap() && this.c.k() && materialCardView.getUseCompatPadding();
    }

    public final void i() {
        MaterialCardView materialCardView = this.a;
        float cardViewRadius = 0.0f;
        float fA = ((!materialCardView.getPreventCornerOverlap() || this.c.k()) && !h()) ? 0.0f : a();
        if (materialCardView.getPreventCornerOverlap() && materialCardView.getUseCompatPadding()) {
            cardViewRadius = (float) ((1.0d - t) * ((double) materialCardView.getCardViewRadius()));
        }
        int i = (int) (fA - cardViewRadius);
        Rect rect = this.b;
        materialCardView.d.set(rect.left + i, rect.top + i, rect.right + i, rect.bottom + i);
        i550 i550Var = materialCardView.f;
        CardView cardView = (CardView) i550Var.d;
        if (!cardView.getUseCompatPadding()) {
            i550Var.C(0, 0, 0, 0);
            return;
        }
        kwt kwtVar = (kwt) i550Var.c;
        float f = kwtVar.e;
        float f2 = kwtVar.a;
        int iCeil = (int) Math.ceil(lwt.a(f, f2, cardView.getPreventCornerOverlap()));
        int iCeil2 = (int) Math.ceil(lwt.b(f, f2, cardView.getPreventCornerOverlap()));
        i550Var.C(iCeil, iCeil2, iCeil, iCeil2);
    }

    public final void j() {
        boolean z = this.r;
        MaterialCardView materialCardView = this.a;
        if (!z) {
            materialCardView.setBackgroundInternal(d(this.c));
        }
        materialCardView.setForeground(d(this.i));
    }
}
