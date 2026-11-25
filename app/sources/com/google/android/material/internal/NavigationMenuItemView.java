package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.CheckedTextView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import defpackage.dud;
import defpackage.gbt;
import defpackage.h73;
import defpackage.m0l;
import defpackage.ozk;
import defpackage.s3z;
import defpackage.sci;
import defpackage.tj20;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public class NavigationMenuItemView extends dud implements m0l {
    public static final int[] G = {R.attr.state_checked};
    public FrameLayout A;
    public ozk B;
    public ColorStateList C;
    public boolean D;
    public Drawable E;
    public final h73 F;
    public int w;
    public boolean x;
    public boolean y;
    public final CheckedTextView z;

    public NavigationMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        h73 h73Var = new h73(this, (byte) 6);
        this.F = h73Var;
        setOrientation(0);
        LayoutInflater.from(context).inflate(com.qazaqtour.qazaqtour.R.layout.design_navigation_menu_item, (ViewGroup) this, true);
        setIconSize(context.getResources().getDimensionPixelSize(com.qazaqtour.qazaqtour.R.dimen.design_navigation_icon_size));
        CheckedTextView checkedTextView = (CheckedTextView) findViewById(com.qazaqtour.qazaqtour.R.id.design_menu_item_text);
        this.z = checkedTextView;
        checkedTextView.setDuplicateParentStateEnabled(true);
        tj20.o(checkedTextView, h73Var);
    }

    private void setActionView(View view) {
        if (view != null) {
            FrameLayout frameLayout = this.A;
            if (frameLayout == null) {
                frameLayout = (FrameLayout) ((ViewStub) findViewById(com.qazaqtour.qazaqtour.R.id.design_menu_item_action_area_stub)).inflate();
                this.A = frameLayout;
            }
            frameLayout.removeAllViews();
            this.A.addView(view);
        }
    }

    @Override // defpackage.m0l
    public final void b(ozk ozkVar) {
        StateListDrawable stateListDrawable;
        this.B = ozkVar;
        int i = ozkVar.a;
        if (i > 0) {
            setId(i);
        }
        setVisibility(ozkVar.isVisible() ? 0 : 8);
        if (getBackground() == null) {
            TypedValue typedValue = new TypedValue();
            if (getContext().getTheme().resolveAttribute(com.qazaqtour.qazaqtour.R.attr.colorControlHighlight, typedValue, true)) {
                stateListDrawable = new StateListDrawable();
                stateListDrawable.addState(G, new ColorDrawable(typedValue.data));
                stateListDrawable.addState(ViewGroup.EMPTY_STATE_SET, new ColorDrawable(0));
            } else {
                stateListDrawable = null;
            }
            WeakHashMap weakHashMap = tj20.a;
            setBackground(stateListDrawable);
        }
        setCheckable(ozkVar.isCheckable());
        setChecked(ozkVar.isChecked());
        setEnabled(ozkVar.isEnabled());
        setTitle(ozkVar.e);
        setIcon(ozkVar.getIcon());
        setActionView(ozkVar.getActionView());
        setContentDescription(ozkVar.q);
        s3z.a(this, ozkVar.r);
        ozk ozkVar2 = this.B;
        CharSequence charSequence = ozkVar2.e;
        CheckedTextView checkedTextView = this.z;
        if (charSequence == null && ozkVar2.getIcon() == null && this.B.getActionView() != null) {
            checkedTextView.setVisibility(8);
            FrameLayout frameLayout = this.A;
            if (frameLayout != null) {
                sci sciVar = (sci) frameLayout.getLayoutParams();
                ((LinearLayout.LayoutParams) sciVar).width = -1;
                this.A.setLayoutParams(sciVar);
                return;
            }
            return;
        }
        checkedTextView.setVisibility(0);
        FrameLayout frameLayout2 = this.A;
        if (frameLayout2 != null) {
            sci sciVar2 = (sci) frameLayout2.getLayoutParams();
            ((LinearLayout.LayoutParams) sciVar2).width = -2;
            this.A.setLayoutParams(sciVar2);
        }
    }

    @Override // defpackage.m0l
    public ozk getItemData() {
        return this.B;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 1);
        ozk ozkVar = this.B;
        if (ozkVar != null && ozkVar.isCheckable() && this.B.isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, G);
        }
        return iArrOnCreateDrawableState;
    }

    public void setCheckable(boolean z) {
        refreshDrawableState();
        if (this.y != z) {
            this.y = z;
            this.F.h(this.z, 2048);
        }
    }

    public void setChecked(boolean z) {
        refreshDrawableState();
        this.z.setChecked(z);
    }

    public void setHorizontalPadding(int i) {
        setPadding(i, getPaddingTop(), i, getPaddingBottom());
    }

    public void setIcon(Drawable drawable) {
        if (drawable != null) {
            if (this.D) {
                Drawable.ConstantState constantState = drawable.getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                drawable = drawable.mutate();
                drawable.setTintList(this.C);
            }
            int i = this.w;
            drawable.setBounds(0, 0, i, i);
        } else if (this.x) {
            if (this.E == null) {
                Resources resources = getResources();
                Resources.Theme theme = getContext().getTheme();
                ThreadLocal threadLocal = gbt.a;
                Drawable drawable2 = resources.getDrawable(com.qazaqtour.qazaqtour.R.drawable.navigation_empty_icon, theme);
                this.E = drawable2;
                if (drawable2 != null) {
                    int i2 = this.w;
                    drawable2.setBounds(0, 0, i2, i2);
                }
            }
            drawable = this.E;
        }
        this.z.setCompoundDrawablesRelative(drawable, null, null, null);
    }

    public void setIconPadding(int i) {
        this.z.setCompoundDrawablePadding(i);
    }

    public void setIconSize(int i) {
        this.w = i;
    }

    public void setIconTintList(ColorStateList colorStateList) {
        this.C = colorStateList;
        this.D = colorStateList != null;
        ozk ozkVar = this.B;
        if (ozkVar != null) {
            setIcon(ozkVar.getIcon());
        }
    }

    public void setMaxLines(int i) {
        this.z.setMaxLines(i);
    }

    public void setNeedsEmptyIcon(boolean z) {
        this.x = z;
    }

    public void setTextAppearance(int i) {
        this.z.setTextAppearance(i);
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.z.setTextColor(colorStateList);
    }

    public void setTitle(CharSequence charSequence) {
        this.z.setText(charSequence);
    }

    public NavigationMenuItemView(Context context) {
        this(context, null);
    }
}
