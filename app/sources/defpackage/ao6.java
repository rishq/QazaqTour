package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ao6 {
    public final yza a;
    public final rca b;
    public final fo6 c;
    public final tfj d;
    public final io6 e;
    public final w4u f;

    public ao6(yza yzaVar, rca rcaVar, fo6 fo6Var, tfj tfjVar, io6 io6Var, w4u w4uVar) {
        yzaVar.getClass();
        rcaVar.getClass();
        tfjVar.getClass();
        io6Var.getClass();
        w4uVar.getClass();
        this.a = yzaVar;
        this.b = rcaVar;
        this.c = fo6Var;
        this.d = tfjVar;
        this.e = io6Var;
        this.f = w4uVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(yk6 yk6Var) {
        yn6 yn6Var;
        if (yk6Var instanceof yn6) {
            yn6Var = (yn6) yk6Var;
            int i = yn6Var.j;
            if ((i & Level.ALL_INT) != 0) {
                yn6Var.j = i - Level.ALL_INT;
            } else {
                yn6Var = new yn6(this, yk6Var);
            }
        } else {
            yn6Var = new yn6(this, yk6Var);
        }
        Object objK0 = yn6Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = yn6Var.j;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(objK0);
            xn6 xn6Var = new xn6(this, continuation, (byte) 2);
            yn6Var.j = 1;
            objK0 = ln1.K0(this.e, xn6Var, yn6Var);
            if (objK0 == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objK0);
        }
        return ((gct) objK0).b;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(String str, yk6 yk6Var) {
        zn6 zn6Var;
        if (yk6Var instanceof zn6) {
            zn6Var = (zn6) yk6Var;
            int i = zn6Var.j;
            if ((i & Level.ALL_INT) != 0) {
                zn6Var.j = i - Level.ALL_INT;
            } else {
                zn6Var = new zn6(this, yk6Var);
            }
        } else {
            zn6Var = new zn6(this, yk6Var);
        }
        Object objK0 = zn6Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = zn6Var.j;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(objK0);
            l26 l26Var = new l26((Object) this, (Object) str, continuation, (byte) 12);
            zn6Var.j = 1;
            objK0 = ln1.K0(this.e, l26Var, zn6Var);
            if (objK0 == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objK0);
        }
        return ((gct) objK0).b;
    }
}
