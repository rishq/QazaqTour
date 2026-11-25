package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class jzu implements nvm {
    public final uzu b;
    public boolean c;

    public jzu(uzu uzuVar, boolean z) {
        this.b = uzuVar;
        this.c = z;
    }

    @Override // defpackage.nvm
    public final long h0(long j, int i, long j2) {
        if (!this.c) {
            return 0L;
        }
        uzu uzuVar = this.b;
        if (uzuVar.a.b()) {
            return 0L;
        }
        return uzuVar.h(uzuVar.d(uzuVar.a.e(uzuVar.d(uzuVar.g(j2)))));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.nvm
    public final Object n(long j, long j2, Continuation continuation) throws Throwable {
        izu izuVar;
        long jF;
        if (continuation instanceof izu) {
            izuVar = (izu) continuation;
            int i = izuVar.k;
            if ((i & Level.ALL_INT) != 0) {
                izuVar.k = i - Level.ALL_INT;
            } else {
                izuVar = new izu(this, (yk6) continuation);
            }
        } else {
            izuVar = new izu(this, (yk6) continuation);
        }
        Object objA = izuVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = izuVar.k;
        if (i2 == 0) {
            hzg.W(objA);
            jF = 0;
            if (this.c) {
                uzu uzuVar = this.b;
                if (!uzuVar.i) {
                    izuVar.h = j2;
                    izuVar.k = 1;
                    objA = uzuVar.a(j2, izuVar);
                    if (objA == vo6Var) {
                        return vo6Var;
                    }
                }
                jF = ge20.f(j2, jF);
            }
            return ge20.a(jF);
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        j2 = izuVar.h;
        hzg.W(objA);
        jF = ((ge20) objA).j();
        jF = ge20.f(j2, jF);
        return ge20.a(jF);
    }
}
