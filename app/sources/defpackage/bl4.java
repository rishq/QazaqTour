package defpackage;

import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import ch.qos.logback.classic.Level;
import com.qazaqtour.qazaqtour.R;
import com.google.android.material.chip.Chip;
import java.util.ArrayList;
import java.util.Collections;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class bl4 extends m7 {
    public static final Rect p = new Rect(Integer.MAX_VALUE, Integer.MAX_VALUE, Level.ALL_INT, Level.ALL_INT);
    public static final nv5 q = new nv5();
    public static final pv5 r = new pv5();
    public final AccessibilityManager i;
    public final Chip j;
    public o8b k;
    public final /* synthetic */ Chip o;
    public final Rect e = new Rect();
    public final Rect f = new Rect();
    public final Rect g = new Rect();
    public final int[] h = new int[2];
    public int l = Level.ALL_INT;
    public int m = Level.ALL_INT;
    public int n = Level.ALL_INT;

    public bl4(Chip chip, Chip chip2) {
        this.o = chip;
        this.j = chip2;
        this.i = (AccessibilityManager) chip2.getContext().getSystemService("accessibility");
        chip2.setFocusable(true);
        WeakHashMap weakHashMap = tj20.a;
        if (chip2.getImportantForAccessibility() == 0) {
            chip2.setImportantForAccessibility(1);
        }
    }

    @Override // defpackage.m7
    public final s0f b(View view) {
        o8b o8bVar = this.k;
        if (o8bVar != null) {
            return o8bVar;
        }
        o8b o8bVar2 = new o8b(this);
        this.k = o8bVar2;
        return o8bVar2;
    }

    @Override // defpackage.m7
    public final void d(View view, b8 b8Var) {
        AccessibilityNodeInfo accessibilityNodeInfo = b8Var.a;
        this.b.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        Chip chip = this.o;
        cl4 cl4Var = chip.f;
        accessibilityNodeInfo.setCheckable(cl4Var != null && cl4Var.R);
        accessibilityNodeInfo.setClickable(chip.isClickable());
        b8Var.h(chip.getAccessibilityClassName());
        b8Var.m(chip.getText());
    }

    public final boolean j(int i) {
        if (this.m != i) {
            return false;
        }
        this.m = Level.ALL_INT;
        if (i == 1) {
            Chip chip = this.o;
            chip.n = false;
            chip.refreshDrawableState();
        }
        q(i, 8);
        return true;
    }

    public final b8 k(int i) {
        AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain();
        b8 b8Var = new b8(accessibilityNodeInfoObtain);
        accessibilityNodeInfoObtain.setEnabled(true);
        accessibilityNodeInfoObtain.setFocusable(true);
        b8Var.h("android.view.View");
        Rect rect = p;
        accessibilityNodeInfoObtain.setBoundsInParent(rect);
        accessibilityNodeInfoObtain.setBoundsInScreen(rect);
        b8Var.b = -1;
        Chip chip = this.j;
        accessibilityNodeInfoObtain.setParent(chip);
        o(i, b8Var);
        if (b8Var.g() == null && accessibilityNodeInfoObtain.getContentDescription() == null) {
            k530.m("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
            return null;
        }
        Rect rect2 = this.f;
        b8Var.f(rect2);
        if (rect2.equals(rect)) {
            k530.m("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
            return null;
        }
        int actions = accessibilityNodeInfoObtain.getActions();
        if ((actions & 64) != 0) {
            k530.m("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
            return null;
        }
        if ((actions & 128) != 0) {
            k530.m("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
            return null;
        }
        accessibilityNodeInfoObtain.setPackageName(chip.getContext().getPackageName());
        b8Var.c = i;
        accessibilityNodeInfoObtain.setSource(chip, i);
        if (this.l == i) {
            accessibilityNodeInfoObtain.setAccessibilityFocused(true);
            b8Var.a(128);
        } else {
            accessibilityNodeInfoObtain.setAccessibilityFocused(false);
            b8Var.a(64);
        }
        boolean z = this.m == i;
        if (z) {
            b8Var.a(2);
        } else if (accessibilityNodeInfoObtain.isFocusable()) {
            b8Var.a(1);
        }
        accessibilityNodeInfoObtain.setFocused(z);
        int[] iArr = this.h;
        chip.getLocationOnScreen(iArr);
        Rect rect3 = this.e;
        accessibilityNodeInfoObtain.getBoundsInScreen(rect3);
        if (rect3.equals(rect)) {
            b8Var.f(rect3);
            if (b8Var.b != -1) {
                b8 b8Var2 = new b8(AccessibilityNodeInfo.obtain());
                for (int i2 = b8Var.b; i2 != -1; i2 = b8Var2.b) {
                    b8Var2.b = -1;
                    AccessibilityNodeInfo accessibilityNodeInfo = b8Var2.a;
                    accessibilityNodeInfo.setParent(chip, -1);
                    accessibilityNodeInfo.setBoundsInParent(rect);
                    o(i2, b8Var2);
                    b8Var2.f(rect2);
                    rect3.offset(rect2.left, rect2.top);
                }
            }
            rect3.offset(iArr[0] - chip.getScrollX(), iArr[1] - chip.getScrollY());
        }
        Rect rect4 = this.g;
        if (chip.getLocalVisibleRect(rect4)) {
            rect4.offset(iArr[0] - chip.getScrollX(), iArr[1] - chip.getScrollY());
            if (rect3.intersect(rect4)) {
                AccessibilityNodeInfo accessibilityNodeInfo2 = b8Var.a;
                accessibilityNodeInfo2.setBoundsInScreen(rect3);
                if (!rect3.isEmpty() && chip.getWindowVisibility() == 0) {
                    Object parent = chip.getParent();
                    while (parent instanceof View) {
                        View view = (View) parent;
                        if (view.getAlpha() > 0.0f && view.getVisibility() == 0) {
                            parent = view.getParent();
                        }
                    }
                    if (parent != null) {
                        accessibilityNodeInfo2.setVisibleToUser(true);
                    }
                }
            }
        }
        return b8Var;
    }

    public final void l(ArrayList arrayList) {
        cl4 cl4Var;
        arrayList.add(0);
        Rect rect = Chip.x;
        Chip chip = this.o;
        if (!chip.c() || (cl4Var = chip.f) == null || !cl4Var.L || chip.i == null) {
            return;
        }
        arrayList.add(1);
    }

    /* JADX WARN: Code duplicated, block: B:67:0x0147  */
    public final boolean m(int i, Rect rect) {
        int i2;
        Object obj;
        b8 b8Var;
        ArrayList arrayList = new ArrayList();
        l(arrayList);
        yvw yvwVar = new yvw(0);
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            yvwVar.c(((Integer) arrayList.get(i3)).intValue(), k(((Integer) arrayList.get(i3)).intValue()));
        }
        int i4 = this.m;
        int iB = Level.ALL_INT;
        b8 b8Var2 = i4 == Integer.MIN_VALUE ? null : (b8) ut3.h0(yvwVar, i4);
        nv5 nv5Var = q;
        pv5 pv5Var = r;
        Chip chip = this.j;
        int i5 = -1;
        if (i == 1 || i == 2) {
            WeakHashMap weakHashMap = tj20.a;
            boolean z = chip.getLayoutDirection() == 1;
            pv5Var.getClass();
            int iD = yvwVar.d();
            ArrayList arrayList2 = new ArrayList(iD);
            for (int i6 = 0; i6 < iD; i6++) {
                arrayList2.add((b8) yvwVar.e(i6));
            }
            Collections.sort(arrayList2, new bnd(z, nv5Var));
            if (i == 1) {
                i2 = 0;
                int size = arrayList2.size();
                if (b8Var2 != null) {
                    size = arrayList2.indexOf(b8Var2);
                }
                int i7 = size - 1;
                obj = i7 >= 0 ? arrayList2.get(i7) : null;
            } else {
                if (i != 2) {
                    k530.l("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD}.");
                    return false;
                }
                int size2 = arrayList2.size();
                int iLastIndexOf = (b8Var2 == null ? -1 : arrayList2.lastIndexOf(b8Var2)) + 1;
                obj = iLastIndexOf < size2 ? arrayList2.get(iLastIndexOf) : null;
                i2 = 0;
            }
            b8Var = (b8) obj;
        } else {
            if (i != 17 && i != 33 && i != 66 && i != 130) {
                k530.l("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                return false;
            }
            Rect rect2 = new Rect();
            int i8 = this.m;
            if (i8 != Integer.MIN_VALUE) {
                n(i8).f(rect2);
            } else if (rect != null) {
                rect2.set(rect);
            } else {
                int width = chip.getWidth();
                int height = chip.getHeight();
                if (i == 17) {
                    rect2.set(width, 0, width, height);
                } else if (i == 33) {
                    rect2.set(0, height, width, height);
                } else if (i == 66) {
                    rect2.set(-1, 0, -1, height);
                } else {
                    if (i != 130) {
                        k530.l("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                        return false;
                    }
                    rect2.set(0, -1, width, -1);
                }
            }
            Rect rect3 = new Rect(rect2);
            if (i == 17) {
                rect3.offset(rect2.width() + 1, 0);
            } else if (i == 33) {
                rect3.offset(0, rect2.height() + 1);
            } else if (i == 66) {
                rect3.offset(-(rect2.width() + 1), 0);
            } else {
                if (i != 130) {
                    k530.l("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    return false;
                }
                rect3.offset(0, -(rect2.height() + 1));
            }
            pv5Var.getClass();
            int iD2 = yvwVar.d();
            Rect rect4 = new Rect();
            b8Var = null;
            for (int i9 = 0; i9 < iD2; i9++) {
                b8 b8Var3 = (b8) yvwVar.e(i9);
                if (b8Var3 != b8Var2) {
                    nv5Var.getClass();
                    b8Var3.f(rect4);
                    if (nat.Q(i, rect2, rect4)) {
                        if (!nat.Q(i, rect2, rect3) || nat.B(i, rect2, rect4, rect3)) {
                            rect3.set(rect4);
                            b8Var = b8Var3;
                        } else if (!nat.B(i, rect2, rect3, rect4)) {
                            int iR = nat.R(i, rect2, rect4);
                            int iS = nat.S(i, rect2, rect4);
                            int i10 = (iS * iS) + (iR * 13 * iR);
                            int iR2 = nat.R(i, rect2, rect3);
                            int iS2 = nat.S(i, rect2, rect3);
                            if (i10 < (iS2 * iS2) + (iR2 * 13 * iR2)) {
                                rect3.set(rect4);
                                b8Var = b8Var3;
                            }
                        }
                    }
                }
            }
            i2 = 0;
        }
        b8 b8Var4 = b8Var;
        if (b8Var4 != null) {
            if (yvwVar.b) {
                ut3.q0(yvwVar);
            }
            int i11 = yvwVar.e;
            for (int i12 = i2; i12 < i11; i12++) {
                if (yvwVar.d[i12] == b8Var4) {
                    i5 = i12;
                    break;
                }
            }
            iB = yvwVar.b(i5);
        }
        return p(iB);
    }

    public final b8 n(int i) {
        if (i != -1) {
            return k(i);
        }
        Chip chip = this.j;
        AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain(chip);
        b8 b8Var = new b8(accessibilityNodeInfoObtain);
        WeakHashMap weakHashMap = tj20.a;
        chip.onInitializeAccessibilityNodeInfo(accessibilityNodeInfoObtain);
        ArrayList arrayList = new ArrayList();
        l(arrayList);
        if (accessibilityNodeInfoObtain.getChildCount() > 0 && arrayList.size() > 0) {
            k530.m("Views cannot have both real and virtual children");
            return null;
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            b8Var.a.addChild(chip, ((Integer) arrayList.get(i2)).intValue());
        }
        return b8Var;
    }

    public final void o(int i, b8 b8Var) {
        AccessibilityNodeInfo accessibilityNodeInfo = b8Var.a;
        if (i != 1) {
            b8Var.k("");
            accessibilityNodeInfo.setBoundsInParent(Chip.x);
            return;
        }
        Chip chip = this.o;
        CharSequence closeIconContentDescription = chip.getCloseIconContentDescription();
        if (closeIconContentDescription != null) {
            b8Var.k(closeIconContentDescription);
        } else {
            CharSequence text = chip.getText();
            b8Var.k(chip.getContext().getString(R.string.mtrl_chip_close_icon_content_description, TextUtils.isEmpty(text) ? "" : text).trim());
        }
        accessibilityNodeInfo.setBoundsInParent(chip.getCloseIconTouchBoundsInt());
        b8Var.b(v7.g);
        accessibilityNodeInfo.setEnabled(chip.isEnabled());
    }

    public final boolean p(int i) {
        int i2;
        Chip chip = this.j;
        if ((!chip.isFocused() && !chip.requestFocus()) || (i2 = this.m) == i) {
            return false;
        }
        if (i2 != Integer.MIN_VALUE) {
            j(i2);
        }
        if (i == Integer.MIN_VALUE) {
            return false;
        }
        this.m = i;
        if (i == 1) {
            Chip chip2 = this.o;
            chip2.n = true;
            chip2.refreshDrawableState();
        }
        q(i, 8);
        return true;
    }

    public final void q(int i, int i2) {
        View view;
        ViewParent parent;
        AccessibilityEvent accessibilityEventObtain;
        if (i == Integer.MIN_VALUE || !this.i.isEnabled() || (parent = (view = this.j).getParent()) == null) {
            return;
        }
        if (i != -1) {
            accessibilityEventObtain = AccessibilityEvent.obtain(i2);
            b8 b8VarN = n(i);
            accessibilityEventObtain.getText().add(b8VarN.g());
            AccessibilityNodeInfo accessibilityNodeInfo = b8VarN.a;
            accessibilityEventObtain.setContentDescription(accessibilityNodeInfo.getContentDescription());
            accessibilityEventObtain.setScrollable(accessibilityNodeInfo.isScrollable());
            accessibilityEventObtain.setPassword(accessibilityNodeInfo.isPassword());
            accessibilityEventObtain.setEnabled(accessibilityNodeInfo.isEnabled());
            accessibilityEventObtain.setChecked(accessibilityNodeInfo.isChecked());
            if (accessibilityEventObtain.getText().isEmpty() && accessibilityEventObtain.getContentDescription() == null) {
                k530.m("Callbacks must add text or a content description in populateEventForVirtualViewId()");
                return;
            } else {
                accessibilityEventObtain.setClassName(accessibilityNodeInfo.getClassName());
                accessibilityEventObtain.setSource(view, i);
                accessibilityEventObtain.setPackageName(view.getContext().getPackageName());
            }
        } else {
            accessibilityEventObtain = AccessibilityEvent.obtain(i2);
            view.onInitializeAccessibilityEvent(accessibilityEventObtain);
        }
        parent.requestSendAccessibilityEvent(view, accessibilityEventObtain);
    }
}
