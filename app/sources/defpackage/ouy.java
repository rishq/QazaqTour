package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ouy {
    public final long a;
    public final g4y b;
    public final Function2 c;
    public boolean d;

    public ouy(long j, g4y g4yVar, Function2 function2) {
        this.a = j;
        this.b = g4yVar;
        this.c = function2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(yk6 yk6Var) {
        nuy nuyVar;
        if (yk6Var instanceof nuy) {
            nuyVar = (nuy) yk6Var;
            int i = nuyVar.k;
            if ((i & Level.ALL_INT) != 0) {
                nuyVar.k = i - Level.ALL_INT;
            } else {
                nuyVar = new nuy(this, yk6Var);
            }
        } else {
            nuyVar = new nuy(this, yk6Var);
        }
        Object obj = nuyVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = nuyVar.k;
        if (i2 != 0) {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ixa ixaVar = nuyVar.h;
            hzg.W(obj);
            return ixaVar;
        }
        hzg.W(obj);
        this.d = true;
        ixa ixaVar2 = new ixa(wu9.p(wu9.m(((duy) this.b).a(), this.a), cv9.SECONDS));
        Function2 function2 = this.c;
        if (function2 != null) {
            nuyVar.h = ixaVar2;
            nuyVar.k = 1;
            if (function2.invoke(ixaVar2, nuyVar) == vo6Var) {
                return vo6Var;
            }
        }
        return ixaVar2;
    }
}
