package defpackage;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.util.TypedValue;
import android.view.View;
import android.view.Window;
import androidx.preference.PreferenceDialogFragmentCompat;
import com.alltrails.alltrails.R;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class blk extends rx {
    public final bmk c;
    public final Rect d;

    /* JADX WARN: Illegal instructions before constructor call */
    public blk(Context context) {
        TypedValue typedValueV0 = bb20.v0(R.attr.materialAlertDialogTheme, context);
        int i = typedValueV0 == null ? 0 : typedValueV0.data;
        Context contextF0 = j740.f0(context, null, R.attr.alertDialogStyle, R.style.MaterialAlertDialog_MaterialComponents);
        super(i != 0 ? new qj6(contextF0, i) : contextF0, R.style.Denali_MaterialAlertDialog_Rounded);
        Context context2 = getContext();
        Resources.Theme theme = context2.getTheme();
        isg.s(context2, null, R.attr.alertDialogStyle, R.style.MaterialAlertDialog_MaterialComponents);
        int[] iArr = uvr.q;
        isg.t(context2, null, iArr, R.attr.alertDialogStyle, R.style.MaterialAlertDialog_MaterialComponents, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(null, iArr, R.attr.alertDialogStyle, R.style.MaterialAlertDialog_MaterialComponents);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, context2.getResources().getDimensionPixelSize(R.dimen.mtrl_alert_dialog_background_inset_start));
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, context2.getResources().getDimensionPixelSize(R.dimen.mtrl_alert_dialog_background_inset_top));
        int dimensionPixelSize3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, context2.getResources().getDimensionPixelSize(R.dimen.mtrl_alert_dialog_background_inset_end));
        int dimensionPixelSize4 = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, context2.getResources().getDimensionPixelSize(R.dimen.mtrl_alert_dialog_background_inset_bottom));
        typedArrayObtainStyledAttributes.recycle();
        if (context2.getResources().getConfiguration().getLayoutDirection() == 1) {
            dimensionPixelSize3 = dimensionPixelSize;
            dimensionPixelSize = dimensionPixelSize3;
        }
        this.d = new Rect(dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize3, dimensionPixelSize4);
        int iX0 = bb20.x0(context2, R.attr.colorSurface, blk.class.getCanonicalName());
        bmk bmkVar = new bmk(context2, null, R.attr.alertDialogStyle, R.style.MaterialAlertDialog_MaterialComponents);
        bmkVar.j(context2);
        bmkVar.m(ColorStateList.valueOf(iX0));
        TypedValue typedValue = new TypedValue();
        theme.resolveAttribute(android.R.attr.dialogCornerRadius, typedValue, true);
        float dimension = typedValue.getDimension(getContext().getResources().getDisplayMetrics());
        if (typedValue.type == 5 && dimension >= 0.0f) {
            q6s q6sVarG = bmkVar.b.a.g();
            q6sVarG.e = new v0(dimension);
            q6sVarG.f = new v0(dimension);
            q6sVarG.g = new v0(dimension);
            q6sVarG.h = new v0(dimension);
            bmkVar.setShapeAppearanceModel(q6sVarG.a());
        }
        this.c = bmkVar;
    }

    @Override // defpackage.rx
    public final rx b(Drawable drawable) {
        this.a.c = drawable;
        return this;
    }

    @Override // defpackage.rx
    public final rx c(CharSequence charSequence) {
        this.a.f = charSequence;
        return this;
    }

    @Override // defpackage.rx
    public final sx create() {
        sx sxVarCreate = super.create();
        Window window = sxVarCreate.getWindow();
        View decorView = window.getDecorView();
        bmk bmkVar = this.c;
        if (bmkVar != null) {
            WeakHashMap weakHashMap = tj20.a;
            bmkVar.l(decorView.getElevation());
        }
        Rect rect = this.d;
        window.setBackgroundDrawable(new InsetDrawable((Drawable) bmkVar, rect.left, rect.top, rect.right, rect.bottom));
        decorView.setOnTouchListener(new yng(sxVarCreate, rect));
        return sxVarCreate;
    }

    @Override // defpackage.rx
    public final rx e(CharSequence charSequence, PreferenceDialogFragmentCompat preferenceDialogFragmentCompat) {
        super.e(charSequence, preferenceDialogFragmentCompat);
        return this;
    }

    @Override // defpackage.rx
    public final rx g(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        super.g(charSequence, onClickListener);
        return this;
    }

    public final blk k(DialogInterface.OnClickListener onClickListener) {
        return (blk) super.setNegativeButton(R.string.cancel, onClickListener);
    }

    public final void l(CharSequence[] charSequenceArr, int i, DialogInterface.OnClickListener onClickListener) {
        super.h(charSequenceArr, i, onClickListener);
    }

    public final void m(int i) {
        super.i(i);
    }

    @Override // defpackage.rx
    public final rx setNegativeButton(int i, DialogInterface.OnClickListener onClickListener) {
        return (blk) super.setNegativeButton(i, onClickListener);
    }

    @Override // defpackage.rx
    public final rx setPositiveButton(int i, DialogInterface.OnClickListener onClickListener) {
        return (blk) super.setPositiveButton(i, onClickListener);
    }

    @Override // defpackage.rx
    public final rx setTitle(CharSequence charSequence) {
        return (blk) super.setTitle(charSequence);
    }

    @Override // defpackage.rx
    public final rx setView(View view) {
        return (blk) super.setView(view);
    }
}
