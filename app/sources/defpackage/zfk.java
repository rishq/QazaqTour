package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zfk {
    public final sfk a;
    public final io6 b;

    public zfk(sfk sfkVar, io6 io6Var) {
        this.a = sfkVar;
        this.b = io6Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(long j, yk6 yk6Var, String str) {
        tfk tfkVar;
        if (yk6Var instanceof tfk) {
            tfkVar = (tfk) yk6Var;
            int i = tfkVar.j;
            if ((i & Level.ALL_INT) != 0) {
                tfkVar.j = i - Level.ALL_INT;
            } else {
                tfkVar = new tfk(this, yk6Var);
            }
        } else {
            tfkVar = new tfk(this, yk6Var);
        }
        Object objK0 = tfkVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = tfkVar.j;
        if (i2 == 0) {
            hzg.W(objK0);
            fn fnVar = new fn((Object) this, j, (Object) str, (Continuation) null, (byte) 4);
            tfkVar.j = 1;
            objK0 = ln1.K0(this.b, fnVar, tfkVar);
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

    public final ycd b(long j) {
        fpr fprVar = this.a.o;
        fprVar.getClass();
        return j740.v(p45.G(new cgu(new yfk(new dm(new aw4(c0s.a(fprVar), j, (byte) 2), (byte) 23), this, j, null)), this.b));
    }

    public final Object c(long j, yk6 yk6Var) {
        return ln1.K0(this.b, new b22(this, j, null, (byte) 7), yk6Var);
    }
}
