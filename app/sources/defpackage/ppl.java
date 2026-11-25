package defpackage;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class ppl extends FrameLayout implements m0l {
    public static final int[] D = {R.attr.state_checked};
    public static final ug5 E = new ug5();
    public static final opl F = new opl();
    public boolean A;
    public int B;
    public mz2 C;
    public boolean b;
    public int c;
    public int d;
    public float e;
    public float f;
    public float g;
    public int h;
    public boolean i;
    public final FrameLayout j;
    public final View k;
    public final ImageView l;
    public final ViewGroup m;
    public final TextView n;
    public final TextView o;
    public int p;
    public ozk q;
    public ColorStateList r;
    public Drawable s;
    public Drawable t;
    public ValueAnimator u;
    public ug5 v;
    public float w;
    public boolean x;
    public int y;
    public int z;

    public ppl(Context context) {
        super(context);
        this.b = false;
        this.p = -1;
        this.v = E;
        this.w = 0.0f;
        this.x = false;
        this.y = 0;
        this.z = 0;
        this.A = false;
        this.B = 0;
        LayoutInflater.from(context).inflate(getItemLayoutResId(), (ViewGroup) this, true);
        this.j = (FrameLayout) findViewById(com.alltrails.alltrails.R.id.navigation_bar_item_icon_container);
        this.k = findViewById(com.alltrails.alltrails.R.id.navigation_bar_item_active_indicator_view);
        ImageView imageView = (ImageView) findViewById(com.alltrails.alltrails.R.id.navigation_bar_item_icon_view);
        this.l = imageView;
        ViewGroup viewGroup = (ViewGroup) findViewById(com.alltrails.alltrails.R.id.navigation_bar_item_labels_group);
        this.m = viewGroup;
        TextView textView = (TextView) findViewById(com.alltrails.alltrails.R.id.navigation_bar_item_small_label_view);
        this.n = textView;
        TextView textView2 = (TextView) findViewById(com.alltrails.alltrails.R.id.navigation_bar_item_large_label_view);
        this.o = textView2;
        setBackgroundResource(getItemBackgroundResId());
        this.c = getResources().getDimensionPixelSize(getItemDefaultMarginResId());
        this.d = viewGroup.getPaddingBottom();
        WeakHashMap weakHashMap = tj20.a;
        textView.setImportantForAccessibility(2);
        textView2.setImportantForAccessibility(2);
        setFocusable(true);
        a(textView.getTextSize(), textView2.getTextSize());
        if (imageView != null) {
            imageView.addOnLayoutChangeListener(new lpl((ch3) this));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    public static void d(TextView textView, int i) {
        int iRound;
        textView.setTextAppearance(i);
        Context context = textView.getContext();
        if (i == 0) {
            iRound = 0;
        } else {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, uvr.N);
            TypedValue typedValue = new TypedValue();
            boolean value = typedArrayObtainStyledAttributes.getValue(0, typedValue);
            typedArrayObtainStyledAttributes.recycle();
            if (value) {
                int complexUnit = typedValue.getComplexUnit();
                int i2 = typedValue.data;
                iRound = complexUnit == 2 ? Math.round(TypedValue.complexToFloat(i2) * context.getResources().getDisplayMetrics().density) : TypedValue.complexToDimensionPixelSize(i2, context.getResources().getDisplayMetrics());
            } else {
                iRound = 0;
            }
        }
        if (iRound != 0) {
            textView.setTextSize(0, iRound);
        }
    }

    public static void e(View view, float f, float f2, int i) {
        view.setScaleX(f);
        view.setScaleY(f2);
        view.setVisibility(i);
    }

    public static void f(View view, int i, int i2) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.topMargin = i;
        layoutParams.bottomMargin = i;
        layoutParams.gravity = i2;
        view.setLayoutParams(layoutParams);
    }

    private View getIconOrContainer() {
        FrameLayout frameLayout = this.j;
        return frameLayout != null ? frameLayout : this.l;
    }

    private int getItemVisiblePosition() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        int iIndexOfChild = viewGroup.indexOfChild(this);
        int i = 0;
        for (int i2 = 0; i2 < iIndexOfChild; i2++) {
            View childAt = viewGroup.getChildAt(i2);
            if ((childAt instanceof ppl) && childAt.getVisibility() == 0) {
                i++;
            }
        }
        return i;
    }

    private int getSuggestedIconHeight() {
        mz2 mz2Var = this.C;
        int minimumHeight = mz2Var != null ? mz2Var.getMinimumHeight() / 2 : 0;
        return this.l.getMeasuredWidth() + Math.max(minimumHeight, ((FrameLayout.LayoutParams) getIconOrContainer().getLayoutParams()).topMargin) + minimumHeight;
    }

    private int getSuggestedIconWidth() {
        mz2 mz2Var = this.C;
        int minimumWidth = mz2Var == null ? 0 : mz2Var.getMinimumWidth() - this.C.f.k();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getIconOrContainer().getLayoutParams();
        return Math.max(minimumWidth, layoutParams.rightMargin) + this.l.getMeasuredWidth() + Math.max(minimumWidth, layoutParams.leftMargin);
    }

    public static void h(View view, int i) {
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), i);
    }

    public final void a(float f, float f2) {
        this.e = f - f2;
        this.f = (f2 * 1.0f) / f;
        this.g = (f * 1.0f) / f2;
    }

    @Override // defpackage.m0l
    public final void b(ozk ozkVar) {
        this.q = ozkVar;
        setCheckable(ozkVar.isCheckable());
        setChecked(ozkVar.isChecked());
        setEnabled(ozkVar.isEnabled());
        setIcon(ozkVar.getIcon());
        setTitle(ozkVar.e);
        setId(ozkVar.a);
        if (!TextUtils.isEmpty(ozkVar.q)) {
            setContentDescription(ozkVar.q);
        }
        s3z.a(this, !TextUtils.isEmpty(ozkVar.r) ? ozkVar.r : ozkVar.e);
        setVisibility(ozkVar.isVisible() ? 0 : 8);
        this.b = true;
    }

    public final void c(float f, float f2) {
        View view = this.k;
        if (view != null) {
            ug5 ug5Var = this.v;
            ug5Var.getClass();
            view.setScaleX(ve1.a(0.4f, 1.0f, f));
            view.setScaleY(ug5Var.e(f, f2));
            view.setAlpha(ve1.b(0.0f, 1.0f, f2 == 0.0f ? 0.8f : 0.0f, f2 == 0.0f ? 1.0f : 0.2f, f));
        }
        this.w = f;
    }

    public final void g(int i) {
        View view = this.k;
        if (view == null) {
            return;
        }
        int iMin = Math.min(this.y, i - (this.B * 2));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.height = (this.A && this.h == 2) ? iMin : this.z;
        layoutParams.width = iMin;
        view.setLayoutParams(layoutParams);
    }

    public Drawable getActiveIndicatorDrawable() {
        View view = this.k;
        if (view == null) {
            return null;
        }
        return view.getBackground();
    }

    public mz2 getBadge() {
        return this.C;
    }

    public int getItemBackgroundResId() {
        return com.alltrails.alltrails.R.drawable.mtrl_navigation_bar_item_background;
    }

    @Override // defpackage.m0l
    public ozk getItemData() {
        return this.q;
    }

    public int getItemDefaultMarginResId() {
        return com.alltrails.alltrails.R.dimen.mtrl_navigation_bar_item_default_margin;
    }

    public abstract int getItemLayoutResId();

    public int getItemPosition() {
        return this.p;
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        ViewGroup viewGroup = this.m;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewGroup.getLayoutParams();
        return viewGroup.getMeasuredHeight() + getSuggestedIconHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        ViewGroup viewGroup = this.m;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewGroup.getLayoutParams();
        return Math.max(getSuggestedIconWidth(), viewGroup.getMeasuredWidth() + layoutParams.leftMargin + layoutParams.rightMargin);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 1);
        ozk ozkVar = this.q;
        if (ozkVar != null && ozkVar.isCheckable() && this.q.isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, D);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        mz2 mz2Var = this.C;
        if (mz2Var != null && mz2Var.isVisible()) {
            ozk ozkVar = this.q;
            CharSequence charSequence = ozkVar.e;
            if (!TextUtils.isEmpty(ozkVar.q)) {
                charSequence = this.q.q;
            }
            accessibilityNodeInfo.setContentDescription(((Object) charSequence) + ", " + ((Object) this.C.c()));
        }
        accessibilityNodeInfo.setCollectionItemInfo((AccessibilityNodeInfo.CollectionItemInfo) a8.b(0, 1, getItemVisiblePosition(), 1, isSelected()).a);
        if (isSelected()) {
            accessibilityNodeInfo.setClickable(false);
            accessibilityNodeInfo.removeAction((AccessibilityNodeInfo.AccessibilityAction) v7.g.a);
        }
        accessibilityNodeInfo.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", getResources().getString(com.alltrails.alltrails.R.string.item_view_role_description));
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        post(new mpl(this, i));
    }

    public void setActiveIndicatorDrawable(Drawable drawable) {
        View view = this.k;
        if (view == null) {
            return;
        }
        view.setBackgroundDrawable(drawable);
    }

    public void setActiveIndicatorEnabled(boolean z) {
        this.x = z;
        View view = this.k;
        if (view != null) {
            view.setVisibility(z ? 0 : 8);
            requestLayout();
        }
    }

    public void setActiveIndicatorHeight(int i) {
        this.z = i;
        g(getWidth());
    }

    public void setActiveIndicatorMarginHorizontal(int i) {
        this.B = i;
        g(getWidth());
    }

    public void setActiveIndicatorResizeable(boolean z) {
        this.A = z;
    }

    public void setActiveIndicatorWidth(int i) {
        this.y = i;
        g(getWidth());
    }

    public void setBadge(mz2 mz2Var) {
        mz2 mz2Var2 = this.C;
        if (mz2Var2 == mz2Var) {
            return;
        }
        ImageView imageView = this.l;
        if (mz2Var2 != null && imageView != null) {
            Log.w("NavigationBar", "Multiple badges shouldn't be attached to one item.");
            if (this.C != null) {
                setClipChildren(true);
                setClipToPadding(true);
                zi3.v(this.C, imageView);
                this.C = null;
            }
        }
        this.C = mz2Var;
        if (imageView == null || mz2Var == null) {
            return;
        }
        setClipChildren(false);
        setClipToPadding(false);
        zi3.l(this.C, imageView);
    }

    public void setCheckable(boolean z) {
        refreshDrawableState();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x009c  */
    public void setChecked(boolean z) {
        TextView textView = this.o;
        textView.setPivotX(textView.getWidth() / 2);
        textView.setPivotY(textView.getBaseline());
        TextView textView2 = this.n;
        textView2.setPivotX(textView2.getWidth() / 2);
        textView2.setPivotY(textView2.getBaseline());
        float f = z ? 1.0f : 0.0f;
        if (this.x && this.b) {
            WeakHashMap weakHashMap = tj20.a;
            if (isAttachedToWindow()) {
                ValueAnimator valueAnimator = this.u;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.u = null;
                }
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.w, f);
                this.u = valueAnimatorOfFloat;
                valueAnimatorOfFloat.addUpdateListener(new npl(this, f));
                this.u.setInterpolator(hzg.S(getContext(), ve1.b));
                ValueAnimator valueAnimator2 = this.u;
                Context context = getContext();
                int integer = getResources().getInteger(com.alltrails.alltrails.R.integer.material_motion_duration_long_1);
                TypedValue typedValueV0 = bb20.v0(com.alltrails.alltrails.R.attr.motionDurationLong1, context);
                if (typedValueV0 != null && typedValueV0.type == 16) {
                    integer = typedValueV0.data;
                }
                valueAnimator2.setDuration(integer);
                this.u.start();
            } else {
                c(f, f);
            }
        } else {
            c(f, f);
        }
        int i = this.h;
        ViewGroup viewGroup = this.m;
        if (i != -1) {
            if (i == 0) {
                if (z) {
                    f(getIconOrContainer(), this.c, 49);
                    h(viewGroup, this.d);
                    textView.setVisibility(0);
                } else {
                    f(getIconOrContainer(), this.c, 17);
                    h(viewGroup, 0);
                    textView.setVisibility(4);
                }
                textView2.setVisibility(4);
            } else if (i == 1) {
                h(viewGroup, this.d);
                if (z) {
                    f(getIconOrContainer(), (int) (this.c + this.e), 49);
                    e(textView, 1.0f, 1.0f, 0);
                    float f2 = this.f;
                    e(textView2, f2, f2, 4);
                } else {
                    f(getIconOrContainer(), this.c, 49);
                    float f3 = this.g;
                    e(textView, f3, f3, 4);
                    e(textView2, 1.0f, 1.0f, 0);
                }
            } else if (i == 2) {
                f(getIconOrContainer(), this.c, 17);
                textView.setVisibility(8);
                textView2.setVisibility(8);
            }
        } else if (this.i) {
            if (z) {
                f(getIconOrContainer(), this.c, 49);
                h(viewGroup, this.d);
                textView.setVisibility(0);
            } else {
                f(getIconOrContainer(), this.c, 17);
                h(viewGroup, 0);
                textView.setVisibility(4);
            }
            textView2.setVisibility(4);
        } else {
            h(viewGroup, this.d);
            if (z) {
                f(getIconOrContainer(), (int) (this.c + this.e), 49);
                e(textView, 1.0f, 1.0f, 0);
                float f4 = this.f;
                e(textView2, f4, f4, 4);
            } else {
                f(getIconOrContainer(), this.c, 49);
                float f5 = this.g;
                e(textView, f5, f5, 4);
                e(textView2, 1.0f, 1.0f, 0);
            }
        }
        refreshDrawableState();
        setSelected(z);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.n.setEnabled(z);
        this.o.setEnabled(z);
        this.l.setEnabled(z);
        if (!z) {
            WeakHashMap weakHashMap = tj20.a;
            nj20.a(this, null);
        } else {
            PointerIcon systemIcon = PointerIcon.getSystemIcon(getContext(), 1002);
            WeakHashMap weakHashMap2 = tj20.a;
            nj20.a(this, systemIcon);
        }
    }

    public void setIcon(Drawable drawable) {
        if (drawable == this.s) {
            return;
        }
        this.s = drawable;
        if (drawable != null) {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState != null) {
                drawable = constantState.newDrawable();
            }
            drawable = drawable.mutate();
            this.t = drawable;
            ColorStateList colorStateList = this.r;
            if (colorStateList != null) {
                drawable.setTintList(colorStateList);
            }
        }
        this.l.setImageDrawable(drawable);
    }

    public void setIconSize(int i) {
        ImageView imageView = this.l;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
        layoutParams.width = i;
        layoutParams.height = i;
        imageView.setLayoutParams(layoutParams);
    }

    public void setIconTintList(ColorStateList colorStateList) {
        Drawable drawable;
        this.r = colorStateList;
        if (this.q == null || (drawable = this.t) == null) {
            return;
        }
        drawable.setTintList(colorStateList);
        this.t.invalidateSelf();
    }

    public void setItemBackground(Drawable drawable) {
        if (drawable != null && drawable.getConstantState() != null) {
            drawable = drawable.getConstantState().newDrawable().mutate();
        }
        WeakHashMap weakHashMap = tj20.a;
        setBackground(drawable);
    }

    public void setItemPaddingBottom(int i) {
        if (this.d != i) {
            this.d = i;
            ozk ozkVar = this.q;
            if (ozkVar != null) {
                setChecked(ozkVar.isChecked());
            }
        }
    }

    public void setItemPaddingTop(int i) {
        if (this.c != i) {
            this.c = i;
            ozk ozkVar = this.q;
            if (ozkVar != null) {
                setChecked(ozkVar.isChecked());
            }
        }
    }

    public void setItemPosition(int i) {
        this.p = i;
    }

    public void setLabelVisibilityMode(int i) {
        if (this.h != i) {
            this.h = i;
            if (this.A && i == 2) {
                this.v = F;
            } else {
                this.v = E;
            }
            g(getWidth());
            ozk ozkVar = this.q;
            if (ozkVar != null) {
                setChecked(ozkVar.isChecked());
            }
        }
    }

    public void setShifting(boolean z) {
        if (this.i != z) {
            this.i = z;
            ozk ozkVar = this.q;
            if (ozkVar != null) {
                setChecked(ozkVar.isChecked());
            }
        }
    }

    public void setTextAppearanceActive(int i) {
        TextView textView = this.o;
        d(textView, i);
        a(this.n.getTextSize(), textView.getTextSize());
    }

    public void setTextAppearanceInactive(int i) {
        TextView textView = this.n;
        d(textView, i);
        a(textView.getTextSize(), this.o.getTextSize());
    }

    public void setTextColor(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.n.setTextColor(colorStateList);
            this.o.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        this.n.setText(charSequence);
        this.o.setText(charSequence);
        ozk ozkVar = this.q;
        if (ozkVar == null || TextUtils.isEmpty(ozkVar.q)) {
            setContentDescription(charSequence);
        }
        ozk ozkVar2 = this.q;
        if (ozkVar2 != null && !TextUtils.isEmpty(ozkVar2.r)) {
            charSequence = this.q.r;
        }
        s3z.a(this, charSequence);
    }

    public void setItemBackground(int i) {
        setItemBackground(i == 0 ? null : getContext().getDrawable(i));
    }
}
