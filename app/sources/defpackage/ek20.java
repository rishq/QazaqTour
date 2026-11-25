package defpackage;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.Choreographer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.qazaqtour.qazaqtour.R;
import java.lang.ref.ReferenceQueue;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class ek20 implements dj20 {
    public static final boolean o = true;
    public final v31 a;
    public boolean b;
    public final tv20[] c;
    public final View d;
    public boolean e;
    public final Choreographer f;
    public final bk20 g;
    public final Handler h;
    public ek20 i;
    public l8i j;
    public dk20 k;
    public boolean l;
    public boolean m;
    public static final int n = Build.VERSION.SDK_INT;
    public static final dwx p = new dwx();
    public static final ReferenceQueue q = new ReferenceQueue();
    public static final ak20 r = new ak20(0);

    public ek20(Object obj, View view, int i) {
        if (obj != null) {
            k530.l("The provided bindingComponent parameter must be an instance of DataBindingComponent. See  https://issuetracker.google.com/issues/116541301 for details of why this parameter is not defined as DataBindingComponent");
            throw null;
        }
        this.a = new v31(this, (byte) 11);
        this.b = false;
        this.c = new tv20[i];
        this.d = view;
        if (Looper.myLooper() == null) {
            k530.f("DataBinding must be created in view's UI Thread");
            throw null;
        }
        this.f = Choreographer.getInstance();
        this.g = new bk20(this);
    }

    public static ek20 c(Object obj, View view, int i) {
        if (obj == null) {
            return z68.a.c(view, i);
        }
        k530.l("The provided bindingComponent parameter must be an instance of DataBindingComponent. See  https://issuetracker.google.com/issues/116541301 for details of why this parameter is not defined as DataBindingComponent");
        return null;
    }

    public static ek20 i(LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, Object obj) {
        if (obj == null) {
            return z68.c(layoutInflater, i, viewGroup, z);
        }
        k530.l("The provided bindingComponent parameter must be an instance of DataBindingComponent. See  https://issuetracker.google.com/issues/116541301 for details of why this parameter is not defined as DataBindingComponent");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:115:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:46:0x0097  */
    public static void k(View view, Object[] objArr, c9j c9jVar, SparseIntArray sparseIntArray, boolean z) {
        int iCharAt;
        boolean z2;
        String str;
        int i;
        int i2;
        String str2;
        int id;
        int i3;
        int i4;
        int length;
        if ((view != null ? (ek20) view.getTag(R.id.dataBinding) : null) != null) {
            return;
        }
        Object tag = view.getTag();
        String str3 = tag instanceof String ? (String) tag : null;
        String str4 = "layout";
        int i5 = 1;
        if (z && str3 != null && str3.startsWith("layout")) {
            int iLastIndexOf = str3.lastIndexOf(95);
            if (iLastIndexOf > 0 && (length = str3.length()) != (i4 = iLastIndexOf + 1)) {
                int i6 = i4;
                while (true) {
                    if (i6 >= length) {
                        int length2 = str3.length();
                        iCharAt = 0;
                        while (i4 < length2) {
                            iCharAt = (iCharAt * 10) + (str3.charAt(i4) - '0');
                            i4++;
                        }
                        if (objArr[iCharAt] == null) {
                            objArr[iCharAt] = view;
                        }
                        if (c9jVar == null) {
                            iCharAt = -1;
                        }
                        z2 = true;
                    } else if (Character.isDigit(str3.charAt(i6))) {
                        i6++;
                    }
                }
            }
            iCharAt = -1;
            z2 = false;
        } else if (str3 == null || !str3.startsWith("binding_")) {
            iCharAt = -1;
            z2 = false;
        } else {
            int length3 = str3.length();
            iCharAt = 0;
            for (int i7 = 8; i7 < length3; i7++) {
                iCharAt = (iCharAt * 10) + (str3.charAt(i7) - '0');
            }
            if (objArr[iCharAt] == null) {
                objArr[iCharAt] = view;
            }
            if (c9jVar == null) {
                iCharAt = -1;
            }
            z2 = true;
        }
        if (!z2 && (id = view.getId()) > 0 && sparseIntArray != null && (i3 = sparseIntArray.get(id, -1)) >= 0 && objArr[i3] == null) {
            objArr[i3] = view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            int i8 = 0;
            int i9 = 0;
            while (i8 < childCount) {
                View childAt = viewGroup.getChildAt(i8);
                if (iCharAt < 0 || !(childAt.getTag() instanceof String)) {
                    str = str4;
                    i = i5;
                    i2 = 0;
                } else {
                    String str5 = (String) childAt.getTag();
                    if (str5.endsWith("_0") && str5.startsWith(str4) && str5.indexOf(47) > 0) {
                        CharSequence charSequenceSubSequence = str5.subSequence(str5.indexOf(47) + i5, str5.length() - 2);
                        String[] strArr = ((String[][]) c9jVar.c)[iCharAt];
                        int length4 = strArr.length;
                        int i10 = i9;
                        while (true) {
                            if (i10 >= length4) {
                                i10 = -1;
                                break;
                            } else if (TextUtils.equals(charSequenceSubSequence, strArr[i10])) {
                                break;
                            } else {
                                i10++;
                            }
                        }
                        if (i10 >= 0) {
                            i9 = i10 + 1;
                            int i11 = ((int[][]) c9jVar.d)[iCharAt][i10];
                            int i12 = ((int[][]) c9jVar.e)[iCharAt][i10];
                            String str6 = (String) viewGroup.getChildAt(i8).getTag();
                            String strG = d6e.g(i5, 0, str6);
                            int length5 = strG.length();
                            i = i5;
                            int childCount2 = viewGroup.getChildCount();
                            int i13 = i8;
                            int i14 = i8 + 1;
                            while (true) {
                                if (i14 >= childCount2) {
                                    str = str4;
                                    break;
                                }
                                View childAt2 = viewGroup.getChildAt(i14);
                                int i15 = i14;
                                String str7 = childAt2.getTag() instanceof String ? (String) childAt2.getTag() : null;
                                if (str7 != null && str7.startsWith(strG)) {
                                    str = str4;
                                    str2 = str6;
                                    if (str7.length() == str2.length() && str7.charAt(str7.length() - 1) == '0') {
                                        break;
                                    }
                                    int length6 = str7.length();
                                    if (length6 != length5) {
                                        int i16 = length5;
                                        while (true) {
                                            if (i16 >= length6) {
                                                i13 = i15;
                                                break;
                                            } else if (!Character.isDigit(str7.charAt(i16))) {
                                                break;
                                            } else {
                                                i16++;
                                            }
                                        }
                                    }
                                } else {
                                    str = str4;
                                    str2 = str6;
                                }
                                i14 = i15 + 1;
                                str4 = str;
                                str6 = str2;
                            }
                            if (i13 == i8) {
                                objArr[i11] = z68.a.c(childAt, i12);
                            } else {
                                int i17 = i13 - i8;
                                int i18 = i17 + 1;
                                View[] viewArr = new View[i18];
                                for (int i19 = 0; i19 < i18; i19++) {
                                    viewArr[i19] = viewGroup.getChildAt(i8 + i19);
                                }
                                objArr[i11] = z68.a.b(i12, viewArr);
                                i8 += i17;
                            }
                            i2 = i;
                        } else {
                            str = str4;
                            i = i5;
                            i2 = 0;
                        }
                    } else {
                        str = str4;
                        i = i5;
                        i2 = 0;
                    }
                }
                if (i2 == 0) {
                    k(childAt, objArr, c9jVar, sparseIntArray, false);
                }
                i8++;
                childCount = childCount;
                i5 = i;
                str4 = str;
            }
        }
    }

    public static Object[] l(View view, int i, c9j c9jVar, SparseIntArray sparseIntArray) {
        Object[] objArr = new Object[i];
        k(view, objArr, c9jVar, sparseIntArray, true);
        return objArr;
    }

    public static int q(Integer num) {
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public static boolean r(Boolean bool) {
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public abstract void d();

    public final void e() {
        if (this.e) {
            p();
        } else if (h()) {
            this.e = true;
            d();
            this.e = false;
        }
    }

    public final void f() {
        ek20 ek20Var = this.i;
        if (ek20Var == null) {
            e();
        } else {
            ek20Var.f();
        }
    }

    public final void g(int i, int i2, Object obj) {
        if (this.l || this.m || !n(i, i2, obj)) {
            return;
        }
        p();
    }

    @Override // defpackage.dj20
    public final View getRoot() {
        return this.d;
    }

    public abstract boolean h();

    public abstract void j();

    public final void m(int i) {
        synchronized (this) {
        }
    }

    public boolean n(int i, int i2, Object obj) {
        return false;
    }

    public final void o(int i, Object obj, yv6 yv6Var) {
        if (obj == null) {
            return;
        }
        tv20[] tv20VarArr = this.c;
        tv20 tv20VarB = tv20VarArr[i];
        if (tv20VarB == null) {
            tv20VarB = yv6Var.b(this, i, q);
            tv20VarArr[i] = tv20VarB;
            l8i l8iVar = this.j;
            if (l8iVar != null) {
                tv20VarB.a.b(l8iVar);
            }
        }
        tv20VarB.a();
        tv20VarB.c = obj;
        tv20VarB.a.h(obj);
    }

    public final void p() {
        ek20 ek20Var = this.i;
        if (ek20Var != null) {
            ek20Var.p();
            return;
        }
        l8i l8iVar = this.j;
        if (l8iVar == null || l8iVar.getLifecycle().b().isAtLeast(k7i.STARTED)) {
            synchronized (this) {
                try {
                    if (this.b) {
                        return;
                    }
                    this.b = true;
                    if (o) {
                        this.f.postFrameCallback(this.g);
                    } else {
                        this.h.post(this.a);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void s(l8i l8iVar) {
        if (l8iVar instanceof Fragment) {
            Log.w("DataBinding", "Setting the fragment as the LifecycleOwner might cause memory leaks because views lives shorter than the Fragment. Consider using Fragment's view lifecycle");
        }
        l8i l8iVar2 = this.j;
        if (l8iVar2 == l8iVar) {
            return;
        }
        if (l8iVar2 != null) {
            l8iVar2.getLifecycle().c(this.k);
        }
        this.j = l8iVar;
        if (l8iVar != null) {
            if (this.k == null) {
                this.k = new dk20(this);
            }
            l8iVar.getLifecycle().a(this.k);
        }
        for (tv20 tv20Var : this.c) {
            if (tv20Var != null) {
                tv20Var.a.b(l8iVar);
            }
        }
    }

    public final void t(int i, mgl mglVar) {
        this.l = true;
        try {
            dwx dwxVar = p;
            tv20[] tv20VarArr = this.c;
            if (mglVar == null) {
                tv20 tv20Var = tv20VarArr[i];
                if (tv20Var != null) {
                    tv20Var.a();
                }
            } else {
                tv20 tv20Var2 = tv20VarArr[i];
                if (tv20Var2 == null) {
                    o(i, mglVar, dwxVar);
                } else if (tv20Var2.c != mglVar) {
                    tv20Var2.a();
                    o(i, mglVar, dwxVar);
                }
            }
        } finally {
            this.l = false;
        }
    }
}
