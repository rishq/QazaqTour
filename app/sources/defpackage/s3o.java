package defpackage;

import ch.qos.logback.classic.Level;
import io.netty.handler.codec.http.HttpConstants;
import java.io.FileNotFoundException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class s3o extends l3o implements cb30 {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:88:0x00c4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x00a4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r5v4 */
    @Override // defpackage.cb30
    public final Object b(Object obj, Continuation continuation) throws Exception {
        r3o r3oVar;
        bch bchVar;
        Throwable th;
        i1s i1sVar;
        bch bchVar2;
        Throwable th2;
        if (continuation instanceof r3o) {
            r3oVar = (r3o) continuation;
            int i = r3oVar.m;
            if ((i & Level.ALL_INT) != 0) {
                r3oVar.m = i - Level.ALL_INT;
            } else {
                r3oVar = new r3o(this, (yk6) continuation);
            }
        } else {
            r3oVar = new r3o(this, (yk6) continuation);
        }
        Object obj2 = r3oVar.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = r3oVar.m;
        oqp oqpVar = this.b;
        ?? th3 = 0;
        th3 = 0;
        if (i2 == 0) {
            hzg.W(obj2);
            if (((AtomicBoolean) this.c.c).get()) {
                k530.f("This scope has already been closed.");
                return null;
            }
            try {
                mxc mxcVar = this.a;
                oqpVar.getClass();
                bch bchVarQ = mxcVar.q(oqpVar);
                try {
                    i1s i1sVar2 = new i1s(bch.a(bchVarQ));
                    try {
                        r3oVar.h = bchVarQ;
                        r3oVar.i = bchVarQ;
                        r3oVar.j = i1sVar2;
                        r3oVar.m = 1;
                        ft10 ft10Var = ft10.a;
                        pi9 pi9Var = pi9.a;
                        Object objK0 = ln1.K0(yn8.b, new ya0(new h1s(i1sVar2), (ct10) obj, th3, HttpConstants.CR), r3oVar);
                        Object obj3 = objK0 == vo6.COROUTINE_SUSPENDED ? objK0 : Unit.a;
                        if ((obj3 == vo6Var ? obj3 : Unit.a) == vo6Var) {
                            return vo6Var;
                        }
                        bchVar2 = bchVarQ;
                        bchVar = bchVar2;
                        i1sVar = i1sVar2;
                    } catch (Throwable th4) {
                        th = th4;
                        bchVar = bchVarQ;
                        i1sVar = i1sVar2;
                        if (i1sVar != null) {
                            i1sVar.close();
                        }
                        th2 = th;
                    }
                } catch (Throwable th5) {
                    bchVar = bchVarQ;
                    th = th5;
                    if (bchVar != null) {
                        bchVar.close();
                    }
                    th3 = th;
                }
            } catch (Exception e) {
                if (e instanceof FileNotFoundException) {
                    throw kf60.V(String.valueOf(oqpVar.b()), (FileNotFoundException) e);
                }
                throw e;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i1sVar = r3oVar.j;
            bchVar2 = r3oVar.i;
            bchVar = r3oVar.h;
            try {
                hzg.W(obj2);
            } catch (Throwable th6) {
                th = th6;
                if (i1sVar != null) {
                    try {
                        try {
                            i1sVar.close();
                        } catch (Throwable th7) {
                            lza.a(th, th7);
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        if (bchVar != null) {
                            try {
                                bchVar.close();
                            } catch (Throwable th9) {
                                lza.a(th, th9);
                            }
                        }
                        th3 = th;
                    }
                }
                th2 = th;
            }
        }
        bchVar2.flush();
        Unit unit = Unit.a;
        if (i1sVar != null) {
            try {
                i1sVar.close();
            } catch (Throwable th10) {
                th2 = th10;
            }
        }
        th2 = null;
        if (th2 != null) {
            throw th2;
        }
        Unit unit2 = Unit.a;
        if (bchVar != null) {
            try {
                bchVar.close();
            } catch (Throwable th11) {
                th3 = th11;
            }
        }
        if (th3 == 0) {
            return Unit.a;
        }
        throw th3;
    }
}
