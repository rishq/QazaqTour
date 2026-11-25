package defpackage;

import android.graphics.Path;
import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class n3a implements tqp, p33, shh {
    public final String b;
    public final ylj c;
    public final jsq d;
    public final t33 e;
    public final pm4 f;
    public boolean h;
    public final Path a = new Path();
    public final lb1 g = new lb1((byte) 3);

    public n3a(ylj yljVar, v33 v33Var, pm4 pm4Var) {
        this.b = pm4Var.a;
        this.c = yljVar;
        t33 t33VarA0 = pm4Var.c.a0();
        this.d = (jsq) t33VarA0;
        t33 t33VarA1 = pm4Var.b.a0();
        this.e = t33VarA1;
        this.f = pm4Var;
        v33Var.f(t33VarA0);
        v33Var.f(t33VarA1);
        t33VarA0.a(this);
        t33VarA1.a(this);
    }

    @Override // defpackage.p33
    public final void a() {
        this.h = false;
        this.c.invalidateSelf();
    }

    @Override // defpackage.ja6
    public final void b(List list, List list2) {
        int i = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) list;
            if (i >= arrayList.size()) {
                return;
            }
            ja6 ja6Var = (ja6) arrayList.get(i);
            if (ja6Var instanceof at00) {
                at00 at00Var = (at00) ja6Var;
                if (at00Var.c == sxv.SIMULTANEOUSLY) {
                    this.g.b.add(at00Var);
                    at00Var.c(this);
                }
            }
            i++;
        }
    }

    @Override // defpackage.rhh
    public final void c(qhh qhhVar, int i, ArrayList arrayList, qhh qhhVar2) {
        t4l.g(qhhVar, i, arrayList, qhhVar2, this);
    }

    @Override // defpackage.rhh
    public final void d(s39 s39Var, Object obj) {
        if (obj == gmj.f) {
            this.d.k(s39Var);
        } else if (obj == gmj.i) {
            this.e.k(s39Var);
        }
    }

    @Override // defpackage.ja6
    public final String getName() {
        return this.b;
    }

    @Override // defpackage.tqp
    public final Path getPath() {
        boolean z = this.h;
        Path path = this.a;
        if (z) {
            return path;
        }
        path.reset();
        pm4 pm4Var = this.f;
        if (pm4Var.e) {
            this.h = true;
            return path;
        }
        PointF pointF = (PointF) this.d.f();
        float f = pointF.x / 2.0f;
        float f2 = pointF.y / 2.0f;
        float f3 = f * 0.55228f;
        float f4 = f2 * 0.55228f;
        path.reset();
        if (pm4Var.d) {
            float f5 = -f2;
            path.moveTo(0.0f, f5);
            float f6 = 0.0f - f3;
            float f7 = -f;
            float f8 = 0.0f - f4;
            path.cubicTo(f6, f5, f7, f8, f7, 0.0f);
            float f9 = f4 + 0.0f;
            path.cubicTo(f7, f9, f6, f2, 0.0f, f2);
            float f10 = f3 + 0.0f;
            path.cubicTo(f10, f2, f, f9, f, 0.0f);
            path.cubicTo(f, f8, f10, f5, 0.0f, f5);
        } else {
            float f11 = -f2;
            path.moveTo(0.0f, f11);
            float f12 = f3 + 0.0f;
            float f13 = 0.0f - f4;
            path.cubicTo(f12, f11, f, f13, f, 0.0f);
            float f14 = f4 + 0.0f;
            path.cubicTo(f, f14, f12, f2, 0.0f, f2);
            float f15 = 0.0f - f3;
            float f16 = -f;
            path.cubicTo(f15, f2, f16, f14, f16, 0.0f);
            path.cubicTo(f16, f13, f15, f11, 0.0f, f11);
        }
        PointF pointF2 = (PointF) this.e.f();
        path.offset(pointF2.x, pointF2.y);
        path.close();
        this.g.i(path);
        this.h = true;
        return path;
    }
}
