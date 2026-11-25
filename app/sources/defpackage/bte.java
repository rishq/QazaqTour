package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bte {
    public final ez6 a;

    public bte(ez6 ez6Var) {
        this.a = ez6Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Comparable a(bge bgeVar, yk6 yk6Var) {
        ate ateVar;
        if (yk6Var instanceof ate) {
            ateVar = (ate) yk6Var;
            int i = ateVar.k;
            if ((i & Level.ALL_INT) != 0) {
                ateVar.k = i - Level.ALL_INT;
            } else {
                ateVar = new ate(this, yk6Var);
            }
        } else {
            ateVar = new ate(this, yk6Var);
        }
        Object objB = ateVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = ateVar.k;
        if (i2 == 0) {
            hzg.W(objB);
            if (!Intrinsics.f(bgeVar, ife.b)) {
                return bgeVar.b();
            }
            ateVar.h = bgeVar;
            ateVar.k = 1;
            objB = this.a.a.b(ggc.PlantLensToPlus, ateVar);
            if (objB == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            bgeVar = ateVar.h;
            hzg.W(objB);
        }
        return ((Boolean) objB).booleanValue() ? bgeVar.b() : lnx.INSTANCE;
    }
}
