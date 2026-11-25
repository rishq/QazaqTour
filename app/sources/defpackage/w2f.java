package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class w2f implements ycd {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ced c;

    public /* synthetic */ w2f(ced cedVar, byte b) {
        this.b = b;
        this.c = cedVar;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005d  */
    /* JADX WARN: Code duplicated, block: B:41:0x009c  */
    /* JADX WARN: Code duplicated, block: B:9:0x001e  */
    @Override // defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) {
        u2f u2fVar;
        o8s o8sVar;
        z4u z4uVar;
        byte b = this.b;
        ced cedVar = this.c;
        switch (b) {
            case 0:
                if (continuation instanceof u2f) {
                    u2fVar = (u2f) continuation;
                    int i = u2fVar.i;
                    if ((i & Level.ALL_INT) != 0) {
                        u2fVar.i = i - Level.ALL_INT;
                    } else {
                        u2fVar = new u2f(this, continuation);
                    }
                } else {
                    u2fVar = new u2f(this, continuation);
                }
                Object obj = u2fVar.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = u2fVar.i;
                if (i2 == 0) {
                    hzg.W(obj);
                    bpd bpdVar = new bpd(addVar, (byte) 16);
                    u2fVar.i = 1;
                    if (cedVar.collect(bpdVar, u2fVar) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (i2 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 1:
                if (continuation instanceof o8s) {
                    o8sVar = (o8s) continuation;
                    int i3 = o8sVar.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        o8sVar.i = i3 - Level.ALL_INT;
                    } else {
                        o8sVar = new o8s(this, continuation);
                    }
                } else {
                    o8sVar = new o8s(this, continuation);
                }
                Object obj2 = o8sVar.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = o8sVar.i;
                if (i4 == 0) {
                    hzg.W(obj2);
                    qoo qooVar = new qoo(addVar, (byte) 26);
                    o8sVar.i = 1;
                    if (cedVar.collect(qooVar, o8sVar) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (i4 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj2);
                }
                return Unit.a;
            default:
                if (continuation instanceof z4u) {
                    z4uVar = (z4u) continuation;
                    int i5 = z4uVar.i;
                    if ((i5 & Level.ALL_INT) != 0) {
                        z4uVar.i = i5 - Level.ALL_INT;
                    } else {
                        z4uVar = new z4u(this, continuation);
                    }
                } else {
                    z4uVar = new z4u(this, continuation);
                }
                Object obj3 = z4uVar.h;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                int i6 = z4uVar.i;
                if (i6 == 0) {
                    hzg.W(obj3);
                    xgs xgsVar = new xgs(addVar, (byte) 27);
                    z4uVar.i = 1;
                    if (cedVar.collect(xgsVar, z4uVar) == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (i6 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj3);
                }
                return Unit.a;
        }
    }
}
