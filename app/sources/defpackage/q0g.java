package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class q0g {
    public int a;
    public float b;
    public final Object c;

    public q0g(bny bnyVar) {
        this.c = bnyVar;
        this.a = -1;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    public float a(boolean z, boolean z2, int i, boolean z3) {
        boolean z4;
        bny bnyVar = (bny) this.c;
        int i2 = 1;
        if (z) {
            int iC = cb60.C(bnyVar.f, i, z);
            int lineStart = bnyVar.f.getLineStart(iC);
            int iF = bnyVar.f(iC);
            if (i == lineStart || i == iF) {
                z4 = true;
            } else {
                z4 = false;
            }
        } else {
            z4 = false;
        }
        int i3 = i * 4;
        if (!z3) {
            i2 = z4 ? 2 : 3;
        } else if (z4) {
            i2 = 0;
        }
        int i4 = i3 + i2;
        if (this.a == i4) {
            return this.b;
        }
        float fH = z3 ? bnyVar.h(i, z) : bnyVar.i(i, z);
        if (z2) {
            this.a = i4;
            this.b = fH;
        }
        return fH;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object b(float f, yk6 yk6Var) {
        cxs cxsVar;
        if (yk6Var instanceof cxs) {
            cxsVar = (cxs) yk6Var;
            int i = cxsVar.j;
            if ((i & Level.ALL_INT) != 0) {
                cxsVar.j = i - Level.ALL_INT;
            } else {
                cxsVar = new cxs(this, yk6Var);
            }
        } else {
            cxsVar = new cxs(this, yk6Var);
        }
        Object objInvoke = cxsVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = cxsVar.j;
        if (i2 == 0) {
            hzg.W(objInvoke);
            y01 y01Var = (y01) this.c;
            Float f2 = new Float(f);
            cxsVar.j = 1;
            objInvoke = y01Var.invoke(f2, cxsVar);
            if (objInvoke == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objInvoke);
        }
        this.b += ((Number) objInvoke).floatValue();
        return Unit.a;
    }

    public q0g(int i, y01 y01Var) {
        this.a = i;
        this.c = y01Var;
    }
}
