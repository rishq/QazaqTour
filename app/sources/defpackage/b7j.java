package defpackage;

import ch.qos.logback.classic.Level;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class b7j {
    public final ygt a;
    public final ab5 b;
    public final iht c;
    public final sht d;
    public final i710 e;
    public final gqt f;
    public final nv5 g;

    public b7j(ygt ygtVar, ab5 ab5Var, iht ihtVar, sht shtVar, i710 i710Var, gqt gqtVar) {
        ygtVar.getClass();
        ab5Var.getClass();
        ihtVar.getClass();
        shtVar.getClass();
        i710Var.getClass();
        gqtVar.getClass();
        this.a = ygtVar;
        this.b = ab5Var;
        this.c = ihtVar;
        this.d = shtVar;
        this.e = i710Var;
        this.f = gqtVar;
        this.g = new nv5();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(long j, yk6 yk6Var) {
        m6j m6jVar;
        if (yk6Var instanceof m6j) {
            m6jVar = (m6j) yk6Var;
            int i = m6jVar.j;
            if ((i & Level.ALL_INT) != 0) {
                m6jVar.j = i - Level.ALL_INT;
            } else {
                m6jVar = new m6j(this, yk6Var);
            }
        } else {
            m6jVar = new m6j(this, yk6Var);
        }
        Object objZ0 = m6jVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = m6jVar.j;
        if (i2 == 0) {
            hzg.W(objZ0);
            m6jVar.j = 1;
            objZ0 = khg.z0(this.b.a, true, false, new n9(j, (byte) 7), m6jVar);
            if (objZ0 == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objZ0);
        }
        db5 db5Var = (db5) objZ0;
        if (db5Var == null) {
            return null;
        }
        String str = db5Var.e;
        double d = db5Var.f;
        cb5 cb5Var = db5Var.g;
        bb5 bb5Var = cb5Var.a;
        we9 we9Var = new we9(bb5Var.b, bb5Var.a);
        bb5 bb5Var2 = cb5Var.b;
        we9 we9Var2 = new we9(bb5Var2.b, bb5Var2.a);
        bb5 bb5Var3 = cb5Var.c;
        we9 we9Var3 = new we9(bb5Var3.b, bb5Var3.a);
        bb5 bb5Var4 = cb5Var.d;
        return new qa5(str, d, new af9(we9Var, we9Var2, we9Var3, new we9(bb5Var4.b, bb5Var4.a)));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0053, code lost:
    
        if (r9 == r1) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(long r7, defpackage.yk6 r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof defpackage.n6j
            if (r0 == 0) goto L13
            r0 = r9
            n6j r0 = (defpackage.n6j) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            n6j r0 = new n6j
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.i
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.k
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L37
            if (r2 == r5) goto L31
            if (r2 != r4) goto L2b
            defpackage.hzg.W(r9)
            goto L56
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r6)
            return r3
        L31:
            long r7 = r0.h
            defpackage.hzg.W(r9)
            goto L47
        L37:
            defpackage.hzg.W(r9)
            r0.h = r7
            r0.k = r5
            ygt r9 = r6.a
            java.lang.Object r9 = r9.c(r7, r0)
            if (r9 != r1) goto L47
            goto L55
        L47:
            h8h r9 = (defpackage.h8h) r9
            if (r9 == 0) goto L59
            r0.h = r7
            r0.k = r4
            java.lang.Object r9 = r6.j(r9, r0)
            if (r9 != r1) goto L56
        L55:
            return r1
        L56:
            het r9 = (defpackage.het) r9
            return r9
        L59:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b7j.b(long, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0053, code lost:
    
        if (r9 == r1) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(long r7, defpackage.yk6 r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof defpackage.o6j
            if (r0 == 0) goto L13
            r0 = r9
            o6j r0 = (defpackage.o6j) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            o6j r0 = new o6j
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.i
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.k
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L37
            if (r2 == r5) goto L31
            if (r2 != r4) goto L2b
            defpackage.hzg.W(r9)
            goto L56
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r6)
            return r3
        L31:
            long r7 = r0.h
            defpackage.hzg.W(r9)
            goto L47
        L37:
            defpackage.hzg.W(r9)
            r0.h = r7
            r0.k = r5
            ygt r9 = r6.a
            java.lang.Object r9 = r9.f(r7, r0)
            if (r9 != r1) goto L47
            goto L55
        L47:
            h8h r9 = (defpackage.h8h) r9
            if (r9 == 0) goto L59
            r0.h = r7
            r0.k = r4
            java.lang.Object r9 = r6.j(r9, r0)
            if (r9 != r1) goto L56
        L55:
            return r1
        L56:
            het r9 = (defpackage.het) r9
            return r9
        L59:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b7j.c(long, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:25:0x009d  */
    /* JADX WARN: Code duplicated, block: B:28:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00bd -> B:29:0x00be). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object d(long r18, int r20, defpackage.yk6 r21) {
        /*
            Method dump skipped, instruction units count: 290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b7j.d(long, int, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(long j, yk6 yk6Var) {
        u6j u6jVar;
        if (yk6Var instanceof u6j) {
            u6jVar = (u6j) yk6Var;
            int i = u6jVar.j;
            if ((i & Level.ALL_INT) != 0) {
                u6jVar.j = i - Level.ALL_INT;
            } else {
                u6jVar = new u6j(this, yk6Var);
            }
        } else {
            u6jVar = new u6j(this, yk6Var);
        }
        Object objE = u6jVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = u6jVar.j;
        if (i2 == 0) {
            hzg.W(objE);
            u6jVar.j = 1;
            objE = this.a.e(j, u6jVar);
            if (objE == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objE);
        }
        Iterable iterable = (Iterable) objE;
        int i3 = 0;
        if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                hqt hqtVar = ((h8h) it.next()).f;
                if (hqtVar == null || !hqtVar.d) {
                    i3++;
                    if (i3 < 0) {
                        iz4.o();
                        throw null;
                    }
                }
            }
        }
        return new Integer(i3);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x008f  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00a9 -> B:34:0x00aa). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object f(long r7, defpackage.yk6 r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof defpackage.v6j
            if (r0 == 0) goto L13
            r0 = r9
            v6j r0 = (defpackage.v6j) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.n = r1
            goto L18
        L13:
            v6j r0 = new v6j
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.l
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.n
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L44
            if (r2 == r4) goto L3e
            if (r2 != r3) goto L37
            long r7 = r0.h
            java.util.Collection r2 = r0.k
            java.util.Collection r2 = (java.util.Collection) r2
            java.util.Iterator r4 = r0.j
            java.util.Collection r5 = r0.i
            java.util.Collection r5 = (java.util.Collection) r5
            defpackage.hzg.W(r9)
            goto Laa
        L37:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r6)
            r6 = 0
            return r6
        L3e:
            long r7 = r0.h
            defpackage.hzg.W(r9)
            goto L54
        L44:
            defpackage.hzg.W(r9)
            r0.h = r7
            r0.n = r4
            ygt r9 = r6.a
            java.lang.Object r9 = r9.e(r7, r0)
            if (r9 != r1) goto L54
            goto La8
        L54:
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r9 = r9.iterator()
        L5f:
            boolean r4 = r9.hasNext()
            if (r4 == 0) goto L78
            java.lang.Object r4 = r9.next()
            r5 = r4
            h8h r5 = (defpackage.h8h) r5
            hqt r5 = r5.f
            if (r5 == 0) goto L74
            boolean r5 = r5.d
            if (r5 != 0) goto L5f
        L74:
            r2.add(r4)
            goto L5f
        L78:
            java.util.ArrayList r9 = new java.util.ArrayList
            r4 = 10
            int r4 = defpackage.jz4.q(r4, r2)
            r9.<init>(r4)
            java.util.Iterator r2 = r2.iterator()
            r4 = r2
            r2 = r9
        L89:
            boolean r9 = r4.hasNext()
            if (r9 == 0) goto Lb1
            java.lang.Object r9 = r4.next()
            h8h r9 = (defpackage.h8h) r9
            r5 = r2
            java.util.Collection r5 = (java.util.Collection) r5
            r0.i = r5
            r0.j = r4
            r0.k = r5
            r0.h = r7
            r0.n = r3
            java.lang.Object r9 = r6.j(r9, r0)
            if (r9 != r1) goto La9
        La8:
            return r1
        La9:
            r5 = r2
        Laa:
            het r9 = (defpackage.het) r9
            r2.add(r9)
            r2 = r5
            goto L89
        Lb1:
            java.util.List r2 = (java.util.List) r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b7j.f(long, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0073  */
    /* JADX WARN: Code duplicated, block: B:25:0x008d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x008d -> B:26:0x008e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object g(long r7, defpackage.yk6 r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof defpackage.w6j
            if (r0 == 0) goto L13
            r0 = r9
            w6j r0 = (defpackage.w6j) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.n = r1
            goto L18
        L13:
            w6j r0 = new w6j
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.l
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.n
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L43
            if (r2 == r4) goto L3d
            if (r2 != r3) goto L36
            long r7 = r0.h
            java.util.Collection r2 = r0.k
            java.util.Collection r2 = (java.util.Collection) r2
            java.util.Iterator r4 = r0.j
            java.util.Collection r5 = r0.i
            java.util.Collection r5 = (java.util.Collection) r5
            defpackage.hzg.W(r9)
            goto L8e
        L36:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r6)
            r6 = 0
            return r6
        L3d:
            long r7 = r0.h
            defpackage.hzg.W(r9)
            goto L5b
        L43:
            defpackage.hzg.W(r9)
            r0.h = r7
            r0.n = r4
            gqt r9 = r6.f
            bvt r2 = r9.a
            eqt r5 = new eqt
            r5.<init>(r7, r9, r4)
            r9 = 0
            java.lang.Object r9 = defpackage.khg.z0(r2, r4, r9, r5, r0)
            if (r9 != r1) goto L5b
            goto L8c
        L5b:
            java.lang.Iterable r9 = (java.lang.Iterable) r9
            java.util.ArrayList r2 = new java.util.ArrayList
            r4 = 10
            int r4 = defpackage.jz4.q(r4, r9)
            r2.<init>(r4)
            java.util.Iterator r9 = r9.iterator()
            r4 = r9
        L6d:
            boolean r9 = r4.hasNext()
            if (r9 == 0) goto L95
            java.lang.Object r9 = r4.next()
            h8h r9 = (defpackage.h8h) r9
            r5 = r2
            java.util.Collection r5 = (java.util.Collection) r5
            r0.i = r5
            r0.j = r4
            r0.k = r5
            r0.h = r7
            r0.n = r3
            java.lang.Object r9 = r6.j(r9, r0)
            if (r9 != r1) goto L8d
        L8c:
            return r1
        L8d:
            r5 = r2
        L8e:
            het r9 = (defpackage.het) r9
            r2.add(r9)
            r2 = r5
            goto L6d
        L95:
            java.util.List r2 = (java.util.List) r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b7j.g(long, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0073  */
    /* JADX WARN: Code duplicated, block: B:25:0x008d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x008d -> B:26:0x008e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object h(long r8, defpackage.yk6 r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof defpackage.x6j
            if (r0 == 0) goto L13
            r0 = r10
            x6j r0 = (defpackage.x6j) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.n = r1
            goto L18
        L13:
            x6j r0 = new x6j
            r0.<init>(r7, r10)
        L18:
            java.lang.Object r10 = r0.l
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.n
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L43
            if (r2 == r4) goto L3d
            if (r2 != r3) goto L36
            long r8 = r0.h
            java.util.Collection r2 = r0.k
            java.util.Collection r2 = (java.util.Collection) r2
            java.util.Iterator r4 = r0.j
            java.util.Collection r5 = r0.i
            java.util.Collection r5 = (java.util.Collection) r5
            defpackage.hzg.W(r10)
            goto L8e
        L36:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r7)
            r7 = 0
            return r7
        L3d:
            long r8 = r0.h
            defpackage.hzg.W(r10)
            goto L5b
        L43:
            defpackage.hzg.W(r10)
            r0.h = r8
            r0.n = r4
            gqt r10 = r7.f
            bvt r2 = r10.a
            eqt r5 = new eqt
            r6 = 0
            r5.<init>(r8, r10, r6)
            java.lang.Object r10 = defpackage.khg.z0(r2, r4, r6, r5, r0)
            if (r10 != r1) goto L5b
            goto L8c
        L5b:
            java.lang.Iterable r10 = (java.lang.Iterable) r10
            java.util.ArrayList r2 = new java.util.ArrayList
            r4 = 10
            int r4 = defpackage.jz4.q(r4, r10)
            r2.<init>(r4)
            java.util.Iterator r10 = r10.iterator()
            r4 = r10
        L6d:
            boolean r10 = r4.hasNext()
            if (r10 == 0) goto L95
            java.lang.Object r10 = r4.next()
            h8h r10 = (defpackage.h8h) r10
            r5 = r2
            java.util.Collection r5 = (java.util.Collection) r5
            r0.i = r5
            r0.j = r4
            r0.k = r5
            r0.h = r8
            r0.n = r3
            java.lang.Object r10 = r7.j(r10, r0)
            if (r10 != r1) goto L8d
        L8c:
            return r1
        L8d:
            r5 = r2
        L8e:
            het r10 = (defpackage.het) r10
            r2.add(r10)
            r2 = r5
            goto L6d
        L95:
            java.util.List r2 = (java.util.List) r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b7j.h(long, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0083  */
    /* JADX WARN: Code duplicated, block: B:26:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00a3 -> B:27:0x00a4). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.io.Serializable i(long r12, int r14, defpackage.yk6 r15) {
        /*
            r11 = this;
            boolean r0 = r15 instanceof defpackage.y6j
            if (r0 == 0) goto L13
            r0 = r15
            y6j r0 = (defpackage.y6j) r0
            int r1 = r0.q
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.q = r1
            goto L18
        L13:
            y6j r0 = new y6j
            r0.<init>(r11, r15)
        L18:
            java.lang.Object r15 = r0.o
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.q
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L50
            if (r2 == r4) goto L46
            if (r2 != r3) goto L40
            int r12 = r0.i
            long r13 = r0.h
            java.util.Collection r2 = r0.n
            java.util.Collection r2 = (java.util.Collection) r2
            b7j r4 = r0.m
            java.util.Iterator r6 = r0.l
            java.util.Collection r7 = r0.k
            java.util.Collection r7 = (java.util.Collection) r7
            b7j r8 = r0.j
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            defpackage.hzg.W(r15)
            goto La4
        L40:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r11)
            return r5
        L46:
            int r14 = r0.i
            long r12 = r0.h
            b7j r2 = r0.j
            defpackage.hzg.W(r15)
            goto L65
        L50:
            defpackage.hzg.W(r15)
            r0.j = r11
            r0.h = r12
            r0.i = r14
            r0.q = r4
            ygt r15 = r11.a
            java.lang.Object r15 = r15.l(r12, r14, r0)
            if (r15 != r1) goto L64
            goto La2
        L64:
            r2 = r11
        L65:
            java.lang.Iterable r15 = (java.lang.Iterable) r15
            java.util.ArrayList r4 = new java.util.ArrayList
            r6 = 10
            int r6 = defpackage.jz4.q(r6, r15)
            r4.<init>(r6)
            java.util.Iterator r15 = r15.iterator()
            r9 = r12
            r12 = r14
            r13 = r9
            r6 = r4
            r4 = r2
            r2 = r6
            r6 = r15
        L7d:
            boolean r15 = r6.hasNext()
            if (r15 == 0) goto Lab
            java.lang.Object r15 = r6.next()
            h8h r15 = (defpackage.h8h) r15
            r0.j = r5
            r7 = r2
            java.util.Collection r7 = (java.util.Collection) r7
            r0.k = r7
            r0.l = r6
            r0.m = r4
            r0.n = r7
            r0.h = r13
            r0.i = r12
            r0.q = r3
            java.lang.Object r15 = r11.j(r15, r0)
            if (r15 != r1) goto La3
        La2:
            return r1
        La3:
            r7 = r2
        La4:
            het r15 = (defpackage.het) r15
            r2.add(r15)
            r2 = r7
            goto L7d
        Lab:
            java.util.List r2 = (java.util.List) r2
            i710 r11 = r4.e
            nv5 r12 = r4.g
            r11.getClass()
            r2.getClass()
            g1s r11 = r11.i
            c6x r11 = r11.b
            java.lang.Object r11 = r11.getValue()
            ue3 r11 = (defpackage.ue3) r11
            java.util.ArrayList r11 = defpackage.i710.b(r11, r12, r2)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b7j.i(long, int, yk6):java.io.Serializable");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j(h8h h8hVar, yk6 yk6Var) {
        z6j z6jVar;
        if (yk6Var instanceof z6j) {
            z6jVar = (z6j) yk6Var;
            int i = z6jVar.k;
            if ((i & Level.ALL_INT) != 0) {
                z6jVar.k = i - Level.ALL_INT;
            } else {
                z6jVar = new z6j(this, yk6Var);
            }
        } else {
            z6jVar = new z6j(this, yk6Var);
        }
        Object vq10Var = z6jVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = z6jVar.k;
        vq10 vq10Var2 = null;
        if (i2 == 0) {
            hzg.W(vq10Var);
            Long l = h8hVar.a.f;
            if (l != null) {
                long jLongValue = l.longValue();
                z6jVar.h = h8hVar;
                z6jVar.k = 1;
                wq10 wq10VarA = ((v78) this.c.a).A(jLongValue);
                if (wq10VarA != null) {
                    long remoteId = wq10VarA.getRemoteId();
                    String username = wq10VarA.getUsername();
                    String str = username == null ? "" : username;
                    String firstName = wq10VarA.getFirstName();
                    String str2 = firstName == null ? "" : firstName;
                    String lastName = wq10VarA.getLastName();
                    String str3 = lastName == null ? "" : lastName;
                    y30 y30Var = z30.Companion;
                    String uuid = wq10VarA.getUuid();
                    y30Var.getClass();
                    vq10Var = new vq10(remoteId, str, str2, str3, y30.a(uuid));
                } else {
                    vq10Var = null;
                }
                if (vq10Var == vo6Var) {
                    return vo6Var;
                }
            }
            this.d.getClass();
            return sht.a(h8hVar, vq10Var2);
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        h8hVar = z6jVar.h;
        hzg.W(vq10Var);
        vq10Var2 = (vq10) vq10Var;
        this.d.getClass();
        return sht.a(h8hVar, vq10Var2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object k(long j, yk6 yk6Var) {
        a7j a7jVar;
        if (yk6Var instanceof a7j) {
            a7jVar = (a7j) yk6Var;
            int i = a7jVar.j;
            if ((i & Level.ALL_INT) != 0) {
                a7jVar.j = i - Level.ALL_INT;
            } else {
                a7jVar = new a7j(this, yk6Var);
            }
        } else {
            a7jVar = new a7j(this, yk6Var);
        }
        Object objA = a7jVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = a7jVar.j;
        if (i2 == 0) {
            hzg.W(objA);
            a7jVar.j = 1;
            objA = this.a.a(j, a7jVar);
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
        return Boolean.valueOf(((Number) objA).intValue() > 0);
    }
}
