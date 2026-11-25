package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class p98 implements nlg {
    public final /* synthetic */ mil a;
    public final /* synthetic */ zks b;
    public final /* synthetic */ els c;
    public final /* synthetic */ ca8 d;

    public p98(mil milVar, zks zksVar, els elsVar, ca8 ca8Var) {
        this.a = milVar;
        this.b = zksVar;
        this.c = elsVar;
        this.d = ca8Var;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00b0 A[Catch: all -> 0x0052, TRY_LEAVE, TryCatch #0 {all -> 0x0052, blocks: (B:21:0x004e, B:35:0x00a8, B:37:0x00b0), top: B:52:0x004e }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(a88 a88Var, yk6 yk6Var) throws Throwable {
        o98 o98Var;
        mil milVar;
        zks zksVar;
        els elsVar;
        ca8 ca8Var;
        Function2 function2;
        mil milVar2;
        mil milVar3;
        els elsVar2;
        Object obj;
        if (yk6Var instanceof o98) {
            o98Var = (o98) yk6Var;
            int i = o98Var.o;
            if ((i & Level.ALL_INT) != 0) {
                o98Var.o = i - Level.ALL_INT;
            } else {
                o98Var = new o98(this, yk6Var);
            }
        } else {
            o98Var = new o98(this, yk6Var);
        }
        Object obj2 = o98Var.m;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = o98Var.o;
        try {
            if (i2 == 0) {
                hzg.W(obj2);
                o98Var.h = a88Var;
                milVar = this.a;
                o98Var.i = milVar;
                zksVar = this.b;
                o98Var.j = zksVar;
                elsVar = this.c;
                o98Var.k = elsVar;
                ca8Var = this.d;
                o98Var.l = ca8Var;
                o98Var.o = 1;
                function2 = a88Var;
                if (milVar.a(o98Var) != vo6Var) {
                }
                return vo6Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj = o98Var.j;
                    elsVar2 = (els) o98Var.i;
                    milVar2 = (mil) o98Var.h;
                    try {
                        hzg.W(obj2);
                        elsVar2.b = obj;
                        Object obj3 = elsVar2.b;
                        milVar2.c(null);
                        return obj3;
                    } catch (Throwable th) {
                        th = th;
                        milVar2.c(null);
                        throw th;
                    }
                }
                ca8Var = (ca8) o98Var.j;
                elsVar2 = (els) o98Var.i;
                milVar3 = (mil) o98Var.h;
                try {
                    hzg.W(obj2);
                    if (!Intrinsics.f(obj2, elsVar2.b)) {
                        o98Var.h = milVar3;
                        o98Var.i = elsVar2;
                        o98Var.j = obj2;
                        o98Var.o = 3;
                        if (ca8Var.i(obj2, false, o98Var) != vo6Var) {
                            obj = obj2;
                            milVar2 = milVar3;
                            elsVar2.b = obj;
                        }
                        return vo6Var;
                    }
                    milVar2 = milVar3;
                    Object obj4 = elsVar2.b;
                    milVar2.c(null);
                    return obj4;
                } catch (Throwable th2) {
                    th = th2;
                    milVar2 = milVar3;
                    milVar2.c(null);
                    throw th;
                }
            }
            ca8Var = o98Var.l;
            els elsVar3 = o98Var.k;
            zksVar = (zks) o98Var.j;
            mil milVar4 = (mil) o98Var.i;
            Function2 function3 = (Function2) o98Var.h;
            hzg.W(obj2);
            elsVar = elsVar3;
            function2 = function3;
            milVar = milVar4;
            if (zksVar.b) {
                throw new IllegalStateException("InitializerApi.updateData should not be called after initialization is complete.");
            }
            Object obj5 = elsVar.b;
            o98Var.h = milVar;
            o98Var.i = elsVar;
            o98Var.j = ca8Var;
            o98Var.k = null;
            o98Var.l = null;
            o98Var.o = 2;
            Object objInvoke = function2.invoke(obj5, o98Var);
            if (objInvoke != vo6Var) {
                milVar3 = milVar;
                obj2 = objInvoke;
                elsVar2 = elsVar;
                if (!Intrinsics.f(obj2, elsVar2.b)) {
                    o98Var.h = milVar3;
                    o98Var.i = elsVar2;
                    o98Var.j = obj2;
                    o98Var.o = 3;
                    if (ca8Var.i(obj2, false, o98Var) != vo6Var) {
                        obj = obj2;
                        milVar2 = milVar3;
                        elsVar2.b = obj;
                    }
                } else {
                    milVar2 = milVar3;
                }
                Object obj6 = elsVar2.b;
                milVar2.c(null);
                return obj6;
            }
            return vo6Var;
        } catch (Throwable th3) {
            th = th3;
            milVar2 = milVar;
            milVar2.c(null);
            throw th;
        }
    }
}
