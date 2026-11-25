package defpackage;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.Layout;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import ch.qos.logback.classic.Level;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class w4y extends LinearLayout {
    public static final /* synthetic */ int m = 0;
    public t4y b;
    public TextView c;
    public ImageView d;
    public View e;
    public mz2 f;
    public View g;
    public TextView h;
    public ImageView i;
    public Drawable j;
    public int k;
    public final /* synthetic */ x4y l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w4y(x4y x4yVar, Context context) {
        super(context);
        this.l = x4yVar;
        this.k = 2;
        e(context);
        int i = x4yVar.e;
        int i2 = x4yVar.f;
        int i3 = x4yVar.g;
        int i4 = x4yVar.h;
        WeakHashMap weakHashMap = tj20.a;
        setPaddingRelative(i, i2, i3, i4);
        setGravity(17);
        setOrientation(!x4yVar.A ? 1 : 0);
        setClickable(true);
        nj20.a(this, PointerIcon.getSystemIcon(getContext(), 1002));
    }

    private mz2 getBadge() {
        return this.f;
    }

    private mz2 getOrCreateBadge() {
        if (this.f == null) {
            this.f = new mz2(getContext(), null);
        }
        b();
        mz2 mz2Var = this.f;
        if (mz2Var != null) {
            return mz2Var;
        }
        k530.f("Unable to create badge");
        return null;
    }

    public final void a() {
        if (this.f != null) {
            setClipChildren(true);
            setClipToPadding(true);
            ViewGroup viewGroup = (ViewGroup) getParent();
            if (viewGroup != null) {
                viewGroup.setClipChildren(true);
                viewGroup.setClipToPadding(true);
            }
            View view = this.e;
            if (view != null) {
                zi3.v(this.f, view);
                this.e = null;
            }
        }
    }

    public final void b() {
        if (this.f != null) {
            if (this.g != null) {
                a();
                return;
            }
            TextView textView = this.c;
            if (textView == null || this.b == null) {
                a();
                return;
            }
            if (this.e == textView) {
                c(textView);
                return;
            }
            a();
            TextView textView2 = this.c;
            if (this.f == null || textView2 == null) {
                return;
            }
            setClipChildren(false);
            setClipToPadding(false);
            ViewGroup viewGroup = (ViewGroup) getParent();
            if (viewGroup != null) {
                viewGroup.setClipChildren(false);
                viewGroup.setClipToPadding(false);
            }
            zi3.l(this.f, textView2);
            this.e = textView2;
        }
    }

    public final void c(View view) {
        mz2 mz2Var = this.f;
        if (mz2Var == null || view != this.e) {
            return;
        }
        zi3.R(mz2Var, view);
    }

    public final void d() {
        t4y t4yVar = this.b;
        View view = t4yVar != null ? t4yVar.c : null;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent != this) {
                if (parent != null) {
                    ((ViewGroup) parent).removeView(view);
                }
                addView(view);
            }
            this.g = view;
            TextView textView = this.c;
            if (textView != null) {
                textView.setVisibility(8);
            }
            ImageView imageView = this.d;
            if (imageView != null) {
                imageView.setVisibility(8);
                this.d.setImageDrawable(null);
            }
            TextView textView2 = (TextView) view.findViewById(R.id.text1);
            this.h = textView2;
            if (textView2 != null) {
                this.k = textView2.getMaxLines();
            }
            this.i = (ImageView) view.findViewById(R.id.icon);
        } else {
            View view2 = this.g;
            if (view2 != null) {
                removeView(view2);
                this.g = null;
            }
            this.h = null;
            this.i = null;
        }
        boolean z = false;
        if (this.g == null) {
            if (this.d == null) {
                ImageView imageView2 = (ImageView) LayoutInflater.from(getContext()).inflate(com.alltrails.alltrails.R.layout.design_layout_tab_icon, (ViewGroup) this, false);
                this.d = imageView2;
                addView(imageView2, 0);
            }
            if (this.c == null) {
                TextView textView3 = (TextView) LayoutInflater.from(getContext()).inflate(com.alltrails.alltrails.R.layout.design_layout_tab_text, (ViewGroup) this, false);
                this.c = textView3;
                addView(textView3);
                this.k = this.c.getMaxLines();
            }
            TextView textView4 = this.c;
            x4y x4yVar = this.l;
            textView4.setTextAppearance(x4yVar.i);
            ColorStateList colorStateList = x4yVar.j;
            if (colorStateList != null) {
                this.c.setTextColor(colorStateList);
            }
            f(this.c, this.d);
            b();
            ImageView imageView3 = this.d;
            if (imageView3 != null) {
                imageView3.addOnLayoutChangeListener(new v4y(this, imageView3));
            }
            TextView textView5 = this.c;
            if (textView5 != null) {
                textView5.addOnLayoutChangeListener(new v4y(this, textView5));
            }
        } else {
            TextView textView6 = this.h;
            if (textView6 != null || this.i != null) {
                f(textView6, this.i);
            }
        }
        if (t4yVar != null && !TextUtils.isEmpty(null)) {
            setContentDescription(null);
        }
        if (t4yVar != null) {
            x4y x4yVar2 = t4yVar.d;
            if (x4yVar2 == null) {
                k530.l("Tab not attached to a TabLayout");
                return;
            }
            int selectedTabPosition = x4yVar2.getSelectedTabPosition();
            if (selectedTabPosition != -1 && selectedTabPosition == t4yVar.b) {
                z = true;
            }
        }
        setSelected(z);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.j;
        if ((drawable == null || !drawable.isStateful()) ? false : this.j.setState(drawableState)) {
            invalidate();
            this.l.invalidate();
        }
    }

    public final void e(Context context) {
        x4y x4yVar = this.l;
        int i = x4yVar.q;
        if (i != 0) {
            Drawable drawableQ = cn1.Q(context, i);
            this.j = drawableQ;
            if (drawableQ != null && drawableQ.isStateful()) {
                this.j.setState(getDrawableState());
            }
        } else {
            this.j = null;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(0);
        Drawable rippleDrawable = gradientDrawable;
        if (x4yVar.l != null) {
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setCornerRadius(1.0E-5f);
            gradientDrawable2.setColor(-1);
            ColorStateList colorStateListU = j740.u(x4yVar.l);
            boolean z = x4yVar.E;
            GradientDrawable gradientDrawable3 = gradientDrawable;
            if (z) {
                gradientDrawable3 = null;
            }
            rippleDrawable = new RippleDrawable(colorStateListU, gradientDrawable3, z ? null : gradientDrawable2);
        }
        WeakHashMap weakHashMap = tj20.a;
        setBackground(rippleDrawable);
        x4yVar.invalidate();
    }

    public final void f(TextView textView, ImageView imageView) {
        t4y t4yVar = this.b;
        CharSequence charSequence = t4yVar != null ? t4yVar.a : null;
        if (imageView != null) {
            imageView.setVisibility(8);
            imageView.setImageDrawable(null);
        }
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        if (textView != null) {
            if (zIsEmpty) {
                textView.setVisibility(8);
                textView.setText((CharSequence) null);
            } else {
                textView.setText(charSequence);
                this.b.getClass();
                textView.setVisibility(0);
                setVisibility(0);
            }
        }
        if (imageView != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
            int iD = (zIsEmpty || imageView.getVisibility() != 0) ? 0 : (int) ga20.d(8, getContext());
            if (this.l.A) {
                if (iD != marginLayoutParams.getMarginEnd()) {
                    marginLayoutParams.setMarginEnd(iD);
                    marginLayoutParams.bottomMargin = 0;
                    imageView.setLayoutParams(marginLayoutParams);
                    imageView.requestLayout();
                }
            } else if (iD != marginLayoutParams.bottomMargin) {
                marginLayoutParams.bottomMargin = iD;
                marginLayoutParams.setMarginEnd(0);
                imageView.setLayoutParams(marginLayoutParams);
                imageView.requestLayout();
            }
        }
        s3z.a(this, zIsEmpty ? null : charSequence);
    }

    public int getContentHeight() {
        View[] viewArr = {this.c, this.d, this.g};
        int iMax = 0;
        int iMin = 0;
        boolean z = false;
        for (int i = 0; i < 3; i++) {
            View view = viewArr[i];
            if (view != null && view.getVisibility() == 0) {
                iMin = z ? Math.min(iMin, view.getTop()) : view.getTop();
                iMax = z ? Math.max(iMax, view.getBottom()) : view.getBottom();
                z = true;
            }
        }
        return iMax - iMin;
    }

    public int getContentWidth() {
        View[] viewArr = {this.c, this.d, this.g};
        int iMax = 0;
        int iMin = 0;
        boolean z = false;
        for (int i = 0; i < 3; i++) {
            View view = viewArr[i];
            if (view != null && view.getVisibility() == 0) {
                iMin = z ? Math.min(iMin, view.getLeft()) : view.getLeft();
                iMax = z ? Math.max(iMax, view.getRight()) : view.getRight();
                z = true;
            }
        }
        return iMax - iMin;
    }

    public t4y getTab() {
        return this.b;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        mz2 mz2Var = this.f;
        if (mz2Var != null && mz2Var.isVisible()) {
            accessibilityNodeInfo.setContentDescription(((Object) getContentDescription()) + ", " + ((Object) this.f.c()));
        }
        accessibilityNodeInfo.setCollectionItemInfo((AccessibilityNodeInfo.CollectionItemInfo) a8.b(0, 1, this.b.b, 1, isSelected()).a);
        if (isSelected()) {
            accessibilityNodeInfo.setClickable(false);
            accessibilityNodeInfo.removeAction((AccessibilityNodeInfo.AccessibilityAction) v7.g.a);
        }
        accessibilityNodeInfo.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", getResources().getString(com.alltrails.alltrails.R.string.item_view_role_description));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        x4y x4yVar = this.l;
        int tabMaxWidth = x4yVar.getTabMaxWidth();
        if (tabMaxWidth > 0 && (mode == 0 || size > tabMaxWidth)) {
            i = View.MeasureSpec.makeMeasureSpec(x4yVar.r, Level.ALL_INT);
        }
        super.onMeasure(i, i2);
        if (this.c != null) {
            float f = x4yVar.o;
            int i3 = this.k;
            ImageView imageView = this.d;
            if (imageView == null || imageView.getVisibility() != 0) {
                TextView textView = this.c;
                if (textView != null && textView.getLineCount() > 1) {
                    f = x4yVar.p;
                }
            } else {
                i3 = 1;
            }
            float textSize = this.c.getTextSize();
            int lineCount = this.c.getLineCount();
            int maxLines = this.c.getMaxLines();
            if (f != textSize || (maxLines >= 0 && i3 != maxLines)) {
                if (x4yVar.z == 1 && f > textSize && lineCount == 1) {
                    Layout layout = this.c.getLayout();
                    if (layout == null) {
                        return;
                    }
                    if ((f / layout.getPaint().getTextSize()) * layout.getLineWidth(0) > (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) {
                        return;
                    }
                }
                this.c.setTextSize(0, f);
                this.c.setMaxLines(i3);
                super.onMeasure(i, i2);
            }
        }
    }

    @Override // android.view.View
    public final boolean performClick() {
        boolean zPerformClick = super.performClick();
        if (this.b == null) {
            return zPerformClick;
        }
        if (!zPerformClick) {
            playSoundEffect(0);
        }
        t4y t4yVar = this.b;
        x4y x4yVar = t4yVar.d;
        if (x4yVar != null) {
            x4yVar.k(t4yVar, true);
            return true;
        }
        k530.l("Tab not attached to a TabLayout");
        return false;
    }

    @Override // android.view.View
    public void setSelected(boolean z) {
        isSelected();
        super.setSelected(z);
        TextView textView = this.c;
        if (textView != null) {
            textView.setSelected(z);
        }
        ImageView imageView = this.d;
        if (imageView != null) {
            imageView.setSelected(z);
        }
        View view = this.g;
        if (view != null) {
            view.setSelected(z);
        }
    }

    public void setTab(t4y t4yVar) {
        if (t4yVar != this.b) {
            this.b = t4yVar;
            d();
        }
    }
}
