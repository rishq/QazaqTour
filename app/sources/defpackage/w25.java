package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class w25 {
    public final coc a;
    public final yza b;
    public final rlc c;

    public w25(coc cocVar, rlc rlcVar, yza yzaVar) {
        cocVar.getClass();
        yzaVar.getClass();
        this.a = cocVar;
        this.b = yzaVar;
        this.c = rlcVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, yk6 yk6Var) {
        s25 s25Var;
        Object objA;
        if (yk6Var instanceof s25) {
            s25Var = (s25) yk6Var;
            int i = s25Var.k;
            if ((i & Level.ALL_INT) != 0) {
                s25Var.k = i - Level.ALL_INT;
            } else {
                s25Var = new s25(this, yk6Var);
            }
        } else {
            s25Var = new s25(this, yk6Var);
        }
        Object obj = s25Var.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = s25Var.k;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(obj);
            g60 g60Var = new g60(this, str, continuation, (byte) 8);
            tr1 tr1Var = new tr1(2, continuation, (byte) 9);
            s25Var.h = this;
            s25Var.k = 1;
            objA = this.b.a(g60Var, tr1Var, s25Var);
            if (objA == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            this = s25Var.h;
            hzg.W(obj);
            objA = ((gct) obj).b;
        }
        this.getClass();
        Throwable thB = gct.b(objA);
        if (thB == null) {
            return new n25((l25) objA);
        }
        y.i("CommentPageRepository", "Problem loading comments page", thB);
        return m25.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(String str, yk6 yk6Var) {
        t25 t25Var;
        Object objA;
        if (yk6Var instanceof t25) {
            t25Var = (t25) yk6Var;
            int i = t25Var.k;
            if ((i & Level.ALL_INT) != 0) {
                t25Var.k = i - Level.ALL_INT;
            } else {
                t25Var = new t25(this, yk6Var);
            }
        } else {
            t25Var = new t25(this, yk6Var);
        }
        Object obj = t25Var.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = t25Var.k;
        if (i2 == 0) {
            hzg.W(obj);
            u25 u25Var = new u25(this, str, null);
            v25 v25Var = new v25(2, null);
            t25Var.h = this;
            t25Var.k = 1;
            objA = this.b.a(u25Var, v25Var, t25Var);
            if (objA == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            this = t25Var.h;
            hzg.W(obj);
            objA = ((gct) obj).b;
        }
        this.getClass();
        Throwable thB = gct.b(objA);
        if (thB == null) {
            return new q25((e35) objA);
        }
        y.i("CommentPageRepository", "Problem loading comments summary", thB);
        return p25.a;
    }
}
