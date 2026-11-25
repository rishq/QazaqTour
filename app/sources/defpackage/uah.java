package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class uah {
    public final m3 a;
    public final boolean b;
    public final short c;
    public int d;

    public uah(b9h b9hVar, m3 m3Var) {
        this.a = m3Var;
        this.b = b9hVar.c;
        this.c = b9hVar.n;
        this.d = m3Var.c.e;
    }

    public final k9h a() {
        m3 m3Var = this.a;
        byte bV = m3Var.v();
        if (bV == 1) {
            return d(true);
        }
        if (bV == 0) {
            return d(false);
        }
        short s = this.c;
        if (bV != 6) {
            if (bV != 8) {
                m3.q(m3Var, "Cannot read Json element because of unexpected ".concat(e78.V(bV)), 0, null, 6);
                throw null;
            }
            int i = this.d + 1;
            this.d = i;
            if (i >= s) {
                keh.l0(s);
                throw null;
            }
            w8h w8hVarB = b();
            this.d--;
            return w8hVarB;
        }
        int i2 = this.d;
        int i3 = i2 + 1;
        this.d = i3;
        if (i3 >= s) {
            keh.l0(s);
            throw null;
        }
        if (i3 == 200) {
            this.d = i2;
            return (k9h) yj8.a(new n030(new sah(this, null)), Unit.a);
        }
        byte bG = m3Var.g((byte) 6);
        if (m3Var.v() == 4) {
            m3.q(m3Var, "Unexpected leading comma", 0, null, 6);
            throw null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        while (m3Var.c()) {
            String strL = this.b ? m3Var.l() : m3Var.j();
            m3Var.g((byte) 5);
            linkedHashMap.put(strL, a());
            bG = m3Var.f();
            if (bG != 4) {
                if (bG == 7) {
                    break;
                }
                m3.q(m3Var, "Expected end of the object or comma", 0, null, 6);
                throw null;
            }
        }
        if (bG == 6) {
            m3Var.g((byte) 7);
        } else if (bG == 4) {
            ut3.y0(m3Var, "object");
            throw null;
        }
        bah bahVar = new bah(linkedHashMap);
        this.d--;
        return bahVar;
    }

    public final w8h b() {
        m3 m3Var = this.a;
        byte bF = m3Var.f();
        if (m3Var.v() == 4) {
            m3.q(m3Var, "Unexpected leading comma", 0, null, 6);
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        while (m3Var.c()) {
            arrayList.add(a());
            bF = m3Var.f();
            if (bF != 4) {
                boolean z = bF == 9;
                int i = m3Var.b;
                if (!z) {
                    m3.q(m3Var, "Expected end of the array or comma", i, null, 4);
                    throw null;
                }
            }
        }
        if (bF == 8) {
            m3Var.g((byte) 9);
        } else if (bF == 4) {
            ut3.y0(m3Var, "array");
            throw null;
        }
        return new w8h(arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x005a  */
    /* JADX WARN: Code duplicated, block: B:22:0x005e  */
    /* JADX WARN: Code duplicated, block: B:23:0x0063  */
    /* JADX WARN: Code duplicated, block: B:26:0x007d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x007e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0092 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0094  */
    /* JADX WARN: Code duplicated, block: B:32:0x0099  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x007e -> B:12:0x0036). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object c(defpackage.zj8 r13, defpackage.x23 r14) {
        /*
            r12 = this;
            boolean r0 = r14 instanceof defpackage.tah
            if (r0 == 0) goto L13
            r0 = r14
            tah r0 = (defpackage.tah) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.n = r1
            goto L18
        L13:
            tah r0 = new tah
            r0.<init>(r12, r14)
        L18:
            java.lang.Object r14 = r0.l
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.n
            r3 = 0
            r4 = 0
            r5 = 6
            r6 = 7
            r7 = 4
            r8 = 1
            if (r2 == 0) goto L3e
            if (r2 != r8) goto L38
            java.lang.String r12 = r0.k
            java.util.LinkedHashMap r13 = r0.j
            uah r2 = r0.i
            zj8 r9 = r0.h
            defpackage.hzg.W(r14)
            r11 = r0
            r0 = r13
            r13 = r9
        L36:
            r9 = r11
            goto L85
        L38:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r12)
            return r4
        L3e:
            defpackage.hzg.W(r14)
            m3 r14 = r12.a
            byte r2 = r14.g(r5)
            byte r9 = r14.v()
            if (r9 == r7) goto Lbd
            java.util.LinkedHashMap r14 = new java.util.LinkedHashMap
            r14.<init>()
        L52:
            m3 r9 = r12.a
            boolean r10 = r9.c()
            if (r10 == 0) goto La7
            boolean r2 = r12.b
            if (r2 == 0) goto L63
            java.lang.String r2 = r9.l()
            goto L67
        L63:
            java.lang.String r2 = r9.j()
        L67:
            r10 = 5
            r9.g(r10)
            kotlin.Unit r9 = kotlin.Unit.a
            r0.h = r13
            r0.i = r12
            r0.j = r14
            r0.k = r2
            r0.n = r8
            vo6 r9 = r13.a(r9, r0)
            if (r9 != r1) goto L7e
            return r1
        L7e:
            r11 = r2
            r2 = r12
            r12 = r11
            r11 = r0
            r0 = r14
            r14 = r9
            goto L36
        L85:
            k9h r14 = (defpackage.k9h) r14
            r0.put(r12, r14)
            m3 r12 = r2.a
            byte r12 = r12.f()
            if (r12 == r7) goto La1
            if (r12 != r6) goto L99
            r14 = r2
            r2 = r12
            r12 = r14
            r14 = r0
            goto La7
        L99:
            m3 r12 = r2.a
            java.lang.String r13 = "Expected end of the object or comma"
            defpackage.m3.q(r12, r13, r3, r4, r5)
            throw r4
        La1:
            r14 = r2
            r2 = r12
            r12 = r14
            r14 = r0
            r0 = r9
            goto L52
        La7:
            m3 r12 = r12.a
            if (r2 != r5) goto Laf
            r12.g(r6)
            goto Lb1
        Laf:
            if (r2 == r7) goto Lb7
        Lb1:
            bah r12 = new bah
            r12.<init>(r14)
            return r12
        Lb7:
            java.lang.String r13 = "object"
            defpackage.ut3.y0(r12, r13)
            throw r4
        Lbd:
            java.lang.String r12 = "Unexpected leading comma"
            defpackage.m3.q(r14, r12, r3, r4, r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uah.c(zj8, x23):java.lang.Object");
    }

    public final hah d(boolean z) {
        boolean z2 = this.b;
        m3 m3Var = this.a;
        String strL = (z2 || !z) ? m3Var.l() : m3Var.j();
        return (z || !Intrinsics.f(strL, "null")) ? new v9h(strL, z, null) : y9h.INSTANCE;
    }
}
