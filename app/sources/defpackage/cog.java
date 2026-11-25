package defpackage;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import androidx.compose.runtime.b;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class cog extends bi4 implements Runnable, x3o, View.OnAttachStateChangeListener {
    public boolean e;
    public int f;
    public i530 g;
    public final nhl h;
    public final hqw i;
    public final ygl j;
    public final SnapshotStateList k;

    public cog() {
        super(1);
        nhl nhlVar = new nhl(9);
        r530.a.getClass();
        nhlVar.l(q530.b, new h630("caption bar"));
        nhlVar.l(q530.c, new h630("display cutout"));
        nhlVar.l(q530.d, new h630("ime"));
        nhlVar.l(q530.e, new h630("mandatory system gestures"));
        nhlVar.l(q530.f, new h630("navigation bars"));
        nhlVar.l(q530.g, new h630("status bars"));
        nhlVar.l(q530.h, new h630("system gestures"));
        nhlVar.l(q530.i, new h630("tappable element"));
        nhlVar.l(q530.j, new h630("waterfall"));
        this.h = nhlVar;
        this.i = b.b(0);
        this.j = new ygl(4);
        this.k = new SnapshotStateList();
    }

    public final void I(i530 i530Var) {
        char c;
        char c2;
        boolean z;
        char c3;
        boolean z2;
        boolean z3;
        long j;
        boolean z4;
        boolean z5;
        long[] jArr;
        int[] iArr;
        Object[] objArr;
        Object[] objArr2;
        int i;
        jgl jglVar = t530.a;
        int[] iArr2 = jglVar.b;
        Object[] objArr3 = jglVar.c;
        long[] jArr2 = jglVar.a;
        int length = jArr2.length - 2;
        if (length >= 0) {
            int i2 = 0;
            z2 = false;
            z3 = false;
            c = 16;
            c2 = ' ';
            while (true) {
                long j2 = jArr2[i2];
                z = true;
                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = 8;
                    int i4 = 8 - ((~(i2 - length)) >>> 31);
                    int i5 = 0;
                    c3 = '0';
                    while (i5 < i4) {
                        if ((j2 & 255) < 128) {
                            int i6 = (i2 << 3) + i5;
                            int i7 = iArr2[i6];
                            r530 r530Var = (r530) objArr3[i6];
                            zng zngVarI = i530Var.a.i(i7);
                            long j3 = (((long) zngVarI.a) << 48) | (((long) zngVarI.b) << 32) | (((long) zngVarI.c) << 16) | ((long) zngVarI.d);
                            Object objG = this.h.g(r530Var);
                            objG.getClass();
                            h630 h630Var = (h630) objG;
                            if (!syi.E(j3, h630Var.h)) {
                                h630Var.h = j3;
                                z2 = true;
                                if (!syi.E(j3, 0L)) {
                                    z3 = true;
                                }
                            }
                            if (i7 != 8) {
                                zng zngVarJ = i530Var.a.j(i7);
                                objArr2 = objArr3;
                                long j4 = (((long) zngVarJ.b) << 32) | (((long) zngVarJ.a) << 48) | (((long) zngVarJ.c) << 16) | ((long) zngVarJ.d);
                                if (!syi.E(h630Var.i, j4)) {
                                    h630Var.i = j4;
                                    z2 = true;
                                    if (!syi.E(j4, 0L)) {
                                        z3 = true;
                                    }
                                }
                            } else {
                                objArr2 = objArr3;
                            }
                            ((nqw) h630Var.a).setValue(Boolean.valueOf(i530Var.a.u(i7)));
                            i = 8;
                        } else {
                            objArr2 = objArr3;
                            i = i3;
                        }
                        j2 >>= i;
                        i5++;
                        i3 = i;
                        objArr3 = objArr2;
                        jArr2 = jArr2;
                        iArr2 = iArr2;
                    }
                    jArr = jArr2;
                    iArr = iArr2;
                    objArr = objArr3;
                    if (i4 != i3) {
                        break;
                    }
                } else {
                    jArr = jArr2;
                    iArr = iArr2;
                    objArr = objArr3;
                    c3 = '0';
                }
                if (i2 == length) {
                    break;
                }
                i2++;
                objArr3 = objArr;
                jArr2 = jArr;
                iArr2 = iArr;
            }
        } else {
            c = 16;
            c2 = ' ';
            z = true;
            c3 = '0';
            z2 = false;
            z3 = false;
        }
        ui9 ui9VarH = i530Var.a.h();
        if (ui9VarH == null) {
            j = 0;
        } else {
            zng zngVarA = ui9VarH.a();
            j = (((long) zngVarA.a) << c3) | (((long) zngVarA.b) << c2) | (((long) zngVarA.c) << c) | ((long) zngVarA.d);
        }
        nhl nhlVar = this.h;
        r530.a.getClass();
        Object objG2 = nhlVar.g(q530.j);
        objG2.getClass();
        h630 h630Var2 = (h630) objG2;
        ((nqw) h630Var2.a).setValue(Boolean.valueOf(!syi.E(j, 0L)));
        if (!syi.E(h630Var2.h, j)) {
            h630Var2.h = j;
            h630Var2.i = j;
            z2 = z;
            if (!syi.E(j, 0L)) {
                z3 = z2;
            }
        }
        if (ui9VarH == null) {
            ygl yglVar = this.j;
            if (yglVar.b > 0) {
                yglVar.d();
                this.k.clear();
                z2 = z;
            }
        } else {
            List<Rect> boundingRects = ui9VarH.a.getBoundingRects();
            int size = boundingRects.size();
            ygl yglVar2 = this.j;
            if (size < yglVar2.b) {
                yglVar2.n(boundingRects.size(), this.j.b);
                this.k.p(boundingRects.size(), this.k.size());
                z2 = z;
            } else {
                int size2 = boundingRects.size() - this.j.b;
                int i8 = 0;
                while (i8 < size2) {
                    ygl yglVar3 = this.j;
                    yglVar3.a(b.d(boundingRects.get(yglVar3.b), vlf.t));
                    this.k.add(new tmg("display cutout rect " + this.j.b));
                    i8++;
                    z2 = z;
                }
            }
            List<Rect> list = boundingRects;
            int size3 = list.size();
            for (int i9 = 0; i9 < size3; i9++) {
                Rect rect = boundingRects.get(i9);
                uhl uhlVar = (uhl) this.j.g(i9);
                if (!Intrinsics.f(uhlVar.getValue(), rect)) {
                    uhlVar.setValue(rect);
                    z2 = z;
                }
            }
            if (!list.isEmpty()) {
                z3 = z;
            }
        }
        if ((z3 || this.i.g() != 0) && z2) {
            hqw hqwVar = this.i;
            hqwVar.h(hqwVar.g() + 1);
            synchronized (cqw.c) {
                ohl ohlVar = cqw.j.h;
                z4 = (ohlVar == null || ohlVar.h() != (z5 = z)) ? false : z5;
            }
            if (z4) {
                cqw.c();
            }
        }
    }

    @Override // defpackage.x3o
    public final i530 K(i530 i530Var, View view) {
        if (this.e) {
            this.g = i530Var;
            if (Build.VERSION.SDK_INT == 30) {
                view.post(this);
                return i530Var;
            }
        } else if (this.f == 0) {
            I(i530Var);
        }
        return i530Var;
    }

    @Override // defpackage.bi4
    public final void f(o430 o430Var) {
        boolean z = false;
        this.e = false;
        int iD = o430Var.a.d();
        this.f &= ~iD;
        this.g = null;
        r530 r530Var = (r530) t530.a.b(iD);
        if (r530Var != null) {
            Object objG = this.h.g(r530Var);
            objG.getClass();
            h630 h630Var = (h630) objG;
            h630Var.c.h(0.0f);
            h630Var.e.h(1.0f);
            h630Var.d.h(0L);
            h630Var.c.h(0.0f);
            ((nqw) h630Var.b).setValue(Boolean.FALSE);
            h630Var.j = -1L;
            h630Var.k = -1L;
            hqw hqwVar = this.i;
            hqwVar.h(hqwVar.g() + 1);
            synchronized (cqw.c) {
                ohl ohlVar = cqw.j.h;
                if (ohlVar != null && ohlVar.h()) {
                    z = true;
                }
            }
            if (z) {
                cqw.c();
            }
        }
    }

    @Override // defpackage.bi4
    public final void g(o430 o430Var) {
        this.e = true;
    }

    @Override // defpackage.bi4
    public final i530 h(i530 i530Var, List list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            o430 o430Var = (o430) list.get(i);
            r530 r530Var = (r530) t530.a.b(o430Var.a.d());
            if (r530Var != null) {
                Object objG = this.h.g(r530Var);
                objG.getClass();
                h630 h630Var = (h630) objG;
                if (((Boolean) ((nqw) h630Var.b).getValue()).booleanValue()) {
                    n430 n430Var = o430Var.a;
                    h630Var.c.h(n430Var.c());
                    h630Var.e.h(n430Var.a());
                    h630Var.d.h(n430Var.b());
                }
            }
        }
        I(i530Var);
        return i530Var;
    }

    @Override // defpackage.bi4
    public final z930 i(o430 o430Var, z930 z930Var) {
        i530 i530Var = this.g;
        boolean z = false;
        this.e = false;
        this.g = null;
        if (o430Var.a.b() > 0 && i530Var != null) {
            int iD = o430Var.a.d();
            this.f |= iD;
            r530 r530Var = (r530) t530.a.b(iD);
            if (r530Var != null) {
                Object objG = this.h.g(r530Var);
                objG.getClass();
                h630 h630Var = (h630) objG;
                zng zngVarI = i530Var.a.i(iD);
                long j = (((long) zngVarI.a) << 48) | (((long) zngVarI.b) << 32) | (((long) zngVarI.c) << 16) | ((long) zngVarI.d);
                long j2 = h630Var.h;
                if (!syi.E(j, j2)) {
                    h630Var.j = j2;
                    h630Var.k = j;
                    ((nqw) h630Var.b).setValue(Boolean.TRUE);
                    n430 n430Var = o430Var.a;
                    h630Var.c.h(n430Var.c());
                    h630Var.e.h(n430Var.a());
                    h630Var.d.h(n430Var.b());
                    hqw hqwVar = this.i;
                    hqwVar.h(hqwVar.g() + 1);
                    synchronized (cqw.c) {
                        ohl ohlVar = cqw.j.h;
                        if (ohlVar != null && ohlVar.h()) {
                            z = true;
                        }
                    }
                    if (z) {
                        cqw.c();
                        return z930Var;
                    }
                }
            }
        }
        return z930Var;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 != null) {
            view = view2;
        }
        WeakHashMap weakHashMap = tj20.a;
        lj20.c(view, this);
        o430.a(view, this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 != null) {
            view = view2;
        }
        WeakHashMap weakHashMap = tj20.a;
        lj20.c(view, null);
        o430.a(view, null);
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.e) {
            this.f = 0;
            this.e = false;
            i530 i530Var = this.g;
            if (i530Var != null) {
                I(i530Var);
                this.g = null;
            }
        }
    }
}
