package defpackage;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.os.Build;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class v33 implements ht9, p33, rhh {
    public float A;
    public BlurMaskFilter B;
    public mnh C;
    public final Path a = new Path();
    public final Matrix b = new Matrix();
    public final Matrix c = new Matrix();
    public final mnh d = new mnh(1);
    public final mnh e;
    public final mnh f;
    public final mnh g;
    public final mnh h;
    public final RectF i;
    public final RectF j;
    public final RectF k;
    public final RectF l;
    public final RectF m;
    public final Matrix n;
    public final ylj o;
    public final rrh p;
    public final xme q;
    public final ecd r;
    public v33 s;
    public v33 t;
    public List u;
    public final ArrayList v;
    public final eo00 w;
    public boolean x;
    public boolean y;
    public mnh z;

    public v33(ylj yljVar, rrh rrhVar) {
        PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
        this.e = new mnh(mode);
        PorterDuff.Mode mode2 = PorterDuff.Mode.DST_OUT;
        this.f = new mnh(mode2);
        mnh mnhVar = new mnh(1);
        this.g = mnhVar;
        PorterDuff.Mode mode3 = PorterDuff.Mode.CLEAR;
        mnh mnhVar2 = new mnh();
        mnhVar2.setXfermode(new PorterDuffXfermode(mode3));
        this.h = mnhVar2;
        this.i = new RectF();
        this.j = new RectF();
        this.k = new RectF();
        this.l = new RectF();
        this.m = new RectF();
        this.n = new Matrix();
        this.v = new ArrayList();
        this.x = true;
        this.A = 0.0f;
        this.o = yljVar;
        this.p = rrhVar;
        List list = rrhVar.h;
        if (rrhVar.u == prh.INVERT) {
            mnhVar.setXfermode(new PorterDuffXfermode(mode2));
        } else {
            mnhVar.setXfermode(new PorterDuffXfermode(mode));
        }
        pb1 pb1Var = rrhVar.i;
        pb1Var.getClass();
        eo00 eo00Var = new eo00(pb1Var);
        this.w = eo00Var;
        eo00Var.b(this);
        if (list != null && !list.isEmpty()) {
            xme xmeVar = new xme(list);
            this.q = xmeVar;
            Iterator it = xmeVar.p().iterator();
            while (it.hasNext()) {
                ((t33) it.next()).a(this);
            }
            for (t33 t33Var : this.q.r()) {
                f(t33Var);
                t33Var.a(this);
            }
        }
        rrh rrhVar2 = this.p;
        if (rrhVar2.t.isEmpty()) {
            if (true != this.x) {
                this.x = true;
                this.o.invalidateSelf();
                return;
            }
            return;
        }
        ecd ecdVar = new ecd(rrhVar2.t);
        this.r = ecdVar;
        ecdVar.b = true;
        ecdVar.a(new do00(this, (byte) 3));
        boolean z = ((Float) this.r.f()).floatValue() == 1.0f;
        if (z != this.x) {
            this.x = z;
            this.o.invalidateSelf();
        }
        f(this.r);
    }

    @Override // defpackage.p33
    public final void a() {
        this.o.invalidateSelf();
    }

    @Override // defpackage.rhh
    public final void c(qhh qhhVar, int i, ArrayList arrayList, qhh qhhVar2) {
        v33 v33Var = this.s;
        rrh rrhVar = this.p;
        if (v33Var != null) {
            String str = v33Var.p.c;
            qhh qhhVar3 = new qhh(qhhVar2);
            qhhVar3.a.add(str);
            if (qhhVar.a(i, this.s.p.c)) {
                v33 v33Var2 = this.s;
                qhh qhhVar4 = new qhh(qhhVar3);
                qhhVar4.b = v33Var2;
                arrayList.add(qhhVar4);
            }
            if (qhhVar.c(i, this.s.p.c) && qhhVar.d(i, rrhVar.c)) {
                this.s.n(qhhVar, qhhVar.b(i, this.s.p.c) + i, arrayList, qhhVar3);
            }
        }
        String str2 = rrhVar.c;
        String str3 = rrhVar.c;
        if (qhhVar.c(i, str2)) {
            if (!"__container".equals(str3)) {
                qhh qhhVar5 = new qhh(qhhVar2);
                qhhVar5.a.add(str3);
                if (qhhVar.a(i, str3)) {
                    qhh qhhVar6 = new qhh(qhhVar5);
                    qhhVar6.b = this;
                    arrayList.add(qhhVar6);
                }
                qhhVar2 = qhhVar5;
            }
            if (qhhVar.d(i, str3)) {
                n(qhhVar, qhhVar.b(i, str3) + i, arrayList, qhhVar2);
            }
        }
    }

    public void d(s39 s39Var, Object obj) {
        this.w.c(s39Var, obj);
    }

    @Override // defpackage.ht9
    public void e(RectF rectF, Matrix matrix, boolean z) {
        this.i.set(0.0f, 0.0f, 0.0f, 0.0f);
        h();
        Matrix matrix2 = this.n;
        matrix2.set(matrix);
        if (z) {
            List list = this.u;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    matrix2.preConcat(((v33) this.u.get(size)).w.e());
                }
            } else {
                v33 v33Var = this.t;
                if (v33Var != null) {
                    matrix2.preConcat(v33Var.w.e());
                }
            }
        }
        matrix2.preConcat(this.w.e());
    }

    public final void f(t33 t33Var) {
        if (t33Var == null) {
            return;
        }
        this.v.add(t33Var);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0285  */
    /* JADX WARN: Code duplicated, block: B:101:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:103:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:104:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:105:0x0300  */
    /* JADX WARN: Code duplicated, block: B:107:0x0303  */
    /* JADX WARN: Code duplicated, block: B:110:0x0316  */
    /* JADX WARN: Code duplicated, block: B:111:0x0341  */
    /* JADX WARN: Code duplicated, block: B:112:0x0352  */
    /* JADX WARN: Code duplicated, block: B:115:0x035e  */
    /* JADX WARN: Code duplicated, block: B:118:0x0369  */
    /* JADX WARN: Code duplicated, block: B:121:0x037d A[LOOP:2: B:116:0x035f->B:121:0x037d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:127:0x0396  */
    /* JADX WARN: Code duplicated, block: B:140:0x0380 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:141:0x0251 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x0207  */
    /* JADX WARN: Code duplicated, block: B:88:0x0217  */
    /* JADX WARN: Code duplicated, block: B:90:0x0244  */
    /* JADX WARN: Code duplicated, block: B:92:0x024b  */
    /* JADX WARN: Code duplicated, block: B:94:0x024e  */
    /* JADX WARN: Code duplicated, block: B:97:0x0255  */
    /* JADX WARN: Code duplicated, block: B:99:0x025b  */
    @Override // defpackage.ht9
    public final void g(Canvas canvas, Matrix matrix, int i, yt9 yt9Var) {
        xme xmeVar;
        float f;
        int i2;
        mnh mnhVar;
        float f2;
        int i3;
        Paint paint;
        int i4;
        rkk rkkVar;
        t33 t33Var;
        t33 t33Var2;
        int i5;
        int i6;
        Paint paint2;
        Integer num;
        Canvas canvas2 = canvas;
        h82 h82Var = fnh.a;
        if (this.x) {
            rrh rrhVar = this.p;
            boolean z = rrhVar.v;
            hnh hnhVar = rrhVar.y;
            if (z) {
                return;
            }
            h();
            Matrix matrix2 = this.b;
            matrix2.reset();
            matrix2.set(matrix);
            for (int size = this.u.size() - 1; size >= 0; size--) {
                matrix2.preConcat(((v33) this.u.get(size)).w.e());
            }
            h82 h82Var2 = fnh.a;
            eo00 eo00Var = this.w;
            t33 t33Var3 = eo00Var.p;
            int iIntValue = (int) ((((i / 255.0f) * ((t33Var3 == null || (num = (Integer) t33Var3.f()) == null) ? 100 : num.intValue())) / 100.0f) * 255.0f);
            if (this.s == null && !k() && hnhVar == hnh.NORMAL) {
                matrix2.preConcat(eo00Var.e());
                i(canvas2, matrix2, iIntValue, yt9Var);
                l();
                return;
            }
            RectF rectF = this.i;
            e(rectF, matrix2, false);
            if (this.s != null && rrhVar.u != prh.INVERT) {
                RectF rectF2 = this.l;
                rectF2.set(0.0f, 0.0f, 0.0f, 0.0f);
                this.s.e(rectF2, matrix, true);
                if (!rectF.intersect(rectF2)) {
                    rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
                }
            }
            matrix2.preConcat(eo00Var.e());
            RectF rectF3 = this.k;
            rectF3.set(0.0f, 0.0f, 0.0f, 0.0f);
            boolean zK = k();
            xme xmeVar2 = this.q;
            Path path = this.a;
            if (zK) {
                int size2 = xmeVar2.q().size();
                int i7 = 0;
                while (true) {
                    if (i7 < size2) {
                        rkk rkkVar2 = (rkk) xmeVar2.q().get(i7);
                        Path path2 = (Path) ((t33) xmeVar2.p().get(i7)).f();
                        if (path2 == null) {
                            i2 = size2;
                        } else {
                            path.set(path2);
                            path.transform(matrix2);
                            int i8 = u33.b[rkkVar2.a().ordinal()];
                            i2 = size2;
                            if (i8 == 1 || i8 == 2 || ((i8 == 3 || i8 == 4) && rkkVar2.b())) {
                                xmeVar = xmeVar2;
                                f = 0.0f;
                            } else {
                                RectF rectF4 = this.m;
                                path.computeBounds(rectF4, false);
                                if (i7 == 0) {
                                    rectF3.set(rectF4);
                                } else {
                                    rectF3.set(Math.min(rectF3.left, rectF4.left), Math.min(rectF3.top, rectF4.top), Math.max(rectF3.right, rectF4.right), Math.max(rectF3.bottom, rectF4.bottom));
                                }
                                i7++;
                                size2 = i2;
                                xmeVar2 = xmeVar2;
                            }
                        }
                        i7++;
                        size2 = i2;
                        xmeVar2 = xmeVar2;
                    } else {
                        xmeVar = xmeVar2;
                        if (rectF.intersect(rectF3)) {
                            f = 0.0f;
                        } else {
                            f = 0.0f;
                            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
                        }
                    }
                }
            } else {
                xmeVar = xmeVar2;
                f = 0.0f;
            }
            float width = canvas2.getWidth();
            float height = canvas2.getHeight();
            RectF rectF5 = this.j;
            rectF5.set(f, f, width, height);
            Matrix matrix3 = this.c;
            canvas2.getMatrix(matrix3);
            if (!matrix3.isIdentity()) {
                matrix3.invert(matrix3);
                matrix3.mapRect(rectF5);
            }
            if (!rectF.intersect(rectF5)) {
                rectF.set(f, f, f, f);
            }
            h82 h82Var3 = fnh.a;
            if (rectF.width() >= 1.0f && rectF.height() >= 1.0f) {
                mnh mnhVar2 = this.d;
                mnhVar2.setAlpha(255);
                fti.Z(mnhVar2, hnhVar.toNativeBlendMode());
                ib20.e(canvas2, rectF, mnhVar2);
                if (hnhVar != hnh.MULTIPLY) {
                    f2 = 1.0f;
                    i3 = 2;
                    canvas2.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.h);
                } else {
                    f2 = 1.0f;
                    i3 = 2;
                    if (Build.VERSION.SDK_INT < 29) {
                        if (this.C == null) {
                            mnh mnhVar3 = new mnh();
                            this.C = mnhVar3;
                            mnhVar3.setColor(-1);
                        }
                        canvas2 = canvas;
                        canvas2.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.C);
                    }
                    i(canvas2, matrix2, iIntValue, yt9Var);
                    if (k()) {
                        paint = this.e;
                        canvas2.saveLayer(rectF, paint);
                        i4 = 0;
                        while (i4 < xmeVar.q().size()) {
                            rkkVar = (rkk) xmeVar.q().get(i4);
                            t33Var = (t33) xmeVar.p().get(i4);
                            t33Var2 = (t33) xmeVar.r().get(i4);
                            i5 = u33.b[rkkVar.a().ordinal()];
                            if (i5 != 1) {
                                paint2 = this.f;
                                if (i5 != i3) {
                                    if (i4 == 0) {
                                        mnhVar2.setColor(-16777216);
                                        mnhVar2.setAlpha(255);
                                        canvas2.drawRect(rectF, mnhVar2);
                                    }
                                    if (rkkVar.b()) {
                                        ib20.e(canvas2, rectF, paint2);
                                        canvas2.drawRect(rectF, mnhVar2);
                                        paint2.setAlpha((int) (((Integer) t33Var2.f()).intValue() * 2.55f));
                                        path.set((Path) t33Var.f());
                                        path.transform(matrix2);
                                        canvas2.drawPath(path, paint2);
                                        canvas2.restore();
                                    } else {
                                        path.set((Path) t33Var.f());
                                        path.transform(matrix2);
                                        canvas2.drawPath(path, paint2);
                                    }
                                } else if (i5 != 3) {
                                    if (i5 == 4) {
                                        if (rkkVar.b()) {
                                            ib20.e(canvas2, rectF, mnhVar2);
                                            canvas2.drawRect(rectF, mnhVar2);
                                            path.set((Path) t33Var.f());
                                            path.transform(matrix2);
                                            mnhVar2.setAlpha((int) (((Integer) t33Var2.f()).intValue() * 2.55f));
                                            canvas2.drawPath(path, paint2);
                                            canvas2.restore();
                                        } else {
                                            path.set((Path) t33Var.f());
                                            path.transform(matrix2);
                                            mnhVar2.setAlpha((int) (((Integer) t33Var2.f()).intValue() * 2.55f));
                                            canvas2.drawPath(path, mnhVar2);
                                        }
                                    }
                                } else if (rkkVar.b()) {
                                    ib20.e(canvas2, rectF, paint);
                                    canvas2.drawRect(rectF, mnhVar2);
                                    paint2.setAlpha((int) (((Integer) t33Var2.f()).intValue() * 2.55f));
                                    path.set((Path) t33Var.f());
                                    path.transform(matrix2);
                                    canvas2.drawPath(path, paint2);
                                    canvas2.restore();
                                } else {
                                    ib20.e(canvas2, rectF, paint);
                                    path.set((Path) t33Var.f());
                                    path.transform(matrix2);
                                    mnhVar2.setAlpha((int) (((Integer) t33Var2.f()).intValue() * 2.55f));
                                    canvas2.drawPath(path, mnhVar2);
                                    canvas2.restore();
                                }
                            } else {
                                if (xmeVar.p().isEmpty()) {
                                    i6 = 0;
                                    while (true) {
                                        if (i6 < xmeVar.q().size()) {
                                            mnhVar2.setAlpha(255);
                                            canvas2.drawRect(rectF, mnhVar2);
                                            break;
                                        } else if (((rkk) xmeVar.q().get(i6)).a() != qkk.MASK_MODE_NONE) {
                                            i6++;
                                        }
                                    }
                                }
                                i4++;
                                i3 = 2;
                            }
                            i4++;
                            i3 = 2;
                        }
                        h82 h82Var4 = fnh.a;
                        canvas2.restore();
                    }
                    if (this.s != null) {
                        canvas2.saveLayer(rectF, this.g);
                        canvas2.drawRect(rectF.left - f2, rectF.top - f2, rectF.right + f2, rectF.bottom + f2, this.h);
                        this.s.g(canvas2, matrix, i, null);
                        canvas2.restore();
                    }
                    canvas2.restore();
                }
                canvas2 = canvas;
                i(canvas2, matrix2, iIntValue, yt9Var);
                if (k()) {
                    paint = this.e;
                    canvas2.saveLayer(rectF, paint);
                    i4 = 0;
                    while (i4 < xmeVar.q().size()) {
                        rkkVar = (rkk) xmeVar.q().get(i4);
                        t33Var = (t33) xmeVar.p().get(i4);
                        t33Var2 = (t33) xmeVar.r().get(i4);
                        i5 = u33.b[rkkVar.a().ordinal()];
                        if (i5 != 1) {
                            paint2 = this.f;
                            if (i5 != i3) {
                                if (i4 == 0) {
                                    mnhVar2.setColor(-16777216);
                                    mnhVar2.setAlpha(255);
                                    canvas2.drawRect(rectF, mnhVar2);
                                }
                                if (rkkVar.b()) {
                                    ib20.e(canvas2, rectF, paint2);
                                    canvas2.drawRect(rectF, mnhVar2);
                                    paint2.setAlpha((int) (((Integer) t33Var2.f()).intValue() * 2.55f));
                                    path.set((Path) t33Var.f());
                                    path.transform(matrix2);
                                    canvas2.drawPath(path, paint2);
                                    canvas2.restore();
                                } else {
                                    path.set((Path) t33Var.f());
                                    path.transform(matrix2);
                                    canvas2.drawPath(path, paint2);
                                }
                            } else if (i5 != 3) {
                                if (i5 == 4) {
                                    if (rkkVar.b()) {
                                        ib20.e(canvas2, rectF, mnhVar2);
                                        canvas2.drawRect(rectF, mnhVar2);
                                        path.set((Path) t33Var.f());
                                        path.transform(matrix2);
                                        mnhVar2.setAlpha((int) (((Integer) t33Var2.f()).intValue() * 2.55f));
                                        canvas2.drawPath(path, paint2);
                                        canvas2.restore();
                                    } else {
                                        path.set((Path) t33Var.f());
                                        path.transform(matrix2);
                                        mnhVar2.setAlpha((int) (((Integer) t33Var2.f()).intValue() * 2.55f));
                                        canvas2.drawPath(path, mnhVar2);
                                    }
                                }
                            } else if (rkkVar.b()) {
                                ib20.e(canvas2, rectF, paint);
                                canvas2.drawRect(rectF, mnhVar2);
                                paint2.setAlpha((int) (((Integer) t33Var2.f()).intValue() * 2.55f));
                                path.set((Path) t33Var.f());
                                path.transform(matrix2);
                                canvas2.drawPath(path, paint2);
                                canvas2.restore();
                            } else {
                                ib20.e(canvas2, rectF, paint);
                                path.set((Path) t33Var.f());
                                path.transform(matrix2);
                                mnhVar2.setAlpha((int) (((Integer) t33Var2.f()).intValue() * 2.55f));
                                canvas2.drawPath(path, mnhVar2);
                                canvas2.restore();
                            }
                        } else {
                            if (xmeVar.p().isEmpty()) {
                                i6 = 0;
                                while (true) {
                                    if (i6 < xmeVar.q().size()) {
                                        mnhVar2.setAlpha(255);
                                        canvas2.drawRect(rectF, mnhVar2);
                                        break;
                                        break;
                                    } else if (((rkk) xmeVar.q().get(i6)).a() != qkk.MASK_MODE_NONE) {
                                        i6++;
                                    }
                                }
                            }
                            i4++;
                            i3 = 2;
                        }
                        i4++;
                        i3 = 2;
                    }
                    h82 h82Var5 = fnh.a;
                    canvas2.restore();
                }
                if (this.s != null) {
                    canvas2.saveLayer(rectF, this.g);
                    canvas2.drawRect(rectF.left - f2, rectF.top - f2, rectF.right + f2, rectF.bottom + f2, this.h);
                    this.s.g(canvas2, matrix, i, null);
                    canvas2.restore();
                }
                canvas2.restore();
            }
            if (this.y && (mnhVar = this.z) != null) {
                mnhVar.setStyle(Paint.Style.STROKE);
                this.z.setColor(-251901);
                this.z.setStrokeWidth(4.0f);
                canvas2.drawRect(rectF, this.z);
                this.z.setStyle(Paint.Style.FILL);
                this.z.setColor(1357638635);
                canvas2.drawRect(rectF, this.z);
            }
            l();
        }
    }

    public final void h() {
        if (this.u != null) {
            return;
        }
        if (this.t == null) {
            this.u = Collections.EMPTY_LIST;
            return;
        }
        this.u = new ArrayList();
        for (v33 v33Var = this.t; v33Var != null; v33Var = v33Var.t) {
            this.u.add(v33Var);
        }
    }

    public xp30 j() {
        return this.p.w;
    }

    public final boolean k() {
        xme xmeVar = this.q;
        return (xmeVar == null || xmeVar.p().isEmpty()) ? false : true;
    }

    public final void l() {
        ivp ivpVar = this.o.b.a;
        String str = this.p.c;
        HashMap map = ivpVar.c;
        if (ivpVar.a) {
            ynk ynkVar = (ynk) map.get(str);
            if (ynkVar == null) {
                ynkVar = new ynk();
                map.put(str, ynkVar);
            }
            ynkVar.a();
            if (str.equals("__container")) {
                h52 h52Var = new h52(ivpVar.b);
                if (h52Var.hasNext()) {
                    h52Var.next().getClass();
                    rbc.f();
                }
            }
        }
    }

    public final void m(t33 t33Var) {
        this.v.remove(t33Var);
    }

    public void o(boolean z) {
        if (z && this.z == null) {
            this.z = new mnh();
        }
        this.y = z;
    }

    public void p(float f) {
        h82 h82Var = fnh.a;
        eo00 eo00Var = this.w;
        t33 t33Var = eo00Var.p;
        if (t33Var != null) {
            t33Var.j(f);
        }
        t33 t33Var2 = eo00Var.v;
        if (t33Var2 != null) {
            t33Var2.j(f);
        }
        t33 t33Var3 = eo00Var.w;
        if (t33Var3 != null) {
            t33Var3.j(f);
        }
        t33 t33Var4 = eo00Var.l;
        if (t33Var4 != null) {
            t33Var4.j(f);
        }
        t33 t33Var5 = eo00Var.m;
        if (t33Var5 != null) {
            t33Var5.j(f);
        }
        t33 t33Var6 = eo00Var.n;
        if (t33Var6 != null) {
            t33Var6.j(f);
        }
        t33 t33Var7 = eo00Var.o;
        if (t33Var7 != null) {
            t33Var7.j(f);
        }
        ecd ecdVar = eo00Var.q;
        if (ecdVar != null) {
            ecdVar.j(f);
        }
        ecd ecdVar2 = eo00Var.r;
        if (ecdVar2 != null) {
            ecdVar2.j(f);
        }
        ecd ecdVar3 = eo00Var.s;
        if (ecdVar3 != null) {
            ecdVar3.j(f);
        }
        ecd ecdVar4 = eo00Var.t;
        if (ecdVar4 != null) {
            ecdVar4.j(f);
        }
        ecd ecdVar5 = eo00Var.u;
        if (ecdVar5 != null) {
            ecdVar5.j(f);
        }
        int i = 0;
        xme xmeVar = this.q;
        if (xmeVar != null) {
            for (int i2 = 0; i2 < xmeVar.p().size(); i2++) {
                ((t33) xmeVar.p().get(i2)).j(f);
            }
            h82 h82Var2 = fnh.a;
        }
        ecd ecdVar6 = this.r;
        if (ecdVar6 != null) {
            ecdVar6.j(f);
        }
        v33 v33Var = this.s;
        if (v33Var != null) {
            v33Var.p(f);
        }
        while (true) {
            ArrayList arrayList = this.v;
            if (i >= arrayList.size()) {
                h82 h82Var3 = fnh.a;
                return;
            } else {
                ((t33) arrayList.get(i)).j(f);
                i++;
            }
        }
    }

    @Override // defpackage.ja6
    public final void b(List list, List list2) {
    }

    public void i(Canvas canvas, Matrix matrix, int i, yt9 yt9Var) {
    }

    public void n(qhh qhhVar, int i, ArrayList arrayList, qhh qhhVar2) {
    }
}
