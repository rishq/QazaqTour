package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class hzu {
    public static final ftu a = new ftu(8);
    public static final fzu b = new fzu();
    public static final ezu c = new ezu();
    public static final j0p d = new j0p((byte) 1);

    public static o7l a(o7l o7lVar, ozu ozuVar, lbo lboVar, boolean z, boolean z2, cn8 cn8Var, lgl lglVar, int i) {
        if ((i & 8) != 0) {
            z = true;
        }
        return o7lVar.d(new dzu(ozuVar, lboVar, z, z2, (i & 32) != 0 ? null : cn8Var, (i & 64) != 0 ? null : lglVar));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object b(uzu uzuVar, long j, yk6 yk6Var) {
        gzu gzuVar;
        bls blsVar;
        uzu uzuVar2;
        if (yk6Var instanceof gzu) {
            gzuVar = (gzu) yk6Var;
            int i = gzuVar.k;
            if ((i & Level.ALL_INT) != 0) {
                gzuVar.k = i - Level.ALL_INT;
            } else {
                gzuVar = new gzu(yk6Var);
            }
        } else {
            gzuVar = new gzu(yk6Var);
        }
        Object obj = gzuVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = gzuVar.k;
        if (i2 == 0) {
            hzg.W(obj);
            blsVar = new bls();
            fil filVar = fil.Default;
            b85 b85Var = new b85((Object) uzuVar, j, (Object) blsVar, (Continuation) null, (byte) 6);
            gzuVar.h = uzuVar;
            gzuVar.i = blsVar;
            gzuVar.k = 1;
            if (uzuVar.f(filVar, b85Var, gzuVar) == vo6Var) {
                return vo6Var;
            }
            uzuVar2 = uzuVar;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            bls blsVar2 = gzuVar.i;
            uzu uzuVar3 = gzuVar.h;
            hzg.W(obj);
            blsVar = blsVar2;
            uzuVar2 = uzuVar3;
        }
        return new z1o(uzuVar2.h(blsVar.b));
    }
}
