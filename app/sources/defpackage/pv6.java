package defpackage;

import ch.qos.logback.classic.Level;
import com.qazaqtour.model.filter.FilterKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class pv6 implements add {
    public final /* synthetic */ add b;
    public final /* synthetic */ els c;
    public final /* synthetic */ els d;
    public final /* synthetic */ x930 e;
    public final /* synthetic */ els f;
    public final /* synthetic */ zks g;

    public pv6(add addVar, els elsVar, els elsVar2, x930 x930Var, els elsVar3, zks zksVar) {
        this.b = addVar;
        this.c = elsVar;
        this.d = elsVar2;
        this.e = x930Var;
        this.f = elsVar3;
        this.g = zksVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        ov6 ov6Var;
        if (continuation instanceof ov6) {
            ov6Var = (ov6) continuation;
            int i = ov6Var.i;
            if ((i & Level.ALL_INT) != 0) {
                ov6Var.i = i - Level.ALL_INT;
            } else {
                ov6Var = new ov6(this, continuation);
            }
        } else {
            ov6Var = new ov6(this, continuation);
        }
        Object obj2 = ov6Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = ov6Var.i;
        if (i2 == 0) {
            hzg.W(obj2);
            yu6 yu6Var = (yu6) obj;
            sbb sbbVarA = yu6Var.a();
            wc5 wc5VarB = yu6Var.b();
            psw pswVarC = yu6Var.c();
            boolean z = sbbVarA.d;
            boolean zB = pswVarC.b();
            els elsVar = this.c;
            boolean z2 = (zB || pswVarC.c()) && !pswVarC.equals(elsVar.b);
            els elsVar2 = this.d;
            if (z) {
                elsVar2.b = sbbVarA;
            }
            if (z2) {
                elsVar.b = pswVarC;
            }
            boolean z3 = z2 && Intrinsics.f(elsVar2.b, sbbVarA);
            if (!z && !z3) {
                sbb sbbVar = (sbb) elsVar2.b;
                els elsVar3 = this.f;
                wc5 wc5Var = (wc5) elsVar3.b;
                psw pswVar = (psw) elsVar.b;
                ovb ovbVarA = pswVar != null ? pswVar.a() : null;
                ovb ovbVarA2 = pswVarC.a();
                boolean z4 = this.g.b;
                x930 x930Var = this.e;
                x930Var.getClass();
                boolean z5 = !Intrinsics.f(sbbVar, sbbVarA) || sbbVarA.c || z4 || ovbVarA != ovbVarA2 || (!Intrinsics.f(wc5VarB, wc5Var) && FilterKt.isSystemListDependent(sbbVarA.a));
                if (z5) {
                    ((qsb) x930Var.h).b((sbb) elsVar2.b, sbbVarA);
                }
                elsVar2.b = sbbVarA;
                elsVar3.b = wc5VarB;
                elsVar.b = pswVarC;
                if (z5) {
                    ov6Var.i = 1;
                    if (this.b.emit(obj, ov6Var) == vo6Var) {
                        return vo6Var;
                    }
                }
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj2);
        }
        return Unit.a;
    }
}
