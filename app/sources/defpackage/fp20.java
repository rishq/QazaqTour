package defpackage;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import com.qazaqtour.qazaqtour.R;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class fp20 extends lp00 {
    public static final String[] H = {"android:visibility:visibility", "android:visibility:parent"};
    public byte G = 3;

    public static void P(fq00 fq00Var) {
        View view = fq00Var.b;
        int visibility = view.getVisibility();
        HashMap map = fq00Var.a;
        map.put("android:visibility:visibility", Integer.valueOf(visibility));
        map.put("android:visibility:parent", view.getParent());
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        map.put("android:visibility:screenLocation", iArr);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0052  */
    /* JADX WARN: Code duplicated, block: B:7:0x002f  */
    public static y1t Q(fq00 fq00Var, fq00 fq00Var2) {
        y1t y1tVar = new y1t();
        y1tVar.a = false;
        y1tVar.b = false;
        if (fq00Var != null) {
            HashMap map = fq00Var.a;
            if (map.containsKey("android:visibility:visibility")) {
                y1tVar.c = ((Integer) map.get("android:visibility:visibility")).intValue();
                y1tVar.e = (ViewGroup) map.get("android:visibility:parent");
            } else {
                y1tVar.c = -1;
                y1tVar.e = null;
            }
        } else {
            y1tVar.c = -1;
            y1tVar.e = null;
        }
        if (fq00Var2 != null) {
            HashMap map2 = fq00Var2.a;
            if (map2.containsKey("android:visibility:visibility")) {
                y1tVar.d = ((Integer) map2.get("android:visibility:visibility")).intValue();
                y1tVar.f = (ViewGroup) map2.get("android:visibility:parent");
            } else {
                y1tVar.d = -1;
                y1tVar.f = null;
            }
        } else {
            y1tVar.d = -1;
            y1tVar.f = null;
        }
        if (fq00Var != null && fq00Var2 != null) {
            int i = y1tVar.c;
            int i2 = y1tVar.d;
            if (i != i2 || ((ViewGroup) y1tVar.e) != ((ViewGroup) y1tVar.f)) {
                if (i != i2) {
                    if (i == 0) {
                        y1tVar.b = false;
                        y1tVar.a = true;
                        return y1tVar;
                    }
                    if (i2 == 0) {
                        y1tVar.b = true;
                        y1tVar.a = true;
                        return y1tVar;
                    }
                } else {
                    if (((ViewGroup) y1tVar.f) == null) {
                        y1tVar.b = false;
                        y1tVar.a = true;
                        return y1tVar;
                    }
                    if (((ViewGroup) y1tVar.e) == null) {
                        y1tVar.b = true;
                        y1tVar.a = true;
                        return y1tVar;
                    }
                }
            }
        } else {
            if (fq00Var == null && y1tVar.d == 0) {
                y1tVar.b = true;
                y1tVar.a = true;
                return y1tVar;
            }
            if (fq00Var2 == null && y1tVar.c == 0) {
                y1tVar.b = false;
                y1tVar.a = true;
            }
        }
        return y1tVar;
    }

    public Animator R(ViewGroup viewGroup, fq00 fq00Var, int i, fq00 fq00Var2, int i2) {
        if ((this.G & 1) != 1 || fq00Var2 == null) {
            return null;
        }
        View view = fq00Var2.b;
        if (fq00Var == null) {
            View view2 = (View) view.getParent();
            if (Q(o(view2, false), t(view2, false)).a) {
                return null;
            }
        }
        return S(viewGroup, view, fq00Var, fq00Var2);
    }

    public abstract ObjectAnimator S(ViewGroup viewGroup, View view, fq00 fq00Var, fq00 fq00Var2);

    public abstract ObjectAnimator T(ViewGroup viewGroup, View view, fq00 fq00Var, fq00 fq00Var2);

    @Override // defpackage.lp00
    public void d(fq00 fq00Var) {
        P(fq00Var);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0062  */
    @Override // defpackage.lp00
    public final Animator k(ViewGroup viewGroup, fq00 fq00Var, fq00 fq00Var2) {
        boolean z;
        View view;
        View view2;
        boolean z2;
        y1t y1tVarQ = Q(fq00Var, fq00Var2);
        if (y1tVarQ.a && (((ViewGroup) y1tVarQ.e) != null || ((ViewGroup) y1tVarQ.f) != null)) {
            boolean z3 = y1tVarQ.b;
            int i = y1tVarQ.c;
            int i2 = y1tVarQ.d;
            if (z3) {
                return R(viewGroup, fq00Var, i, fq00Var2, i2);
            }
            if ((this.G & 2) == 2 && fq00Var != null) {
                View view3 = fq00Var.b;
                View viewA = fq00Var2 != null ? fq00Var2.b : null;
                View view4 = (View) view3.getTag(R.id.save_overlay_view);
                if (view4 != null) {
                    view2 = null;
                    z2 = true;
                } else {
                    if (viewA == null || viewA.getParent() == null) {
                        if (viewA != null) {
                            z = false;
                            view = null;
                        } else {
                            viewA = null;
                            view = null;
                            z = true;
                        }
                    } else if (i2 == 4 || view3 == viewA) {
                        view = viewA;
                        z = false;
                        viewA = null;
                    } else {
                        viewA = null;
                        view = null;
                        z = true;
                    }
                    if (!z) {
                        View view5 = view;
                        view4 = viewA;
                        view2 = view5;
                        z2 = false;
                    } else if (view3.getParent() == null) {
                        view2 = view;
                        z2 = false;
                        view4 = view3;
                    } else {
                        if (view3.getParent() instanceof View) {
                            View view6 = (View) view3.getParent();
                            if (Q(t(view6, true), o(view6, true)).a) {
                                int id = view6.getId();
                                if (view6.getParent() == null && id != -1) {
                                    viewGroup.findViewById(id);
                                }
                            } else {
                                viewA = s7j.A(viewGroup, view3, view6);
                            }
                        }
                        View view7 = view;
                        view4 = viewA;
                        view2 = view7;
                        z2 = false;
                    }
                }
                if (view4 != null) {
                    if (!z2) {
                        int[] iArr = (int[]) fq00Var.a.get("android:visibility:screenLocation");
                        int i3 = iArr[0];
                        int i4 = iArr[1];
                        int[] iArr2 = new int[2];
                        viewGroup.getLocationOnScreen(iArr2);
                        view4.offsetLeftAndRight((i3 - iArr2[0]) - view4.getLeft());
                        view4.offsetTopAndBottom((i4 - iArr2[1]) - view4.getTop());
                        tj20.a(view4, viewGroup);
                    }
                    ObjectAnimator objectAnimatorT = T(viewGroup, view4, fq00Var, fq00Var2);
                    if (!z2) {
                        if (objectAnimatorT == null) {
                            viewGroup.getOverlay().remove(view4);
                            return objectAnimatorT;
                        }
                        view3.setTag(R.id.save_overlay_view, view4);
                        bp20 bp20Var = new bp20(this, viewGroup, view4, view3);
                        objectAnimatorT.addListener(bp20Var);
                        objectAnimatorT.addPauseListener(bp20Var);
                        p().a(bp20Var);
                    }
                    return objectAnimatorT;
                }
                if (view2 != null) {
                    int visibility = view2.getVisibility();
                    tn20.e(view2, 0);
                    ObjectAnimator objectAnimatorT2 = T(viewGroup, view2, fq00Var, fq00Var2);
                    if (objectAnimatorT2 == null) {
                        tn20.e(view2, visibility);
                        return objectAnimatorT2;
                    }
                    ap20 ap20Var = new ap20(view2, i2);
                    objectAnimatorT2.addListener(ap20Var);
                    p().a(ap20Var);
                    return objectAnimatorT2;
                }
            }
        }
        return null;
    }

    @Override // defpackage.lp00
    public final String[] s() {
        return H;
    }

    @Override // defpackage.lp00
    public final boolean w(fq00 fq00Var, fq00 fq00Var2) {
        if (fq00Var == null && fq00Var2 == null) {
            return false;
        }
        if (fq00Var != null && fq00Var2 != null && fq00Var2.a.containsKey("android:visibility:visibility") != fq00Var.a.containsKey("android:visibility:visibility")) {
            return false;
        }
        y1t y1tVarQ = Q(fq00Var, fq00Var2);
        if (y1tVarQ.a) {
            return y1tVarQ.c == 0 || y1tVarQ.d == 0;
        }
        return false;
    }
}
