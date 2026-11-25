package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class c7w implements nvm {
    public final e21 b;
    public final lgl c;
    public final hpw d;
    public final ar9 e;
    public final br9 f;
    public final e6x g;

    public c7w(e21 e21Var, lgl lglVar, to6 to6Var, hpw hpwVar) {
        e21Var.getClass();
        lglVar.getClass();
        to6Var.getClass();
        this.b = e21Var;
        this.c = lglVar;
        this.d = hpwVar;
        ar9 ar9Var = new ar9();
        this.e = ar9Var;
        this.f = new br9(ar9Var);
        cgu cguVarN0 = ut3.N0(new lju(this, (byte) 25));
        e6x e6xVarO = al6.O(Boolean.FALSE);
        this.g = e6xVarO;
        uq50.O(new nfd(new ced(e6xVarO, new a10(this, null, (byte) 15), (byte) 2), cguVarN0, new y6w(this, null)), to6Var);
    }

    @Override // defpackage.nvm
    public final long A(int i, long j) {
        boolean z = i == 1;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j & 4294967295L));
        if (z) {
            Boolean bool = Boolean.TRUE;
            e6x e6xVar = this.g;
            e6xVar.getClass();
            e6xVar.m(null, bool);
        }
        e21 e21Var = this.b;
        if (e21Var.d().c <= 1 || fIntBitsToFloat >= 0.0f || !z) {
            return 0L;
        }
        return (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(e21Var.c(fIntBitsToFloat))) & 4294967295L);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004d, code lost:
    
        if (defpackage.e21.b(r13, r5, r0) == r1) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005a, code lost:
    
        if (r13.i(r12, r0) == r1) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(float r12, defpackage.yk6 r13) {
        /*
            r11 = this;
            boolean r0 = r13 instanceof defpackage.b7w
            if (r0 == 0) goto L13
            r0 = r13
            b7w r0 = (defpackage.b7w) r0
            int r1 = r0.j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.j = r1
            goto L18
        L13:
            b7w r0 = new b7w
            r0.<init>(r11, r13)
        L18:
            java.lang.Object r13 = r0.h
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.j
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L35
            if (r2 == r4) goto L31
            if (r2 != r3) goto L2a
            defpackage.hzg.W(r13)
            goto L5d
        L2a:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r11)
            r11 = 0
            return r11
        L31:
            defpackage.hzg.W(r13)
            goto L50
        L35:
            defpackage.hzg.W(r13)
            hpw r8 = r11.d
            e21 r13 = r11.b
            if (r8 == 0) goto L53
            p11 r5 = new p11
            r6 = 2
            r10 = 0
            r9 = r11
            r7 = r12
            r5.<init>(r6, r7, r8, r9, r10)
            r0.j = r4
            java.lang.Object r11 = defpackage.e21.b(r13, r5, r0)
            if (r11 != r1) goto L50
            goto L5c
        L50:
            kotlin.Unit r11 = kotlin.Unit.a
            return r11
        L53:
            r7 = r12
            r0.j = r3
            java.lang.Object r11 = r13.i(r7, r0)
            if (r11 != r1) goto L5d
        L5c:
            return r1
        L5d:
            kotlin.Unit r11 = kotlin.Unit.a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c7w.a(float, yk6):java.lang.Object");
    }

    @Override // defpackage.nvm
    public final long h0(long j, int i, long j2) {
        e21 e21Var = this.b;
        if (e21Var.d().c <= 1 || i != 1) {
            return 0L;
        }
        return (((long) Float.floatToRawIntBits(e21Var.c(Float.intBitsToFloat((int) (j2 & 4294967295L))))) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.nvm
    public final Object n(long j, long j2, Continuation continuation) {
        z6w z6wVar;
        long j3;
        if (continuation instanceof z6w) {
            z6wVar = (z6w) continuation;
            int i = z6wVar.k;
            if ((i & Level.ALL_INT) != 0) {
                z6wVar.k = i - Level.ALL_INT;
            } else {
                z6wVar = new z6w(this, (yk6) continuation);
            }
        } else {
            z6wVar = new z6w(this, (yk6) continuation);
        }
        Object obj = z6wVar.i;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = z6wVar.k;
        if (i2 == 0) {
            hzg.W(obj);
            if (Float.isNaN(this.b.e())) {
                j3 = 0;
            } else {
                float fE = ge20.e(j2);
                z6wVar.h = j2;
                z6wVar.k = 1;
                if (a(fE, z6wVar) == obj2) {
                    return obj2;
                }
            }
            return new ge20(j3);
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        j2 = z6wVar.h;
        hzg.W(obj);
        j3 = j2;
        return new ge20(j3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.nvm
    public final Object v0(long j, yk6 yk6Var) {
        a7w a7wVar;
        long j2;
        if (yk6Var instanceof a7w) {
            a7wVar = (a7w) yk6Var;
            int i = a7wVar.k;
            if ((i & Level.ALL_INT) != 0) {
                a7wVar.k = i - Level.ALL_INT;
            } else {
                a7wVar = new a7w(this, yk6Var);
            }
        } else {
            a7wVar = new a7w(this, yk6Var);
        }
        Object obj = a7wVar.i;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = a7wVar.k;
        if (i2 == 0) {
            hzg.W(obj);
            float fE = ge20.e(j);
            e21 e21Var = this.b;
            float fE2 = e21Var.e();
            j2 = 0;
            if (!Float.isNaN(fE2) && fE < 0.0f && fE2 > e21Var.d().d()) {
                a7wVar.h = j;
                a7wVar.k = 1;
                if (a(fE, a7wVar) == obj2) {
                    return obj2;
                }
            }
            return new ge20(j2);
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        j = a7wVar.h;
        hzg.W(obj);
        j2 = j;
        return new ge20(j2);
    }
}
