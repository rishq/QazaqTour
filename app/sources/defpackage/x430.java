package defpackage;

import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.Display;
import android.view.DisplayCutout;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class x430 extends f530 {
    public static boolean n = false;
    public static Method o;
    public static Class p;
    public static Field q;
    public static Field r;
    public final WindowInsets c;
    public zng[] d;
    public zng e;
    public i530 f;
    public zng g;
    public int h;
    public zi9 i;
    public int j;
    public int k;
    public Rect[][] l;
    public Rect[][] m;

    public x430(i530 i530Var, WindowInsets windowInsets) {
        super(i530Var);
        this.e = null;
        this.l = new Rect[10][];
        this.m = new Rect[10][];
        this.c = windowInsets;
    }

    private zi9 D(View view) {
        Display display;
        if (view == null || (display = view.getDisplay()) == null) {
            return null;
        }
        Point point = new Point();
        display.getRealSize(point);
        if (this.a.a.t()) {
            return zi9.a(point.x, point.y, true, 0, 0, 0, 0);
        }
        nwt nwtVarJ = t41.j(display, 0);
        nwt nwtVarJ2 = t41.j(display, 1);
        nwt nwtVarJ3 = t41.j(display, 2);
        nwt nwtVarJ4 = t41.j(display, 3);
        return zi9.a(point.x, point.y, false, nwtVarJ != null ? nwtVarJ.a() : 0, nwtVarJ2 != null ? nwtVarJ2.a() : 0, nwtVarJ3 != null ? nwtVarJ3.a() : 0, nwtVarJ4 != null ? nwtVarJ4.a() : 0);
    }

    private static List<Rect> E(Rect[][] rectArr, int i) {
        Rect[] rectArr2;
        Rect[] rectArr3 = null;
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0 && (rectArr2 = rectArr[lpy.b(i2)]) != null) {
                if (rectArr3 == null) {
                    rectArr3 = rectArr2;
                } else {
                    Rect[] rectArr4 = new Rect[rectArr3.length + rectArr2.length];
                    System.arraycopy(rectArr3, 0, rectArr4, 0, rectArr3.length);
                    System.arraycopy(rectArr2, 0, rectArr4, rectArr3.length, rectArr2.length);
                    rectArr3 = rectArr4;
                }
            }
        }
        return rectArr3 == null ? Collections.EMPTY_LIST : Arrays.asList(rectArr3);
    }

    private Rect[] F(zng zngVar) {
        ArrayList arrayList = new ArrayList();
        int i = zngVar.a;
        int i2 = zngVar.d;
        int i3 = zngVar.c;
        int i4 = zngVar.b;
        if (i != 0) {
            arrayList.add(new Rect(0, 0, zngVar.a, this.j));
        }
        if (i4 != 0) {
            arrayList.add(new Rect(0, 0, this.k, i4));
        }
        if (i3 != 0) {
            int i5 = this.k;
            arrayList.add(new Rect(i5 - i3, 0, i5, this.j));
        }
        if (i2 != 0) {
            int i6 = this.j;
            arrayList.add(new Rect(0, i6 - i2, this.k, i6));
        }
        return (Rect[]) arrayList.toArray(new Rect[arrayList.size()]);
    }

    private zng G(int i, boolean z) {
        zng zngVarA = zng.e;
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0) {
                zngVarA = zng.a(zngVarA, H(i2, z));
            }
        }
        return zngVarA;
    }

    private zng I() {
        i530 i530Var = this.f;
        return i530Var != null ? i530Var.a.l() : zng.e;
    }

    private zng J(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            k530.o("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
            return null;
        }
        if (!n) {
            L();
        }
        Method method = o;
        if (method != null && p != null && q != null) {
            try {
                Object objInvoke = method.invoke(view, null);
                if (objInvoke == null) {
                    Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                    return null;
                }
                Rect rect = (Rect) q.get(r.get(objInvoke));
                if (rect != null) {
                    return zng.c(rect.left, rect.top, rect.right, rect.bottom);
                }
                return null;
            } catch (ReflectiveOperationException e) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
            }
        }
        return null;
    }

    private static void L() {
        try {
            o = View.class.getDeclaredMethod("getViewRootImpl", null);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            p = cls;
            q = cls.getDeclaredField("mVisibleInsets");
            r = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
            q.setAccessible(true);
            r.setAccessible(true);
        } catch (ReflectiveOperationException e) {
            Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
        }
        n = true;
    }

    public static boolean M(int i, int i2) {
        return (i & 6) == (i2 & 6);
    }

    @Override // defpackage.f530
    public void A(int i) {
        this.h = i;
    }

    @Override // defpackage.f530
    public void B(Rect[][] rectArr) {
        Objects.requireNonNull(rectArr);
        this.l = (Rect[][]) rectArr.clone();
    }

    @Override // defpackage.f530
    public void C(Rect[][] rectArr) {
        Objects.requireNonNull(rectArr);
        this.m = (Rect[][]) rectArr.clone();
    }

    public zng H(int i, boolean z) {
        zng zngVarL;
        int i2;
        zng zngVar = zng.e;
        if (i != 1) {
            if (i != 2) {
                if (i == 8) {
                    zng[] zngVarArr = this.d;
                    zngVarL = zngVarArr != null ? zngVarArr[lpy.b(8)] : null;
                    if (zngVarL != null) {
                        return zngVarL;
                    }
                    zng zngVarN = n();
                    zng zngVarI = I();
                    int i3 = zngVarN.d;
                    if (i3 > zngVarI.d) {
                        return zng.c(0, 0, 0, i3);
                    }
                    zng zngVar2 = this.g;
                    if (zngVar2 != null && !zngVar2.equals(zngVar) && (i2 = this.g.d) > zngVarI.d) {
                        return zng.c(0, 0, 0, i2);
                    }
                } else {
                    if (i == 16) {
                        return m();
                    }
                    if (i == 32) {
                        return k();
                    }
                    if (i == 64) {
                        return o();
                    }
                    if (i == 128) {
                        i530 i530Var = this.f;
                        ui9 ui9VarH = i530Var != null ? i530Var.a.h() : h();
                        if (ui9VarH != null) {
                            DisplayCutout displayCutout = ui9VarH.a;
                            return zng.c(wq60.F(displayCutout), wq60.H(displayCutout), wq60.G(displayCutout), wq60.E(displayCutout));
                        }
                    }
                }
            } else {
                if (z) {
                    zng zngVarI2 = I();
                    zng zngVarL2 = l();
                    return zng.c(Math.max(zngVarI2.a, zngVarL2.a), 0, Math.max(zngVarI2.c, zngVarL2.c), Math.max(zngVarI2.d, zngVarL2.d));
                }
                if ((this.h & 2) == 0) {
                    zng zngVarN2 = n();
                    i530 i530Var2 = this.f;
                    zngVarL = i530Var2 != null ? i530Var2.a.l() : null;
                    int iMin = zngVarN2.d;
                    if (zngVarL != null) {
                        iMin = Math.min(iMin, zngVarL.d);
                    }
                    return zng.c(zngVarN2.a, 0, zngVarN2.c, iMin);
                }
            }
        } else {
            if (z) {
                return zng.c(0, Math.max(I().b, n().b), 0, 0);
            }
            if ((this.h & 4) == 0) {
                return zng.c(0, n().b, 0, 0);
            }
        }
        return zngVar;
    }

    public boolean K(int i) {
        if (i != 1 && i != 2) {
            if (i == 4) {
                return false;
            }
            if (i != 8 && i != 128) {
                return true;
            }
        }
        return !H(i, false).equals(zng.e);
    }

    @Override // defpackage.f530
    public void d(View view) {
        this.k = view.getWidth();
        this.j = view.getHeight();
        zng zngVarJ = J(view);
        if (zngVarJ == null) {
            zngVarJ = zng.e;
        }
        x(zngVarJ);
    }

    @Override // defpackage.f530
    public void e(i530 i530Var) {
        i530Var.a.y(this.f);
        zng zngVar = this.g;
        f530 f530Var = i530Var.a;
        f530Var.x(zngVar);
        f530Var.A(this.h);
        f530Var.v(this.i);
        f530Var.B(this.l);
        f530Var.C(this.m);
    }

    @Override // defpackage.f530
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        x430 x430Var = (x430) obj;
        return Objects.equals(this.g, x430Var.g) && M(this.h, x430Var.h);
    }

    @Override // defpackage.f530
    public List<Rect> f(int i) {
        return E(this.l, i);
    }

    @Override // defpackage.f530
    public List<Rect> g(int i) {
        return E(this.m, i);
    }

    @Override // defpackage.f530
    public zng i(int i) {
        return G(i, false);
    }

    @Override // defpackage.f530
    public zng j(int i) {
        return G(i, true);
    }

    @Override // defpackage.f530
    public final zng n() {
        zng zngVar = this.e;
        if (zngVar != null) {
            return zngVar;
        }
        WindowInsets windowInsets = this.c;
        zng zngVarC = zng.c(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        this.e = zngVarC;
        return zngVarC;
    }

    @Override // defpackage.f530
    public void p(View view) {
        this.i = D(view);
    }

    @Override // defpackage.f530
    public void q() {
        for (int i = 1; i <= 512; i <<= 1) {
            int iB = lpy.b(i);
            this.l[iB] = F(i(i));
            if (i != 8) {
                this.m[iB] = F(j(i));
            }
        }
    }

    @Override // defpackage.f530
    public i530 r(int i, int i2, int i3, int i4) {
        w430 q430Var;
        i530 i530VarH = i530.h(this.c, null);
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 36) {
            q430Var = new v430(i530VarH);
        } else if (i5 >= 35) {
            q430Var = new u430(i530VarH);
        } else if (i5 >= 34) {
            q430Var = new t430(i530VarH);
        } else if (i5 >= 31) {
            q430Var = new s430(i530VarH);
        } else if (i5 >= 30) {
            q430Var = new r430(i530VarH);
        } else {
            q430Var = i5 >= 29 ? new q430(i530VarH) : new p430(i530VarH);
        }
        q430Var.h(i530.e(n(), i, i2, i3, i4));
        q430Var.f(i530.e(l(), i, i2, i3, i4));
        return q430Var.b();
    }

    @Override // defpackage.f530
    public boolean t() {
        return this.c.isRound();
    }

    @Override // defpackage.f530
    public boolean u(int i) {
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0 && !K(i2)) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.f530
    public void v(zi9 zi9Var) {
        this.i = zi9Var;
    }

    @Override // defpackage.f530
    public void w(zng[] zngVarArr) {
        this.d = zngVarArr;
    }

    @Override // defpackage.f530
    public void x(zng zngVar) {
        this.g = zngVar;
    }

    @Override // defpackage.f530
    public void y(i530 i530Var) {
        this.f = i530Var;
    }

    public x430(i530 i530Var, x430 x430Var) {
        this(i530Var, new WindowInsets(x430Var.c));
    }
}
