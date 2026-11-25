package com.google.android.material.chip;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatCheckBox;
import ch.qos.logback.classic.Level;
import defpackage.al4;
import defpackage.bl4;
import defpackage.cky;
import defpackage.cl4;
import defpackage.cn1;
import defpackage.fj4;
import defpackage.ga20;
import defpackage.gj;
import defpackage.hiy;
import defpackage.isg;
import defpackage.j740;
import defpackage.k530;
import defpackage.ma3;
import defpackage.mbg;
import defpackage.mlk;
import defpackage.sbl;
import defpackage.swv;
import defpackage.szr;
import defpackage.tj20;
import defpackage.uq50;
import defpackage.uvr;
import defpackage.uxv;
import defpackage.zjy;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Locale;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public class Chip extends AppCompatCheckBox implements uxv, Checkable {
    public static final Rect x = new Rect();
    public static final int[] y = {R.attr.state_selected};
    public static final int[] z = {R.attr.state_checkable};
    public cl4 f;
    public InsetDrawable g;
    public RippleDrawable h;
    public View.OnClickListener i;
    public CompoundButton.OnCheckedChangeListener j;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    public int p;
    public int q;
    public CharSequence r;
    public final bl4 s;
    public boolean t;
    public final Rect u;
    public final RectF v;
    public final al4 w;

    public Chip(Context context, AttributeSet attributeSet) {
        int resourceId;
        super(j740.f0(context, attributeSet, com.alltrails.alltrails.R.attr.chipStyle, com.alltrails.alltrails.R.style.Widget_MaterialComponents_Chip_Action), attributeSet, com.alltrails.alltrails.R.attr.chipStyle);
        this.u = new Rect();
        this.v = new RectF();
        this.w = new al4(this, (byte) 0);
        Context context2 = getContext();
        byte b = 1;
        if (attributeSet != null) {
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "background") != null) {
                Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableLeft") != null) {
                k530.o("Please set left drawable using R.attr#chipIcon.");
                throw null;
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableStart") != null) {
                k530.o("Please set start drawable using R.attr#chipIcon.");
                throw null;
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableEnd") != null) {
                k530.o("Please set end drawable using R.attr#closeIcon.");
                throw null;
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableRight") != null) {
                k530.o("Please set end drawable using R.attr#closeIcon.");
                throw null;
            }
            if (!attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/res/android", "singleLine", true) || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "lines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "minLines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "maxLines", 1) != 1) {
                k530.o("Chip does not support multi-line text");
                throw null;
            }
            if (attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "gravity", 8388627) != 8388627) {
                Log.w("Chip", "Chip text must be vertically center and start aligned");
            }
        }
        cl4 cl4Var = new cl4(context2, attributeSet);
        Context context3 = cl4Var.C1;
        int[] iArr = uvr.g;
        TypedArray typedArrayO = isg.O(context3, attributeSet, iArr, com.alltrails.alltrails.R.attr.chipStyle, com.alltrails.alltrails.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        cl4Var.c2 = typedArrayO.hasValue(37);
        Context context4 = cl4Var.C1;
        ColorStateList colorStateListA = j740.A(context4, typedArrayO, 24);
        if (cl4Var.y != colorStateListA) {
            cl4Var.y = colorStateListA;
            cl4Var.onStateChange(cl4Var.getState());
        }
        ColorStateList colorStateListA2 = j740.A(context4, typedArrayO, 11);
        if (cl4Var.z != colorStateListA2) {
            cl4Var.z = colorStateListA2;
            cl4Var.onStateChange(cl4Var.getState());
        }
        float dimension = typedArrayO.getDimension(19, 0.0f);
        if (cl4Var.A != dimension) {
            cl4Var.A = dimension;
            cl4Var.invalidateSelf();
            cl4Var.z();
        }
        if (typedArrayO.hasValue(12)) {
            cl4Var.F(typedArrayO.getDimension(12, 0.0f));
        }
        cl4Var.K(j740.A(context4, typedArrayO, 22));
        cl4Var.L(typedArrayO.getDimension(23, 0.0f));
        cl4Var.U(j740.A(context4, typedArrayO, 36));
        String text = typedArrayO.getText(5);
        text = text == null ? "" : text;
        boolean zEquals = TextUtils.equals(cl4Var.F, text);
        cky ckyVar = cl4Var.I1;
        if (!zEquals) {
            cl4Var.F = text;
            ckyVar.d = true;
            cl4Var.invalidateSelf();
            cl4Var.z();
        }
        hiy hiyVar = (!typedArrayO.hasValue(0) || (resourceId = typedArrayO.getResourceId(0, 0)) == 0) ? null : new hiy(context4, resourceId);
        hiyVar.k = typedArrayO.getDimension(1, hiyVar.k);
        ckyVar.d(hiyVar, context4);
        int i = typedArrayO.getInt(3, 0);
        byte b2 = 2;
        if (i == 1) {
            cl4Var.Z1 = TextUtils.TruncateAt.START;
        } else if (i == 2) {
            cl4Var.Z1 = TextUtils.TruncateAt.MIDDLE;
        } else if (i == 3) {
            cl4Var.Z1 = TextUtils.TruncateAt.END;
        }
        cl4Var.J(typedArrayO.getBoolean(18, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") == null) {
            cl4Var.J(typedArrayO.getBoolean(15, false));
        }
        cl4Var.G(j740.C(context4, typedArrayO, 14));
        if (typedArrayO.hasValue(17)) {
            cl4Var.I(j740.A(context4, typedArrayO, 17));
        }
        cl4Var.H(typedArrayO.getDimension(16, -1.0f));
        cl4Var.R(typedArrayO.getBoolean(31, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") == null) {
            cl4Var.R(typedArrayO.getBoolean(26, false));
        }
        cl4Var.M(j740.C(context4, typedArrayO, 25));
        cl4Var.Q(j740.A(context4, typedArrayO, 30));
        cl4Var.O(typedArrayO.getDimension(28, 0.0f));
        cl4Var.B(typedArrayO.getBoolean(6, false));
        cl4Var.E(typedArrayO.getBoolean(10, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") == null) {
            cl4Var.E(typedArrayO.getBoolean(8, false));
        }
        cl4Var.C(j740.C(context4, typedArrayO, 7));
        if (typedArrayO.hasValue(9)) {
            cl4Var.D(j740.A(context4, typedArrayO, 9));
        }
        cl4Var.V = sbl.a(context4, typedArrayO, 39);
        cl4Var.W = sbl.a(context4, typedArrayO, 33);
        float dimension2 = typedArrayO.getDimension(21, 0.0f);
        if (cl4Var.X != dimension2) {
            cl4Var.X = dimension2;
            cl4Var.invalidateSelf();
            cl4Var.z();
        }
        cl4Var.T(typedArrayO.getDimension(35, 0.0f));
        cl4Var.S(typedArrayO.getDimension(34, 0.0f));
        float dimension3 = typedArrayO.getDimension(41, 0.0f);
        if (cl4Var.i1 != dimension3) {
            cl4Var.i1 = dimension3;
            cl4Var.invalidateSelf();
            cl4Var.z();
        }
        float dimension4 = typedArrayO.getDimension(40, 0.0f);
        if (cl4Var.y1 != dimension4) {
            cl4Var.y1 = dimension4;
            cl4Var.invalidateSelf();
            cl4Var.z();
        }
        cl4Var.P(typedArrayO.getDimension(29, 0.0f));
        cl4Var.N(typedArrayO.getDimension(27, 0.0f));
        float dimension5 = typedArrayO.getDimension(13, 0.0f);
        if (cl4Var.B1 != dimension5) {
            cl4Var.B1 = dimension5;
            cl4Var.invalidateSelf();
            cl4Var.z();
        }
        cl4Var.b2 = typedArrayO.getDimensionPixelSize(4, Integer.MAX_VALUE);
        typedArrayO.recycle();
        isg.s(context2, attributeSet, com.alltrails.alltrails.R.attr.chipStyle, com.alltrails.alltrails.R.style.Widget_MaterialComponents_Chip_Action);
        isg.t(context2, attributeSet, iArr, com.alltrails.alltrails.R.attr.chipStyle, com.alltrails.alltrails.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, com.alltrails.alltrails.R.attr.chipStyle, com.alltrails.alltrails.R.style.Widget_MaterialComponents_Chip_Action);
        this.o = typedArrayObtainStyledAttributes.getBoolean(32, false);
        this.q = (int) Math.ceil(typedArrayObtainStyledAttributes.getDimension(20, (float) Math.ceil(ga20.d(48, getContext()))));
        typedArrayObtainStyledAttributes.recycle();
        setChipDrawable(cl4Var);
        WeakHashMap weakHashMap = tj20.a;
        cl4Var.l(getElevation());
        isg.s(context2, attributeSet, com.alltrails.alltrails.R.attr.chipStyle, com.alltrails.alltrails.R.style.Widget_MaterialComponents_Chip_Action);
        isg.t(context2, attributeSet, iArr, com.alltrails.alltrails.R.attr.chipStyle, com.alltrails.alltrails.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        TypedArray typedArrayObtainStyledAttributes2 = context2.obtainStyledAttributes(attributeSet, iArr, com.alltrails.alltrails.R.attr.chipStyle, com.alltrails.alltrails.R.style.Widget_MaterialComponents_Chip_Action);
        boolean zHasValue = typedArrayObtainStyledAttributes2.hasValue(37);
        typedArrayObtainStyledAttributes2.recycle();
        this.s = new bl4(this, this);
        d();
        if (!zHasValue) {
            setOutlineProvider(new mbg(this, b2));
        }
        setChecked(this.k);
        setText(cl4Var.F);
        setEllipsize(cl4Var.Z1);
        g();
        if (!this.f.a2) {
            setLines(1);
            setHorizontallyScrolling(true);
        }
        setGravity(8388627);
        f();
        if (this.o) {
            setMinHeight(this.q);
        }
        this.p = getLayoutDirection();
        super.setOnCheckedChangeListener(new fj4(this, b));
    }

    private RectF getCloseIconTouchBounds() {
        RectF rectF = this.v;
        rectF.setEmpty();
        if (c() && this.i != null) {
            cl4 cl4Var = this.f;
            Rect bounds = cl4Var.getBounds();
            rectF.setEmpty();
            if (cl4Var.X()) {
                float f = cl4Var.B1 + cl4Var.A1 + cl4Var.P + cl4Var.z1 + cl4Var.y1;
                if (cl4Var.getLayoutDirection() == 0) {
                    float f2 = bounds.right;
                    rectF.right = f2;
                    rectF.left = f2 - f;
                } else {
                    float f3 = bounds.left;
                    rectF.left = f3;
                    rectF.right = f3 + f;
                }
                rectF.top = bounds.top;
                rectF.bottom = bounds.bottom;
            }
        }
        return rectF;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Rect getCloseIconTouchBoundsInt() {
        RectF closeIconTouchBounds = getCloseIconTouchBounds();
        int i = (int) closeIconTouchBounds.left;
        int i2 = (int) closeIconTouchBounds.top;
        int i3 = (int) closeIconTouchBounds.right;
        int i4 = (int) closeIconTouchBounds.bottom;
        Rect rect = this.u;
        rect.set(i, i2, i3, i4);
        return rect;
    }

    private hiy getTextAppearance() {
        cl4 cl4Var = this.f;
        if (cl4Var != null) {
            return cl4Var.I1.f;
        }
        return null;
    }

    private void setCloseIconHovered(boolean z2) {
        if (this.m != z2) {
            this.m = z2;
            refreshDrawableState();
        }
    }

    private void setCloseIconPressed(boolean z2) {
        if (this.l != z2) {
            this.l = z2;
            refreshDrawableState();
        }
    }

    public final void b(int i) {
        this.q = i;
        if (!this.o) {
            InsetDrawable insetDrawable = this.g;
            if (insetDrawable == null) {
                e();
                return;
            } else {
                if (insetDrawable != null) {
                    this.g = null;
                    setMinWidth(0);
                    setMinHeight((int) getChipMinHeight());
                    e();
                    return;
                }
                return;
            }
        }
        int iMax = Math.max(0, i - ((int) this.f.A));
        int iMax2 = Math.max(0, i - this.f.getIntrinsicWidth());
        if (iMax2 <= 0 && iMax <= 0) {
            InsetDrawable insetDrawable2 = this.g;
            if (insetDrawable2 == null) {
                e();
                return;
            } else {
                if (insetDrawable2 != null) {
                    this.g = null;
                    setMinWidth(0);
                    setMinHeight((int) getChipMinHeight());
                    e();
                    return;
                }
                return;
            }
        }
        int i2 = iMax2 > 0 ? iMax2 / 2 : 0;
        int i3 = iMax > 0 ? iMax / 2 : 0;
        if (this.g != null) {
            Rect rect = new Rect();
            this.g.getPadding(rect);
            if (rect.top == i3 && rect.bottom == i3 && rect.left == i2 && rect.right == i2) {
                e();
                return;
            }
        }
        if (getMinHeight() != i) {
            setMinHeight(i);
        }
        if (getMinWidth() != i) {
            setMinWidth(i);
        }
        this.g = new InsetDrawable((Drawable) this.f, i2, i3, i2, i3);
        e();
    }

    public final boolean c() {
        cl4 cl4Var = this.f;
        if (cl4Var == null) {
            return false;
        }
        Drawable drawable = cl4Var.M;
        if (drawable == null) {
            drawable = null;
        }
        return drawable != null;
    }

    public final void d() {
        cl4 cl4Var;
        if (!c() || (cl4Var = this.f) == null || !cl4Var.L || this.i == null) {
            tj20.o(this, null);
            this.t = false;
        } else {
            tj20.o(this, this.s);
            this.t = true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x006b  */
    /* JADX WARN: Code duplicated, block: B:37:0x0072 A[RETURN] */
    @Override // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        int i;
        if (!this.t) {
            return super.dispatchHoverEvent(motionEvent);
        }
        bl4 bl4Var = this.s;
        AccessibilityManager accessibilityManager = bl4Var.i;
        int i2 = 0;
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            int action = motionEvent.getAction();
            if (action == 7 || action == 9) {
                float x2 = motionEvent.getX();
                float y2 = motionEvent.getY();
                Chip chip = bl4Var.o;
                if (chip.c() && chip.getCloseIconTouchBounds().contains(x2, y2)) {
                    i2 = 1;
                }
                int i3 = bl4Var.n;
                if (i3 != i2) {
                    bl4Var.n = i2;
                    bl4Var.q(i2, 128);
                    bl4Var.q(i3, 256);
                    return true;
                }
            } else if (action == 10 && (i = bl4Var.n) != Integer.MIN_VALUE) {
                if (i != Integer.MIN_VALUE) {
                    bl4Var.n = Level.ALL_INT;
                    bl4Var.q(Level.ALL_INT, 128);
                    bl4Var.q(i, 256);
                    return true;
                }
            } else if (super.dispatchHoverEvent(motionEvent)) {
                return false;
            }
        } else if (super.dispatchHoverEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0058  */
    /* JADX WARN: Code duplicated, block: B:37:0x0068  */
    /* JADX WARN: Code duplicated, block: B:39:0x006c  */
    /* JADX WARN: Code duplicated, block: B:40:0x0070 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x0072  */
    /* JADX WARN: Code duplicated, block: B:43:0x0079  */
    /* JADX WARN: Code duplicated, block: B:46:0x0080  */
    @Override // android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int i;
        Chip chip;
        View.OnClickListener onClickListener;
        if (!this.t) {
            return super.dispatchKeyEvent(keyEvent);
        }
        bl4 bl4Var = this.s;
        bl4Var.getClass();
        boolean zM = false;
        int i2 = 0;
        zM = false;
        zM = false;
        zM = false;
        zM = false;
        zM = false;
        if (keyEvent.getAction() != 1) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 61) {
                int i3 = 66;
                if (keyCode != 66) {
                    switch (keyCode) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                            if (keyEvent.hasNoModifiers()) {
                                if (keyCode == 19) {
                                    i3 = 33;
                                } else if (keyCode == 21) {
                                    i3 = 17;
                                } else if (keyCode != 22) {
                                    i3 = 130;
                                }
                                int repeatCount = keyEvent.getRepeatCount() + 1;
                                boolean z2 = false;
                                while (i2 < repeatCount && bl4Var.m(i3, null)) {
                                    i2++;
                                    z2 = true;
                                }
                                zM = z2;
                            }
                            break;
                        case 23:
                            if (keyEvent.hasNoModifiers() && keyEvent.getRepeatCount() == 0) {
                                i = bl4Var.m;
                                if (i != Integer.MIN_VALUE) {
                                    chip = bl4Var.o;
                                    if (i == 0) {
                                        chip.performClick();
                                    } else if (i == 1) {
                                        chip.playSoundEffect(0);
                                        onClickListener = chip.i;
                                        if (onClickListener != null) {
                                            onClickListener.onClick(chip);
                                        }
                                        if (chip.t) {
                                            chip.s.q(1, 1);
                                        }
                                    }
                                }
                                zM = true;
                            }
                            break;
                    }
                } else if (keyEvent.hasNoModifiers()) {
                    i = bl4Var.m;
                    if (i != Integer.MIN_VALUE) {
                        chip = bl4Var.o;
                        if (i == 0) {
                            chip.performClick();
                        } else if (i == 1) {
                            chip.playSoundEffect(0);
                            onClickListener = chip.i;
                            if (onClickListener != null) {
                                onClickListener.onClick(chip);
                            }
                            if (chip.t) {
                                chip.s.q(1, 1);
                            }
                        }
                    }
                    zM = true;
                }
            } else if (keyEvent.hasNoModifiers()) {
                zM = bl4Var.m(2, null);
            } else if (keyEvent.hasModifiers(1)) {
                zM = bl4Var.m(1, null);
            }
        }
        if (!zM || bl4Var.m == Integer.MIN_VALUE) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [boolean, int] */
    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        int i;
        super.drawableStateChanged();
        cl4 cl4Var = this.f;
        boolean zA = false;
        if (cl4Var != null && cl4.y(cl4Var.M)) {
            cl4 cl4Var2 = this.f;
            ?? IsEnabled = isEnabled();
            int i2 = IsEnabled;
            if (this.n) {
                i2 = IsEnabled + 1;
            }
            int i3 = i2;
            if (this.m) {
                i3 = i2 + 1;
            }
            int i4 = i3;
            if (this.l) {
                i4 = i3 + 1;
            }
            int i5 = i4;
            if (isChecked()) {
                i5 = i4 + 1;
            }
            int[] iArr = new int[i5];
            if (isEnabled()) {
                iArr[0] = 16842910;
                i = 1;
            } else {
                i = 0;
            }
            if (this.n) {
                iArr[i] = 16842908;
                i++;
            }
            if (this.m) {
                iArr[i] = 16843623;
                i++;
            }
            if (this.l) {
                iArr[i] = 16842919;
                i++;
            }
            if (isChecked()) {
                iArr[i] = 16842913;
            }
            if (!Arrays.equals(cl4Var2.W1, iArr)) {
                cl4Var2.W1 = iArr;
                if (cl4Var2.X()) {
                    zA = cl4Var2.A(cl4Var2.getState(), iArr);
                }
            }
        }
        if (zA) {
            invalidate();
        }
    }

    public final void e() {
        this.h = new RippleDrawable(j740.T(this.f.E), getBackgroundDrawable(), null);
        this.f.getClass();
        RippleDrawable rippleDrawable = this.h;
        WeakHashMap weakHashMap = tj20.a;
        setBackground(rippleDrawable);
        f();
    }

    public final void f() {
        cl4 cl4Var;
        if (TextUtils.isEmpty(getText()) || (cl4Var = this.f) == null) {
            return;
        }
        int iV = (int) (cl4Var.v() + cl4Var.B1 + cl4Var.y1);
        cl4 cl4Var2 = this.f;
        int iU = (int) (cl4Var2.u() + cl4Var2.X + cl4Var2.i1);
        if (this.g != null) {
            Rect rect = new Rect();
            this.g.getPadding(rect);
            iU += rect.left;
            iV += rect.right;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        WeakHashMap weakHashMap = tj20.a;
        setPaddingRelative(iU, paddingTop, iV, paddingBottom);
    }

    public final void g() {
        TextPaint paint = getPaint();
        cl4 cl4Var = this.f;
        if (cl4Var != null) {
            paint.drawableState = cl4Var.getState();
        }
        hiy textAppearance = getTextAppearance();
        if (textAppearance != null) {
            textAppearance.e(getContext(), paint, this.w);
        }
    }

    @Override // android.widget.CheckBox, android.widget.CompoundButton, android.widget.Button, android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        if (!TextUtils.isEmpty(this.r)) {
            return this.r;
        }
        cl4 cl4Var = this.f;
        if (cl4Var == null || !cl4Var.R) {
            return isClickable() ? "android.widget.Button" : "android.view.View";
        }
        getParent();
        return "android.widget.CompoundButton";
    }

    public Drawable getBackgroundDrawable() {
        InsetDrawable insetDrawable = this.g;
        return insetDrawable == null ? this.f : insetDrawable;
    }

    public Drawable getCheckedIcon() {
        cl4 cl4Var = this.f;
        if (cl4Var != null) {
            return cl4Var.T;
        }
        return null;
    }

    public ColorStateList getCheckedIconTint() {
        cl4 cl4Var = this.f;
        if (cl4Var != null) {
            return cl4Var.U;
        }
        return null;
    }

    public ColorStateList getChipBackgroundColor() {
        cl4 cl4Var = this.f;
        if (cl4Var != null) {
            return cl4Var.z;
        }
        return null;
    }

    public float getChipCornerRadius() {
        cl4 cl4Var = this.f;
        if (cl4Var != null) {
            return Math.max(0.0f, cl4Var.w());
        }
        return 0.0f;
    }

    public Drawable getChipDrawable() {
        return this.f;
    }

    public float getChipEndPadding() {
        cl4 cl4Var = this.f;
        if (cl4Var != null) {
            return cl4Var.B1;
        }
        return 0.0f;
    }

    public Drawable getChipIcon() {
        Drawable drawable;
        cl4 cl4Var = this.f;
        if (cl4Var == null || (drawable = cl4Var.H) == null) {
            return null;
        }
        return drawable;
    }

    public float getChipIconSize() {
        cl4 cl4Var = this.f;
        if (cl4Var != null) {
            return cl4Var.J;
        }
        return 0.0f;
    }

    public ColorStateList getChipIconTint() {
        cl4 cl4Var = this.f;
        if (cl4Var != null) {
            return cl4Var.I;
        }
        return null;
    }

    public float getChipMinHeight() {
        cl4 cl4Var = this.f;
        if (cl4Var != null) {
            return cl4Var.A;
        }
        return 0.0f;
    }

    public float getChipStartPadding() {
        cl4 cl4Var = this.f;
        if (cl4Var != null) {
            return cl4Var.X;
        }
        return 0.0f;
    }

    public ColorStateList getChipStrokeColor() {
        cl4 cl4Var = this.f;
        if (cl4Var != null) {
            return cl4Var.C;
        }
        return null;
    }

    public float getChipStrokeWidth() {
        cl4 cl4Var = this.f;
        if (cl4Var != null) {
            return cl4Var.D;
        }
        return 0.0f;
    }

    @Deprecated
    public CharSequence getChipText() {
        return getText();
    }

    public Drawable getCloseIcon() {
        Drawable drawable;
        cl4 cl4Var = this.f;
        if (cl4Var == null || (drawable = cl4Var.M) == null) {
            return null;
        }
        return drawable;
    }

    public CharSequence getCloseIconContentDescription() {
        cl4 cl4Var = this.f;
        if (cl4Var != null) {
            return cl4Var.Q;
        }
        return null;
    }

    public float getCloseIconEndPadding() {
        cl4 cl4Var = this.f;
        if (cl4Var != null) {
            return cl4Var.A1;
        }
        return 0.0f;
    }

    public float getCloseIconSize() {
        cl4 cl4Var = this.f;
        if (cl4Var != null) {
            return cl4Var.P;
        }
        return 0.0f;
    }

    public float getCloseIconStartPadding() {
        cl4 cl4Var = this.f;
        if (cl4Var != null) {
            return cl4Var.z1;
        }
        return 0.0f;
    }

    public ColorStateList getCloseIconTint() {
        cl4 cl4Var = this.f;
        if (cl4Var != null) {
            return cl4Var.O;
        }
        return null;
    }

    @Override // android.widget.TextView
    public TextUtils.TruncateAt getEllipsize() {
        cl4 cl4Var = this.f;
        if (cl4Var != null) {
            return cl4Var.Z1;
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public final void getFocusedRect(Rect rect) {
        if (this.t) {
            bl4 bl4Var = this.s;
            if (bl4Var.m == 1 || bl4Var.l == 1) {
                rect.set(getCloseIconTouchBoundsInt());
                return;
            }
        }
        super.getFocusedRect(rect);
    }

    public sbl getHideMotionSpec() {
        cl4 cl4Var = this.f;
        if (cl4Var != null) {
            return cl4Var.W;
        }
        return null;
    }

    public float getIconEndPadding() {
        cl4 cl4Var = this.f;
        if (cl4Var != null) {
            return cl4Var.Z;
        }
        return 0.0f;
    }

    public float getIconStartPadding() {
        cl4 cl4Var = this.f;
        if (cl4Var != null) {
            return cl4Var.Y;
        }
        return 0.0f;
    }

    public ColorStateList getRippleColor() {
        cl4 cl4Var = this.f;
        if (cl4Var != null) {
            return cl4Var.E;
        }
        return null;
    }

    public swv getShapeAppearanceModel() {
        return this.f.b.a;
    }

    public sbl getShowMotionSpec() {
        cl4 cl4Var = this.f;
        if (cl4Var != null) {
            return cl4Var.V;
        }
        return null;
    }

    public float getTextEndPadding() {
        cl4 cl4Var = this.f;
        if (cl4Var != null) {
            return cl4Var.y1;
        }
        return 0.0f;
    }

    public float getTextStartPadding() {
        cl4 cl4Var = this.f;
        if (cl4Var != null) {
            return cl4Var.i1;
        }
        return 0.0f;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        uq50.X(this, this.f);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 2);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, y);
        }
        cl4 cl4Var = this.f;
        if (cl4Var != null && cl4Var.R) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, z);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z2, int i, Rect rect) {
        super.onFocusChanged(z2, i, rect);
        if (this.t) {
            bl4 bl4Var = this.s;
            int i2 = bl4Var.m;
            if (i2 != Integer.MIN_VALUE) {
                bl4Var.j(i2);
            }
            if (z2) {
                bl4Var.m(i, rect);
            }
        }
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 7) {
            setCloseIconHovered(getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()));
        } else if (actionMasked == 10) {
            setCloseIconHovered(false);
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getAccessibilityClassName());
        cl4 cl4Var = this.f;
        accessibilityNodeInfo.setCheckable(cl4Var != null && cl4Var.R);
        accessibilityNodeInfo.setClickable(isClickable());
        getParent();
    }

    @Override // android.widget.Button, android.widget.TextView, android.view.View
    public final PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i) {
        if (getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()) && isEnabled()) {
            return PointerIcon.getSystemIcon(getContext(), 1002);
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        if (this.p != i) {
            this.p = i;
            f();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z2;
        int actionMasked = motionEvent.getActionMasked();
        boolean zContains = getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY());
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                    }
                } else if (this.l) {
                    if (!zContains) {
                        setCloseIconPressed(false);
                    }
                    z2 = true;
                }
                z2 = false;
            } else {
                if (this.l) {
                    playSoundEffect(0);
                    View.OnClickListener onClickListener = this.i;
                    if (onClickListener != null) {
                        onClickListener.onClick(this);
                    }
                    if (this.t) {
                        this.s.q(1, 1);
                    }
                    z2 = true;
                }
                setCloseIconPressed(false);
            }
            z2 = false;
            setCloseIconPressed(false);
        } else if (zContains) {
            setCloseIconPressed(true);
            z2 = true;
        } else {
            z2 = false;
        }
        return z2 || super.onTouchEvent(motionEvent);
    }

    public void setAccessibilityClassName(CharSequence charSequence) {
        this.r = charSequence;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.h) {
            super.setBackground(drawable);
        } else {
            Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        Log.w("Chip", "Do not set the background color; Chip manages its own background drawable.");
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.h) {
            super.setBackgroundDrawable(drawable);
        } else {
            Log.w("Chip", "Do not set the background drawable; Chip manages its own background drawable.");
        }
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.view.View
    public void setBackgroundResource(int i) {
        Log.w("Chip", "Do not set the background resource; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        Log.w("Chip", "Do not set the background tint list; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        Log.w("Chip", "Do not set the background tint mode; Chip manages its own background drawable.");
    }

    public void setCheckable(boolean z2) {
        cl4 cl4Var = this.f;
        if (cl4Var != null) {
            cl4Var.B(z2);
        }
    }

    public void setCheckableResource(int i) {
        cl4 cl4Var = this.f;
        if (cl4Var != null) {
            cl4Var.B(cl4Var.C1.getResources().getBoolean(i));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z2) {
        cl4 cl4Var = this.f;
        if (cl4Var == null) {
            this.k = z2;
        } else if (cl4Var.R) {
            super.setChecked(z2);
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        cl4 cl4Var = this.f;
        if (cl4Var != null) {
            cl4Var.C(drawable);
        }
    }

    @Deprecated
    public void setCheckedIconEnabled(boolean z2) {
        setCheckedIconVisible(z2);
    }

    @Deprecated
    public void setCheckedIconEnabledResource(int i) {
        setCheckedIconVisible(i);
    }

    public void setCheckedIconResource(int i) {
        cl4 cl4Var = this.f;
        if (cl4Var != null) {
            cl4Var.C(cn1.Q(cl4Var.C1, i));
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        cl4 cl4Var = this.f;
        if (cl4Var != null) {
            cl4Var.D(colorStateList);
        }
    }

    public void setCheckedIconTintResource(int i) {
        cl4 cl4Var = this.f;
        if (cl4Var != null) {
            cl4Var.D(szr.v(i, cl4Var.C1));
        }
    }

    public void setCheckedIconVisible(int i) {
        cl4 cl4Var = this.f;
        if (cl4Var != null) {
            cl4Var.E(cl4Var.C1.getResources().getBoolean(i));
        }
    }

    public void setChipBackgroundColor(ColorStateList colorStateList) {
        cl4 cl4Var = this.f;
        if (cl4Var == null || cl4Var.z == colorStateList) {
            return;
        }
        cl4Var.z = colorStateList;
        cl4Var.onStateChange(cl4Var.getState());
    }

    public void setChipBackgroundColorResource(int i) {
        ColorStateList colorStateListV;
        cl4 cl4Var = this.f;
        if (cl4Var == null || cl4Var.z == (colorStateListV = szr.v(i, cl4Var.C1))) {
            return;
        }
        cl4Var.z = colorStateListV;
        cl4Var.onStateChange(cl4Var.getState());
    }

    @Deprecated
    public void setChipCornerRadius(float f) {
        cl4 cl4Var = this.f;
        if (cl4Var != null) {
            cl4Var.F(f);
        }
    }

    @Deprecated
    public void setChipCornerRadiusResource(int i) {
        cl4 cl4Var = this.f;
        if (cl4Var != null) {
            cl4Var.F(cl4Var.C1.getResources().getDimension(i));
        }
    }

    public void setChipDrawable(cl4 cl4Var) {
        cl4 cl4Var2 = this.f;
        if (cl4Var2 != cl4Var) {
            if (cl4Var2 != null) {
                cl4Var2.Y1 = new WeakReference(null);
            }
            this.f = cl4Var;
            cl4Var.a2 = false;
            cl4Var.Y1 = new WeakReference(this);
            b(this.q);
        }
    }

    public void setChipEndPadding(float f) {
        cl4 cl4Var = this.f;
        if (cl4Var == null || cl4Var.B1 == f) {
            return;
        }
        cl4Var.B1 = f;
        cl4Var.invalidateSelf();
        cl4Var.z();
    }

    public void setChipEndPaddingResource(int i) {
        cl4 cl4Var = this.f;
        if (cl4Var != null) {
            float dimension = cl4Var.C1.getResources().getDimension(i);
            if (cl4Var.B1 != dimension) {
                cl4Var.B1 = dimension;
                cl4Var.invalidateSelf();
                cl4Var.z();
            }
        }
    }

    public void setChipIcon(Drawable drawable) {
        cl4 cl4Var = this.f;
        if (cl4Var != null) {
            cl4Var.G(drawable);
        }
    }

    @Deprecated
    public void setChipIconEnabled(boolean z2) {
        setChipIconVisible(z2);
    }

    @Deprecated
    public void setChipIconEnabledResource(int i) {
        setChipIconVisible(i);
    }

    public void setChipIconResource(int i) {
        cl4 cl4Var = this.f;
        if (cl4Var != null) {
            cl4Var.G(cn1.Q(cl4Var.C1, i));
        }
    }

    public void setChipIconSize(float f) {
        cl4 cl4Var = this.f;
        if (cl4Var != null) {
            cl4Var.H(f);
        }
    }

    public void setChipIconSizeResource(int i) {
        cl4 cl4Var = this.f;
        if (cl4Var != null) {
            cl4Var.H(cl4Var.C1.getResources().getDimension(i));
        }
    }

    public void setChipIconTint(ColorStateList colorStateList) {
        cl4 cl4Var = this.f;
        if (cl4Var != null) {
            cl4Var.I(colorStateList);
        }
    }

    public void setChipIconTintResource(int i) {
        cl4 cl4Var = this.f;
        if (cl4Var != null) {
            cl4Var.I(szr.v(i, cl4Var.C1));
        }
    }

    public void setChipIconVisible(int i) {
        cl4 cl4Var = this.f;
        if (cl4Var != null) {
            cl4Var.J(cl4Var.C1.getResources().getBoolean(i));
        }
    }

    public void setChipMinHeight(float f) {
        cl4 cl4Var = this.f;
        if (cl4Var == null || cl4Var.A == f) {
            return;
        }
        cl4Var.A = f;
        cl4Var.invalidateSelf();
        cl4Var.z();
    }

    public void setChipMinHeightResource(int i) {
        cl4 cl4Var = this.f;
        if (cl4Var != null) {
            float dimension = cl4Var.C1.getResources().getDimension(i);
            if (cl4Var.A != dimension) {
                cl4Var.A = dimension;
                cl4Var.invalidateSelf();
                cl4Var.z();
            }
        }
    }

    public void setChipStartPadding(float f) {
        cl4 cl4Var = this.f;
        if (cl4Var == null || cl4Var.X == f) {
            return;
        }
        cl4Var.X = f;
        cl4Var.invalidateSelf();
        cl4Var.z();
    }

    public void setChipStartPaddingResource(int i) {
        cl4 cl4Var = this.f;
        if (cl4Var != null) {
            float dimension = cl4Var.C1.getResources().getDimension(i);
            if (cl4Var.X != dimension) {
                cl4Var.X = dimension;
                cl4Var.invalidateSelf();
                cl4Var.z();
            }
        }
    }

    public void setChipStrokeColor(ColorStateList colorStateList) {
        cl4 cl4Var = this.f;
        if (cl4Var != null) {
            cl4Var.K(colorStateList);
        }
    }

    public void setChipStrokeColorResource(int i) {
        cl4 cl4Var = this.f;
        if (cl4Var != null) {
            cl4Var.K(szr.v(i, cl4Var.C1));
        }
    }

    public void setChipStrokeWidth(float f) {
        cl4 cl4Var = this.f;
        if (cl4Var != null) {
            cl4Var.L(f);
        }
    }

    public void setChipStrokeWidthResource(int i) {
        cl4 cl4Var = this.f;
        if (cl4Var != null) {
            cl4Var.L(cl4Var.C1.getResources().getDimension(i));
        }
    }

    @Deprecated
    public void setChipText(CharSequence charSequence) {
        setText(charSequence);
    }

    @Deprecated
    public void setChipTextResource(int i) {
        setText(getResources().getString(i));
    }

    public void setCloseIcon(Drawable drawable) {
        cl4 cl4Var = this.f;
        if (cl4Var != null) {
            cl4Var.M(drawable);
        }
        d();
    }

    public void setCloseIconContentDescription(CharSequence charSequence) {
        cl4 cl4Var = this.f;
        if (cl4Var == null || cl4Var.Q == charSequence) {
            return;
        }
        String str = ma3.b;
        ma3 ma3Var = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1 ? ma3.e : ma3.d;
        ma3Var.getClass();
        gj gjVar = zjy.a;
        cl4Var.Q = ma3Var.c(charSequence);
        cl4Var.invalidateSelf();
    }

    @Deprecated
    public void setCloseIconEnabled(boolean z2) {
        setCloseIconVisible(z2);
    }

    @Deprecated
    public void setCloseIconEnabledResource(int i) {
        setCloseIconVisible(i);
    }

    public void setCloseIconEndPadding(float f) {
        cl4 cl4Var = this.f;
        if (cl4Var != null) {
            cl4Var.N(f);
        }
    }

    public void setCloseIconEndPaddingResource(int i) {
        cl4 cl4Var = this.f;
        if (cl4Var != null) {
            cl4Var.N(cl4Var.C1.getResources().getDimension(i));
        }
    }

    public void setCloseIconResource(int i) {
        cl4 cl4Var = this.f;
        if (cl4Var != null) {
            cl4Var.M(cn1.Q(cl4Var.C1, i));
        }
        d();
    }

    public void setCloseIconSize(float f) {
        cl4 cl4Var = this.f;
        if (cl4Var != null) {
            cl4Var.O(f);
        }
    }

    public void setCloseIconSizeResource(int i) {
        cl4 cl4Var = this.f;
        if (cl4Var != null) {
            cl4Var.O(cl4Var.C1.getResources().getDimension(i));
        }
    }

    public void setCloseIconStartPadding(float f) {
        cl4 cl4Var = this.f;
        if (cl4Var != null) {
            cl4Var.P(f);
        }
    }

    public void setCloseIconStartPaddingResource(int i) {
        cl4 cl4Var = this.f;
        if (cl4Var != null) {
            cl4Var.P(cl4Var.C1.getResources().getDimension(i));
        }
    }

    public void setCloseIconTint(ColorStateList colorStateList) {
        cl4 cl4Var = this.f;
        if (cl4Var != null) {
            cl4Var.Q(colorStateList);
        }
    }

    public void setCloseIconTintResource(int i) {
        cl4 cl4Var = this.f;
        if (cl4Var != null) {
            cl4Var.Q(szr.v(i, cl4Var.C1));
        }
    }

    public void setCloseIconVisible(int i) {
        setCloseIconVisible(getResources().getBoolean(i));
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            k530.o("Please set start drawable using R.attr#chipIcon.");
        } else if (drawable3 == null) {
            super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        } else {
            k530.o("Please set end drawable using R.attr#closeIcon.");
        }
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            k530.o("Please set start drawable using R.attr#chipIcon.");
        } else if (drawable3 == null) {
            super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        } else {
            k530.o("Please set end drawable using R.attr#closeIcon.");
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        if (i != 0) {
            k530.o("Please set start drawable using R.attr#chipIcon.");
        } else if (i3 == 0) {
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(i, i2, i3, i4);
        } else {
            k530.o("Please set end drawable using R.attr#closeIcon.");
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        if (i != 0) {
            k530.o("Please set start drawable using R.attr#chipIcon.");
        } else if (i3 == 0) {
            super.setCompoundDrawablesWithIntrinsicBounds(i, i2, i3, i4);
        } else {
            k530.o("Please set end drawable using R.attr#closeIcon.");
        }
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        cl4 cl4Var = this.f;
        if (cl4Var != null) {
            cl4Var.l(f);
        }
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.f == null) {
            return;
        }
        if (truncateAt == TextUtils.TruncateAt.MARQUEE) {
            k530.o("Text within a chip are not allowed to scroll.");
            return;
        }
        super.setEllipsize(truncateAt);
        cl4 cl4Var = this.f;
        if (cl4Var != null) {
            cl4Var.Z1 = truncateAt;
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z2) {
        this.o = z2;
        b(this.q);
    }

    @Override // android.widget.TextView
    public void setGravity(int i) {
        if (i != 8388627) {
            Log.w("Chip", "Chip text must be vertically center and start aligned");
        } else {
            super.setGravity(i);
        }
    }

    public void setHideMotionSpec(sbl sblVar) {
        cl4 cl4Var = this.f;
        if (cl4Var != null) {
            cl4Var.W = sblVar;
        }
    }

    public void setHideMotionSpecResource(int i) {
        cl4 cl4Var = this.f;
        if (cl4Var != null) {
            cl4Var.W = sbl.b(i, cl4Var.C1);
        }
    }

    public void setIconEndPadding(float f) {
        cl4 cl4Var = this.f;
        if (cl4Var != null) {
            cl4Var.S(f);
        }
    }

    public void setIconEndPaddingResource(int i) {
        cl4 cl4Var = this.f;
        if (cl4Var != null) {
            cl4Var.S(cl4Var.C1.getResources().getDimension(i));
        }
    }

    public void setIconStartPadding(float f) {
        cl4 cl4Var = this.f;
        if (cl4Var != null) {
            cl4Var.T(f);
        }
    }

    public void setIconStartPaddingResource(int i) {
        cl4 cl4Var = this.f;
        if (cl4Var != null) {
            cl4Var.T(cl4Var.C1.getResources().getDimension(i));
        }
    }

    @Override // android.view.View
    public void setLayoutDirection(int i) {
        if (this.f == null) {
            return;
        }
        super.setLayoutDirection(i);
    }

    @Override // android.widget.TextView
    public void setLines(int i) {
        if (i <= 1) {
            super.setLines(i);
        } else {
            k530.o("Chip does not support multi-line text");
        }
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i) {
        if (i <= 1) {
            super.setMaxLines(i);
        } else {
            k530.o("Chip does not support multi-line text");
        }
    }

    @Override // android.widget.TextView
    public void setMaxWidth(int i) {
        super.setMaxWidth(i);
        cl4 cl4Var = this.f;
        if (cl4Var != null) {
            cl4Var.b2 = i;
        }
    }

    @Override // android.widget.TextView
    public void setMinLines(int i) {
        if (i <= 1) {
            super.setMinLines(i);
        } else {
            k530.o("Chip does not support multi-line text");
        }
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.j = onCheckedChangeListener;
    }

    public void setOnCloseIconClickListener(View.OnClickListener onClickListener) {
        this.i = onClickListener;
        d();
    }

    public void setRippleColor(ColorStateList colorStateList) {
        cl4 cl4Var = this.f;
        if (cl4Var != null) {
            cl4Var.U(colorStateList);
        }
        this.f.getClass();
        e();
    }

    public void setRippleColorResource(int i) {
        cl4 cl4Var = this.f;
        if (cl4Var != null) {
            cl4Var.U(szr.v(i, cl4Var.C1));
            this.f.getClass();
            e();
        }
    }

    @Override // defpackage.uxv
    public void setShapeAppearanceModel(swv swvVar) {
        this.f.setShapeAppearanceModel(swvVar);
    }

    public void setShowMotionSpec(sbl sblVar) {
        cl4 cl4Var = this.f;
        if (cl4Var != null) {
            cl4Var.V = sblVar;
        }
    }

    public void setShowMotionSpecResource(int i) {
        cl4 cl4Var = this.f;
        if (cl4Var != null) {
            cl4Var.V = sbl.b(i, cl4Var.C1);
        }
    }

    @Override // android.widget.TextView
    public void setSingleLine(boolean z2) {
        if (z2) {
            super.setSingleLine(z2);
        } else {
            k530.o("Chip does not support multi-line text");
        }
    }

    @Override // android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        cl4 cl4Var = this.f;
        if (cl4Var == null) {
            return;
        }
        if (charSequence == null) {
            charSequence = "";
        }
        super.setText(cl4Var.a2 ? null : charSequence, bufferType);
        cl4 cl4Var2 = this.f;
        if (cl4Var2 == null || TextUtils.equals(cl4Var2.F, charSequence)) {
            return;
        }
        cl4Var2.F = charSequence;
        cl4Var2.I1.d = true;
        cl4Var2.invalidateSelf();
        cl4Var2.z();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        cl4 cl4Var = this.f;
        if (cl4Var != null) {
            Context context2 = cl4Var.C1;
            cl4Var.I1.d(new hiy(context2, i), context2);
        }
        g();
    }

    public void setTextAppearanceResource(int i) {
        setTextAppearance(getContext(), i);
    }

    public void setTextEndPadding(float f) {
        cl4 cl4Var = this.f;
        if (cl4Var == null || cl4Var.y1 == f) {
            return;
        }
        cl4Var.y1 = f;
        cl4Var.invalidateSelf();
        cl4Var.z();
    }

    public void setTextEndPaddingResource(int i) {
        cl4 cl4Var = this.f;
        if (cl4Var != null) {
            float dimension = cl4Var.C1.getResources().getDimension(i);
            if (cl4Var.y1 != dimension) {
                cl4Var.y1 = dimension;
                cl4Var.invalidateSelf();
                cl4Var.z();
            }
        }
    }

    public void setTextStartPadding(float f) {
        cl4 cl4Var = this.f;
        if (cl4Var == null || cl4Var.i1 == f) {
            return;
        }
        cl4Var.i1 = f;
        cl4Var.invalidateSelf();
        cl4Var.z();
    }

    public void setTextStartPaddingResource(int i) {
        cl4 cl4Var = this.f;
        if (cl4Var != null) {
            float dimension = cl4Var.C1.getResources().getDimension(i);
            if (cl4Var.i1 != dimension) {
                cl4Var.i1 = dimension;
                cl4Var.invalidateSelf();
                cl4Var.z();
            }
        }
    }

    public void setCloseIconVisible(boolean z2) {
        cl4 cl4Var = this.f;
        if (cl4Var != null) {
            cl4Var.R(z2);
        }
        d();
    }

    public void setCheckedIconVisible(boolean z2) {
        cl4 cl4Var = this.f;
        if (cl4Var != null) {
            cl4Var.E(z2);
        }
    }

    public void setChipIconVisible(boolean z2) {
        cl4 cl4Var = this.f;
        if (cl4Var != null) {
            cl4Var.J(z2);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            k530.o("Please set start drawable using R.attr#chipIcon.");
        } else if (drawable3 == null) {
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        } else {
            k530.o("Please set end drawable using R.attr#closeIcon.");
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            k530.o("Please set left drawable using R.attr#chipIcon.");
        } else if (drawable3 == null) {
            super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        } else {
            k530.o("Please set right drawable using R.attr#closeIcon.");
        }
    }

    public void setTextAppearance(hiy hiyVar) {
        cl4 cl4Var = this.f;
        if (cl4Var != null) {
            cl4Var.I1.d(hiyVar, cl4Var.C1);
        }
        g();
    }

    public void setInternalOnCheckedChangeListener(mlk mlkVar) {
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i) {
        super.setTextAppearance(i);
        cl4 cl4Var = this.f;
        if (cl4Var != null) {
            Context context = cl4Var.C1;
            cl4Var.I1.d(new hiy(context, i), context);
        }
        g();
    }

    public Chip(Context context) {
        this(context, null);
    }
}
