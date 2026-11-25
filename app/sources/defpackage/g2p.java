package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class g2p implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ add c;
    public final /* synthetic */ els d;

    public g2p(els elsVar, gsn gsnVar, add addVar) {
        this.b = (byte) 0;
        this.d = elsVar;
        this.c = addVar;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0078  */
    /* JADX WARN: Code duplicated, block: B:70:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:9:0x0020  */
    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        f2p f2pVar;
        y8s y8sVar;
        g110 g110Var;
        boolean zIsRecording;
        byte b = this.b;
        els elsVar = this.d;
        add addVar = this.c;
        l8s l8sVar = null;
        switch (b) {
            case 0:
                if (continuation instanceof f2p) {
                    f2pVar = (f2p) continuation;
                    int i = f2pVar.k;
                    if ((i & Level.ALL_INT) != 0) {
                        f2pVar.k = i - Level.ALL_INT;
                    } else {
                        f2pVar = new f2p(this, continuation);
                    }
                } else {
                    f2pVar = new f2p(this, continuation);
                }
                Object obj2 = f2pVar.i;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = f2pVar.k;
                if (i2 == 0) {
                    hzg.W(obj2);
                    Object obj3 = elsVar.b;
                    if (obj3 != r6n.a && !Boolean.FALSE.booleanValue()) {
                        Pair pair = new Pair(obj3, obj);
                        f2pVar.h = obj;
                        f2pVar.k = 1;
                        if (addVar.emit(pair, f2pVar) == vo6Var) {
                            return vo6Var;
                        }
                    }
                } else {
                    if (i2 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj = f2pVar.h;
                    hzg.W(obj2);
                }
                elsVar.b = obj;
                return Unit.a;
            case 1:
                if (continuation instanceof y8s) {
                    y8sVar = (y8s) continuation;
                    int i3 = y8sVar.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        y8sVar.i = i3 - Level.ALL_INT;
                    } else {
                        y8sVar = new y8s(this, continuation);
                    }
                } else {
                    y8sVar = new y8s(this, continuation);
                }
                Object obj4 = y8sVar.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = y8sVar.i;
                if (i4 == 0) {
                    hzg.W(obj4);
                    m8s m8sVar = (m8s) obj;
                    if (m8sVar instanceof l8s) {
                        k03 k03Var = ((l8s) m8sVar).a;
                        if (k03Var.equals(elsVar.b)) {
                            m8sVar = null;
                        }
                        l8s l8sVar2 = (l8s) m8sVar;
                        if (l8sVar2 != null) {
                            elsVar.b = k03Var;
                            l8sVar = l8sVar2;
                        }
                        m8sVar = l8sVar;
                    } else if (!Intrinsics.f(m8sVar, i8s.a) && !Intrinsics.f(m8sVar, k8s.a) && !(m8sVar instanceof j8s) && m8sVar != null) {
                        k530.a();
                        return null;
                    }
                    if (m8sVar != null) {
                        y8sVar.i = 1;
                        if (addVar.emit(m8sVar, y8sVar) == vo6Var2) {
                            return vo6Var2;
                        }
                    }
                } else {
                    if (i4 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj4);
                }
                return Unit.a;
            default:
                if (continuation instanceof g110) {
                    g110Var = (g110) continuation;
                    int i5 = g110Var.i;
                    if ((i5 & Level.ALL_INT) != 0) {
                        g110Var.i = i5 - Level.ALL_INT;
                    } else {
                        g110Var = new g110(this, continuation);
                    }
                } else {
                    g110Var = new g110(this, continuation);
                }
                Object obj5 = g110Var.h;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                int i6 = g110Var.i;
                if (i6 == 0) {
                    hzg.W(obj5);
                    w7s w7sVar = (w7s) obj;
                    elsVar.b = w7sVar;
                    if (w7sVar != null) {
                        if (w7sVar instanceof u7s) {
                            zIsRecording = ((u7s) w7sVar).e.isRecording();
                        } else if (w7sVar instanceof v7s) {
                            zIsRecording = false;
                        }
                        Boolean boolValueOf = Boolean.valueOf(zIsRecording);
                        g110Var.i = 1;
                        if (addVar.emit(boolValueOf, g110Var) == vo6Var3) {
                            return vo6Var3;
                        }
                    }
                    k530.a();
                    return null;
                }
                if (i6 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj5);
                return Unit.a;
        }
    }

    public /* synthetic */ g2p(add addVar, els elsVar, byte b) {
        this.b = b;
        this.c = addVar;
        this.d = elsVar;
    }
}
