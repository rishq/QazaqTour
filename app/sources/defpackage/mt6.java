package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mt6 implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ add c;
    public final /* synthetic */ Function1 d;

    public /* synthetic */ mt6(add addVar, Function1 function1, byte b) {
        this.b = b;
        this.c = addVar;
        this.d = function1;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0067  */
    /* JADX WARN: Code duplicated, block: B:9:0x0020  */
    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        lt6 lt6Var;
        n810 n810Var;
        byte b = this.b;
        Function1 function1 = this.d;
        add addVar = this.c;
        switch (b) {
            case 0:
                if (continuation instanceof lt6) {
                    lt6Var = (lt6) continuation;
                    int i = lt6Var.i;
                    if ((i & Level.ALL_INT) != 0) {
                        lt6Var.i = i - Level.ALL_INT;
                    } else {
                        lt6Var = new lt6(this, continuation);
                    }
                } else {
                    lt6Var = new lt6(this, continuation);
                }
                Object obj2 = lt6Var.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = lt6Var.i;
                if (i2 == 0) {
                    hzg.W(obj2);
                    Object objInvoke = function1.invoke((gu6) obj);
                    lt6Var.i = 1;
                    if (addVar.emit(objInvoke, lt6Var) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (i2 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj2);
                }
                return Unit.a;
            default:
                if (continuation instanceof n810) {
                    n810Var = (n810) continuation;
                    int i3 = n810Var.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        n810Var.i = i3 - Level.ALL_INT;
                    } else {
                        n810Var = new n810(this, continuation);
                    }
                } else {
                    n810Var = new n810(this, continuation);
                }
                Object obj3 = n810Var.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = n810Var.i;
                if (i4 == 0) {
                    hzg.W(obj3);
                    if (((Boolean) function1.invoke((zs00) obj)).booleanValue()) {
                        n810Var.i = 1;
                        if (addVar.emit(obj, n810Var) == vo6Var2) {
                            return vo6Var2;
                        }
                    }
                } else {
                    if (i4 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj3);
                }
                return Unit.a;
        }
    }
}
