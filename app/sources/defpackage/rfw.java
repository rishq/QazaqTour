package defpackage;

import ch.qos.logback.classic.Level;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class rfw {
    public final oil a;
    public final kx50 b;
    public final cgu c;

    public rfw(String str) {
        str.getClass();
        this.a = uq50.f();
        this.b = new kx50((byte) 4);
        this.c = new cgu(new x91(2, null, (byte) 6));
    }

    public final Integer a() {
        return new Integer(((AtomicInteger) this.b.c).get());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005d, code lost:
    
        if (r8 == r1) goto L25;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [rfw] */
    /* JADX WARN: Type inference failed for: r6v1, types: [mil] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v4, types: [mil] */
    /* JADX WARN: Type inference failed for: r6v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(kotlin.jvm.functions.Function1 r7, defpackage.yk6 r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof defpackage.pfw
            if (r0 == 0) goto L13
            r0 = r8
            pfw r0 = (defpackage.pfw) r0
            int r1 = r0.l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.l = r1
            goto L18
        L13:
            pfw r0 = new pfw
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.j
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.l
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L41
            if (r2 == r4) goto L37
            if (r2 != r3) goto L31
            java.lang.Object r6 = r0.h
            mil r6 = (defpackage.mil) r6
            defpackage.hzg.W(r8)     // Catch: java.lang.Throwable -> L2f
            goto L60
        L2f:
            r7 = move-exception
            goto L64
        L31:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r6)
            return r5
        L37:
            oil r6 = r0.i
            java.lang.Object r7 = r0.h
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            defpackage.hzg.W(r8)
            goto L53
        L41:
            defpackage.hzg.W(r8)
            r0.h = r7
            oil r6 = r6.a
            r0.i = r6
            r0.l = r4
            java.lang.Object r8 = r6.a(r0)
            if (r8 != r1) goto L53
            goto L5f
        L53:
            r0.h = r6     // Catch: java.lang.Throwable -> L2f
            r0.i = r5     // Catch: java.lang.Throwable -> L2f
            r0.l = r3     // Catch: java.lang.Throwable -> L2f
            java.lang.Object r8 = r7.invoke(r0)     // Catch: java.lang.Throwable -> L2f
            if (r8 != r1) goto L60
        L5f:
            return r1
        L60:
            r6.c(r5)
            return r8
        L64:
            r6.c(r5)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rfw.b(kotlin.jvm.functions.Function1, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0054  */
    /* JADX WARN: Code duplicated, block: B:29:0x005f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(Function2 function2, yk6 yk6Var) throws Throwable {
        qfw qfwVar;
        oil oilVar;
        boolean z;
        Throwable th;
        if (yk6Var instanceof qfw) {
            qfwVar = (qfw) yk6Var;
            int i = qfwVar.l;
            if ((i & Level.ALL_INT) != 0) {
                qfwVar.l = i - Level.ALL_INT;
            } else {
                qfwVar = new qfw(this, yk6Var);
            }
        } else {
            qfwVar = new qfw(this, yk6Var);
        }
        Object obj = qfwVar.j;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = qfwVar.l;
        if (i2 != 0) {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = qfwVar.i;
            oilVar = qfwVar.h;
            try {
                hzg.W(obj);
                if (z) {
                    oilVar.c(null);
                }
                return obj;
            } catch (Throwable th2) {
                th = th2;
                if (z) {
                    oilVar.c(null);
                }
                throw th;
            }
        }
        hzg.W(obj);
        oil oilVar2 = this.a;
        boolean zTryLock = oilVar2.tryLock();
        try {
            Object objValueOf = Boolean.valueOf(zTryLock);
            qfwVar.h = oilVar2;
            qfwVar.i = zTryLock;
            qfwVar.l = 1;
            Object objInvoke = function2.invoke(objValueOf, qfwVar);
            if (objInvoke == obj2) {
                return obj2;
            }
            oilVar = oilVar2;
            z = zTryLock;
            obj = objInvoke;
            if (z) {
                oilVar.c(null);
            }
            return obj;
        } catch (Throwable th3) {
            oilVar = oilVar2;
            z = zTryLock;
            th = th3;
            if (z) {
                oilVar.c(null);
            }
            throw th;
        }
    }
}
