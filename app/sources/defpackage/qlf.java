package defpackage;

import android.content.Context;
import android.content.Intent;
import ch.qos.logback.classic.Level;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class qlf {
    public static final Set d;
    public static final Intent e;
    public final Context a;
    public final tfj b;
    public final v2y c;

    static {
        Map map = ulf.a;
        uos uosVar = tos.a;
        d = w52.a0(new String[]{szr.A(uosVar.b(zj9.class)), szr.A(uosVar.b(l0a.class)), szr.A(uosVar.b(s0b.class))});
        dlf.a.getClass();
        e = new Intent(clf.a());
    }

    public qlf(tfj tfjVar, Context context) {
        tfjVar.getClass();
        this.a = context;
        this.b = tfjVar;
        this.c = myh.b(new s7c(this, (byte) 23));
    }

    public final blf a() {
        int iC = clf.c(dlf.a, this.a);
        if (iC != 2) {
            return iC != 3 ? blf.NOT_SUPPORTED : blf.INSTALLED;
        }
        return blf.NOT_INSTALLED;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(dlf dlfVar, yk6 yk6Var) throws Throwable {
        nlf nlfVar;
        Object fctVar;
        if (yk6Var instanceof nlf) {
            nlfVar = (nlf) yk6Var;
            int i = nlfVar.j;
            if ((i & Level.ALL_INT) != 0) {
                nlfVar.j = i - Level.ALL_INT;
            } else {
                nlfVar = new nlf(this, yk6Var);
            }
        } else {
            nlfVar = new nlf(this, yk6Var);
        }
        Object objA = nlfVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = nlfVar.j;
        try {
            if (i2 == 0) {
                hzg.W(objA);
                ect ectVar = gct.c;
                xvp xvpVarC = dlfVar.c();
                nlfVar.j = 1;
                objA = xvpVarC.a(nlfVar);
                if (objA == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(objA);
            }
            fctVar = (Set) objA;
            ect ectVar2 = gct.c;
        } catch (Throwable th) {
            ect ectVar3 = gct.c;
            fctVar = new fct(th);
        }
        Throwable thB = gct.b(fctVar);
        if (thB == null) {
            return (Set) fctVar;
        }
        if (thB instanceof CancellationException) {
            throw thB;
        }
        tfj.k(this.b, "HealthConnectManager", "Health Connect service unavailable", thB, null, null, 24);
        return null;
    }

    public final dlf c() throws Throwable {
        Object fctVar;
        if (a() != blf.INSTALLED) {
            tfj.i(this.b, "HealthConnectManager", "Health Connect not available", null, 12);
            return null;
        }
        try {
            ect ectVar = gct.c;
            fctVar = (dlf) this.c.getValue();
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        Throwable thB = gct.b(fctVar);
        if (thB == null) {
            return (dlf) fctVar;
        }
        if (thB instanceof CancellationException) {
            throw thB;
        }
        tfj.k(this.b, "HealthConnectManager", "Health Connect service unavailable", thB, null, null, 24);
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Enum d(Set set, yk6 yk6Var) throws Throwable {
        olf olfVar;
        mlf mlfVar;
        if (yk6Var instanceof olf) {
            olfVar = (olf) yk6Var;
            int i = olfVar.k;
            if ((i & Level.ALL_INT) != 0) {
                olfVar.k = i - Level.ALL_INT;
            } else {
                olfVar = new olf(this, yk6Var);
            }
        } else {
            olfVar = new olf(this, yk6Var);
        }
        Object objB = olfVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = olfVar.k;
        mlf mlfVar2 = null;
        if (i2 == 0) {
            hzg.W(objB);
            dlf dlfVarC = c();
            if (dlfVarC != null) {
                olfVar.h = set;
                olfVar.k = 1;
                objB = b(dlfVarC, olfVar);
                if (objB == vo6Var) {
                    return vo6Var;
                }
            }
            return mlf.NOT_AVAILABLE;
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        set = olfVar.h;
        hzg.W(objB);
        Set set2 = (Set) objB;
        if (set2 != null) {
            if (set2.containsAll(set)) {
                mlfVar = mlf.GRANTED;
            } else {
                mlfVar = !CollectionsKt.Y(set2, set).isEmpty() ? mlf.PARTIALLY_GRANTED : mlf.NOT_GRANTED;
            }
            mlfVar2 = mlfVar;
        }
        if (mlfVar2 != null) {
            return mlfVar2;
        }
        return mlf.NOT_AVAILABLE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x019a, code lost:
    
        if (r0 == r3) goto L48;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(defpackage.yk6 r23, java.lang.String r24, java.util.List r25) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 460
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qlf.e(yk6, java.lang.String, java.util.List):java.lang.Object");
    }
}
