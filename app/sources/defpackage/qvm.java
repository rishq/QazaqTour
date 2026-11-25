package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class qvm {
    public vvm a;
    public vvm b;
    public Function0 c = new v91(this, 12);
    public to6 d;

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0052, code lost:
    
        if (r0 == r1) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x006d, code lost:
    
        if (r0 == r1) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x006f, code lost:
    
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(long r9, long r11, defpackage.yk6 r13) {
        /*
            r8 = this;
            boolean r0 = r13 instanceof defpackage.ovm
            if (r0 == 0) goto L14
            r0 = r13
            ovm r0 = (defpackage.ovm) r0
            int r1 = r0.j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.j = r1
        L12:
            r13 = r0
            goto L1a
        L14:
            ovm r0 = new ovm
            r0.<init>(r8, r13)
            goto L12
        L1a:
            java.lang.Object r0 = r13.h
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r13.j
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L37
            if (r2 == r5) goto L33
            if (r2 != r4) goto L2d
            defpackage.hzg.W(r0)
            goto L70
        L2d:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r8)
            return r3
        L33:
            defpackage.hzg.W(r0)
            goto L55
        L37:
            defpackage.hzg.W(r0)
            vvm r0 = r8.a
            if (r0 == 0) goto L43
            vvm r0 = r0.d1()
            goto L44
        L43:
            r0 = r3
        L44:
            r6 = 0
            if (r0 != 0) goto L5c
            vvm r8 = r8.b
            if (r8 == 0) goto L76
            r13.j = r5
            java.lang.Object r0 = r8.n(r9, r11, r13)
            if (r0 != r1) goto L55
            goto L6f
        L55:
            ge20 r0 = (defpackage.ge20) r0
            long r6 = r0.j()
            goto L76
        L5c:
            vvm r8 = r8.a
            if (r8 == 0) goto L64
            vvm r3 = r8.d1()
        L64:
            r8 = r3
            if (r8 == 0) goto L76
            r13.j = r4
            java.lang.Object r0 = r8.n(r9, r11, r13)
            if (r0 != r1) goto L70
        L6f:
            return r1
        L70:
            ge20 r0 = (defpackage.ge20) r0
            long r6 = r0.j()
        L76:
            ge20 r8 = defpackage.ge20.a(r6)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qvm.a(long, long, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(long j, yk6 yk6Var) {
        pvm pvmVar;
        long j2;
        if (yk6Var instanceof pvm) {
            pvmVar = (pvm) yk6Var;
            int i = pvmVar.j;
            if ((i & Level.ALL_INT) != 0) {
                pvmVar.j = i - Level.ALL_INT;
            } else {
                pvmVar = new pvm(this, yk6Var);
            }
        } else {
            pvmVar = new pvm(this, yk6Var);
        }
        Object objV0 = pvmVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = pvmVar.j;
        if (i2 == 0) {
            hzg.W(objV0);
            vvm vvmVar = this.a;
            vvm vvmVarD1 = vvmVar != null ? vvmVar.d1() : null;
            if (vvmVarD1 != null) {
                pvmVar.j = 1;
                objV0 = vvmVarD1.v0(j, pvmVar);
                if (objV0 == vo6Var) {
                    return vo6Var;
                }
            } else {
                j2 = 0;
            }
            return ge20.a(j2);
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(objV0);
        j2 = ((ge20) objV0).j();
        return ge20.a(j2);
    }

    public final to6 c() {
        to6 to6Var = (to6) this.c.invoke();
        if (to6Var != null) {
            return to6Var;
        }
        k530.f("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
        return null;
    }
}
