package defpackage;

import android.content.res.Resources;
import ch.qos.logback.classic.Level;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class epu extends bl20 implements iou {
    public final ftg c;
    public final aa9 d;
    public final Resources e;
    public final io6 f;
    public final e6x g;
    public final g1s h;
    public final m4w i;
    public final e1s j;
    public y1x k;
    public List l;
    public String m;

    public epu(ftg ftgVar, w5u w5uVar, aa9 aa9Var, Resources resources, io6 io6Var) {
        resources.getClass();
        io6Var.getClass();
        this.c = ftgVar;
        this.d = aa9Var;
        this.e = resources;
        this.f = io6Var;
        e6x e6xVarO = al6.O(new jpu(7));
        this.g = e6xVarO;
        this.h = oo3.s(e6xVarO);
        m4w m4wVarC = cn1.c(0, 0, null, 7);
        this.i = m4wVarC;
        this.j = oo3.r(m4wVarC);
        this.l = y9a.b;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object B6(yk6 yk6Var, String str, List list) {
        zou zouVar;
        epu epuVar;
        String str2;
        Object value;
        if (yk6Var instanceof zou) {
            zouVar = (zou) yk6Var;
            int i = zouVar.k;
            if ((i & Level.ALL_INT) != 0) {
                zouVar.k = i - Level.ALL_INT;
            } else {
                zouVar = new zou(this, yk6Var);
            }
        } else {
            zouVar = new zou(this, yk6Var);
        }
        Object objK0 = zouVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = zouVar.k;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(objK0);
            epuVar = this;
            apu apuVar = new apu(epuVar, list, str, continuation, (byte) 0);
            zouVar.h = str;
            zouVar.k = 1;
            objK0 = ln1.K0(epuVar.f, apuVar, zouVar);
            if (objK0 == vo6Var) {
                return vo6Var;
            }
            str2 = str;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str2 = zouVar.h;
            hzg.W(objK0);
            epuVar = this;
        }
        Pair pair = (Pair) objK0;
        List list2 = (List) pair.b;
        tfg tfgVar = (tfg) pair.c;
        e6x e6xVar = epuVar.g;
        if (!Intrinsics.f(str2, ((jpu) e6xVar.getValue()).b)) {
            return Unit.a;
        }
        epuVar.l = list2;
        epuVar.m = str2;
        do {
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, jpu.a((jpu) value, null, new hpu(tfgVar), 3)));
        return Unit.a;
    }

    public final void C6() {
        Object value;
        e6x e6xVar = this.g;
        if (((jpu) e6xVar.getValue()).a) {
            y1x y1xVar = this.k;
            Continuation continuation = null;
            if (y1xVar != null) {
                y1xVar.a(null);
            }
            do {
                value = e6xVar.getValue();
            } while (!e6xVar.k(value, jpu.a((jpu) value, null, gpu.a, 3)));
            this.k = ln1.f0(a930.G(this), null, null, new dpu(this, continuation, (byte) 0), 3);
        }
    }

    public final void a() {
        this.l = y9a.b;
        this.m = null;
        this.g.m(null, new jpu(7));
        y1x y1xVar = this.k;
        if (y1xVar != null) {
            y1xVar.a(null);
        }
    }

    public final c6x b() {
        return this.h;
    }
}
