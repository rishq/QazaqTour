package defpackage;

import android.animation.Animator;
import android.os.Build;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowId;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class wp00 implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {
    public final lp00 b;
    public final ViewGroup c;

    public wp00(lp00 lp00Var, ViewGroup viewGroup) {
        this.b = lp00Var;
        this.c = viewGroup;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0221  */
    /* JADX WARN: Code duplicated, block: B:102:0x022d  */
    /* JADX WARN: Code duplicated, block: B:106:0x0244  */
    /* JADX WARN: Code duplicated, block: B:138:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:140:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:144:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:146:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:148:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:14:0x004e  */
    /* JADX WARN: Code duplicated, block: B:150:0x030c  */
    /* JADX WARN: Code duplicated, block: B:153:0x031e  */
    /* JADX WARN: Code duplicated, block: B:155:0x0325  */
    /* JADX WARN: Code duplicated, block: B:157:0x0328  */
    /* JADX WARN: Code duplicated, block: B:159:0x0338 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:162:0x01eb A[EDGE_INSN: B:162:0x01eb->B:89:0x01eb BREAK  A[LOOP:1: B:19:0x0087->B:88:0x01e4], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:17:0x0058 A[LOOP:0: B:15:0x0052->B:17:0x0058, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:194:0x020b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:211:0x02de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:213:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:21:0x008d  */
    /* JADX WARN: Code duplicated, block: B:23:0x0091 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x0093  */
    /* JADX WARN: Code duplicated, block: B:26:0x0096  */
    /* JADX WARN: Code duplicated, block: B:29:0x009e  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:46:0x0100  */
    /* JADX WARN: Code duplicated, block: B:48:0x0112  */
    /* JADX WARN: Code duplicated, block: B:61:0x0155  */
    /* JADX WARN: Code duplicated, block: B:63:0x0165  */
    /* JADX WARN: Code duplicated, block: B:76:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:78:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:92:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:94:0x0200  */
    /* JADX WARN: Code duplicated, block: B:99:0x0213  */
    /* JADX WARN: Instruction removed from duplicated block: B:148:0x02fd, please report this as an issue */
    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        ArrayList arrayList;
        lp00 lp00Var;
        int i;
        opv opvVar;
        opv opvVar2;
        j52 j52Var;
        j52 j52Var2;
        int i2;
        int[] iArr;
        boolean z;
        int i3;
        int i4;
        j52 j52VarQ;
        ArrayList arrayList2;
        int i5;
        int i6;
        fp00 fp00Var;
        byte b;
        lp00 lp00Var2;
        Animator animator;
        ap00 ap00Var;
        fq00 fq00Var;
        fq00 fq00Var2;
        int i7;
        boolean z2;
        int i8;
        int i9;
        View view;
        fq00 fq00Var3;
        j52 j52Var3;
        int i10;
        int i11;
        View view2;
        View view3;
        SparseArray sparseArray;
        int size;
        int i12;
        View view4;
        View view5;
        qjj qjjVar;
        int i13;
        int i14;
        View view6;
        boolean z3;
        int i15;
        Iterator it;
        ViewGroup viewGroup = this.c;
        viewGroup.getViewTreeObserver().removeOnPreDrawListener(this);
        viewGroup.removeOnAttachStateChangeListener(this);
        boolean z4 = true;
        if (!xp00.c.remove(viewGroup)) {
            return true;
        }
        j52 j52VarB = xp00.b();
        ArrayList arrayList3 = (ArrayList) j52VarB.get(viewGroup);
        if (arrayList3 != null) {
            arrayList = arrayList3.size() > 0 ? new ArrayList(arrayList3) : null;
            lp00Var = this.b;
            arrayList3.add(lp00Var);
            lp00Var.a(new vp00(this, j52VarB));
            i = 0;
            lp00Var.h(viewGroup, false);
            if (arrayList != null) {
                it = arrayList.iterator();
                while (it.hasNext()) {
                    ((lp00) it.next()).E(viewGroup);
                }
            }
            lp00Var.l = new ArrayList();
            lp00Var.m = new ArrayList();
            opvVar = lp00Var.h;
            opvVar2 = lp00Var.i;
            j52Var = new j52((j52) opvVar.b);
            j52Var2 = new j52((j52) opvVar2.b);
            i2 = 0;
            while (true) {
                iArr = lp00Var.k;
                if (i2 < iArr.length) {
                    break;
                }
                i7 = iArr[i2];
                if (i7 != z4) {
                    z2 = z4;
                    i8 = i2;
                    for (i9 = j52Var.d - 1; i9 >= 0; i9--) {
                        view = (View) j52Var.h(i9);
                        if (view == null && lp00Var.x(view) && (fq00Var3 = (fq00) j52Var2.remove(view)) != null && lp00Var.x(fq00Var3.b)) {
                            lp00Var.l.add((fq00) j52Var.j(i9));
                            lp00Var.m.add(fq00Var3);
                        }
                    }
                } else if (i7 != 2) {
                    z2 = z4;
                    i8 = i2;
                    j52Var3 = (j52) opvVar.e;
                    j52 j52Var4 = (j52) opvVar2.e;
                    i10 = j52Var3.d;
                    for (i11 = 0; i11 < i10; i11++) {
                        view2 = (View) j52Var3.l(i11);
                        if (view2 == null && lp00Var.x(view2) && (view3 = (View) j52Var4.get((String) j52Var3.h(i11))) != null && lp00Var.x(view3)) {
                            fq00 fq00Var4 = (fq00) j52Var.get(view2);
                            fq00 fq00Var5 = (fq00) j52Var2.get(view3);
                            if (fq00Var4 != null && fq00Var5 != null) {
                                lp00Var.l.add(fq00Var4);
                                lp00Var.m.add(fq00Var5);
                                j52Var.remove(view2);
                                j52Var2.remove(view3);
                            }
                        }
                    }
                } else if (i7 != 3) {
                    if (i7 == 4) {
                        qjjVar = (qjj) opvVar.d;
                        qjj qjjVar2 = (qjj) opvVar2.d;
                        i13 = qjjVar.i();
                        i14 = i;
                        while (i14 < i13) {
                            view6 = (View) qjjVar.j(i14);
                            if (view6 == null && lp00Var.x(view6)) {
                                i15 = i2;
                                View view7 = (View) qjjVar2.c(qjjVar.f(i14));
                                if (view7 == null || !lp00Var.x(view7)) {
                                    z3 = z4;
                                } else {
                                    fq00 fq00Var6 = (fq00) j52Var.get(view6);
                                    z3 = z4;
                                    fq00 fq00Var7 = (fq00) j52Var2.get(view7);
                                    if (fq00Var6 != null && fq00Var7 != null) {
                                        lp00Var.l.add(fq00Var6);
                                        lp00Var.m.add(fq00Var7);
                                        j52Var.remove(view6);
                                        j52Var2.remove(view7);
                                    }
                                }
                            } else {
                                z3 = z4;
                                i15 = i2;
                            }
                            i14++;
                            i2 = i15;
                            z4 = z3;
                        }
                    }
                    z2 = z4;
                    i8 = i2;
                } else {
                    z2 = z4;
                    i8 = i2;
                    sparseArray = (SparseArray) opvVar.c;
                    SparseArray sparseArray2 = (SparseArray) opvVar2.c;
                    size = sparseArray.size();
                    for (i12 = 0; i12 < size; i12++) {
                        view4 = (View) sparseArray.valueAt(i12);
                        if (view4 == null && lp00Var.x(view4) && (view5 = (View) sparseArray2.get(sparseArray.keyAt(i12))) != null && lp00Var.x(view5)) {
                            fq00 fq00Var8 = (fq00) j52Var.get(view4);
                            fq00 fq00Var9 = (fq00) j52Var2.get(view5);
                            if (fq00Var8 != null && fq00Var9 != null) {
                                lp00Var.l.add(fq00Var8);
                                lp00Var.m.add(fq00Var9);
                                j52Var.remove(view4);
                                j52Var2.remove(view5);
                            }
                        }
                    }
                }
                i2 = i8 + 1;
                z4 = z2;
                i = 0;
            }
            z = z4;
            for (i3 = 0; i3 < j52Var.d; i3++) {
                fq00Var2 = (fq00) j52Var.l(i3);
                if (lp00Var.x(fq00Var2.b)) {
                    lp00Var.l.add(fq00Var2);
                    lp00Var.m.add(null);
                }
            }
            for (i4 = 0; i4 < j52Var2.d; i4++) {
                fq00Var = (fq00) j52Var2.l(i4);
                if (lp00Var.x(fq00Var.b)) {
                    lp00Var.m.add(fq00Var);
                    lp00Var.l.add(null);
                }
            }
            j52VarQ = lp00.q();
            int i16 = j52VarQ.d;
            WindowId windowId = viewGroup.getWindowId();
            arrayList2 = new ArrayList();
            i5 = i16 - 1;
            while (i5 >= 0) {
                animator = (Animator) j52VarQ.h(i5);
                if (animator == null && (ap00Var = (ap00) j52VarQ.get(animator)) != null) {
                    lp00 lp00Var3 = ap00Var.e;
                    View view8 = ap00Var.a;
                    if (view8 != null && windowId.equals(ap00Var.d)) {
                        fq00 fq00Var10 = ap00Var.c;
                        boolean z5 = z;
                        fq00 fq00VarT = lp00Var.t(view8, z5);
                        fq00 fq00VarO = lp00Var.o(view8, z5);
                        if (fq00VarT == null && fq00VarO == null) {
                            fq00VarO = (fq00) ((j52) lp00Var.i.b).get(view8);
                        }
                        if ((fq00VarT != null || fq00VarO != null) && lp00Var3.w(fq00Var10, fq00VarO)) {
                            lp00 lp00VarP = lp00Var3.p();
                            ArrayList arrayList4 = lp00Var3.o;
                            if (lp00VarP.A != null) {
                                animator.cancel();
                                arrayList4.remove(animator);
                                j52VarQ.j(i5);
                                if (arrayList4.size() == 0) {
                                    arrayList2.add(lp00Var3);
                                }
                            } else if (animator.isRunning() || animator.isStarted()) {
                                animator.cancel();
                            } else {
                                j52VarQ.j(i5);
                            }
                        }
                    }
                }
                i5--;
                z = true;
            }
            for (i6 = 0; i6 < arrayList2.size(); i6++) {
                lp00Var2 = (lp00) arrayList2.get(i6);
                lp00Var2.z(lp00Var2, vaz.e, false);
                if (!lp00Var2.s) {
                    lp00Var2.s = true;
                    lp00Var2.z(lp00Var2, vaz.d, false);
                }
            }
            lp00Var.l(viewGroup, lp00Var.h, lp00Var.i, lp00Var.l, lp00Var.m);
            if (lp00Var.A == null) {
                lp00Var.F();
                return true;
            }
            if (Build.VERSION.SDK_INT >= 34) {
                return true;
            }
            lp00Var.B();
            fp00 fp00Var2 = lp00Var.A;
            aq00 aq00Var = fp00Var2.h;
            long j = aq00Var.z == 0 ? 1L : 0L;
            aq00Var.G(j, fp00Var2.a);
            fp00Var2.a = j;
            fp00Var = lp00Var.A;
            fp00Var.b = true;
            b = fp00Var.d;
            if (b == 1) {
                fp00Var.d = (byte) 0;
                fp00Var.h();
                return true;
            }
            if (b == 2) {
                return true;
            }
            fp00Var.d = (byte) 0;
            fp00Var.g = fp00Var.g;
            fp00Var.i();
            fp00Var.e.a(0.0f);
            return true;
        }
        arrayList3 = new ArrayList();
        j52VarB.put(viewGroup, arrayList3);
        lp00Var = this.b;
        arrayList3.add(lp00Var);
        lp00Var.a(new vp00(this, j52VarB));
        i = 0;
        lp00Var.h(viewGroup, false);
        if (arrayList != null) {
            it = arrayList.iterator();
            while (it.hasNext()) {
                ((lp00) it.next()).E(viewGroup);
            }
        }
        lp00Var.l = new ArrayList();
        lp00Var.m = new ArrayList();
        opvVar = lp00Var.h;
        opvVar2 = lp00Var.i;
        j52Var = new j52((j52) opvVar.b);
        j52Var2 = new j52((j52) opvVar2.b);
        i2 = 0;
        while (true) {
            iArr = lp00Var.k;
            if (i2 < iArr.length) {
                break;
                break;
            }
            i7 = iArr[i2];
            if (i7 != z4) {
                z2 = z4;
                i8 = i2;
                while (i9 >= 0) {
                    view = (View) j52Var.h(i9);
                    if (view == null) {
                    }
                }
            } else if (i7 != 2) {
                z2 = z4;
                i8 = i2;
                j52Var3 = (j52) opvVar.e;
                j52 j52Var5 = (j52) opvVar2.e;
                i10 = j52Var3.d;
                while (i11 < i10) {
                    view2 = (View) j52Var3.l(i11);
                    if (view2 == null) {
                    }
                }
            } else if (i7 != 3) {
                if (i7 == 4) {
                    qjjVar = (qjj) opvVar.d;
                    qjj qjjVar3 = (qjj) opvVar2.d;
                    i13 = qjjVar.i();
                    i14 = i;
                    while (i14 < i13) {
                        view6 = (View) qjjVar.j(i14);
                        if (view6 == null) {
                            z3 = z4;
                            i15 = i2;
                        } else {
                            z3 = z4;
                            i15 = i2;
                        }
                        i14++;
                        i2 = i15;
                        z4 = z3;
                    }
                }
                z2 = z4;
                i8 = i2;
            } else {
                z2 = z4;
                i8 = i2;
                sparseArray = (SparseArray) opvVar.c;
                SparseArray sparseArray3 = (SparseArray) opvVar2.c;
                size = sparseArray.size();
                while (i12 < size) {
                    view4 = (View) sparseArray.valueAt(i12);
                    if (view4 == null) {
                    }
                }
            }
            i2 = i8 + 1;
            z4 = z2;
            i = 0;
        }
        z = z4;
        while (i3 < j52Var.d) {
            fq00Var2 = (fq00) j52Var.l(i3);
            if (lp00Var.x(fq00Var2.b)) {
                lp00Var.l.add(fq00Var2);
                lp00Var.m.add(null);
            }
        }
        while (i4 < j52Var2.d) {
            fq00Var = (fq00) j52Var2.l(i4);
            if (lp00Var.x(fq00Var.b)) {
                lp00Var.m.add(fq00Var);
                lp00Var.l.add(null);
            }
        }
        j52VarQ = lp00.q();
        int i17 = j52VarQ.d;
        WindowId windowId2 = viewGroup.getWindowId();
        arrayList2 = new ArrayList();
        i5 = i17 - 1;
        while (i5 >= 0) {
            animator = (Animator) j52VarQ.h(i5);
            if (animator == null) {
            }
            i5--;
            z = true;
        }
        while (i6 < arrayList2.size()) {
            lp00Var2 = (lp00) arrayList2.get(i6);
            lp00Var2.z(lp00Var2, vaz.e, false);
            if (!lp00Var2.s) {
                lp00Var2.s = true;
                lp00Var2.z(lp00Var2, vaz.d, false);
            }
        }
        lp00Var.l(viewGroup, lp00Var.h, lp00Var.i, lp00Var.l, lp00Var.m);
        if (lp00Var.A == null) {
            lp00Var.F();
            return true;
        }
        if (Build.VERSION.SDK_INT >= 34) {
            return true;
        }
        lp00Var.B();
        fp00 fp00Var3 = lp00Var.A;
        aq00 aq00Var2 = fp00Var3.h;
        if (aq00Var2.z == 0) {
        }
        aq00Var2.G(j, fp00Var3.a);
        fp00Var3.a = j;
        fp00Var = lp00Var.A;
        fp00Var.b = true;
        b = fp00Var.d;
        if (b == 1) {
            fp00Var.d = (byte) 0;
            fp00Var.h();
            return true;
        }
        if (b == 2) {
            return true;
        }
        fp00Var.d = (byte) 0;
        fp00Var.g = fp00Var.g;
        fp00Var.i();
        fp00Var.e.a(0.0f);
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        ViewGroup viewGroup = this.c;
        viewGroup.getViewTreeObserver().removeOnPreDrawListener(this);
        viewGroup.removeOnAttachStateChangeListener(this);
        xp00.c.remove(viewGroup);
        ArrayList arrayList = (ArrayList) xp00.b().get(viewGroup);
        if (arrayList != null && arrayList.size() > 0) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((lp00) it.next()).E(viewGroup);
            }
        }
        this.b.i(true);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
