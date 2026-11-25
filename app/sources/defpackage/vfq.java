package defpackage;

import androidx.compose.ui.node.Owner;
import ch.qos.logback.classic.Level;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class vfq {
    public static final bx9 a = new bx9(qp.B, (byte) 1);

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final vo6 a(f3i f3iVar, gl glVar, yk6 yk6Var) {
        tfq tfqVar;
        if (yk6Var instanceof tfq) {
            tfqVar = (tfq) yk6Var;
            int i = tfqVar.i;
            if ((i & Level.ALL_INT) != 0) {
                tfqVar.i = i - Level.ALL_INT;
            } else {
                tfqVar = new tfq(yk6Var);
            }
        } else {
            tfqVar = new tfq(yk6Var);
        }
        Object obj = tfqVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = tfqVar.i;
        if (i2 == 0) {
            hzg.W(obj);
            if (!f3iVar.b.o) {
                k530.l("establishTextInputSession called from an unattached node");
                return null;
            }
            Owner ownerZ0 = ln1.z0(f3iVar);
            q2q q2qVar = (q2q) ln1.y0(f3iVar).C;
            q2qVar.getClass();
            if (hzg.N(q2qVar, a) != null) {
                rbc.f();
                return null;
            }
            tfqVar.i = 1;
            if (b(ownerZ0, glVar, tfqVar) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        lr6.f();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final vo6 b(Owner owner, Function2 function2, yk6 yk6Var) {
        ufq ufqVar;
        if (yk6Var instanceof ufq) {
            ufqVar = (ufq) yk6Var;
            int i = ufqVar.i;
            if ((i & Level.ALL_INT) != 0) {
                ufqVar.i = i - Level.ALL_INT;
            } else {
                ufqVar = new ufq(yk6Var);
            }
        } else {
            ufqVar = new ufq(yk6Var);
        }
        Object obj = ufqVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = ufqVar.i;
        if (i2 == 0) {
            hzg.W(obj);
            ufqVar.i = 1;
            if (((a41) owner).I(function2, ufqVar) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                lr6.f();
                return null;
            }
            hzg.W(obj);
        }
        lr6.f();
        return null;
    }
}
