package com.google.android.material.textfield;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.LinearInterpolator;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.customview.view.AbsSavedState;
import com.alltrails.alltrails.R;
import com.google.android.material.internal.CheckableImageButton;
import defpackage.a6e;
import defpackage.ajg;
import defpackage.amk;
import defpackage.ap4;
import defpackage.az4;
import defpackage.b6e;
import defpackage.bb20;
import defpackage.bmk;
import defpackage.c9j;
import defpackage.cn1;
import defpackage.d6e;
import defpackage.dp4;
import defpackage.ea20;
import defpackage.ga20;
import defpackage.gj;
import defpackage.hmy;
import defpackage.hr4;
import defpackage.imy;
import defpackage.isg;
import defpackage.j740;
import defpackage.j9c;
import defpackage.k3x;
import defpackage.k530;
import defpackage.kba;
import defpackage.kqp;
import defpackage.ll1;
import defpackage.m49;
import defpackage.ma3;
import defpackage.mu9;
import defpackage.mw7;
import defpackage.oj20;
import defpackage.ps9;
import defpackage.q6s;
import defpackage.r05;
import defpackage.swv;
import defpackage.szr;
import defpackage.t47;
import defpackage.tj20;
import defpackage.tn6;
import defpackage.u7;
import defpackage.uvr;
import defpackage.v0;
import defpackage.ve1;
import defpackage.wq60;
import defpackage.xo4;
import defpackage.xp00;
import defpackage.yo4;
import defpackage.zig;
import defpackage.ziq;
import defpackage.zjy;
import defpackage.zo4;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public class TextInputLayout extends LinearLayout {
    public ColorStateList A;
    public int A1;
    public CharSequence B;
    public final SparseArray B1;
    public final AppCompatTextView C;
    public final CheckableImageButton C1;
    public boolean D;
    public final LinkedHashSet D1;
    public CharSequence E;
    public ColorStateList E1;
    public boolean F;
    public PorterDuff.Mode F1;
    public bmk G;
    public ColorDrawable G1;
    public bmk H;
    public int H1;
    public bmk I;
    public Drawable I1;
    public swv J;
    public View.OnLongClickListener J1;
    public boolean K;
    public View.OnLongClickListener K1;
    public final int L;
    public final CheckableImageButton L1;
    public int M;
    public ColorStateList M1;
    public int N;
    public PorterDuff.Mode N1;
    public int O;
    public ColorStateList O1;
    public int P;
    public ColorStateList P1;
    public int Q;
    public int Q1;
    public int R;
    public int R1;
    public int S;
    public int S1;
    public final Rect T;
    public ColorStateList T1;
    public final Rect U;
    public int U1;
    public final RectF V;
    public int V1;
    public Typeface W;
    public int W1;
    public int X1;
    public int Y1;
    public boolean Z1;
    public final az4 a2;
    public final FrameLayout b;
    public boolean b2;
    public final k3x c;
    public boolean c2;
    public final LinearLayout d;
    public ValueAnimator d2;
    public final FrameLayout e;
    public boolean e2;
    public EditText f;
    public boolean f2;
    public CharSequence g;
    public int h;
    public int i;
    public ColorDrawable i1;
    public int j;
    public int k;
    public final ajg l;
    public boolean m;
    public int n;
    public boolean o;
    public AppCompatTextView p;
    public int q;
    public int r;
    public CharSequence s;
    public boolean t;
    public AppCompatTextView u;
    public ColorStateList v;
    public int w;
    public j9c x;
    public j9c y;
    public int y1;
    public ColorStateList z;
    public final LinkedHashSet z1;

    public TextInputLayout(Context context, AttributeSet attributeSet) {
        int i;
        int i2;
        int i3;
        super(j740.f0(context, attributeSet, R.attr.textInputStyle, R.style.Widget_Design_TextInputLayout), attributeSet, R.attr.textInputStyle);
        this.h = -1;
        this.i = -1;
        this.j = -1;
        this.k = -1;
        this.l = new ajg(this);
        this.T = new Rect();
        this.U = new Rect();
        this.V = new RectF();
        this.z1 = new LinkedHashSet();
        this.A1 = 0;
        SparseArray sparseArray = new SparseArray();
        this.B1 = sparseArray;
        this.D1 = new LinkedHashSet();
        az4 az4Var = new az4(this);
        this.a2 = az4Var;
        Context context2 = getContext();
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.b = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(context2);
        this.e = frameLayout2;
        LinearLayout linearLayout = new LinearLayout(context2);
        this.d = linearLayout;
        AppCompatTextView appCompatTextView = new AppCompatTextView(context2);
        this.C = appCompatTextView;
        linearLayout.setVisibility(8);
        frameLayout2.setVisibility(8);
        appCompatTextView.setVisibility(8);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context2);
        CheckableImageButton checkableImageButton = (CheckableImageButton) layoutInflaterFrom.inflate(R.layout.design_text_input_end_icon, (ViewGroup) linearLayout, false);
        this.L1 = checkableImageButton;
        CheckableImageButton checkableImageButton2 = (CheckableImageButton) layoutInflaterFrom.inflate(R.layout.design_text_input_end_icon, (ViewGroup) frameLayout2, false);
        this.C1 = checkableImageButton2;
        frameLayout.setAddStatesFromChildren(true);
        linearLayout.setOrientation(0);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388613));
        frameLayout2.setLayoutParams(new FrameLayout.LayoutParams(-2, -1));
        LinearInterpolator linearInterpolator = ve1.a;
        az4Var.W = linearInterpolator;
        az4Var.j(false);
        az4Var.V = linearInterpolator;
        az4Var.j(false);
        az4Var.m(8388659);
        c9j c9jVarP = isg.P(context2, attributeSet, uvr.P, R.attr.textInputStyle, R.style.Widget_Design_TextInputLayout, 22, 20, 35, 40, 44);
        k3x k3xVar = new k3x(this, c9jVarP);
        this.c = k3xVar;
        TypedArray typedArray = (TypedArray) c9jVarP.d;
        this.D = typedArray.getBoolean(43, true);
        setHint(typedArray.getText(4));
        this.c2 = typedArray.getBoolean(42, true);
        this.b2 = typedArray.getBoolean(37, true);
        if (typedArray.hasValue(6)) {
            i = -1;
            setMinEms(typedArray.getInt(6, -1));
        } else {
            i = -1;
            if (typedArray.hasValue(3)) {
                setMinWidth(typedArray.getDimensionPixelSize(3, -1));
            }
        }
        if (typedArray.hasValue(5)) {
            setMaxEms(typedArray.getInt(5, i));
        } else if (typedArray.hasValue(2)) {
            setMaxWidth(typedArray.getDimensionPixelSize(2, i));
        }
        this.J = swv.c(context2, attributeSet, R.attr.textInputStyle, R.style.Widget_Design_TextInputLayout).a();
        this.L = context2.getResources().getDimensionPixelOffset(R.dimen.mtrl_textinput_box_label_cutout_padding);
        this.N = typedArray.getDimensionPixelOffset(9, 0);
        this.P = typedArray.getDimensionPixelSize(16, context2.getResources().getDimensionPixelSize(R.dimen.mtrl_textinput_box_stroke_width_default));
        this.Q = typedArray.getDimensionPixelSize(17, context2.getResources().getDimensionPixelSize(R.dimen.mtrl_textinput_box_stroke_width_focused));
        this.O = this.P;
        float dimension = typedArray.getDimension(13, -1.0f);
        float dimension2 = typedArray.getDimension(12, -1.0f);
        float dimension3 = typedArray.getDimension(10, -1.0f);
        float dimension4 = typedArray.getDimension(11, -1.0f);
        q6s q6sVarG = this.J.g();
        if (dimension >= 0.0f) {
            q6sVarG.e = new v0(dimension);
        }
        if (dimension2 >= 0.0f) {
            q6sVarG.f = new v0(dimension2);
        }
        if (dimension3 >= 0.0f) {
            q6sVarG.g = new v0(dimension3);
        }
        if (dimension4 >= 0.0f) {
            q6sVarG.h = new v0(dimension4);
        }
        this.J = q6sVarG.a();
        ColorStateList colorStateListZ = j740.z(context2, c9jVarP, 7);
        if (colorStateListZ != null) {
            int defaultColor = colorStateListZ.getDefaultColor();
            this.U1 = defaultColor;
            this.S = defaultColor;
            if (colorStateListZ.isStateful()) {
                this.V1 = colorStateListZ.getColorForState(new int[]{-16842910}, -1);
                this.W1 = colorStateListZ.getColorForState(new int[]{android.R.attr.state_focused, android.R.attr.state_enabled}, -1);
                this.X1 = colorStateListZ.getColorForState(new int[]{android.R.attr.state_hovered, android.R.attr.state_enabled}, -1);
            } else {
                this.W1 = this.U1;
                ColorStateList colorStateListV = szr.v(R.color.mtrl_filled_background_color, context2);
                this.V1 = colorStateListV.getColorForState(new int[]{-16842910}, -1);
                this.X1 = colorStateListV.getColorForState(new int[]{android.R.attr.state_hovered}, -1);
            }
            i3 = 1;
            i2 = 0;
        } else {
            i2 = 0;
            this.S = 0;
            this.U1 = 0;
            this.V1 = 0;
            this.W1 = 0;
            this.X1 = 0;
            i3 = 1;
        }
        if (typedArray.hasValue(i3)) {
            ColorStateList colorStateListL = c9jVarP.l(i3);
            this.P1 = colorStateListL;
            this.O1 = colorStateListL;
        }
        ColorStateList colorStateListZ2 = j740.z(context2, c9jVarP, 14);
        this.S1 = typedArray.getColor(14, i2);
        this.Q1 = context2.getColor(R.color.mtrl_textinput_default_box_stroke_color);
        this.Y1 = context2.getColor(R.color.mtrl_textinput_disabled_color);
        this.R1 = context2.getColor(R.color.mtrl_textinput_hovered_box_stroke_color);
        if (colorStateListZ2 != null) {
            setBoxStrokeColorStateList(colorStateListZ2);
        }
        if (typedArray.hasValue(15)) {
            setBoxStrokeErrorColor(j740.z(context2, c9jVarP, 15));
        }
        if (typedArray.getResourceId(44, -1) != -1) {
            setHintTextAppearance(typedArray.getResourceId(44, 0));
        }
        int resourceId = typedArray.getResourceId(35, 0);
        CharSequence text = typedArray.getText(30);
        boolean z = typedArray.getBoolean(31, false);
        checkableImageButton.setId(R.id.text_input_error_icon);
        if (j740.J(context2)) {
            ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).setMarginStart(0);
        }
        if (typedArray.hasValue(33)) {
            this.M1 = j740.z(context2, c9jVarP, 33);
        }
        if (typedArray.hasValue(34)) {
            this.N1 = ga20.i(typedArray.getInt(34, -1), null);
        }
        if (typedArray.hasValue(32)) {
            setErrorIconDrawable(c9jVarP.m(32));
        }
        checkableImageButton.setContentDescription(getResources().getText(R.string.error_icon_content_description));
        WeakHashMap weakHashMap = tj20.a;
        checkableImageButton.setImportantForAccessibility(2);
        checkableImageButton.setClickable(false);
        checkableImageButton.setPressable(false);
        checkableImageButton.setFocusable(false);
        int resourceId2 = typedArray.getResourceId(40, 0);
        boolean z2 = typedArray.getBoolean(39, false);
        CharSequence text2 = typedArray.getText(38);
        int resourceId3 = typedArray.getResourceId(52, 0);
        CharSequence text3 = typedArray.getText(51);
        int resourceId4 = typedArray.getResourceId(65, 0);
        CharSequence text4 = typedArray.getText(64);
        boolean z3 = typedArray.getBoolean(18, false);
        setCounterMaxLength(typedArray.getInt(19, -1));
        byte b = 0;
        this.r = typedArray.getResourceId(22, 0);
        this.q = typedArray.getResourceId(20, 0);
        setBoxBackgroundMode(typedArray.getInt(8, 0));
        if (j740.J(context2)) {
            ((ViewGroup.MarginLayoutParams) checkableImageButton2.getLayoutParams()).setMarginStart(0);
        }
        int resourceId5 = typedArray.getResourceId(26, 0);
        sparseArray.append(-1, new t47(this, resourceId5, b));
        sparseArray.append(0, new t47(this, 0, (byte) 1));
        sparseArray.append(1, new kqp(this, resourceId5 == 0 ? typedArray.getResourceId(47, 0) : resourceId5));
        sparseArray.append(2, new dp4(this, resourceId5));
        sparseArray.append(3, new mu9(this, resourceId5));
        if (!typedArray.hasValue(48)) {
            if (typedArray.hasValue(28)) {
                this.E1 = j740.z(context2, c9jVarP, 28);
            }
            if (typedArray.hasValue(29)) {
                this.F1 = ga20.i(typedArray.getInt(29, -1), null);
            }
        }
        if (typedArray.hasValue(27)) {
            setEndIconMode(typedArray.getInt(27, 0));
            if (typedArray.hasValue(25)) {
                setEndIconContentDescription(typedArray.getText(25));
            }
            setEndIconCheckable(typedArray.getBoolean(24, true));
        } else if (typedArray.hasValue(48)) {
            if (typedArray.hasValue(49)) {
                this.E1 = j740.z(context2, c9jVarP, 49);
            }
            if (typedArray.hasValue(50)) {
                this.F1 = ga20.i(typedArray.getInt(50, -1), null);
            }
            setEndIconMode(typedArray.getBoolean(48, false) ? 1 : 0);
            setEndIconContentDescription(typedArray.getText(46));
        }
        appCompatTextView.setId(R.id.textinput_suffix_text);
        appCompatTextView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 80));
        appCompatTextView.setAccessibilityLiveRegion(1);
        setErrorContentDescription(text);
        setCounterOverflowTextAppearance(this.q);
        setHelperTextTextAppearance(resourceId2);
        setErrorTextAppearance(resourceId);
        setCounterTextAppearance(this.r);
        setPlaceholderText(text3);
        setPlaceholderTextAppearance(resourceId3);
        setSuffixTextAppearance(resourceId4);
        if (typedArray.hasValue(36)) {
            setErrorTextColor(c9jVarP.l(36));
        }
        if (typedArray.hasValue(41)) {
            setHelperTextColor(c9jVarP.l(41));
        }
        if (typedArray.hasValue(45)) {
            setHintTextColor(c9jVarP.l(45));
        }
        if (typedArray.hasValue(23)) {
            setCounterTextColor(c9jVarP.l(23));
        }
        if (typedArray.hasValue(21)) {
            setCounterOverflowTextColor(c9jVarP.l(21));
        }
        if (typedArray.hasValue(53)) {
            setPlaceholderTextColor(c9jVarP.l(53));
        }
        if (typedArray.hasValue(66)) {
            setSuffixTextColor(c9jVarP.l(66));
        }
        setEnabled(typedArray.getBoolean(0, true));
        c9jVarP.u();
        setImportantForAccessibility(2);
        oj20.b(this, 1);
        frameLayout2.addView(checkableImageButton2);
        linearLayout.addView(appCompatTextView);
        linearLayout.addView(checkableImageButton);
        linearLayout.addView(frameLayout2);
        frameLayout.addView(k3xVar);
        frameLayout.addView(linearLayout);
        addView(frameLayout);
        setHelperTextEnabled(z2);
        setErrorEnabled(z);
        setCounterEnabled(z3);
        setHelperText(text2);
        setSuffixText(text4);
    }

    private kba getEndIconDelegate() {
        int i = this.A1;
        SparseArray sparseArray = this.B1;
        kba kbaVar = (kba) sparseArray.get(i);
        return kbaVar != null ? kbaVar : (kba) sparseArray.get(0);
    }

    private CheckableImageButton getEndIconToUpdateDummyDrawable() {
        CheckableImageButton checkableImageButton = this.L1;
        if (checkableImageButton.getVisibility() == 0) {
            return checkableImageButton;
        }
        if (this.A1 == 0 || !g()) {
            return null;
        }
        return this.C1;
    }

    public static void j(ViewGroup viewGroup, boolean z) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            childAt.setEnabled(z);
            if (childAt instanceof ViewGroup) {
                j((ViewGroup) childAt, z);
            }
        }
    }

    public static void k(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        WeakHashMap weakHashMap = tj20.a;
        boolean zHasOnClickListeners = checkableImageButton.hasOnClickListeners();
        boolean z = onLongClickListener != null;
        boolean z2 = zHasOnClickListeners || z;
        checkableImageButton.setFocusable(z2);
        checkableImageButton.setClickable(zHasOnClickListeners);
        checkableImageButton.setPressable(zHasOnClickListeners);
        checkableImageButton.setLongClickable(z);
        checkableImageButton.setImportantForAccessibility(z2 ? 1 : 2);
    }

    private void setEditText(EditText editText) {
        if (this.f != null) {
            k530.l("We already have an EditText, can only have one");
            return;
        }
        if (this.A1 != 3 && !(editText instanceof TextInputEditText)) {
            Log.i("TextInputLayout", "EditText added is not a TextInputEditText. Please switch to using that class instead.");
        }
        this.f = editText;
        int i = this.h;
        if (i != -1) {
            setMinEms(i);
        } else {
            setMinWidth(this.j);
        }
        int i2 = this.i;
        if (i2 != -1) {
            setMaxEms(i2);
        } else {
            setMaxWidth(this.k);
        }
        h();
        setTextInputAccessibilityDelegate(new imy(this));
        Typeface typeface = this.f.getTypeface();
        az4 az4Var = this.a2;
        boolean zN = az4Var.n(typeface);
        boolean zP = az4Var.p(typeface);
        if (zN || zP) {
            az4Var.j(false);
        }
        float textSize = this.f.getTextSize();
        if (az4Var.m != textSize) {
            az4Var.m = textSize;
            az4Var.j(false);
        }
        float letterSpacing = this.f.getLetterSpacing();
        if (az4Var.g0 != letterSpacing) {
            az4Var.g0 = letterSpacing;
            az4Var.j(false);
        }
        int gravity = this.f.getGravity();
        az4Var.m((gravity & (-113)) | 48);
        if (az4Var.k != gravity) {
            az4Var.k = gravity;
            az4Var.j(false);
        }
        this.f.addTextChangedListener(new xo4(this, (byte) 2));
        if (this.O1 == null) {
            this.O1 = this.f.getHintTextColors();
        }
        if (this.D) {
            if (TextUtils.isEmpty(this.E)) {
                CharSequence hint = this.f.getHint();
                this.g = hint;
                setHint(hint);
                this.f.setHint((CharSequence) null);
            }
            this.F = true;
        }
        if (this.p != null) {
            m(this.f.getText().length());
        }
        p();
        this.l.b();
        this.c.bringToFront();
        this.d.bringToFront();
        this.e.bringToFront();
        this.L1.bringToFront();
        Iterator it = this.z1.iterator();
        while (it.hasNext()) {
            ((zo4) it.next()).a(this);
        }
        w();
        if (!isEnabled()) {
            editText.setEnabled(false);
        }
        t(false, true);
    }

    private void setHintInternal(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.E)) {
            return;
        }
        this.E = charSequence;
        az4 az4Var = this.a2;
        if (charSequence == null || !TextUtils.equals(az4Var.G, charSequence)) {
            az4Var.G = charSequence;
            az4Var.H = null;
            Bitmap bitmap = az4Var.K;
            if (bitmap != null) {
                bitmap.recycle();
                az4Var.K = null;
            }
            az4Var.j(false);
        }
        if (this.Z1) {
            return;
        }
        i();
    }

    private void setPlaceholderTextEnabled(boolean z) {
        if (this.t == z) {
            return;
        }
        AppCompatTextView appCompatTextView = this.u;
        if (!z) {
            if (appCompatTextView != null) {
                appCompatTextView.setVisibility(8);
            }
            this.u = null;
        } else if (appCompatTextView != null) {
            this.b.addView(appCompatTextView);
            this.u.setVisibility(0);
        }
        this.t = z;
    }

    public final void a(float f) {
        az4 az4Var = this.a2;
        if (az4Var.c == f) {
            return;
        }
        if (this.d2 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.d2 = valueAnimator;
            valueAnimator.setInterpolator(ve1.b);
            this.d2.setDuration(167L);
            this.d2.addUpdateListener(new hr4(this, (byte) 7));
        }
        this.d2.setFloatValues(az4Var.c, f);
        this.d2.start();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof EditText)) {
            super.addView(view, i, layoutParams);
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
        layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
        FrameLayout frameLayout = this.b;
        frameLayout.addView(view, layoutParams2);
        frameLayout.setLayoutParams(layoutParams);
        s();
        setEditText((EditText) view);
    }

    public final void b() {
        int i;
        int i2;
        bmk bmkVar = this.G;
        if (bmkVar == null) {
            return;
        }
        swv swvVar = bmkVar.b.a;
        swv swvVar2 = this.J;
        if (swvVar != swvVar2) {
            bmkVar.setShapeAppearanceModel(swvVar2);
            if (this.A1 == 3 && this.M == 2) {
                mu9 mu9Var = (mu9) this.B1.get(3);
                AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) this.f;
                mu9Var.getClass();
                if (autoCompleteTextView.getKeyListener() == null && mu9Var.a.getBoxBackgroundMode() == 2 && (autoCompleteTextView.getBackground() instanceof LayerDrawable)) {
                    mu9Var.d(autoCompleteTextView);
                }
            }
        }
        if (this.M == 2 && (i = this.O) > -1 && (i2 = this.R) != 0) {
            bmk bmkVar2 = this.G;
            bmkVar2.b.j = i;
            bmkVar2.invalidateSelf();
            ColorStateList colorStateListValueOf = ColorStateList.valueOf(i2);
            amk amkVar = bmkVar2.b;
            if (amkVar.d != colorStateListValueOf) {
                amkVar.d = colorStateListValueOf;
                bmkVar2.onStateChange(bmkVar2.getState());
            }
        }
        int iB = this.S;
        if (this.M == 1) {
            TypedValue typedValueV0 = bb20.v0(R.attr.colorSurface, getContext());
            iB = r05.b(this.S, typedValueV0 != null ? typedValueV0.data : 0);
        }
        this.S = iB;
        this.G.m(ColorStateList.valueOf(iB));
        if (this.A1 == 3) {
            this.f.getBackground().invalidateSelf();
        }
        bmk bmkVar3 = this.H;
        if (bmkVar3 != null && this.I != null) {
            if (this.O > -1 && this.R != 0) {
                bmkVar3.m(this.f.isFocused() ? ColorStateList.valueOf(this.Q1) : ColorStateList.valueOf(this.R));
                this.I.m(ColorStateList.valueOf(this.R));
            }
            invalidate();
        }
        invalidate();
    }

    public final int c() {
        float fE;
        if (!this.D) {
            return 0;
        }
        int i = this.M;
        az4 az4Var = this.a2;
        if (i == 0) {
            fE = az4Var.e();
        } else {
            if (i != 2) {
                return 0;
            }
            fE = az4Var.e() / 2.0f;
        }
        return (int) fE;
    }

    public final boolean d() {
        return this.D && !TextUtils.isEmpty(this.E) && (this.G instanceof mw7);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i) {
        EditText editText = this.f;
        if (editText == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i);
            return;
        }
        if (this.g != null) {
            boolean z = this.F;
            this.F = false;
            CharSequence hint = editText.getHint();
            this.f.setHint(this.g);
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i);
                return;
            } finally {
                this.f.setHint(hint);
                this.F = z;
            }
        }
        viewStructure.setAutofillId(getAutofillId());
        onProvideAutofillStructure(viewStructure, i);
        onProvideAutofillVirtualStructure(viewStructure, i);
        FrameLayout frameLayout = this.b;
        viewStructure.setChildCount(frameLayout.getChildCount());
        for (int i2 = 0; i2 < frameLayout.getChildCount(); i2++) {
            View childAt = frameLayout.getChildAt(i2);
            ViewStructure viewStructureNewChild = viewStructure.newChild(i2);
            childAt.dispatchProvideAutofillStructure(viewStructureNewChild, i);
            if (childAt == this.f) {
                viewStructureNewChild.setHint(getHint());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        this.f2 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.f2 = false;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        bmk bmkVar;
        super.draw(canvas);
        boolean z = this.D;
        az4 az4Var = this.a2;
        if (z) {
            az4Var.d(canvas);
        }
        if (this.I == null || (bmkVar = this.H) == null) {
            return;
        }
        bmkVar.draw(canvas);
        if (this.f.isFocused()) {
            Rect bounds = this.I.getBounds();
            Rect bounds2 = this.H.getBounds();
            float f = az4Var.c;
            int iCenterX = bounds2.centerX();
            bounds.left = ve1.c(iCenterX, f, bounds2.left);
            bounds.right = ve1.c(iCenterX, f, bounds2.right);
            this.I.draw(canvas);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002f  */
    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        boolean z;
        ColorStateList colorStateList;
        if (this.e2) {
            return;
        }
        this.e2 = true;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        az4 az4Var = this.a2;
        if (az4Var != null) {
            az4Var.R = drawableState;
            ColorStateList colorStateList2 = az4Var.p;
            if ((colorStateList2 == null || !colorStateList2.isStateful()) && ((colorStateList = az4Var.o) == null || !colorStateList.isStateful())) {
                z = false;
            } else {
                az4Var.j(false);
                z = true;
            }
        } else {
            z = false;
        }
        if (this.f != null) {
            WeakHashMap weakHashMap = tj20.a;
            t(isLaidOut() && isEnabled(), false);
        }
        p();
        y();
        if (z) {
            invalidate();
        }
        this.e2 = false;
    }

    public final int e(int i, boolean z) {
        int compoundPaddingLeft = this.f.getCompoundPaddingLeft() + i;
        if (getPrefixText() == null || z) {
            return compoundPaddingLeft;
        }
        return getPrefixTextView().getPaddingLeft() + (compoundPaddingLeft - getPrefixTextView().getMeasuredWidth());
    }

    public final int f(int i, boolean z) {
        int compoundPaddingRight = i - this.f.getCompoundPaddingRight();
        return (getPrefixText() == null || !z) ? compoundPaddingRight : (getPrefixTextView().getMeasuredWidth() - getPrefixTextView().getPaddingRight()) + compoundPaddingRight;
    }

    public final boolean g() {
        return this.e.getVisibility() == 0 && this.C1.getVisibility() == 0;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.f;
        if (editText == null) {
            return super.getBaseline();
        }
        return c() + getPaddingTop() + editText.getBaseline();
    }

    public bmk getBoxBackground() {
        int i = this.M;
        if (i == 1 || i == 2) {
            return this.G;
        }
        ea20.q();
        return null;
    }

    public int getBoxBackgroundColor() {
        return this.S;
    }

    public int getBoxBackgroundMode() {
        return this.M;
    }

    public int getBoxCollapsedPaddingTop() {
        return this.N;
    }

    public float getBoxCornerRadiusBottomEnd() {
        boolean zF = ga20.f(this);
        swv swvVar = this.J;
        RectF rectF = this.V;
        return zF ? swvVar.h.a(rectF) : swvVar.g.a(rectF);
    }

    public float getBoxCornerRadiusBottomStart() {
        boolean zF = ga20.f(this);
        swv swvVar = this.J;
        RectF rectF = this.V;
        return zF ? swvVar.g.a(rectF) : swvVar.h.a(rectF);
    }

    public float getBoxCornerRadiusTopEnd() {
        boolean zF = ga20.f(this);
        swv swvVar = this.J;
        RectF rectF = this.V;
        return zF ? swvVar.e.a(rectF) : swvVar.f.a(rectF);
    }

    public float getBoxCornerRadiusTopStart() {
        boolean zF = ga20.f(this);
        swv swvVar = this.J;
        RectF rectF = this.V;
        return zF ? swvVar.f.a(rectF) : swvVar.e.a(rectF);
    }

    public int getBoxStrokeColor() {
        return this.S1;
    }

    public ColorStateList getBoxStrokeErrorColor() {
        return this.T1;
    }

    public int getBoxStrokeWidth() {
        return this.P;
    }

    public int getBoxStrokeWidthFocused() {
        return this.Q;
    }

    public int getCounterMaxLength() {
        return this.n;
    }

    public CharSequence getCounterOverflowDescription() {
        AppCompatTextView appCompatTextView;
        if (this.m && this.o && (appCompatTextView = this.p) != null) {
            return appCompatTextView.getContentDescription();
        }
        return null;
    }

    public ColorStateList getCounterOverflowTextColor() {
        return this.z;
    }

    public ColorStateList getCounterTextColor() {
        return this.z;
    }

    public ColorStateList getDefaultHintTextColor() {
        return this.O1;
    }

    public EditText getEditText() {
        return this.f;
    }

    public CharSequence getEndIconContentDescription() {
        return this.C1.getContentDescription();
    }

    public Drawable getEndIconDrawable() {
        return this.C1.getDrawable();
    }

    public int getEndIconMode() {
        return this.A1;
    }

    public CheckableImageButton getEndIconView() {
        return this.C1;
    }

    public CharSequence getError() {
        ajg ajgVar = this.l;
        if (ajgVar.k) {
            return ajgVar.j;
        }
        return null;
    }

    public CharSequence getErrorContentDescription() {
        return this.l.m;
    }

    public int getErrorCurrentTextColors() {
        AppCompatTextView appCompatTextView = this.l.l;
        if (appCompatTextView != null) {
            return appCompatTextView.getCurrentTextColor();
        }
        return -1;
    }

    public Drawable getErrorIconDrawable() {
        return this.L1.getDrawable();
    }

    public final int getErrorTextCurrentColor() {
        AppCompatTextView appCompatTextView = this.l.l;
        if (appCompatTextView != null) {
            return appCompatTextView.getCurrentTextColor();
        }
        return -1;
    }

    public CharSequence getHelperText() {
        ajg ajgVar = this.l;
        if (ajgVar.q) {
            return ajgVar.p;
        }
        return null;
    }

    public int getHelperTextCurrentTextColor() {
        AppCompatTextView appCompatTextView = this.l.r;
        if (appCompatTextView != null) {
            return appCompatTextView.getCurrentTextColor();
        }
        return -1;
    }

    public CharSequence getHint() {
        if (this.D) {
            return this.E;
        }
        return null;
    }

    public final float getHintCollapsedTextHeight() {
        return this.a2.e();
    }

    public final int getHintCurrentCollapsedTextColor() {
        az4 az4Var = this.a2;
        return az4Var.f(az4Var.p);
    }

    public ColorStateList getHintTextColor() {
        return this.P1;
    }

    public int getMaxEms() {
        return this.i;
    }

    public int getMaxWidth() {
        return this.k;
    }

    public int getMinEms() {
        return this.h;
    }

    public int getMinWidth() {
        return this.j;
    }

    @Deprecated
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.C1.getContentDescription();
    }

    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.C1.getDrawable();
    }

    public CharSequence getPlaceholderText() {
        if (this.t) {
            return this.s;
        }
        return null;
    }

    public int getPlaceholderTextAppearance() {
        return this.w;
    }

    public ColorStateList getPlaceholderTextColor() {
        return this.v;
    }

    public CharSequence getPrefixText() {
        return this.c.d;
    }

    public ColorStateList getPrefixTextColor() {
        return this.c.c.getTextColors();
    }

    public TextView getPrefixTextView() {
        return this.c.c;
    }

    public CharSequence getStartIconContentDescription() {
        return this.c.e.getContentDescription();
    }

    public Drawable getStartIconDrawable() {
        return this.c.e.getDrawable();
    }

    public CharSequence getSuffixText() {
        return this.B;
    }

    public ColorStateList getSuffixTextColor() {
        return this.C.getTextColors();
    }

    public TextView getSuffixTextView() {
        return this.C;
    }

    public Typeface getTypeface() {
        return this.W;
    }

    public final void h() {
        int i = this.M;
        if (i == 0) {
            this.G = null;
            this.H = null;
            this.I = null;
        } else if (i == 1) {
            this.G = new bmk(this.J);
            this.H = new bmk();
            this.I = new bmk();
        } else {
            if (i != 2) {
                k530.l(d6e.q(new StringBuilder(), " is illegal; only @BoxBackgroundMode constants are supported.", this.M));
                return;
            }
            if (!this.D || (this.G instanceof mw7)) {
                this.G = new bmk(this.J);
            } else {
                this.G = new mw7(this.J);
            }
            this.H = null;
            this.I = null;
        }
        EditText editText = this.f;
        if (editText != null && this.G != null && editText.getBackground() == null && this.M != 0) {
            EditText editText2 = this.f;
            bmk bmkVar = this.G;
            WeakHashMap weakHashMap = tj20.a;
            editText2.setBackground(bmkVar);
        }
        y();
        if (this.M == 1) {
            if (getContext().getResources().getConfiguration().fontScale >= 2.0f) {
                this.N = getResources().getDimensionPixelSize(R.dimen.material_font_2_0_box_collapsed_padding_top);
            } else if (j740.J(getContext())) {
                this.N = getResources().getDimensionPixelSize(R.dimen.material_font_1_3_box_collapsed_padding_top);
            }
        }
        if (this.f != null && this.M == 1) {
            if (getContext().getResources().getConfiguration().fontScale >= 2.0f) {
                EditText editText3 = this.f;
                WeakHashMap weakHashMap2 = tj20.a;
                editText3.setPaddingRelative(editText3.getPaddingStart(), getResources().getDimensionPixelSize(R.dimen.material_filled_edittext_font_2_0_padding_top), this.f.getPaddingEnd(), getResources().getDimensionPixelSize(R.dimen.material_filled_edittext_font_2_0_padding_bottom));
            } else if (j740.J(getContext())) {
                EditText editText4 = this.f;
                WeakHashMap weakHashMap3 = tj20.a;
                editText4.setPaddingRelative(editText4.getPaddingStart(), getResources().getDimensionPixelSize(R.dimen.material_filled_edittext_font_1_3_padding_top), this.f.getPaddingEnd(), getResources().getDimensionPixelSize(R.dimen.material_filled_edittext_font_1_3_padding_bottom));
            }
        }
        if (this.M != 0) {
            s();
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0081  */
    public final void i() {
        float f;
        float f2;
        float f3;
        float f4;
        int i;
        float f5;
        int i2;
        if (d()) {
            int width = this.f.getWidth();
            int gravity = this.f.getGravity();
            az4 az4Var = this.a2;
            boolean zB = az4Var.b(az4Var.G);
            az4Var.I = zB;
            Rect rect = az4Var.i;
            if (gravity != 17 && (gravity & 7) != 1) {
                if ((gravity & 8388613) == 8388613 || (gravity & 5) == 5) {
                    if (zB) {
                        i2 = rect.left;
                        f3 = i2;
                    } else {
                        f = rect.right;
                        f2 = az4Var.j0;
                    }
                } else if (zB) {
                    f = rect.right;
                    f2 = az4Var.j0;
                } else {
                    i2 = rect.left;
                    f3 = i2;
                }
                RectF rectF = this.V;
                rectF.left = f3;
                float f6 = rect.top;
                rectF.top = f6;
                if (gravity != 17 || (gravity & 7) == 1) {
                    f4 = (width / 2.0f) + (az4Var.j0 / 2.0f);
                } else if ((gravity & 8388613) == 8388613 || (gravity & 5) == 5) {
                    if (zB) {
                        f5 = az4Var.j0;
                        f4 = f5 + f3;
                    } else {
                        i = rect.right;
                        f4 = i;
                    }
                } else if (zB) {
                    i = rect.right;
                    f4 = i;
                } else {
                    f5 = az4Var.j0;
                    f4 = f5 + f3;
                }
                rectF.right = f4;
                rectF.bottom = az4Var.e() + f6;
                float f7 = rectF.left;
                float f8 = this.L;
                rectF.left = f7 - f8;
                rectF.right += f8;
                rectF.offset(-getPaddingLeft(), ((-getPaddingTop()) - (rectF.height() / 2.0f)) + this.O);
                mw7 mw7Var = (mw7) this.G;
                mw7Var.getClass();
                mw7Var.s(rectF.left, rectF.top, rectF.right, rectF.bottom);
            }
            f = width / 2.0f;
            f2 = az4Var.j0 / 2.0f;
            f3 = f - f2;
            RectF rectF2 = this.V;
            rectF2.left = f3;
            float f9 = rect.top;
            rectF2.top = f9;
            if (gravity != 17) {
                f4 = (width / 2.0f) + (az4Var.j0 / 2.0f);
            } else {
                f4 = (width / 2.0f) + (az4Var.j0 / 2.0f);
            }
            rectF2.right = f4;
            rectF2.bottom = az4Var.e() + f9;
            float f10 = rectF2.left;
            float f11 = this.L;
            rectF2.left = f10 - f11;
            rectF2.right += f11;
            rectF2.offset(-getPaddingLeft(), ((-getPaddingTop()) - (rectF2.height() / 2.0f)) + this.O);
            mw7 mw7Var2 = (mw7) this.G;
            mw7Var2.getClass();
            mw7Var2.s(rectF2.left, rectF2.top, rectF2.right, rectF2.bottom);
        }
    }

    public final void l(AppCompatTextView appCompatTextView, int i) {
        try {
            appCompatTextView.setTextAppearance(i);
            if (appCompatTextView.getTextColors().getDefaultColor() != -65281) {
                return;
            }
        } catch (Exception unused) {
        }
        appCompatTextView.setTextAppearance(R.style.TextAppearance_AppCompat_Caption);
        appCompatTextView.setTextColor(getContext().getColor(R.color.design_error));
    }

    public final void m(int i) {
        boolean z = this.o;
        int i2 = this.n;
        if (i2 == -1) {
            this.p.setText(String.valueOf(i));
            this.p.setContentDescription(null);
            this.o = false;
        } else {
            this.o = i > i2;
            Context context = getContext();
            this.p.setContentDescription(context.getString(this.o ? R.string.character_counter_overflowed_content_description : R.string.character_counter_content_description, Integer.valueOf(i), Integer.valueOf(this.n)));
            if (z != this.o) {
                n();
            }
            String str = ma3.b;
            ma3 ma3Var = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1 ? ma3.e : ma3.d;
            AppCompatTextView appCompatTextView = this.p;
            String string = getContext().getString(R.string.character_counter_pattern, Integer.valueOf(i), Integer.valueOf(this.n));
            ma3Var.getClass();
            gj gjVar = zjy.a;
            appCompatTextView.setText(string != null ? ma3Var.c(string).toString() : null);
        }
        if (this.f == null || z == this.o) {
            return;
        }
        t(false, false);
        y();
        p();
    }

    public final void n() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        AppCompatTextView appCompatTextView = this.p;
        if (appCompatTextView != null) {
            l(appCompatTextView, this.o ? this.q : this.r);
            if (!this.o && (colorStateList2 = this.z) != null) {
                this.p.setTextColor(colorStateList2);
            }
            if (!this.o || (colorStateList = this.A) == null) {
                return;
            }
            this.p.setTextColor(colorStateList);
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005f  */
    /* JADX WARN: Code duplicated, block: B:23:0x0063  */
    /* JADX WARN: Code duplicated, block: B:25:0x0078  */
    public final boolean o() {
        boolean z;
        if (this.f == null) {
            return false;
        }
        boolean z2 = true;
        if (getStartIconDrawable() != null || (getPrefixText() != null && getPrefixTextView().getVisibility() == 0)) {
            k3x k3xVar = this.c;
            if (k3xVar.getMeasuredWidth() > 0) {
                int measuredWidth = k3xVar.getMeasuredWidth() - this.f.getPaddingLeft();
                if (this.i1 == null || this.y1 != measuredWidth) {
                    ColorDrawable colorDrawable = new ColorDrawable();
                    this.i1 = colorDrawable;
                    this.y1 = measuredWidth;
                    colorDrawable.setBounds(0, 0, measuredWidth, 1);
                }
                Drawable[] compoundDrawablesRelative = this.f.getCompoundDrawablesRelative();
                Drawable drawable = compoundDrawablesRelative[0];
                ColorDrawable colorDrawable2 = this.i1;
                if (drawable != colorDrawable2) {
                    this.f.setCompoundDrawablesRelative(colorDrawable2, compoundDrawablesRelative[1], compoundDrawablesRelative[2], compoundDrawablesRelative[3]);
                    z = true;
                } else {
                    z = false;
                }
            } else if (this.i1 != null) {
                Drawable[] compoundDrawablesRelative2 = this.f.getCompoundDrawablesRelative();
                this.f.setCompoundDrawablesRelative(null, compoundDrawablesRelative2[1], compoundDrawablesRelative2[2], compoundDrawablesRelative2[3]);
                this.i1 = null;
                z = true;
            } else {
                z = false;
            }
        } else if (this.i1 != null) {
            Drawable[] compoundDrawablesRelative3 = this.f.getCompoundDrawablesRelative();
            this.f.setCompoundDrawablesRelative(null, compoundDrawablesRelative3[1], compoundDrawablesRelative3[2], compoundDrawablesRelative3[3]);
            this.i1 = null;
            z = true;
        } else {
            z = false;
        }
        if ((this.L1.getVisibility() == 0 || ((this.A1 != 0 && g()) || this.B != null)) && this.d.getMeasuredWidth() > 0) {
            int measuredWidth2 = this.C.getMeasuredWidth() - this.f.getPaddingRight();
            CheckableImageButton endIconToUpdateDummyDrawable = getEndIconToUpdateDummyDrawable();
            if (endIconToUpdateDummyDrawable != null) {
                measuredWidth2 = ((ViewGroup.MarginLayoutParams) endIconToUpdateDummyDrawable.getLayoutParams()).getMarginStart() + endIconToUpdateDummyDrawable.getMeasuredWidth() + measuredWidth2;
            }
            Drawable[] compoundDrawablesRelative4 = this.f.getCompoundDrawablesRelative();
            ColorDrawable colorDrawable3 = this.G1;
            if (colorDrawable3 != null && this.H1 != measuredWidth2) {
                this.H1 = measuredWidth2;
                colorDrawable3.setBounds(0, 0, measuredWidth2, 1);
                this.f.setCompoundDrawablesRelative(compoundDrawablesRelative4[0], compoundDrawablesRelative4[1], this.G1, compoundDrawablesRelative4[3]);
                return true;
            }
            if (colorDrawable3 == null) {
                ColorDrawable colorDrawable4 = new ColorDrawable();
                this.G1 = colorDrawable4;
                this.H1 = measuredWidth2;
                colorDrawable4.setBounds(0, 0, measuredWidth2, 1);
            }
            Drawable drawable2 = compoundDrawablesRelative4[2];
            ColorDrawable colorDrawable5 = this.G1;
            if (drawable2 != colorDrawable5) {
                this.I1 = drawable2;
                this.f.setCompoundDrawablesRelative(compoundDrawablesRelative4[0], compoundDrawablesRelative4[1], colorDrawable5, compoundDrawablesRelative4[3]);
                return true;
            }
        } else if (this.G1 != null) {
            Drawable[] compoundDrawablesRelative5 = this.f.getCompoundDrawablesRelative();
            if (compoundDrawablesRelative5[2] == this.G1) {
                this.f.setCompoundDrawablesRelative(compoundDrawablesRelative5[0], compoundDrawablesRelative5[1], this.I1, compoundDrawablesRelative5[3]);
            } else {
                z2 = z;
            }
            this.G1 = null;
            return z2;
        }
        return z;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.a2.h(configuration);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int iF;
        super.onLayout(z, i, i2, i3, i4);
        EditText editText = this.f;
        if (editText != null) {
            Rect rect = this.T;
            m49.a(this, editText, rect);
            bmk bmkVar = this.H;
            if (bmkVar != null) {
                int i5 = rect.bottom;
                bmkVar.setBounds(rect.left, i5 - this.P, rect.right, i5);
            }
            bmk bmkVar2 = this.I;
            if (bmkVar2 != null) {
                int i6 = rect.bottom;
                bmkVar2.setBounds(rect.left, i6 - this.Q, rect.right, i6);
            }
            if (this.D) {
                float textSize = this.f.getTextSize();
                az4 az4Var = this.a2;
                if (az4Var.m != textSize) {
                    az4Var.m = textSize;
                    az4Var.j(false);
                }
                int gravity = this.f.getGravity();
                az4Var.m((gravity & (-113)) | 48);
                if (az4Var.k != gravity) {
                    az4Var.k = gravity;
                    az4Var.j(false);
                }
                if (this.f == null) {
                    ea20.q();
                    return;
                }
                boolean zF = ga20.f(this);
                int i7 = rect.bottom;
                Rect rect2 = this.U;
                rect2.bottom = i7;
                int i8 = this.M;
                int i9 = rect.left;
                if (i8 == 1) {
                    rect2.left = e(i9, zF);
                    rect2.top = rect.top + this.N;
                    iF = f(rect.right, zF);
                    rect2.right = iF;
                } else if (i8 != 2) {
                    rect2.left = e(i9, zF);
                    rect2.top = getPaddingTop();
                    iF = f(rect.right, zF);
                    rect2.right = iF;
                } else {
                    rect2.left = this.f.getPaddingLeft() + i9;
                    rect2.top = rect.top - c();
                    iF = rect.right - this.f.getPaddingRight();
                    rect2.right = iF;
                }
                int i10 = rect2.left;
                int i11 = rect2.top;
                int i12 = rect2.bottom;
                Rect rect3 = az4Var.i;
                if (rect3.left != i10 || rect3.top != i11 || rect3.right != iF || rect3.bottom != i12) {
                    rect3.set(i10, i11, iF, i12);
                    az4Var.S = true;
                    az4Var.i();
                }
                if (this.f == null) {
                    ea20.q();
                    return;
                }
                TextPaint textPaint = az4Var.U;
                textPaint.setTextSize(az4Var.m);
                textPaint.setTypeface(az4Var.A);
                textPaint.setLetterSpacing(az4Var.g0);
                float f = -textPaint.ascent();
                rect2.left = this.f.getCompoundPaddingLeft() + rect.left;
                rect2.top = (this.M != 1 || this.f.getMinLines() > 1) ? rect.top + this.f.getCompoundPaddingTop() : (int) (rect.centerY() - (f / 2.0f));
                rect2.right = rect.right - this.f.getCompoundPaddingRight();
                int compoundPaddingBottom = (this.M != 1 || this.f.getMinLines() > 1) ? rect.bottom - this.f.getCompoundPaddingBottom() : (int) (rect2.top + f);
                rect2.bottom = compoundPaddingBottom;
                int i13 = rect2.left;
                int i14 = rect2.top;
                int i15 = rect2.right;
                Rect rect4 = az4Var.h;
                if (rect4.left != i13 || rect4.top != i14 || rect4.right != i15 || rect4.bottom != compoundPaddingBottom) {
                    rect4.set(i13, i14, i15, compoundPaddingBottom);
                    az4Var.S = true;
                    az4Var.i();
                }
                az4Var.j(false);
                if (!d() || this.Z1) {
                    return;
                }
                i();
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        EditText editText;
        int iMax;
        super.onMeasure(i, i2);
        byte b = 1;
        boolean z = false;
        if (this.f != null && this.f.getMeasuredHeight() < (iMax = Math.max(this.d.getMeasuredHeight(), this.c.getMeasuredHeight()))) {
            this.f.setMinimumHeight(iMax);
            z = true;
        }
        boolean zO = o();
        if (z || zO) {
            this.f.post(new hmy(this, b));
        }
        if (this.u != null && (editText = this.f) != null) {
            this.u.setGravity(editText.getGravity());
            this.u.setPadding(this.f.getCompoundPaddingLeft(), this.f.getCompoundPaddingTop(), this.f.getCompoundPaddingRight(), this.f.getCompoundPaddingBottom());
        }
        w();
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.b);
        setError(savedState.d);
        if (savedState.e) {
            this.C1.post(new hmy(this, (byte) 0));
        }
        setHint(savedState.f);
        setHelperText(savedState.g);
        setPlaceholderText(savedState.h);
        requestLayout();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        boolean z = false;
        boolean z2 = i == 1;
        boolean z3 = this.K;
        if (z2 != z3) {
            if (z2 && !z3) {
                z = true;
            }
            tn6 tn6Var = this.J.e;
            RectF rectF = this.V;
            float fA = tn6Var.a(rectF);
            float fA2 = this.J.f.a(rectF);
            float fA3 = this.J.h.a(rectF);
            float fA4 = this.J.g.a(rectF);
            float f = z ? fA : fA2;
            if (z) {
                fA = fA2;
            }
            float f2 = z ? fA3 : fA4;
            if (z) {
                fA3 = fA4;
            }
            boolean zF = ga20.f(this);
            this.K = zF;
            float f3 = zF ? fA : f;
            if (!zF) {
                f = fA;
            }
            float f4 = zF ? fA3 : f2;
            if (!zF) {
                f2 = fA3;
            }
            bmk bmkVar = this.G;
            if (bmkVar != null && bmkVar.h() == f3) {
                bmk bmkVar2 = this.G;
                if (bmkVar2.b.a.f.a(bmkVar2.g()) == f) {
                    bmk bmkVar3 = this.G;
                    if (bmkVar3.b.a.h.a(bmkVar3.g()) == f4) {
                        bmk bmkVar4 = this.G;
                        if (bmkVar4.b.a.g.a(bmkVar4.g()) == f2) {
                            return;
                        }
                    }
                }
            }
            q6s q6sVarG = this.J.g();
            q6sVarG.e = new v0(f3);
            q6sVarG.f = new v0(f);
            q6sVarG.h = new v0(f4);
            q6sVarG.g = new v0(f2);
            this.J = q6sVarG.a();
            b();
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        if (this.l.e()) {
            savedState.d = getError();
        }
        savedState.e = this.A1 != 0 && this.C1.e;
        savedState.f = getHint();
        savedState.g = getHelperText();
        savedState.h = getPlaceholderText();
        return savedState;
    }

    public final void p() {
        Drawable background;
        AppCompatTextView appCompatTextView;
        EditText editText = this.f;
        if (editText == null || this.M != 0 || (background = editText.getBackground()) == null) {
            return;
        }
        int[] iArr = ps9.a;
        Drawable drawableMutate = background.mutate();
        ajg ajgVar = this.l;
        if (ajgVar.e()) {
            AppCompatTextView appCompatTextView2 = ajgVar.l;
            drawableMutate.setColorFilter(ll1.c(appCompatTextView2 != null ? appCompatTextView2.getCurrentTextColor() : -1, PorterDuff.Mode.SRC_IN));
        } else if (this.o && (appCompatTextView = this.p) != null) {
            drawableMutate.setColorFilter(ll1.c(appCompatTextView.getCurrentTextColor(), PorterDuff.Mode.SRC_IN));
        } else {
            drawableMutate.clearColorFilter();
            this.f.refreshDrawableState();
        }
    }

    public final void q() {
        int visibility = this.C1.getVisibility();
        CheckableImageButton checkableImageButton = this.L1;
        this.e.setVisibility((visibility != 0 || checkableImageButton.getVisibility() == 0) ? 8 : 0);
        this.d.setVisibility(g() || checkableImageButton.getVisibility() == 0 || ((this.B == null || this.Z1) ? '\b' : (char) 0) == 0 ? 0 : 8);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0015  */
    public final void r() {
        boolean z;
        if (getErrorIconDrawable() != null) {
            ajg ajgVar = this.l;
            if (ajgVar.k && ajgVar.e()) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        this.L1.setVisibility(z ? 0 : 8);
        q();
        w();
        if (this.A1 != 0) {
            return;
        }
        o();
    }

    public final void s() {
        if (this.M != 1) {
            FrameLayout frameLayout = this.b;
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) frameLayout.getLayoutParams();
            int iC = c();
            if (iC != layoutParams.topMargin) {
                layoutParams.topMargin = iC;
                frameLayout.requestLayout();
            }
        }
    }

    public void setBoxBackgroundColor(int i) {
        if (this.S != i) {
            this.S = i;
            this.U1 = i;
            this.W1 = i;
            this.X1 = i;
            b();
        }
    }

    public void setBoxBackgroundColorResource(int i) {
        setBoxBackgroundColor(getContext().getColor(i));
    }

    public void setBoxBackgroundColorStateList(ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.U1 = defaultColor;
        this.S = defaultColor;
        this.V1 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.W1 = colorStateList.getColorForState(new int[]{android.R.attr.state_focused, android.R.attr.state_enabled}, -1);
        this.X1 = colorStateList.getColorForState(new int[]{android.R.attr.state_hovered, android.R.attr.state_enabled}, -1);
        b();
    }

    public void setBoxBackgroundMode(int i) {
        if (i == this.M) {
            return;
        }
        this.M = i;
        if (this.f != null) {
            h();
        }
    }

    public void setBoxCollapsedPaddingTop(int i) {
        this.N = i;
    }

    public void setBoxStrokeColor(int i) {
        if (this.S1 != i) {
            this.S1 = i;
            y();
        }
    }

    public void setBoxStrokeColorStateList(ColorStateList colorStateList) {
        if (colorStateList.isStateful()) {
            this.Q1 = colorStateList.getDefaultColor();
            this.Y1 = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.R1 = colorStateList.getColorForState(new int[]{android.R.attr.state_hovered, android.R.attr.state_enabled}, -1);
            this.S1 = colorStateList.getColorForState(new int[]{android.R.attr.state_focused, android.R.attr.state_enabled}, -1);
        } else if (this.S1 != colorStateList.getDefaultColor()) {
            this.S1 = colorStateList.getDefaultColor();
        }
        y();
    }

    public void setBoxStrokeErrorColor(ColorStateList colorStateList) {
        if (this.T1 != colorStateList) {
            this.T1 = colorStateList;
            y();
        }
    }

    public void setBoxStrokeWidth(int i) {
        this.P = i;
        y();
    }

    public void setBoxStrokeWidthFocused(int i) {
        this.Q = i;
        y();
    }

    public void setBoxStrokeWidthFocusedResource(int i) {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i));
    }

    public void setBoxStrokeWidthResource(int i) {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i));
    }

    public void setCounterEnabled(boolean z) {
        if (this.m != z) {
            ajg ajgVar = this.l;
            if (z) {
                AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
                this.p = appCompatTextView;
                appCompatTextView.setId(R.id.textinput_counter);
                Typeface typeface = this.W;
                if (typeface != null) {
                    this.p.setTypeface(typeface);
                }
                this.p.setMaxLines(1);
                ajgVar.a(this.p, 2);
                ((ViewGroup.MarginLayoutParams) this.p.getLayoutParams()).setMarginStart(getResources().getDimensionPixelOffset(R.dimen.mtrl_textinput_counter_margin_start));
                n();
                if (this.p != null) {
                    EditText editText = this.f;
                    m(editText == null ? 0 : editText.getText().length());
                }
            } else {
                ajgVar.h(this.p, 2);
                this.p = null;
            }
            this.m = z;
        }
    }

    public void setCounterMaxLength(int i) {
        if (this.n != i) {
            if (i > 0) {
                this.n = i;
            } else {
                this.n = -1;
            }
            if (!this.m || this.p == null) {
                return;
            }
            EditText editText = this.f;
            m(editText == null ? 0 : editText.getText().length());
        }
    }

    public void setCounterOverflowTextAppearance(int i) {
        if (this.q != i) {
            this.q = i;
            n();
        }
    }

    public void setCounterOverflowTextColor(ColorStateList colorStateList) {
        if (this.A != colorStateList) {
            this.A = colorStateList;
            n();
        }
    }

    public void setCounterTextAppearance(int i) {
        if (this.r != i) {
            this.r = i;
            n();
        }
    }

    public void setCounterTextColor(ColorStateList colorStateList) {
        if (this.z != colorStateList) {
            this.z = colorStateList;
            n();
        }
    }

    public void setDefaultHintTextColor(ColorStateList colorStateList) {
        this.O1 = colorStateList;
        this.P1 = colorStateList;
        if (this.f != null) {
            t(false, false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        j(this, z);
        super.setEnabled(z);
    }

    public void setEndIconActivated(boolean z) {
        this.C1.setActivated(z);
    }

    public void setEndIconCheckable(boolean z) {
        this.C1.setCheckable(z);
    }

    public void setEndIconContentDescription(int i) {
        setEndIconContentDescription(i != 0 ? getResources().getText(i) : null);
    }

    public void setEndIconDrawable(Drawable drawable) {
        CheckableImageButton checkableImageButton = this.C1;
        checkableImageButton.setImageDrawable(drawable);
        if (drawable != null) {
            wq60.p(this, checkableImageButton, this.E1, this.F1);
            wq60.N(this, checkableImageButton, this.E1);
        }
    }

    public void setEndIconMode(int i) {
        int i2 = this.A1;
        if (i2 == i) {
            return;
        }
        this.A1 = i;
        Iterator it = this.D1.iterator();
        while (true) {
            boolean z = false;
            if (!it.hasNext()) {
                setEndIconVisible(i != 0);
                if (!getEndIconDelegate().b(this.M)) {
                    ziq.e(this.M, i, " is not supported by the end icon mode ", "The current box background mode ");
                    return;
                } else {
                    getEndIconDelegate().a();
                    wq60.p(this, this.C1, this.E1, this.F1);
                    return;
                }
            }
            ap4 ap4Var = (ap4) it.next();
            byte b = 3;
            switch (ap4Var.a) {
                case 0:
                    dp4 dp4Var = (dp4) ap4Var.b;
                    CheckableImageButton checkableImageButton = dp4Var.c;
                    yo4 yo4Var = dp4Var.f;
                    EditText editText = getEditText();
                    if (editText != null && i2 == 2) {
                        editText.post(new a6e(ap4Var, editText, z, b));
                        if (editText.getOnFocusChangeListener() == yo4Var) {
                            editText.setOnFocusChangeListener(null);
                        }
                        if (checkableImageButton.getOnFocusChangeListener() == yo4Var) {
                            checkableImageButton.setOnFocusChangeListener(null);
                        }
                    }
                    break;
                case 1:
                    mu9 mu9Var = (mu9) ap4Var.b;
                    AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) getEditText();
                    if (autoCompleteTextView != null && i2 == 3) {
                        autoCompleteTextView.post(new b6e(ap4Var, autoCompleteTextView, z, (byte) 5));
                        if (autoCompleteTextView.getOnFocusChangeListener() == mu9Var.f) {
                            autoCompleteTextView.setOnFocusChangeListener(null);
                        }
                        autoCompleteTextView.setOnTouchListener(null);
                        autoCompleteTextView.setOnDismissListener(null);
                    }
                    if (i2 == 3) {
                        removeOnAttachStateChangeListener(mu9Var.j);
                        AccessibilityManager accessibilityManager = mu9Var.q;
                        if (accessibilityManager != null) {
                            accessibilityManager.removeTouchExplorationStateChangeListener(new u7(mu9Var.k));
                        }
                    }
                    break;
                default:
                    EditText editText2 = getEditText();
                    if (editText2 != null && i2 == 1) {
                        editText2.setTransformationMethod(PasswordTransformationMethod.getInstance());
                        editText2.post(new a6e(ap4Var, editText2, z, (byte) 10));
                    }
                    break;
            }
        }
    }

    public void setEndIconOnClickListener(View.OnClickListener onClickListener) {
        View.OnLongClickListener onLongClickListener = this.J1;
        CheckableImageButton checkableImageButton = this.C1;
        checkableImageButton.setOnClickListener(onClickListener);
        k(checkableImageButton, onLongClickListener);
    }

    public void setEndIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.J1 = onLongClickListener;
        CheckableImageButton checkableImageButton = this.C1;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        k(checkableImageButton, onLongClickListener);
    }

    public void setEndIconTintList(ColorStateList colorStateList) {
        if (this.E1 != colorStateList) {
            this.E1 = colorStateList;
            wq60.p(this, this.C1, colorStateList, this.F1);
        }
    }

    public void setEndIconTintMode(PorterDuff.Mode mode) {
        if (this.F1 != mode) {
            this.F1 = mode;
            wq60.p(this, this.C1, this.E1, mode);
        }
    }

    public void setEndIconVisible(boolean z) {
        if (g() != z) {
            this.C1.setVisibility(z ? 0 : 8);
            q();
            w();
            o();
        }
    }

    public void setError(CharSequence charSequence) {
        ajg ajgVar = this.l;
        if (!ajgVar.k) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            } else {
                setErrorEnabled(true);
            }
        }
        if (TextUtils.isEmpty(charSequence)) {
            ajgVar.g();
            return;
        }
        ajgVar.c();
        ajgVar.j = charSequence;
        ajgVar.l.setText(charSequence);
        byte b = ajgVar.h;
        if (b != 1) {
            ajgVar.i = (byte) 1;
        }
        ajgVar.j(b, ajgVar.i, ajgVar.i(ajgVar.l, charSequence));
    }

    public void setErrorContentDescription(CharSequence charSequence) {
        ajg ajgVar = this.l;
        ajgVar.m = charSequence;
        AppCompatTextView appCompatTextView = ajgVar.l;
        if (appCompatTextView != null) {
            appCompatTextView.setContentDescription(charSequence);
        }
    }

    public void setErrorEnabled(boolean z) {
        ajg ajgVar = this.l;
        TextInputLayout textInputLayout = ajgVar.b;
        if (ajgVar.k == z) {
            return;
        }
        ajgVar.c();
        if (z) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(ajgVar.a);
            ajgVar.l = appCompatTextView;
            appCompatTextView.setId(R.id.textinput_error);
            ajgVar.l.setTextAlignment(5);
            Typeface typeface = ajgVar.u;
            if (typeface != null) {
                ajgVar.l.setTypeface(typeface);
            }
            int i = ajgVar.n;
            ajgVar.n = i;
            AppCompatTextView appCompatTextView2 = ajgVar.l;
            if (appCompatTextView2 != null) {
                ajgVar.b.l(appCompatTextView2, i);
            }
            ColorStateList colorStateList = ajgVar.o;
            ajgVar.o = colorStateList;
            AppCompatTextView appCompatTextView3 = ajgVar.l;
            if (appCompatTextView3 != null && colorStateList != null) {
                appCompatTextView3.setTextColor(colorStateList);
            }
            CharSequence charSequence = ajgVar.m;
            ajgVar.m = charSequence;
            AppCompatTextView appCompatTextView4 = ajgVar.l;
            if (appCompatTextView4 != null) {
                appCompatTextView4.setContentDescription(charSequence);
            }
            ajgVar.l.setVisibility(4);
            AppCompatTextView appCompatTextView5 = ajgVar.l;
            WeakHashMap weakHashMap = tj20.a;
            appCompatTextView5.setAccessibilityLiveRegion(1);
            ajgVar.a(ajgVar.l, 0);
        } else {
            ajgVar.g();
            ajgVar.h(ajgVar.l, 0);
            ajgVar.l = null;
            textInputLayout.p();
            textInputLayout.y();
        }
        ajgVar.k = z;
    }

    public void setErrorIconDrawable(int i) {
        setErrorIconDrawable(i != 0 ? cn1.Q(getContext(), i) : null);
        wq60.N(this, this.L1, this.M1);
    }

    public void setErrorIconOnClickListener(View.OnClickListener onClickListener) {
        View.OnLongClickListener onLongClickListener = this.K1;
        CheckableImageButton checkableImageButton = this.L1;
        checkableImageButton.setOnClickListener(onClickListener);
        k(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.K1 = onLongClickListener;
        CheckableImageButton checkableImageButton = this.L1;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        k(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconTintList(ColorStateList colorStateList) {
        if (this.M1 != colorStateList) {
            this.M1 = colorStateList;
            wq60.p(this, this.L1, colorStateList, this.N1);
        }
    }

    public void setErrorIconTintMode(PorterDuff.Mode mode) {
        if (this.N1 != mode) {
            this.N1 = mode;
            wq60.p(this, this.L1, this.M1, mode);
        }
    }

    public void setErrorTextAppearance(int i) {
        ajg ajgVar = this.l;
        ajgVar.n = i;
        AppCompatTextView appCompatTextView = ajgVar.l;
        if (appCompatTextView != null) {
            ajgVar.b.l(appCompatTextView, i);
        }
    }

    public void setErrorTextColor(ColorStateList colorStateList) {
        ajg ajgVar = this.l;
        ajgVar.o = colorStateList;
        AppCompatTextView appCompatTextView = ajgVar.l;
        if (appCompatTextView == null || colorStateList == null) {
            return;
        }
        appCompatTextView.setTextColor(colorStateList);
    }

    public void setExpandedHintEnabled(boolean z) {
        if (this.b2 != z) {
            this.b2 = z;
            t(false, false);
        }
    }

    public void setHelperText(CharSequence charSequence) {
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        ajg ajgVar = this.l;
        if (zIsEmpty) {
            if (ajgVar.q) {
                setHelperTextEnabled(false);
                return;
            }
            return;
        }
        if (!ajgVar.q) {
            setHelperTextEnabled(true);
        }
        ajgVar.c();
        ajgVar.p = charSequence;
        ajgVar.r.setText(charSequence);
        byte b = ajgVar.h;
        if (b != 2) {
            ajgVar.i = (byte) 2;
        }
        ajgVar.j(b, ajgVar.i, ajgVar.i(ajgVar.r, charSequence));
    }

    public void setHelperTextColor(ColorStateList colorStateList) {
        ajg ajgVar = this.l;
        ajgVar.t = colorStateList;
        AppCompatTextView appCompatTextView = ajgVar.r;
        if (appCompatTextView == null || colorStateList == null) {
            return;
        }
        appCompatTextView.setTextColor(colorStateList);
    }

    public void setHelperTextEnabled(boolean z) {
        ajg ajgVar = this.l;
        TextInputLayout textInputLayout = ajgVar.b;
        if (ajgVar.q == z) {
            return;
        }
        ajgVar.c();
        if (z) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(ajgVar.a);
            ajgVar.r = appCompatTextView;
            appCompatTextView.setId(R.id.textinput_helper_text);
            ajgVar.r.setTextAlignment(5);
            Typeface typeface = ajgVar.u;
            if (typeface != null) {
                ajgVar.r.setTypeface(typeface);
            }
            ajgVar.r.setVisibility(4);
            AppCompatTextView appCompatTextView2 = ajgVar.r;
            WeakHashMap weakHashMap = tj20.a;
            appCompatTextView2.setAccessibilityLiveRegion(1);
            int i = ajgVar.s;
            ajgVar.s = i;
            AppCompatTextView appCompatTextView3 = ajgVar.r;
            if (appCompatTextView3 != null) {
                appCompatTextView3.setTextAppearance(i);
            }
            ColorStateList colorStateList = ajgVar.t;
            ajgVar.t = colorStateList;
            AppCompatTextView appCompatTextView4 = ajgVar.r;
            if (appCompatTextView4 != null && colorStateList != null) {
                appCompatTextView4.setTextColor(colorStateList);
            }
            ajgVar.a(ajgVar.r, 1);
            ajgVar.r.setAccessibilityDelegate(new zig(ajgVar));
        } else {
            ajgVar.c();
            byte b = ajgVar.h;
            if (b == 2) {
                ajgVar.i = (byte) 0;
            }
            ajgVar.j(b, ajgVar.i, ajgVar.i(ajgVar.r, ""));
            ajgVar.h(ajgVar.r, 1);
            ajgVar.r = null;
            textInputLayout.p();
            textInputLayout.y();
        }
        ajgVar.q = z;
    }

    public void setHelperTextTextAppearance(int i) {
        ajg ajgVar = this.l;
        ajgVar.s = i;
        AppCompatTextView appCompatTextView = ajgVar.r;
        if (appCompatTextView != null) {
            appCompatTextView.setTextAppearance(i);
        }
    }

    public void setHint(int i) {
        setHint(i != 0 ? getResources().getText(i) : null);
    }

    public void setHintAnimationEnabled(boolean z) {
        this.c2 = z;
    }

    public void setHintEnabled(boolean z) {
        if (z != this.D) {
            this.D = z;
            if (z) {
                CharSequence hint = this.f.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.E)) {
                        setHint(hint);
                    }
                    this.f.setHint((CharSequence) null);
                }
                this.F = true;
            } else {
                this.F = false;
                if (!TextUtils.isEmpty(this.E) && TextUtils.isEmpty(this.f.getHint())) {
                    this.f.setHint(this.E);
                }
                setHintInternal(null);
            }
            if (this.f != null) {
                s();
            }
        }
    }

    public void setHintTextAppearance(int i) {
        az4 az4Var = this.a2;
        az4Var.k(i);
        this.P1 = az4Var.p;
        if (this.f != null) {
            t(false, false);
            s();
        }
    }

    public void setHintTextColor(ColorStateList colorStateList) {
        if (this.P1 != colorStateList) {
            if (this.O1 == null) {
                this.a2.l(colorStateList);
            }
            this.P1 = colorStateList;
            if (this.f != null) {
                t(false, false);
            }
        }
    }

    public void setMaxEms(int i) {
        this.i = i;
        EditText editText = this.f;
        if (editText == null || i == -1) {
            return;
        }
        editText.setMaxEms(i);
    }

    public void setMaxWidth(int i) {
        this.k = i;
        EditText editText = this.f;
        if (editText == null || i == -1) {
            return;
        }
        editText.setMaxWidth(i);
    }

    public void setMaxWidthResource(int i) {
        setMaxWidth(getContext().getResources().getDimensionPixelSize(i));
    }

    public void setMinEms(int i) {
        this.h = i;
        EditText editText = this.f;
        if (editText == null || i == -1) {
            return;
        }
        editText.setMinEms(i);
    }

    public void setMinWidth(int i) {
        this.j = i;
        EditText editText = this.f;
        if (editText == null || i == -1) {
            return;
        }
        editText.setMinWidth(i);
    }

    public void setMinWidthResource(int i) {
        setMinWidth(getContext().getResources().getDimensionPixelSize(i));
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(int i) {
        setPasswordVisibilityToggleContentDescription(i != 0 ? getResources().getText(i) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(int i) {
        setPasswordVisibilityToggleDrawable(i != 0 ? cn1.Q(getContext(), i) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z) {
        if (z && this.A1 != 1) {
            setEndIconMode(1);
        } else {
            if (z) {
                return;
            }
            setEndIconMode(0);
        }
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(ColorStateList colorStateList) {
        this.E1 = colorStateList;
        wq60.p(this, this.C1, colorStateList, this.F1);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(PorterDuff.Mode mode) {
        this.F1 = mode;
        wq60.p(this, this.C1, this.E1, mode);
    }

    public void setPlaceholderText(CharSequence charSequence) {
        if (this.u == null) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
            this.u = appCompatTextView;
            appCompatTextView.setId(R.id.textinput_placeholder);
            AppCompatTextView appCompatTextView2 = this.u;
            WeakHashMap weakHashMap = tj20.a;
            appCompatTextView2.setImportantForAccessibility(2);
            j9c j9cVar = new j9c();
            j9cVar.d = 87L;
            LinearInterpolator linearInterpolator = ve1.a;
            j9cVar.e = linearInterpolator;
            this.x = j9cVar;
            j9cVar.c = 67L;
            j9c j9cVar2 = new j9c();
            j9cVar2.d = 87L;
            j9cVar2.e = linearInterpolator;
            this.y = j9cVar2;
            setPlaceholderTextAppearance(this.w);
            setPlaceholderTextColor(this.v);
        }
        if (TextUtils.isEmpty(charSequence)) {
            setPlaceholderTextEnabled(false);
        } else {
            if (!this.t) {
                setPlaceholderTextEnabled(true);
            }
            this.s = charSequence;
        }
        EditText editText = this.f;
        u(editText != null ? editText.getText().length() : 0);
    }

    public void setPlaceholderTextAppearance(int i) {
        this.w = i;
        AppCompatTextView appCompatTextView = this.u;
        if (appCompatTextView != null) {
            appCompatTextView.setTextAppearance(i);
        }
    }

    public void setPlaceholderTextColor(ColorStateList colorStateList) {
        if (this.v != colorStateList) {
            this.v = colorStateList;
            AppCompatTextView appCompatTextView = this.u;
            if (appCompatTextView == null || colorStateList == null) {
                return;
            }
            appCompatTextView.setTextColor(colorStateList);
        }
    }

    public void setPrefixText(CharSequence charSequence) {
        k3x k3xVar = this.c;
        k3xVar.getClass();
        k3xVar.d = TextUtils.isEmpty(charSequence) ? null : charSequence;
        k3xVar.c.setText(charSequence);
        k3xVar.d();
    }

    public void setPrefixTextAppearance(int i) {
        this.c.c.setTextAppearance(i);
    }

    public void setPrefixTextColor(ColorStateList colorStateList) {
        this.c.c.setTextColor(colorStateList);
    }

    public void setStartIconCheckable(boolean z) {
        this.c.e.setCheckable(z);
    }

    public void setStartIconContentDescription(int i) {
        setStartIconContentDescription(i != 0 ? getResources().getText(i) : null);
    }

    public void setStartIconDrawable(int i) {
        setStartIconDrawable(i != 0 ? cn1.Q(getContext(), i) : null);
    }

    public void setStartIconOnClickListener(View.OnClickListener onClickListener) {
        k3x k3xVar = this.c;
        CheckableImageButton checkableImageButton = k3xVar.e;
        View.OnLongClickListener onLongClickListener = k3xVar.h;
        checkableImageButton.setOnClickListener(onClickListener);
        wq60.O(checkableImageButton, onLongClickListener);
    }

    public void setStartIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        k3x k3xVar = this.c;
        k3xVar.h = onLongClickListener;
        CheckableImageButton checkableImageButton = k3xVar.e;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        wq60.O(checkableImageButton, onLongClickListener);
    }

    public void setStartIconTintList(ColorStateList colorStateList) {
        k3x k3xVar = this.c;
        if (k3xVar.f != colorStateList) {
            k3xVar.f = colorStateList;
            wq60.p(k3xVar.b, k3xVar.e, colorStateList, k3xVar.g);
        }
    }

    public void setStartIconTintMode(PorterDuff.Mode mode) {
        k3x k3xVar = this.c;
        if (k3xVar.g != mode) {
            k3xVar.g = mode;
            wq60.p(k3xVar.b, k3xVar.e, k3xVar.f, mode);
        }
    }

    public void setStartIconVisible(boolean z) {
        this.c.b(z);
    }

    public void setSuffixText(CharSequence charSequence) {
        this.B = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.C.setText(charSequence);
        x();
    }

    public void setSuffixTextAppearance(int i) {
        this.C.setTextAppearance(i);
    }

    public void setSuffixTextColor(ColorStateList colorStateList) {
        this.C.setTextColor(colorStateList);
    }

    public void setTextInputAccessibilityDelegate(imy imyVar) {
        EditText editText = this.f;
        if (editText != null) {
            tj20.o(editText, imyVar);
        }
    }

    public void setTypeface(Typeface typeface) {
        if (typeface != this.W) {
            this.W = typeface;
            az4 az4Var = this.a2;
            boolean zN = az4Var.n(typeface);
            boolean zP = az4Var.p(typeface);
            if (zN || zP) {
                az4Var.j(false);
            }
            ajg ajgVar = this.l;
            if (typeface != ajgVar.u) {
                ajgVar.u = typeface;
                AppCompatTextView appCompatTextView = ajgVar.l;
                if (appCompatTextView != null) {
                    appCompatTextView.setTypeface(typeface);
                }
                AppCompatTextView appCompatTextView2 = ajgVar.r;
                if (appCompatTextView2 != null) {
                    appCompatTextView2.setTypeface(typeface);
                }
            }
            AppCompatTextView appCompatTextView3 = this.p;
            if (appCompatTextView3 != null) {
                appCompatTextView3.setTypeface(typeface);
            }
        }
    }

    public final void t(boolean z, boolean z2) {
        ColorStateList colorStateList;
        AppCompatTextView appCompatTextView;
        boolean zIsEnabled = isEnabled();
        EditText editText = this.f;
        boolean z3 = (editText == null || TextUtils.isEmpty(editText.getText())) ? false : true;
        EditText editText2 = this.f;
        boolean z4 = editText2 != null && editText2.hasFocus();
        ajg ajgVar = this.l;
        boolean zE = ajgVar.e();
        ColorStateList colorStateList2 = this.O1;
        az4 az4Var = this.a2;
        if (colorStateList2 != null) {
            az4Var.l(colorStateList2);
            ColorStateList colorStateList3 = this.O1;
            if (az4Var.o != colorStateList3) {
                az4Var.o = colorStateList3;
                az4Var.j(false);
            }
        }
        if (!zIsEnabled) {
            ColorStateList colorStateList4 = this.O1;
            int colorForState = this.Y1;
            if (colorStateList4 != null) {
                colorForState = colorStateList4.getColorForState(new int[]{-16842910}, colorForState);
            }
            az4Var.l(ColorStateList.valueOf(colorForState));
            ColorStateList colorStateListValueOf = ColorStateList.valueOf(colorForState);
            if (az4Var.o != colorStateListValueOf) {
                az4Var.o = colorStateListValueOf;
                az4Var.j(false);
            }
        } else if (zE) {
            AppCompatTextView appCompatTextView2 = ajgVar.l;
            az4Var.l(appCompatTextView2 != null ? appCompatTextView2.getTextColors() : null);
        } else if (this.o && (appCompatTextView = this.p) != null) {
            az4Var.l(appCompatTextView.getTextColors());
        } else if (z4 && (colorStateList = this.P1) != null) {
            az4Var.l(colorStateList);
        }
        k3x k3xVar = this.c;
        if (z3 || !this.b2 || (isEnabled() && z4)) {
            if (z2 || this.Z1) {
                ValueAnimator valueAnimator = this.d2;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    this.d2.cancel();
                }
                if (z && this.c2) {
                    a(1.0f);
                } else {
                    az4Var.q(1.0f);
                }
                this.Z1 = false;
                if (d()) {
                    i();
                }
                EditText editText3 = this.f;
                u(editText3 == null ? 0 : editText3.getText().length());
                k3xVar.i = false;
                k3xVar.d();
                x();
                return;
            }
            return;
        }
        if (z2 || !this.Z1) {
            ValueAnimator valueAnimator2 = this.d2;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.d2.cancel();
            }
            if (z && this.c2) {
                a(0.0f);
            } else {
                az4Var.q(0.0f);
            }
            if (d() && !((mw7) this.G).y.isEmpty() && d()) {
                ((mw7) this.G).s(0.0f, 0.0f, 0.0f, 0.0f);
            }
            this.Z1 = true;
            AppCompatTextView appCompatTextView3 = this.u;
            if (appCompatTextView3 != null && this.t) {
                appCompatTextView3.setText((CharSequence) null);
                xp00.a(this.y, this.b);
                this.u.setVisibility(4);
            }
            k3xVar.i = true;
            k3xVar.d();
            x();
        }
    }

    public final void u(int i) {
        FrameLayout frameLayout = this.b;
        if (i != 0 || this.Z1) {
            AppCompatTextView appCompatTextView = this.u;
            if (appCompatTextView == null || !this.t) {
                return;
            }
            appCompatTextView.setText((CharSequence) null);
            xp00.a(this.y, frameLayout);
            this.u.setVisibility(4);
            return;
        }
        if (this.u == null || !this.t || TextUtils.isEmpty(this.s)) {
            return;
        }
        this.u.setText(this.s);
        xp00.a(this.x, frameLayout);
        this.u.setVisibility(0);
        this.u.bringToFront();
        announceForAccessibility(this.s);
    }

    public final void v(boolean z, boolean z2) {
        int defaultColor = this.T1.getDefaultColor();
        int colorForState = this.T1.getColorForState(new int[]{android.R.attr.state_hovered, android.R.attr.state_enabled}, defaultColor);
        int colorForState2 = this.T1.getColorForState(new int[]{android.R.attr.state_activated, android.R.attr.state_enabled}, defaultColor);
        if (z) {
            this.R = colorForState2;
        } else if (z2) {
            this.R = colorForState;
        } else {
            this.R = defaultColor;
        }
    }

    public final void w() {
        int paddingEnd;
        if (this.f == null) {
            return;
        }
        if (g() || this.L1.getVisibility() == 0) {
            paddingEnd = 0;
        } else {
            EditText editText = this.f;
            WeakHashMap weakHashMap = tj20.a;
            paddingEnd = editText.getPaddingEnd();
        }
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.material_input_text_to_prefix_suffix_padding);
        int paddingTop = this.f.getPaddingTop();
        int paddingBottom = this.f.getPaddingBottom();
        WeakHashMap weakHashMap2 = tj20.a;
        this.C.setPaddingRelative(dimensionPixelSize, paddingTop, paddingEnd, paddingBottom);
    }

    public final void x() {
        AppCompatTextView appCompatTextView = this.C;
        int visibility = appCompatTextView.getVisibility();
        int i = (this.B == null || this.Z1) ? 8 : 0;
        if (visibility != i) {
            getEndIconDelegate().c(i == 0);
        }
        q();
        appCompatTextView.setVisibility(i);
        o();
    }

    public final void y() {
        AppCompatTextView appCompatTextView;
        int i;
        EditText editText;
        EditText editText2;
        if (this.G == null || this.M == 0) {
            return;
        }
        boolean z = false;
        boolean z2 = isFocused() || ((editText2 = this.f) != null && editText2.hasFocus());
        if (isHovered() || ((editText = this.f) != null && editText.isHovered())) {
            z = true;
        }
        boolean zIsEnabled = isEnabled();
        ajg ajgVar = this.l;
        if (!zIsEnabled) {
            this.R = this.Y1;
        } else if (ajgVar.e()) {
            if (this.T1 != null) {
                v(z2, z);
            } else {
                AppCompatTextView appCompatTextView2 = ajgVar.l;
                this.R = appCompatTextView2 != null ? appCompatTextView2.getCurrentTextColor() : -1;
            }
        } else if (!this.o || (appCompatTextView = this.p) == null) {
            if (z2) {
                this.R = this.S1;
            } else if (z) {
                this.R = this.R1;
            } else {
                this.R = this.Q1;
            }
        } else if (this.T1 != null) {
            v(z2, z);
        } else {
            this.R = appCompatTextView.getCurrentTextColor();
        }
        r();
        wq60.N(this, this.L1, this.M1);
        k3x k3xVar = this.c;
        wq60.N(k3xVar.b, k3xVar.e, k3xVar.f);
        ColorStateList colorStateList = this.E1;
        CheckableImageButton checkableImageButton = this.C1;
        wq60.N(this, checkableImageButton, colorStateList);
        kba endIconDelegate = getEndIconDelegate();
        endIconDelegate.getClass();
        if (endIconDelegate instanceof mu9) {
            if (!ajgVar.e() || getEndIconDrawable() == null) {
                wq60.p(this, checkableImageButton, this.E1, this.F1);
            } else {
                Drawable drawableMutate = getEndIconDrawable().mutate();
                AppCompatTextView appCompatTextView3 = ajgVar.l;
                drawableMutate.setTint(appCompatTextView3 != null ? appCompatTextView3.getCurrentTextColor() : -1);
                checkableImageButton.setImageDrawable(drawableMutate);
            }
        }
        if (this.M == 2) {
            int i2 = this.O;
            if (z2 && isEnabled()) {
                i = this.Q;
                this.O = i;
            } else {
                i = this.P;
                this.O = i;
            }
            if (i != i2 && d() && !this.Z1) {
                if (d()) {
                    ((mw7) this.G).s(0.0f, 0.0f, 0.0f, 0.0f);
                }
                i();
            }
        }
        if (this.M == 1) {
            if (!isEnabled()) {
                this.S = this.V1;
            } else if (z && !z2) {
                this.S = this.X1;
            } else if (z2) {
                this.S = this.W1;
            } else {
                this.S = this.U1;
            }
        }
        b();
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        public CharSequence d;
        public boolean e;
        public CharSequence f;
        public CharSequence g;
        public CharSequence h;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
            this.d = (CharSequence) creator.createFromParcel(parcel);
            this.e = parcel.readInt() == 1;
            this.f = (CharSequence) creator.createFromParcel(parcel);
            this.g = (CharSequence) creator.createFromParcel(parcel);
            this.h = (CharSequence) creator.createFromParcel(parcel);
        }

        public final String toString() {
            return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + ((Object) this.d) + " hint=" + ((Object) this.f) + " helperText=" + ((Object) this.g) + " placeholderText=" + ((Object) this.h) + "}";
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            TextUtils.writeToParcel(this.d, parcel, i);
            parcel.writeInt(this.e ? 1 : 0);
            TextUtils.writeToParcel(this.f, parcel, i);
            TextUtils.writeToParcel(this.g, parcel, i);
            TextUtils.writeToParcel(this.h, parcel, i);
        }

        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        public class a implements Parcelable.ClassLoaderCreator<SavedState> {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i) {
                return new SavedState[i];
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }
        }
    }

    public void setEndIconContentDescription(CharSequence charSequence) {
        if (getEndIconContentDescription() != charSequence) {
            this.C1.setContentDescription(charSequence);
        }
    }

    public void setHint(CharSequence charSequence) {
        if (this.D) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(2048);
        }
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(CharSequence charSequence) {
        this.C1.setContentDescription(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(Drawable drawable) {
        this.C1.setImageDrawable(drawable);
    }

    public void setStartIconContentDescription(CharSequence charSequence) {
        CheckableImageButton checkableImageButton = this.c.e;
        if (checkableImageButton.getContentDescription() != charSequence) {
            checkableImageButton.setContentDescription(charSequence);
        }
    }

    public void setStartIconDrawable(Drawable drawable) {
        this.c.a(drawable);
    }

    public void setEndIconDrawable(int i) {
        setEndIconDrawable(i != 0 ? cn1.Q(getContext(), i) : null);
    }

    public void setErrorIconDrawable(Drawable drawable) {
        CheckableImageButton checkableImageButton = this.L1;
        checkableImageButton.setImageDrawable(drawable);
        r();
        wq60.p(this, checkableImageButton, this.M1, this.N1);
    }

    public TextInputLayout(Context context) {
        this(context, null);
    }
}
