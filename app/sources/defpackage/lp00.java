package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class lp00 implements Cloneable {
    public static final Animator[] C = new Animator[0];
    public static final int[] D = {2, 1, 3, 4};
    public static final dwx E = new dwx();
    public static final ThreadLocal F = new ThreadLocal();
    public fp00 A;
    public long B;
    public ArrayList l;
    public ArrayList m;
    public jp00[] n;
    public evg w;
    public vzd x;
    public long z;
    public final String b = getClass().getName();
    public long c = -1;
    public long d = -1;
    public TimeInterpolator e = null;
    public final ArrayList f = new ArrayList();
    public final ArrayList g = new ArrayList();
    public opv h = new opv(HttpConstants.CR);
    public opv i = new opv(HttpConstants.CR);
    public aq00 j = null;
    public final int[] k = D;
    public final ArrayList o = new ArrayList();
    public Animator[] p = C;
    public int q = 0;
    public boolean r = false;
    public boolean s = false;
    public lp00 t = null;
    public ArrayList u = null;
    public ArrayList v = new ArrayList();
    public dwx y = E;

    public static void c(opv opvVar, View view, fq00 fq00Var) {
        j52 j52Var = (j52) opvVar.b;
        j52 j52Var2 = (j52) opvVar.e;
        SparseArray sparseArray = (SparseArray) opvVar.c;
        qjj qjjVar = (qjj) opvVar.d;
        j52Var.put(view, fq00Var);
        int id = view.getId();
        if (id >= 0) {
            if (sparseArray.indexOfKey(id) >= 0) {
                sparseArray.put(id, null);
            } else {
                sparseArray.put(id, view);
            }
        }
        WeakHashMap weakHashMap = tj20.a;
        String transitionName = view.getTransitionName();
        if (transitionName != null) {
            if (j52Var2.containsKey(transitionName)) {
                j52Var2.put(transitionName, null);
            } else {
                j52Var2.put(transitionName, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                if (qjjVar.d(itemIdAtPosition) < 0) {
                    view.setHasTransientState(true);
                    qjjVar.g(itemIdAtPosition, view);
                    return;
                }
                View view2 = (View) qjjVar.c(itemIdAtPosition);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                    qjjVar.g(itemIdAtPosition, null);
                }
            }
        }
    }

    public static j52 q() {
        ThreadLocal threadLocal = F;
        j52 j52Var = (j52) threadLocal.get();
        if (j52Var != null) {
            return j52Var;
        }
        j52 j52Var2 = new j52(0);
        threadLocal.set(j52Var2);
        return j52Var2;
    }

    public static boolean y(fq00 fq00Var, fq00 fq00Var2, String str) {
        Object obj = fq00Var.a.get(str);
        Object obj2 = fq00Var2.a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    public void A(View view) {
        if (this.s) {
            return;
        }
        ArrayList arrayList = this.o;
        int size = arrayList.size();
        Animator[] animatorArr = (Animator[]) arrayList.toArray(this.p);
        this.p = C;
        for (int i = size - 1; i >= 0; i--) {
            Animator animator = animatorArr[i];
            animatorArr[i] = null;
            animator.pause();
        }
        this.p = animatorArr;
        z(this, vaz.f, false);
        this.r = true;
    }

    public void B() {
        j52 j52VarQ = q();
        this.z = 0L;
        int i = 0;
        while (true) {
            int size = this.v.size();
            ArrayList arrayList = this.v;
            if (i >= size) {
                arrayList.clear();
                return;
            }
            Animator animator = (Animator) arrayList.get(i);
            ap00 ap00Var = (ap00) j52VarQ.get(animator);
            if (animator != null && ap00Var != null) {
                Animator animator2 = ap00Var.f;
                if (n() >= 0) {
                    animator2.setDuration(n());
                }
                if (r() >= 0) {
                    animator2.setStartDelay(animator2.getStartDelay() + r());
                }
                TimeInterpolator timeInterpolator = this.e;
                if (timeInterpolator != null) {
                    animator2.setInterpolator(timeInterpolator);
                }
                this.o.add(animator);
                this.z = Math.max(this.z, f6j.N(animator));
            }
            i++;
        }
    }

    public lp00 C(jp00 jp00Var) {
        lp00 lp00Var;
        ArrayList arrayList = this.u;
        if (arrayList != null) {
            if (!arrayList.remove(jp00Var) && (lp00Var = this.t) != null) {
                lp00Var.C(jp00Var);
            }
            if (this.u.size() == 0) {
                this.u = null;
            }
        }
        return this;
    }

    public void D(View view) {
        this.g.remove(view);
    }

    public void E(View view) {
        if (this.r) {
            if (!this.s) {
                ArrayList arrayList = this.o;
                int size = arrayList.size();
                Animator[] animatorArr = (Animator[]) arrayList.toArray(this.p);
                this.p = C;
                for (int i = size - 1; i >= 0; i--) {
                    Animator animator = animatorArr[i];
                    animatorArr[i] = null;
                    animator.resume();
                }
                this.p = animatorArr;
                z(this, vaz.g, false);
            }
            this.r = false;
        }
    }

    public void F() {
        N();
        j52 j52VarQ = q();
        for (Animator animator : this.v) {
            if (j52VarQ.containsKey(animator)) {
                N();
                if (animator != null) {
                    animator.addListener(new zo00(this, j52VarQ));
                    if (n() >= 0) {
                        animator.setDuration(n());
                    }
                    if (r() >= 0) {
                        animator.setStartDelay(animator.getStartDelay() + r());
                    }
                    TimeInterpolator timeInterpolator = this.e;
                    if (timeInterpolator != null) {
                        animator.setInterpolator(timeInterpolator);
                    }
                    animator.addListener(new bc(this, (byte) 10));
                    animator.start();
                }
            }
        }
        this.v.clear();
        m();
    }

    public void G(long j, long j2) {
        long j3 = this.z;
        int i = 0;
        boolean z = j < j2;
        if ((j2 < 0 && j >= 0) || (j2 > j3 && j <= j3)) {
            this.s = false;
            z(this, vaz.c, z);
        }
        ArrayList arrayList = this.o;
        int size = arrayList.size();
        Animator[] animatorArr = (Animator[]) arrayList.toArray(this.p);
        this.p = C;
        while (i < size) {
            Animator animator = animatorArr[i];
            animatorArr[i] = null;
            f6j.Y(animator, Math.min(Math.max(0L, j), f6j.N(animator)));
            i++;
            j3 = j3;
        }
        long j4 = j3;
        this.p = animatorArr;
        if ((j <= j4 || j2 > j4) && (j >= 0 || j2 < 0)) {
            return;
        }
        if (j > j4) {
            this.s = true;
        }
        z(this, vaz.d, z);
    }

    public void H(long j) {
        this.d = j;
    }

    public void I(vzd vzdVar) {
        this.x = vzdVar;
    }

    public void J(TimeInterpolator timeInterpolator) {
        this.e = timeInterpolator;
    }

    public void K(dwx dwxVar) {
        if (dwxVar == null) {
            this.y = E;
        } else {
            this.y = dwxVar;
        }
    }

    public void L(evg evgVar) {
        this.w = evgVar;
    }

    public void M(long j) {
        this.c = j;
    }

    public final void N() {
        if (this.q == 0) {
            z(this, vaz.c, false);
            this.s = false;
        }
        this.q++;
    }

    public String O(String str) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(getClass().getSimpleName());
        sb.append("@");
        sb.append(Integer.toHexString(hashCode()));
        sb.append(": ");
        if (this.d != -1) {
            sb.append("dur(");
            sb.append(this.d);
            sb.append(") ");
        }
        if (this.c != -1) {
            sb.append("dly(");
            sb.append(this.c);
            sb.append(") ");
        }
        if (this.e != null) {
            sb.append("interp(");
            sb.append(this.e);
            sb.append(") ");
        }
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        ArrayList arrayList2 = this.g;
        if (size > 0 || arrayList2.size() > 0) {
            sb.append("tgts(");
            if (arrayList.size() > 0) {
                for (int i = 0; i < arrayList.size(); i++) {
                    if (i > 0) {
                        sb.append(", ");
                    }
                    sb.append(arrayList.get(i));
                }
            }
            if (arrayList2.size() > 0) {
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    if (i2 > 0) {
                        sb.append(", ");
                    }
                    sb.append(arrayList2.get(i2));
                }
            }
            sb.append(")");
        }
        return sb.toString();
    }

    public void a(jp00 jp00Var) {
        ArrayList arrayList = this.u;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.u = arrayList;
        }
        arrayList.add(jp00Var);
    }

    public void b(View view) {
        this.g.add(view);
    }

    public void cancel() {
        ArrayList arrayList = this.o;
        int size = arrayList.size();
        Animator[] animatorArr = (Animator[]) arrayList.toArray(this.p);
        this.p = C;
        for (int i = size - 1; i >= 0; i--) {
            Animator animator = animatorArr[i];
            animatorArr[i] = null;
            animator.cancel();
        }
        this.p = animatorArr;
        z(this, vaz.e, false);
    }

    public void d(fq00 fq00Var) {
        dg4.P(fq00Var);
    }

    public final void e(View view, boolean z) {
        if (view == null) {
            return;
        }
        view.getId();
        if (view.getParent() instanceof ViewGroup) {
            fq00 fq00Var = new fq00(view);
            if (z) {
                g(fq00Var);
            } else {
                d(fq00Var);
            }
            fq00Var.c.add(this);
            f(fq00Var);
            if (z) {
                c(this.h, view, fq00Var);
            } else {
                c(this.i, view, fq00Var);
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                e(viewGroup.getChildAt(i), z);
            }
        }
    }

    public void f(fq00 fq00Var) {
        HashMap map = fq00Var.a;
        if (this.w == null || map.isEmpty()) {
            return;
        }
        this.w.getClass();
        String[] strArr = evg.s;
        for (int i = 0; i < 2; i++) {
            if (!map.containsKey(strArr[i])) {
                this.w.H(fq00Var);
                return;
            }
        }
    }

    public void g(fq00 fq00Var) {
        dg4.P(fq00Var);
    }

    public final void h(ViewGroup viewGroup, boolean z) {
        i(z);
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        ArrayList arrayList2 = this.g;
        if (size <= 0 && arrayList2.size() <= 0) {
            e(viewGroup, z);
            return;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            View viewFindViewById = viewGroup.findViewById(((Integer) arrayList.get(i)).intValue());
            if (viewFindViewById != null) {
                fq00 fq00Var = new fq00(viewFindViewById);
                if (z) {
                    g(fq00Var);
                } else {
                    d(fq00Var);
                }
                fq00Var.c.add(this);
                f(fq00Var);
                if (z) {
                    c(this.h, viewFindViewById, fq00Var);
                } else {
                    c(this.i, viewFindViewById, fq00Var);
                }
            }
        }
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            View view = (View) arrayList2.get(i2);
            fq00 fq00Var2 = new fq00(view);
            if (z) {
                g(fq00Var2);
            } else {
                d(fq00Var2);
            }
            fq00Var2.c.add(this);
            f(fq00Var2);
            if (z) {
                c(this.h, view, fq00Var2);
            } else {
                c(this.i, view, fq00Var2);
            }
        }
    }

    public final void i(boolean z) {
        if (z) {
            ((j52) this.h.b).clear();
            ((SparseArray) this.h.c).clear();
            ((qjj) this.h.d).a();
        } else {
            ((j52) this.i.b).clear();
            ((SparseArray) this.i.c).clear();
            ((qjj) this.i.d).a();
        }
    }

    @Override // 
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public lp00 clone() {
        try {
            lp00 lp00Var = (lp00) super.clone();
            lp00Var.v = new ArrayList();
            lp00Var.h = new opv(HttpConstants.CR);
            lp00Var.i = new opv(HttpConstants.CR);
            lp00Var.l = null;
            lp00Var.m = null;
            lp00Var.A = null;
            lp00Var.t = this;
            lp00Var.u = null;
            return lp00Var;
        } catch (CloneNotSupportedException e) {
            i1f.q(e);
            return null;
        }
    }

    public Animator k(ViewGroup viewGroup, fq00 fq00Var, fq00 fq00Var2) {
        return null;
    }

    public void l(ViewGroup viewGroup, opv opvVar, opv opvVar2, ArrayList arrayList, ArrayList arrayList2) {
        Animator animatorK;
        boolean z;
        int i;
        View view;
        fq00 fq00Var;
        Animator animator;
        j52 j52VarQ = q();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        boolean z2 = p().A != null;
        long jMin = Long.MAX_VALUE;
        int i2 = 0;
        while (i2 < size) {
            fq00 fq00Var2 = (fq00) arrayList.get(i2);
            fq00 fq00Var3 = (fq00) arrayList2.get(i2);
            if (fq00Var2 != null && !fq00Var2.c.contains(this)) {
                fq00Var2 = null;
            }
            if (fq00Var3 != null && !fq00Var3.c.contains(this)) {
                fq00Var3 = null;
            }
            if (!(fq00Var2 == null && fq00Var3 == null) && ((fq00Var2 == null || fq00Var3 == null || w(fq00Var2, fq00Var3)) && (animatorK = k(viewGroup, fq00Var2, fq00Var3)) != null)) {
                String str = this.b;
                if (fq00Var3 != null) {
                    view = fq00Var3.b;
                    Animator animator2 = animatorK;
                    String[] strArrS = s();
                    if (strArrS != null && strArrS.length > 0) {
                        fq00Var = new fq00(view);
                        z = z2;
                        i = i2;
                        fq00 fq00Var4 = (fq00) ((j52) opvVar2.b).get(view);
                        if (fq00Var4 != null) {
                            int i3 = 0;
                            while (i3 < strArrS.length) {
                                String str2 = strArrS[i3];
                                fq00Var.a.put(str2, fq00Var4.a.get(str2));
                                i3++;
                                strArrS = strArrS;
                            }
                        }
                        int i4 = j52VarQ.d;
                        for (int i5 = 0; i5 < i4; i5++) {
                            ap00 ap00Var = (ap00) j52VarQ.get((Animator) j52VarQ.h(i5));
                            if (ap00Var.c != null && ap00Var.a == view && ap00Var.b.equals(str) && ap00Var.c.equals(fq00Var)) {
                                animator2 = null;
                                break;
                            }
                        }
                    } else {
                        z = z2;
                        i = i2;
                        fq00Var = null;
                    }
                    animator = animator2;
                } else {
                    z = z2;
                    i = i2;
                    view = fq00Var2.b;
                    fq00Var = null;
                    animator = animatorK;
                }
                if (animator != null) {
                    evg evgVar = this.w;
                    if (evgVar != null) {
                        long jO = evgVar.O(viewGroup, this, fq00Var2, fq00Var3);
                        sparseIntArray.put(this.v.size(), (int) jO);
                        jMin = Math.min(jO, jMin);
                    }
                    long j = jMin;
                    ap00 ap00Var2 = new ap00(view, str, this, viewGroup.getWindowId(), fq00Var, animator);
                    Object obj = animator;
                    if (z) {
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.play(animator);
                        obj = animatorSet;
                    }
                    j52VarQ.put(obj, ap00Var2);
                    this.v.add(obj);
                    jMin = j;
                }
            } else {
                size = size;
                z = z2;
                i = i2;
            }
            i2 = i + 1;
            size = size;
            z2 = z;
        }
        if (sparseIntArray.size() != 0) {
            for (int i6 = 0; i6 < sparseIntArray.size(); i6++) {
                ap00 ap00Var3 = (ap00) j52VarQ.get((Animator) this.v.get(sparseIntArray.keyAt(i6)));
                ap00Var3.f.setStartDelay(ap00Var3.f.getStartDelay() + (((long) sparseIntArray.valueAt(i6)) - jMin));
            }
        }
    }

    public final void m() {
        int i = this.q - 1;
        this.q = i;
        if (i == 0) {
            z(this, vaz.d, false);
            for (int i2 = 0; i2 < ((qjj) this.h.d).i(); i2++) {
                View view = (View) ((qjj) this.h.d).j(i2);
                if (view != null) {
                    view.setHasTransientState(false);
                }
            }
            for (int i3 = 0; i3 < ((qjj) this.i.d).i(); i3++) {
                View view2 = (View) ((qjj) this.i.d).j(i3);
                if (view2 != null) {
                    view2.setHasTransientState(false);
                }
            }
            this.s = true;
        }
    }

    public long n() {
        return this.d;
    }

    public final fq00 o(View view, boolean z) {
        aq00 aq00Var = this.j;
        if (aq00Var != null) {
            return aq00Var.o(view, z);
        }
        ArrayList arrayList = z ? this.l : this.m;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            }
            fq00 fq00Var = (fq00) arrayList.get(i);
            if (fq00Var == null) {
                return null;
            }
            if (fq00Var.b == view) {
                break;
            }
            i++;
        }
        if (i >= 0) {
            return (fq00) (z ? this.m : this.l).get(i);
        }
        return null;
    }

    public final lp00 p() {
        aq00 aq00Var = this.j;
        return aq00Var != null ? aq00Var.p() : this;
    }

    public long r() {
        return this.c;
    }

    public String[] s() {
        return null;
    }

    public final fq00 t(View view, boolean z) {
        aq00 aq00Var = this.j;
        if (aq00Var != null) {
            return aq00Var.t(view, z);
        }
        return (fq00) ((j52) (z ? this.h : this.i).b).get(view);
    }

    public final String toString() {
        return O("");
    }

    public boolean u() {
        return !this.o.isEmpty();
    }

    public boolean v() {
        return this instanceof dg4;
    }

    public boolean w(fq00 fq00Var, fq00 fq00Var2) {
        if (fq00Var != null && fq00Var2 != null) {
            String[] strArrS = s();
            if (strArrS != null) {
                for (String str : strArrS) {
                    if (y(fq00Var, fq00Var2, str)) {
                        return true;
                    }
                }
            } else {
                Iterator it = fq00Var.a.keySet().iterator();
                while (it.hasNext()) {
                    if (y(fq00Var, fq00Var2, (String) it.next())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean x(View view) {
        int id = view.getId();
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        ArrayList arrayList2 = this.g;
        return (size == 0 && arrayList2.size() == 0) || arrayList.contains(Integer.valueOf(id)) || arrayList2.contains(view);
    }

    public final void z(lp00 lp00Var, vaz vazVar, boolean z) {
        lp00 lp00Var2 = this.t;
        if (lp00Var2 != null) {
            lp00Var2.z(lp00Var, vazVar, z);
        }
        ArrayList arrayList = this.u;
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int size = this.u.size();
        jp00[] jp00VarArr = this.n;
        if (jp00VarArr == null) {
            jp00VarArr = new jp00[size];
        }
        this.n = null;
        jp00[] jp00VarArr2 = (jp00[]) this.u.toArray(jp00VarArr);
        for (int i = 0; i < size; i++) {
            vazVar.q(jp00VarArr2[i], lp00Var, z);
            jp00VarArr2[i] = null;
        }
        this.n = jp00VarArr2;
    }
}
