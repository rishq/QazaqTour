package defpackage;

import android.graphics.Bitmap;
import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class cg implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function1 c;

    public /* synthetic */ cg(Function1 function1, byte b) {
        this.b = b;
        this.c = function1;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object b(boolean z, Continuation continuation) {
        oe7 oe7Var;
        if (continuation instanceof oe7) {
            oe7Var = (oe7) continuation;
            int i = oe7Var.k;
            if ((i & Level.ALL_INT) != 0) {
                oe7Var.k = i - Level.ALL_INT;
            } else {
                oe7Var = new oe7(this, continuation);
            }
        } else {
            oe7Var = new oe7(this, continuation);
        }
        Object obj = oe7Var.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = oe7Var.k;
        if (i2 == 0) {
            hzg.W(obj);
            oe7Var.h = z;
            oe7Var.k = 1;
            if (cn1.I(350L, oe7Var) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = oe7Var.h;
            hzg.W(obj);
        }
        this.c.invoke(Boolean.valueOf(z));
        return Unit.a;
    }

    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        byte b = this.b;
        Function1 function1 = this.c;
        switch (b) {
            case 0:
                function1.invoke(new Integer(((Number) obj).intValue()));
                return Unit.a;
            case 1:
                function1.invoke(new kt1((Bitmap) obj));
                return Unit.a;
            case 2:
                function1.invoke((Bitmap) obj);
                return Unit.a;
            case 3:
                return b(((Boolean) obj).booleanValue(), continuation);
            case 4:
                q0v q0vVar = (q0v) obj;
                if (q0vVar.f == p0v.Touch) {
                    function1.invoke(chq.a);
                    function1.invoke(new ehq(((j800) q0vVar.d).e));
                }
                return Unit.a;
            case 5:
                function1.invoke(new Integer(((Number) obj).intValue()));
                return Unit.a;
            case 6:
                function1.invoke(new k2w(((Number) obj).intValue()));
                return Unit.a;
            case 7:
                function1.invoke(new oc30(((Boolean) obj).booleanValue() ? mhq.Paused : mhq.Play));
                return Unit.a;
            case 8:
                jg4 jg4Var = (jg4) obj;
                if (!(jg4Var instanceof x4o)) {
                    function1.invoke(jg4Var);
                }
                return Unit.a;
            case 9:
                tfg tfgVar = (tfg) obj;
                function1.invoke(new flo(tfgVar != null ? (t2a) mri.F(tfgVar) : null));
                return Unit.a;
            case 10:
                function1.invoke(new Integer(((Number) obj).intValue()));
                return Unit.a;
            default:
                function1.invoke(new Integer(((Number) obj).intValue()));
                return Unit.a;
        }
    }
}
