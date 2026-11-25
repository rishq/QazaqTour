package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class o9w {
    public static final long d;
    public final na00 a;
    public final g4y b;
    public final yif c;

    static {
        dgh[] dghVarArr = na00.c;
        vu9 vu9Var = wu9.c;
        d = bb20.G0(24, cv9.HOURS);
    }

    public o9w(na00 na00Var, g4y g4yVar, yif yifVar) {
        g4yVar.getClass();
        yifVar.getClass();
        this.a = na00Var;
        this.b = g4yVar;
        this.c = yifVar;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0065  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(boolean z, ta00 ta00Var, boolean z2, boolean z3, yk6 yk6Var) {
        n9w n9wVar;
        if (yk6Var instanceof n9w) {
            n9wVar = (n9w) yk6Var;
            int i = n9wVar.j;
            if ((i & Level.ALL_INT) != 0) {
                n9wVar.j = i - Level.ALL_INT;
            } else {
                n9wVar = new n9w(this, yk6Var);
            }
        } else {
            n9wVar = new n9w(this, yk6Var);
        }
        Object objB = n9wVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = n9wVar.j;
        boolean z4 = false;
        if (i2 == 0) {
            hzg.W(objB);
            if (z) {
                int i3 = m9w.a[ta00Var.ordinal()];
                if (i3 != 1) {
                    if (i3 != 2 && i3 != 3 && i3 != 4) {
                        k530.a();
                        return null;
                    }
                    bge gatedAppFeature = ta00Var.getGatedAppFeature();
                    n9wVar.j = 1;
                    objB = ((zif) this.c).b(gatedAppFeature, n9wVar);
                    if (objB == vo6Var) {
                        return vo6Var;
                    }
                } else if (!z3) {
                    z4 = true;
                }
            } else if (z2 && !z3) {
                z4 = true;
            }
            return Boolean.valueOf(z4);
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(objB);
        if (!((Boolean) objB).booleanValue()) {
            z4 = true;
        }
        return Boolean.valueOf(z4);
    }
}
