package defpackage;

import ch.qos.logback.classic.Level;
import com.alltrails.model.filter.FilterKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class jv6 implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ add c;
    public final /* synthetic */ x930 d;

    public /* synthetic */ jv6(add addVar, x930 x930Var, byte b) {
        this.b = b;
        this.c = addVar;
        this.d = x930Var;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0088  */
    /* JADX WARN: Code duplicated, block: B:9:0x0020  */
    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        iv6 iv6Var;
        qob qobVar;
        Object objA;
        mv6 mv6Var;
        byte b = this.b;
        x930 x930Var = this.d;
        add addVar = this.c;
        switch (b) {
            case 0:
                if (continuation instanceof iv6) {
                    iv6Var = (iv6) continuation;
                    int i = iv6Var.i;
                    if ((i & Level.ALL_INT) != 0) {
                        iv6Var.i = i - Level.ALL_INT;
                    } else {
                        iv6Var = new iv6(this, continuation);
                    }
                } else {
                    iv6Var = new iv6(this, continuation);
                }
                Object obj2 = iv6Var.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = iv6Var.i;
                if (i2 == 0) {
                    hzg.W(obj2);
                    eek eekVar = (eek) obj;
                    mqo mqoVar = (mqo) ((dne) x930Var.d);
                    cne cneVar = mqoVar.c;
                    if (cneVar != null) {
                        qobVar = new qob(cneVar.a, cneVar.b);
                    } else {
                        cne cneVar2 = mqoVar.a;
                        qobVar = new qob(cneVar2.a, cneVar2.b - mqoVar.b);
                    }
                    int iC = sh5.C(qobVar);
                    if (iC == 0) {
                        objA = rob.b;
                    } else {
                        if (iC != 1) {
                            k530.a();
                            return null;
                        }
                        objA = qob.a((qobVar.c() - eekVar.d) - eekVar.c, (qobVar.b() - eekVar.a) - eekVar.b);
                    }
                    iv6Var.i = 1;
                    if (addVar.emit(objA, iv6Var) == vo6Var) {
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
                if (continuation instanceof mv6) {
                    mv6Var = (mv6) continuation;
                    int i3 = mv6Var.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        mv6Var.i = i3 - Level.ALL_INT;
                    } else {
                        mv6Var = new mv6(this, continuation);
                    }
                } else {
                    mv6Var = new mv6(this, continuation);
                }
                Object obj3 = mv6Var.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = mv6Var.i;
                if (i4 == 0) {
                    hzg.W(obj3);
                    sbb sbbVarA = ((yu6) obj).a();
                    boolean zHasLocation = FilterKt.hasLocation(sbbVarA.a);
                    if (!zHasLocation) {
                        tfj.h((tfj) x930Var.g, "CreateTriggeredExploreSearchFlowUseCase", "Explore search skipping filter with no location: " + sbbVarA.a, null, null, null, 28);
                    }
                    if (zHasLocation) {
                        mv6Var.i = 1;
                        if (addVar.emit(obj, mv6Var) == vo6Var2) {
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
