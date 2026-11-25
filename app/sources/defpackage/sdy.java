package defpackage;

import androidx.compose.ui.input.pointer.PointerEventTimeoutCancellationException;
import ch.qos.logback.classic.Level;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class sdy {
    public static final qxs a = new qxs(3, null, 1);

    /* JADX WARN: Code duplicated, block: B:17:0x0049 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0053  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0047 -> B:18:0x004a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:0:?
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object a(defpackage.swx r6, boolean r7, defpackage.nsq r8, kotlin.coroutines.Continuation r9) {
        /*
            boolean r0 = r9 instanceof defpackage.gdy
            if (r0 == 0) goto L13
            r0 = r9
            gdy r0 = (defpackage.gdy) r0
            int r1 = r0.l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.l = r1
            goto L18
        L13:
            gdy r0 = new gdy
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.k
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.l
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L31
            boolean r6 = r0.j
            nsq r7 = r0.i
            swx r8 = r0.h
            defpackage.hzg.W(r9)
            r5 = r7
            r7 = r6
            r6 = r8
            r8 = r5
            goto L4a
        L31:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r6)
            r6 = 0
            return r6
        L38:
            defpackage.hzg.W(r9)
        L3b:
            r0.h = r6
            r0.i = r8
            r0.j = r7
            r0.l = r3
            java.lang.Object r9 = r6.a(r8, r0)
            if (r9 != r1) goto L4a
            return r1
        L4a:
            msq r9 = (defpackage.msq) r9
            r2 = 0
            boolean r4 = f(r9, r7, r2)
            if (r4 == 0) goto L3b
            java.util.List r6 = r9.a
            java.lang.Object r6 = r6.get(r2)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sdy.a(swx, boolean, nsq, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Object b(swx swxVar, Continuation continuation, int i) {
        return a(swxVar, (i & 1) != 0, nsq.Main, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0044 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x004e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0042 -> B:18:0x0045). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:0:?
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object c(defpackage.swx r6, defpackage.nsq r7, defpackage.x23 r8) {
        /*
            boolean r0 = r8 instanceof defpackage.hdy
            if (r0 == 0) goto L13
            r0 = r8
            hdy r0 = (defpackage.hdy) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            hdy r0 = new hdy
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.j
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.k
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2e
            nsq r6 = r0.i
            swx r7 = r0.h
            defpackage.hzg.W(r8)
            r5 = r7
            r7 = r6
            r6 = r5
            goto L45
        L2e:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r6)
            r6 = 0
            return r6
        L35:
            defpackage.hzg.W(r8)
        L38:
            r0.h = r6
            r0.i = r7
            r0.k = r3
            java.lang.Object r8 = r6.a(r7, r0)
            if (r8 != r1) goto L45
            return r1
        L45:
            msq r8 = (defpackage.msq) r8
            r2 = 0
            boolean r4 = f(r8, r2, r3)
            if (r4 == 0) goto L38
            java.util.List r6 = r8.a
            java.lang.Object r6 = r6.get(r2)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sdy.c(swx, nsq, x23):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x004d A[LOOP:0: B:19:0x004b->B:20:0x004d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:23:0x0064  */
    /* JADX WARN: Code duplicated, block: B:26:0x006f A[LOOP:1: B:22:0x0062->B:26:0x006f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:31:0x0033 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x003b -> B:18:0x003e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:23:0x0064
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object d(defpackage.swx r8, defpackage.yk6 r9) {
        /*
            boolean r0 = r9 instanceof defpackage.jdy
            if (r0 == 0) goto L13
            r0 = r9
            jdy r0 = (defpackage.jdy) r0
            int r1 = r0.j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.j = r1
            goto L18
        L13:
            jdy r0 = new jdy
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.i
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.j
            r3 = 1
            if (r2 == 0) goto L30
            if (r2 != r3) goto L29
            swx r8 = r0.h
            defpackage.hzg.W(r9)
            goto L3e
        L29:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r8)
            r8 = 0
            return r8
        L30:
            defpackage.hzg.W(r9)
        L33:
            r0.h = r8
            r0.j = r3
            java.lang.Object r9 = defpackage.swx.c(r8, r0)
            if (r9 != r1) goto L3e
            return r1
        L3e:
            msq r9 = (defpackage.msq) r9
            java.util.List r2 = r9.a
            r4 = r2
            java.util.Collection r4 = (java.util.Collection) r4
            int r4 = r4.size()
            r5 = 0
            r6 = r5
        L4b:
            if (r6 >= r4) goto L59
            java.lang.Object r7 = r2.get(r6)
            ssq r7 = (defpackage.ssq) r7
            r7.a()
            int r6 = r6 + 1
            goto L4b
        L59:
            java.util.List r9 = r9.a
            r2 = r9
            java.util.Collection r2 = (java.util.Collection) r2
            int r2 = r2.size()
        L62:
            if (r5 >= r2) goto L72
            java.lang.Object r4 = r9.get(r5)
            ssq r4 = (defpackage.ssq) r4
            boolean r4 = r4.d
            if (r4 == 0) goto L6f
            goto L33
        L6f:
            int r5 = r5 + 1
            goto L62
        L72:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sdy.d(swx, yk6):java.lang.Object");
    }

    public static Object e(wsq wsqVar, y3e y3eVar, Function1 function1, Continuation continuation, int i) {
        if ((i & 4) != 0) {
            y3eVar = a;
        }
        y3e y3eVar2 = y3eVar;
        if ((i & 8) != 0) {
            function1 = null;
        }
        Object objA0 = al6.a0(new fu(wsqVar, null, null, y3eVar2, function1, null, (byte) 19), continuation);
        return objA0 == vo6.COROUTINE_SUSPENDED ? objA0 : Unit.a;
    }

    public static final boolean f(msq msqVar, boolean z, boolean z2) {
        if (z2) {
            List list = msqVar.a;
            int size = list.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    if ((msqVar.d & 33) != 0) {
                        break;
                    }
                    return false;
                }
                if (((ssq) list.get(i)).i != 2) {
                    break;
                }
                i++;
            }
        }
        List list2 = msqVar.a;
        int size2 = list2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ssq ssqVar = (ssq) list2.get(i2);
            if (!(z ? a930.r(ssqVar) : a930.s(ssqVar))) {
                return false;
            }
        }
        return true;
    }

    public static y1x g(to6 to6Var, m7h m7hVar, Function2 function2) {
        return ln1.f0(to6Var, null, yo6.UNDISPATCHED, new in7(m7hVar, function2, null, (byte) 1), 1);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:102:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:106:0x03e9  */
    /* JADX WARN: Code duplicated, block: B:26:0x018d  */
    /* JADX WARN: Code duplicated, block: B:27:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:29:0x01af  */
    /* JADX WARN: Code duplicated, block: B:32:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:34:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:37:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:40:0x0218  */
    /* JADX WARN: Code duplicated, block: B:43:0x023f  */
    /* JADX WARN: Code duplicated, block: B:46:0x024c  */
    /* JADX WARN: Code duplicated, block: B:48:0x0250  */
    /* JADX WARN: Code duplicated, block: B:49:0x0257  */
    /* JADX WARN: Code duplicated, block: B:51:0x025b  */
    /* JADX WARN: Code duplicated, block: B:54:0x0264  */
    /* JADX WARN: Code duplicated, block: B:55:0x026f  */
    /* JADX WARN: Code duplicated, block: B:57:0x027e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x0280 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x0282  */
    /* JADX WARN: Code duplicated, block: B:60:0x028e  */
    /* JADX WARN: Code duplicated, block: B:63:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:66:0x02ca A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:68:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:70:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:71:0x0307  */
    /* JADX WARN: Code duplicated, block: B:73:0x030c  */
    /* JADX WARN: Code duplicated, block: B:76:0x032a  */
    /* JADX WARN: Code duplicated, block: B:78:0x0334  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:81:0x0352  */
    /* JADX WARN: Code duplicated, block: B:84:0x0361  */
    /* JADX WARN: Code duplicated, block: B:87:0x0388  */
    /* JADX WARN: Code duplicated, block: B:90:0x0397  */
    /* JADX WARN: Code duplicated, block: B:92:0x039b  */
    /* JADX WARN: Code duplicated, block: B:94:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:96:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:98:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:99:0x03cc  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v33 */
    /* JADX WARN: Type inference failed for: r0v37, types: [ssq] */
    /* JADX WARN: Type inference failed for: r0v57 */
    /* JADX WARN: Type inference failed for: r0v58 */
    /* JADX WARN: Type inference failed for: r10v1, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v4, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r10v7, types: [java.lang.Object, kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r13v11, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r13v12, types: [java.lang.Object, kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v19 */
    /* JADX WARN: Type inference failed for: r13v20 */
    /* JADX WARN: Type inference failed for: r13v5, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r14v14, types: [ssq] */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v18 */
    /* JADX WARN: Type inference failed for: r14v19 */
    /* JADX WARN: Type inference failed for: r14v20 */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.Object, ssq] */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v44 */
    /* JADX WARN: Type inference failed for: r1v45 */
    /* JADX WARN: Type inference failed for: r1v46 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v26, types: [java.lang.Object, ssq] */
    /* JADX WARN: Type inference failed for: r4v33 */
    /* JADX WARN: Type inference failed for: r4v41 */
    /* JADX WARN: Type inference failed for: r4v42 */
    /* JADX WARN: Type inference failed for: r4v43 */
    /* JADX WARN: Type inference failed for: r4v44 */
    public static final Object h(swx swxVar, to6 to6Var, a4r a4rVar, Function1 function1, Function1 function2, y3e y3eVar, Function1 function3, x23 x23Var) {
        ody odyVar;
        a4r a4rVar2;
        Function1 function4;
        Function1 function5;
        y3e y3eVar2;
        swx swxVar2;
        Function1 function6;
        to6 to6Var2;
        ssq ssqVar;
        ?? r10;
        y1x y1xVarF0;
        ssq ssqVar2;
        a4r a4rVar3;
        Object objI;
        Function1 function7;
        m7h m7hVar;
        swx swxVar3;
        Function1 function8;
        a4r a4rVar4;
        Function1 function9;
        y3e y3eVar3;
        Object objJ;
        Function1 function10;
        to6 to6Var3;
        a4r a4rVar5;
        Function1 function11;
        y3e y3eVar4;
        boolean z;
        y3e y3eVar5;
        ?? r11;
        ?? r1;
        y1x y1xVarG;
        y1x y1xVar;
        Function1 function12;
        Object objH;
        Function1 function13;
        ?? r4;
        swx swxVar4;
        m7h m7hVar2;
        fjj fjjVar;
        ?? A;
        to6 to6Var4;
        a4r a4rVar6;
        ?? r12;
        ssq ssqVar3;
        ?? r13;
        y1x y1xVarF1;
        a4r a4rVar7;
        Object objI2;
        Function1 function14;
        a4r a4rVar8;
        m7h m7hVar3;
        ssq ssqVar4;
        ?? r0;
        boolean z2;
        ?? r14;
        ?? r15;
        ?? r2;
        ?? r5;
        fjj fjjVar2;
        ?? A2;
        m7h m7hVar4;
        to6 to6Var5;
        a4r a4rVar9;
        ?? r16;
        if (x23Var instanceof ody) {
            odyVar = (ody) x23Var;
            int i = odyVar.r;
            if ((i & Level.ALL_INT) != 0) {
                odyVar.r = i - Level.ALL_INT;
            } else {
                odyVar = new ody(x23Var);
            }
        } else {
            odyVar = new ody(x23Var);
        }
        Object objJ2 = odyVar.q;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = odyVar.r;
        Object obj = null;
        ejj ejjVar = ejj.a;
        qxs qxsVar = a;
        byte b = 1;
        switch (i2) {
            case 0:
                hzg.W(objJ2);
                odyVar.h = swxVar;
                odyVar.i = to6Var;
                a4rVar2 = a4rVar;
                odyVar.j = a4rVar2;
                function4 = function1;
                odyVar.k = function4;
                function5 = function2;
                odyVar.l = function5;
                y3eVar2 = y3eVar;
                odyVar.m = y3eVar2;
                odyVar.n = function3;
                odyVar.r = 1;
                Object objB = b(swxVar, odyVar, 3);
                if (objB != vo6Var) {
                    swxVar2 = swxVar;
                    function6 = function3;
                    to6Var2 = to6Var;
                    objJ2 = objB;
                    ssqVar = (ssq) objJ2;
                    ssqVar.a();
                    r10 = 0;
                    z = false;
                    y1xVarF0 = ln1.f0(to6Var2, null, yo6.UNDISPATCHED, new ldy(a4rVar2, r10, b), 1);
                    if (y3eVar2 != qxsVar) {
                        a4r a4rVar10 = a4rVar2;
                        pdy pdyVar = new pdy(y3eVar2, a4rVar10, ssqVar, r10, (byte) 0);
                        a4rVar3 = a4rVar10;
                        ssqVar2 = ssqVar;
                        g(to6Var2, y1xVarF0, pdyVar);
                    } else {
                        a4r a4rVar11 = a4rVar2;
                        ssqVar2 = ssqVar;
                        a4rVar3 = a4rVar11;
                    }
                    if (function5 == null) {
                        odyVar.h = swxVar2;
                        odyVar.i = to6Var2;
                        odyVar.j = a4rVar3;
                        odyVar.k = function4;
                        odyVar.l = function5;
                        odyVar.m = y3eVar2;
                        odyVar.n = function6;
                        odyVar.o = y1xVarF0;
                        odyVar.r = 2;
                        objJ = j(swxVar2, nsq.Main, odyVar);
                        if (objJ != vo6Var) {
                            function10 = function6;
                            m7hVar = y1xVarF0;
                            swxVar3 = swxVar2;
                            to6Var3 = to6Var2;
                            a4rVar5 = a4rVar3;
                            objJ2 = objJ;
                            y3e y3eVar6 = y3eVar2;
                            function11 = function4;
                            y3eVar4 = y3eVar6;
                            a4rVar4 = a4rVar5;
                            y3eVar5 = y3eVar4;
                            r1 = (ssq) objJ2;
                            r11 = z;
                            if (r1 == 0) {
                                y1xVarG = g(to6Var3, m7hVar, new kdy(a4rVar4, r11, (byte) 2));
                            } else {
                                r1.a();
                                y1xVarG = g(to6Var3, m7hVar, new kdy(a4rVar4, r11, (byte) 3));
                            }
                            if (r1 != 0) {
                                if (function11 == null) {
                                    odyVar.h = swxVar3;
                                    odyVar.i = to6Var3;
                                    odyVar.j = a4rVar4;
                                    odyVar.k = function11;
                                    odyVar.l = function5;
                                    odyVar.m = y3eVar5;
                                    odyVar.n = function10;
                                    odyVar.o = r1;
                                    odyVar.p = y1xVarG;
                                    odyVar.r = 5;
                                    y1xVar = y1xVarG;
                                    function12 = function10;
                                    objH = swxVar3.h(swxVar3.f().a(), new idy((ssq) r1, (Continuation) null, (byte) 0), odyVar);
                                    if (objH != vo6Var) {
                                        function13 = function12;
                                        r4 = r1;
                                        swxVar4 = swxVar3;
                                        objJ2 = objH;
                                        m7hVar2 = y1xVar;
                                        ssqVar3 = (ssq) objJ2;
                                        if (ssqVar3 != null) {
                                            r13 = 0;
                                            z2 = false;
                                            y1xVarF1 = ln1.f0(to6Var3, null, yo6.UNDISPATCHED, new moq(m7hVar2, a4rVar4, r13, (byte) 18), 1);
                                            if (y3eVar5 != qxsVar) {
                                                y3e y3eVar7 = y3eVar5;
                                                a4r a4rVar12 = a4rVar4;
                                                a4rVar7 = a4rVar12;
                                                g(to6Var3, y1xVarF1, new pdy(y3eVar7, a4rVar12, ssqVar3, r13, (byte) 1));
                                            } else {
                                                a4rVar7 = a4rVar4;
                                            }
                                            if (function5 == null) {
                                                odyVar.h = to6Var3;
                                                odyVar.i = a4rVar7;
                                                odyVar.j = function11;
                                                odyVar.k = function13;
                                                odyVar.l = y1xVarF1;
                                                odyVar.m = r4;
                                                odyVar.n = null;
                                                odyVar.o = null;
                                                odyVar.p = null;
                                                odyVar.r = 6;
                                                objJ2 = j(swxVar4, nsq.Main, odyVar);
                                                if (objJ2 != vo6Var) {
                                                    m7hVar3 = y1xVarF1;
                                                    r0 = r4;
                                                    function11 = function11;
                                                    to6Var3 = to6Var3;
                                                    function13 = function13;
                                                    r2 = r0;
                                                    r15 = z2;
                                                    r14 = (ssq) objJ2;
                                                    if (r14 != 0) {
                                                        r14.a();
                                                        g(to6Var3, m7hVar3, new kdy(a4rVar7, r15, (byte) 4));
                                                        function11.invoke(new z1o(r14.c));
                                                    } else {
                                                        g(to6Var3, m7hVar3, new kdy(a4rVar7, r15, (byte) 5));
                                                        if (function13 != null) {
                                                            function13.invoke(new z1o(r2.c));
                                                        }
                                                    }
                                                }
                                            } else {
                                                odyVar.h = swxVar4;
                                                odyVar.i = to6Var3;
                                                odyVar.j = a4rVar7;
                                                odyVar.k = function11;
                                                odyVar.l = function5;
                                                odyVar.m = function13;
                                                odyVar.n = y1xVarF1;
                                                odyVar.o = r4;
                                                odyVar.p = r22;
                                                odyVar.r = 7;
                                                objI2 = i(swxVar4, nsq.Main, odyVar);
                                                if (objI2 != vo6Var) {
                                                    function14 = function5;
                                                    a4rVar8 = a4rVar7;
                                                    m7hVar3 = y1xVarF1;
                                                    ssqVar4 = ssqVar3;
                                                    objJ2 = objI2;
                                                    r5 = r4;
                                                    fjjVar2 = (fjj) objJ2;
                                                    if (!Intrinsics.f(fjjVar2, ejjVar)) {
                                                        function14.invoke(new z1o(ssqVar4.c));
                                                        odyVar.h = to6Var3;
                                                        odyVar.i = a4rVar8;
                                                        odyVar.j = m7hVar3;
                                                        odyVar.k = r13;
                                                        odyVar.l = r13;
                                                        odyVar.m = r13;
                                                        odyVar.n = r13;
                                                        odyVar.o = r13;
                                                        odyVar.p = r13;
                                                        odyVar.r = 8;
                                                        if (d(swxVar4, odyVar) != vo6Var) {
                                                            m7hVar4 = m7hVar3;
                                                            to6Var5 = to6Var3;
                                                            a4rVar9 = a4rVar8;
                                                            r16 = r13;
                                                            g(to6Var5, m7hVar4, new kdy(a4rVar9, r16, (byte) 6));
                                                            return Unit.a;
                                                        }
                                                    } else {
                                                        if (fjjVar2 instanceof djj) {
                                                            A2 = ((djj) fjjVar2).a();
                                                        } else {
                                                            if (fjjVar2 instanceof cjj) {
                                                                k530.a();
                                                                return obj;
                                                            }
                                                            A2 = r13;
                                                        }
                                                        a4rVar7 = a4rVar8;
                                                        r2 = r5;
                                                        r15 = r13;
                                                        r14 = A2;
                                                        if (r14 != 0) {
                                                            r14.a();
                                                            g(to6Var3, m7hVar3, new kdy(a4rVar7, r15, (byte) 4));
                                                            function11.invoke(new z1o(r14.c));
                                                        } else {
                                                            g(to6Var3, m7hVar3, new kdy(a4rVar7, r15, (byte) 5));
                                                            if (function13 != null) {
                                                                function13.invoke(new z1o(r2.c));
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        } else if (function13 != null) {
                                            function13.invoke(new z1o(r4.c));
                                        }
                                    }
                                } else if (function10 != null) {
                                    function10.invoke(new z1o(r1.c));
                                }
                            }
                            return Unit.a;
                        }
                    } else {
                        odyVar.h = swxVar2;
                        odyVar.i = to6Var2;
                        odyVar.j = a4rVar3;
                        odyVar.k = function4;
                        odyVar.l = function5;
                        odyVar.m = y3eVar2;
                        odyVar.n = function6;
                        odyVar.o = ssqVar2;
                        odyVar.p = y1xVarF0;
                        odyVar.r = 3;
                        objI = i(swxVar2, nsq.Main, odyVar);
                        if (objI != vo6Var) {
                            Function1 function15 = function4;
                            function7 = function6;
                            m7hVar = y1xVarF0;
                            swxVar3 = swxVar2;
                            function8 = function15;
                            a4rVar4 = a4rVar3;
                            objJ2 = objI;
                            y3e y3eVar8 = y3eVar2;
                            function9 = function5;
                            y3eVar3 = y3eVar8;
                            fjjVar = (fjj) objJ2;
                            if (!Intrinsics.f(fjjVar, ejjVar)) {
                                if (fjjVar instanceof djj) {
                                    A = ((djj) fjjVar).a();
                                } else {
                                    if (!(fjjVar instanceof cjj)) {
                                        k530.a();
                                        return obj;
                                    }
                                    A = r10;
                                }
                                to6 to6Var6 = to6Var2;
                                y3eVar5 = y3eVar3;
                                function5 = function9;
                                function11 = function8;
                                to6Var3 = to6Var6;
                                function10 = function7;
                                r1 = A;
                                r11 = r10;
                                if (r1 == 0) {
                                    y1xVarG = g(to6Var3, m7hVar, new kdy(a4rVar4, r11, (byte) 2));
                                } else {
                                    r1.a();
                                    y1xVarG = g(to6Var3, m7hVar, new kdy(a4rVar4, r11, (byte) 3));
                                }
                                if (r1 != 0) {
                                    if (function11 == null) {
                                        odyVar.h = swxVar3;
                                        odyVar.i = to6Var3;
                                        odyVar.j = a4rVar4;
                                        odyVar.k = function11;
                                        odyVar.l = function5;
                                        odyVar.m = y3eVar5;
                                        odyVar.n = function10;
                                        odyVar.o = r1;
                                        odyVar.p = y1xVarG;
                                        odyVar.r = 5;
                                        y1xVar = y1xVarG;
                                        function12 = function10;
                                        objH = swxVar3.h(swxVar3.f().a(), new idy((ssq) r1, (Continuation) null, (byte) 0), odyVar);
                                        if (objH != vo6Var) {
                                            function13 = function12;
                                            r4 = r1;
                                            swxVar4 = swxVar3;
                                            objJ2 = objH;
                                            m7hVar2 = y1xVar;
                                            ssqVar3 = (ssq) objJ2;
                                            if (ssqVar3 != null) {
                                                r13 = 0;
                                                z2 = false;
                                                y1xVarF1 = ln1.f0(to6Var3, null, yo6.UNDISPATCHED, new moq(m7hVar2, a4rVar4, r13, (byte) 18), 1);
                                                if (y3eVar5 != qxsVar) {
                                                    y3e y3eVar9 = y3eVar5;
                                                    a4r a4rVar13 = a4rVar4;
                                                    a4rVar7 = a4rVar13;
                                                    g(to6Var3, y1xVarF1, new pdy(y3eVar9, a4rVar13, ssqVar3, r13, (byte) 1));
                                                } else {
                                                    a4rVar7 = a4rVar4;
                                                }
                                                if (function5 == null) {
                                                    odyVar.h = to6Var3;
                                                    odyVar.i = a4rVar7;
                                                    odyVar.j = function11;
                                                    odyVar.k = function13;
                                                    odyVar.l = y1xVarF1;
                                                    odyVar.m = r4;
                                                    odyVar.n = null;
                                                    odyVar.o = null;
                                                    odyVar.p = null;
                                                    odyVar.r = 6;
                                                    objJ2 = j(swxVar4, nsq.Main, odyVar);
                                                    if (objJ2 != vo6Var) {
                                                        m7hVar3 = y1xVarF1;
                                                        r0 = r4;
                                                        function11 = function11;
                                                        to6Var3 = to6Var3;
                                                        function13 = function13;
                                                        r2 = r0;
                                                        r15 = z2;
                                                        r14 = (ssq) objJ2;
                                                        if (r14 != 0) {
                                                            r14.a();
                                                            g(to6Var3, m7hVar3, new kdy(a4rVar7, r15, (byte) 4));
                                                            function11.invoke(new z1o(r14.c));
                                                        } else {
                                                            g(to6Var3, m7hVar3, new kdy(a4rVar7, r15, (byte) 5));
                                                            if (function13 != null) {
                                                                function13.invoke(new z1o(r2.c));
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    odyVar.h = swxVar4;
                                                    odyVar.i = to6Var3;
                                                    odyVar.j = a4rVar7;
                                                    odyVar.k = function11;
                                                    odyVar.l = function5;
                                                    odyVar.m = function13;
                                                    odyVar.n = y1xVarF1;
                                                    odyVar.o = r4;
                                                    odyVar.p = r22;
                                                    odyVar.r = 7;
                                                    objI2 = i(swxVar4, nsq.Main, odyVar);
                                                    if (objI2 != vo6Var) {
                                                        function14 = function5;
                                                        a4rVar8 = a4rVar7;
                                                        m7hVar3 = y1xVarF1;
                                                        ssqVar4 = ssqVar3;
                                                        objJ2 = objI2;
                                                        r5 = r4;
                                                        fjjVar2 = (fjj) objJ2;
                                                        if (!Intrinsics.f(fjjVar2, ejjVar)) {
                                                            function14.invoke(new z1o(ssqVar4.c));
                                                            odyVar.h = to6Var3;
                                                            odyVar.i = a4rVar8;
                                                            odyVar.j = m7hVar3;
                                                            odyVar.k = r13;
                                                            odyVar.l = r13;
                                                            odyVar.m = r13;
                                                            odyVar.n = r13;
                                                            odyVar.o = r13;
                                                            odyVar.p = r13;
                                                            odyVar.r = 8;
                                                            if (d(swxVar4, odyVar) != vo6Var) {
                                                                m7hVar4 = m7hVar3;
                                                                to6Var5 = to6Var3;
                                                                a4rVar9 = a4rVar8;
                                                                r16 = r13;
                                                                g(to6Var5, m7hVar4, new kdy(a4rVar9, r16, (byte) 6));
                                                                return Unit.a;
                                                            }
                                                        } else {
                                                            if (fjjVar2 instanceof djj) {
                                                                A2 = ((djj) fjjVar2).a();
                                                            } else {
                                                                if (fjjVar2 instanceof cjj) {
                                                                    k530.a();
                                                                    return obj;
                                                                }
                                                                A2 = r13;
                                                            }
                                                            a4rVar7 = a4rVar8;
                                                            r2 = r5;
                                                            r15 = r13;
                                                            r14 = A2;
                                                            if (r14 != 0) {
                                                                r14.a();
                                                                g(to6Var3, m7hVar3, new kdy(a4rVar7, r15, (byte) 4));
                                                                function11.invoke(new z1o(r14.c));
                                                            } else {
                                                                g(to6Var3, m7hVar3, new kdy(a4rVar7, r15, (byte) 5));
                                                                if (function13 != null) {
                                                                    function13.invoke(new z1o(r2.c));
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            } else if (function13 != null) {
                                                function13.invoke(new z1o(r4.c));
                                            }
                                        }
                                    } else if (function10 != null) {
                                        function10.invoke(new z1o(r1.c));
                                    }
                                }
                                return Unit.a;
                            }
                            function9.invoke(new z1o(ssqVar2.c));
                            odyVar.h = to6Var2;
                            odyVar.i = a4rVar4;
                            odyVar.j = m7hVar;
                            odyVar.k = r10;
                            odyVar.l = r10;
                            odyVar.m = r10;
                            odyVar.n = r10;
                            odyVar.o = r10;
                            odyVar.p = r10;
                            odyVar.r = 4;
                            if (d(swxVar3, odyVar) != vo6Var) {
                                to6Var4 = to6Var2;
                                a4rVar6 = a4rVar4;
                                r12 = r10;
                                g(to6Var4, m7hVar, new kdy(a4rVar6, r12, b));
                                return Unit.a;
                            }
                        }
                    }
                }
                return vo6Var;
            case 1:
                function6 = (Function1) odyVar.n;
                y3e y3eVar10 = (y3e) odyVar.m;
                Function1 function16 = (Function1) odyVar.l;
                Function1 function17 = odyVar.k;
                a4r a4rVar14 = (a4r) odyVar.j;
                to6Var2 = (to6) odyVar.i;
                swxVar2 = (swx) odyVar.h;
                hzg.W(objJ2);
                y3eVar2 = y3eVar10;
                a4rVar2 = a4rVar14;
                function5 = function16;
                function4 = function17;
                ssqVar = (ssq) objJ2;
                ssqVar.a();
                r10 = 0;
                z = false;
                y1xVarF0 = ln1.f0(to6Var2, null, yo6.UNDISPATCHED, new ldy(a4rVar2, r10, b), 1);
                if (y3eVar2 != qxsVar) {
                    a4r a4rVar15 = a4rVar2;
                    pdy pdyVar2 = new pdy(y3eVar2, a4rVar15, ssqVar, r10, (byte) 0);
                    a4rVar3 = a4rVar15;
                    ssqVar2 = ssqVar;
                    g(to6Var2, y1xVarF0, pdyVar2);
                } else {
                    a4r a4rVar16 = a4rVar2;
                    ssqVar2 = ssqVar;
                    a4rVar3 = a4rVar16;
                }
                if (function5 == null) {
                    odyVar.h = swxVar2;
                    odyVar.i = to6Var2;
                    odyVar.j = a4rVar3;
                    odyVar.k = function4;
                    odyVar.l = function5;
                    odyVar.m = y3eVar2;
                    odyVar.n = function6;
                    odyVar.o = y1xVarF0;
                    odyVar.r = 2;
                    objJ = j(swxVar2, nsq.Main, odyVar);
                    if (objJ != vo6Var) {
                        function10 = function6;
                        m7hVar = y1xVarF0;
                        swxVar3 = swxVar2;
                        to6Var3 = to6Var2;
                        a4rVar5 = a4rVar3;
                        objJ2 = objJ;
                        y3e y3eVar11 = y3eVar2;
                        function11 = function4;
                        y3eVar4 = y3eVar11;
                        a4rVar4 = a4rVar5;
                        y3eVar5 = y3eVar4;
                        r1 = (ssq) objJ2;
                        r11 = z;
                        if (r1 == 0) {
                            y1xVarG = g(to6Var3, m7hVar, new kdy(a4rVar4, r11, (byte) 2));
                        } else {
                            r1.a();
                            y1xVarG = g(to6Var3, m7hVar, new kdy(a4rVar4, r11, (byte) 3));
                        }
                        if (r1 != 0) {
                            if (function11 == null) {
                                odyVar.h = swxVar3;
                                odyVar.i = to6Var3;
                                odyVar.j = a4rVar4;
                                odyVar.k = function11;
                                odyVar.l = function5;
                                odyVar.m = y3eVar5;
                                odyVar.n = function10;
                                odyVar.o = r1;
                                odyVar.p = y1xVarG;
                                odyVar.r = 5;
                                y1xVar = y1xVarG;
                                function12 = function10;
                                objH = swxVar3.h(swxVar3.f().a(), new idy((ssq) r1, (Continuation) null, (byte) 0), odyVar);
                                if (objH != vo6Var) {
                                    function13 = function12;
                                    r4 = r1;
                                    swxVar4 = swxVar3;
                                    objJ2 = objH;
                                    m7hVar2 = y1xVar;
                                    ssqVar3 = (ssq) objJ2;
                                    if (ssqVar3 != null) {
                                        r13 = 0;
                                        z2 = false;
                                        y1xVarF1 = ln1.f0(to6Var3, null, yo6.UNDISPATCHED, new moq(m7hVar2, a4rVar4, r13, (byte) 18), 1);
                                        if (y3eVar5 != qxsVar) {
                                            y3e y3eVar12 = y3eVar5;
                                            a4r a4rVar17 = a4rVar4;
                                            a4rVar7 = a4rVar17;
                                            g(to6Var3, y1xVarF1, new pdy(y3eVar12, a4rVar17, ssqVar3, r13, (byte) 1));
                                        } else {
                                            a4rVar7 = a4rVar4;
                                        }
                                        if (function5 == null) {
                                            odyVar.h = to6Var3;
                                            odyVar.i = a4rVar7;
                                            odyVar.j = function11;
                                            odyVar.k = function13;
                                            odyVar.l = y1xVarF1;
                                            odyVar.m = r4;
                                            odyVar.n = null;
                                            odyVar.o = null;
                                            odyVar.p = null;
                                            odyVar.r = 6;
                                            objJ2 = j(swxVar4, nsq.Main, odyVar);
                                            if (objJ2 != vo6Var) {
                                                m7hVar3 = y1xVarF1;
                                                r0 = r4;
                                                function11 = function11;
                                                to6Var3 = to6Var3;
                                                function13 = function13;
                                                r2 = r0;
                                                r15 = z2;
                                                r14 = (ssq) objJ2;
                                                if (r14 != 0) {
                                                    r14.a();
                                                    g(to6Var3, m7hVar3, new kdy(a4rVar7, r15, (byte) 4));
                                                    function11.invoke(new z1o(r14.c));
                                                } else {
                                                    g(to6Var3, m7hVar3, new kdy(a4rVar7, r15, (byte) 5));
                                                    if (function13 != null) {
                                                        function13.invoke(new z1o(r2.c));
                                                    }
                                                }
                                            }
                                        } else {
                                            odyVar.h = swxVar4;
                                            odyVar.i = to6Var3;
                                            odyVar.j = a4rVar7;
                                            odyVar.k = function11;
                                            odyVar.l = function5;
                                            odyVar.m = function13;
                                            odyVar.n = y1xVarF1;
                                            odyVar.o = r4;
                                            odyVar.p = r22;
                                            odyVar.r = 7;
                                            objI2 = i(swxVar4, nsq.Main, odyVar);
                                            if (objI2 != vo6Var) {
                                                function14 = function5;
                                                a4rVar8 = a4rVar7;
                                                m7hVar3 = y1xVarF1;
                                                ssqVar4 = ssqVar3;
                                                objJ2 = objI2;
                                                r5 = r4;
                                                fjjVar2 = (fjj) objJ2;
                                                if (!Intrinsics.f(fjjVar2, ejjVar)) {
                                                    function14.invoke(new z1o(ssqVar4.c));
                                                    odyVar.h = to6Var3;
                                                    odyVar.i = a4rVar8;
                                                    odyVar.j = m7hVar3;
                                                    odyVar.k = r13;
                                                    odyVar.l = r13;
                                                    odyVar.m = r13;
                                                    odyVar.n = r13;
                                                    odyVar.o = r13;
                                                    odyVar.p = r13;
                                                    odyVar.r = 8;
                                                    if (d(swxVar4, odyVar) != vo6Var) {
                                                        m7hVar4 = m7hVar3;
                                                        to6Var5 = to6Var3;
                                                        a4rVar9 = a4rVar8;
                                                        r16 = r13;
                                                        g(to6Var5, m7hVar4, new kdy(a4rVar9, r16, (byte) 6));
                                                        return Unit.a;
                                                    }
                                                } else {
                                                    if (fjjVar2 instanceof djj) {
                                                        A2 = ((djj) fjjVar2).a();
                                                    } else {
                                                        if (fjjVar2 instanceof cjj) {
                                                            k530.a();
                                                            return obj;
                                                        }
                                                        A2 = r13;
                                                    }
                                                    a4rVar7 = a4rVar8;
                                                    r2 = r5;
                                                    r15 = r13;
                                                    r14 = A2;
                                                    if (r14 != 0) {
                                                        r14.a();
                                                        g(to6Var3, m7hVar3, new kdy(a4rVar7, r15, (byte) 4));
                                                        function11.invoke(new z1o(r14.c));
                                                    } else {
                                                        g(to6Var3, m7hVar3, new kdy(a4rVar7, r15, (byte) 5));
                                                        if (function13 != null) {
                                                            function13.invoke(new z1o(r2.c));
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } else if (function13 != null) {
                                        function13.invoke(new z1o(r4.c));
                                    }
                                }
                            } else if (function10 != null) {
                                function10.invoke(new z1o(r1.c));
                            }
                        }
                        return Unit.a;
                    }
                } else {
                    odyVar.h = swxVar2;
                    odyVar.i = to6Var2;
                    odyVar.j = a4rVar3;
                    odyVar.k = function4;
                    odyVar.l = function5;
                    odyVar.m = y3eVar2;
                    odyVar.n = function6;
                    odyVar.o = ssqVar2;
                    odyVar.p = y1xVarF0;
                    odyVar.r = 3;
                    objI = i(swxVar2, nsq.Main, odyVar);
                    if (objI != vo6Var) {
                        Function1 function18 = function4;
                        function7 = function6;
                        m7hVar = y1xVarF0;
                        swxVar3 = swxVar2;
                        function8 = function18;
                        a4rVar4 = a4rVar3;
                        objJ2 = objI;
                        y3e y3eVar13 = y3eVar2;
                        function9 = function5;
                        y3eVar3 = y3eVar13;
                        fjjVar = (fjj) objJ2;
                        if (!Intrinsics.f(fjjVar, ejjVar)) {
                            if (fjjVar instanceof djj) {
                                A = ((djj) fjjVar).a();
                            } else {
                                if (!(fjjVar instanceof cjj)) {
                                    k530.a();
                                    return obj;
                                }
                                A = r10;
                            }
                            to6 to6Var7 = to6Var2;
                            y3eVar5 = y3eVar3;
                            function5 = function9;
                            function11 = function8;
                            to6Var3 = to6Var7;
                            function10 = function7;
                            r1 = A;
                            r11 = r10;
                            if (r1 == 0) {
                                y1xVarG = g(to6Var3, m7hVar, new kdy(a4rVar4, r11, (byte) 2));
                            } else {
                                r1.a();
                                y1xVarG = g(to6Var3, m7hVar, new kdy(a4rVar4, r11, (byte) 3));
                            }
                            if (r1 != 0) {
                                if (function11 == null) {
                                    odyVar.h = swxVar3;
                                    odyVar.i = to6Var3;
                                    odyVar.j = a4rVar4;
                                    odyVar.k = function11;
                                    odyVar.l = function5;
                                    odyVar.m = y3eVar5;
                                    odyVar.n = function10;
                                    odyVar.o = r1;
                                    odyVar.p = y1xVarG;
                                    odyVar.r = 5;
                                    y1xVar = y1xVarG;
                                    function12 = function10;
                                    objH = swxVar3.h(swxVar3.f().a(), new idy((ssq) r1, (Continuation) null, (byte) 0), odyVar);
                                    if (objH != vo6Var) {
                                        function13 = function12;
                                        r4 = r1;
                                        swxVar4 = swxVar3;
                                        objJ2 = objH;
                                        m7hVar2 = y1xVar;
                                        ssqVar3 = (ssq) objJ2;
                                        if (ssqVar3 != null) {
                                            r13 = 0;
                                            z2 = false;
                                            y1xVarF1 = ln1.f0(to6Var3, null, yo6.UNDISPATCHED, new moq(m7hVar2, a4rVar4, r13, (byte) 18), 1);
                                            if (y3eVar5 != qxsVar) {
                                                y3e y3eVar14 = y3eVar5;
                                                a4r a4rVar18 = a4rVar4;
                                                a4rVar7 = a4rVar18;
                                                g(to6Var3, y1xVarF1, new pdy(y3eVar14, a4rVar18, ssqVar3, r13, (byte) 1));
                                            } else {
                                                a4rVar7 = a4rVar4;
                                            }
                                            if (function5 == null) {
                                                odyVar.h = to6Var3;
                                                odyVar.i = a4rVar7;
                                                odyVar.j = function11;
                                                odyVar.k = function13;
                                                odyVar.l = y1xVarF1;
                                                odyVar.m = r4;
                                                odyVar.n = null;
                                                odyVar.o = null;
                                                odyVar.p = null;
                                                odyVar.r = 6;
                                                objJ2 = j(swxVar4, nsq.Main, odyVar);
                                                if (objJ2 != vo6Var) {
                                                    m7hVar3 = y1xVarF1;
                                                    r0 = r4;
                                                    function11 = function11;
                                                    to6Var3 = to6Var3;
                                                    function13 = function13;
                                                    r2 = r0;
                                                    r15 = z2;
                                                    r14 = (ssq) objJ2;
                                                    if (r14 != 0) {
                                                        r14.a();
                                                        g(to6Var3, m7hVar3, new kdy(a4rVar7, r15, (byte) 4));
                                                        function11.invoke(new z1o(r14.c));
                                                    } else {
                                                        g(to6Var3, m7hVar3, new kdy(a4rVar7, r15, (byte) 5));
                                                        if (function13 != null) {
                                                            function13.invoke(new z1o(r2.c));
                                                        }
                                                    }
                                                }
                                            } else {
                                                odyVar.h = swxVar4;
                                                odyVar.i = to6Var3;
                                                odyVar.j = a4rVar7;
                                                odyVar.k = function11;
                                                odyVar.l = function5;
                                                odyVar.m = function13;
                                                odyVar.n = y1xVarF1;
                                                odyVar.o = r4;
                                                odyVar.p = r22;
                                                odyVar.r = 7;
                                                objI2 = i(swxVar4, nsq.Main, odyVar);
                                                if (objI2 != vo6Var) {
                                                    function14 = function5;
                                                    a4rVar8 = a4rVar7;
                                                    m7hVar3 = y1xVarF1;
                                                    ssqVar4 = ssqVar3;
                                                    objJ2 = objI2;
                                                    r5 = r4;
                                                    fjjVar2 = (fjj) objJ2;
                                                    if (!Intrinsics.f(fjjVar2, ejjVar)) {
                                                        function14.invoke(new z1o(ssqVar4.c));
                                                        odyVar.h = to6Var3;
                                                        odyVar.i = a4rVar8;
                                                        odyVar.j = m7hVar3;
                                                        odyVar.k = r13;
                                                        odyVar.l = r13;
                                                        odyVar.m = r13;
                                                        odyVar.n = r13;
                                                        odyVar.o = r13;
                                                        odyVar.p = r13;
                                                        odyVar.r = 8;
                                                        if (d(swxVar4, odyVar) != vo6Var) {
                                                            m7hVar4 = m7hVar3;
                                                            to6Var5 = to6Var3;
                                                            a4rVar9 = a4rVar8;
                                                            r16 = r13;
                                                            g(to6Var5, m7hVar4, new kdy(a4rVar9, r16, (byte) 6));
                                                            return Unit.a;
                                                        }
                                                    } else {
                                                        if (fjjVar2 instanceof djj) {
                                                            A2 = ((djj) fjjVar2).a();
                                                        } else {
                                                            if (fjjVar2 instanceof cjj) {
                                                                k530.a();
                                                                return obj;
                                                            }
                                                            A2 = r13;
                                                        }
                                                        a4rVar7 = a4rVar8;
                                                        r2 = r5;
                                                        r15 = r13;
                                                        r14 = A2;
                                                        if (r14 != 0) {
                                                            r14.a();
                                                            g(to6Var3, m7hVar3, new kdy(a4rVar7, r15, (byte) 4));
                                                            function11.invoke(new z1o(r14.c));
                                                        } else {
                                                            g(to6Var3, m7hVar3, new kdy(a4rVar7, r15, (byte) 5));
                                                            if (function13 != null) {
                                                                function13.invoke(new z1o(r2.c));
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        } else if (function13 != null) {
                                            function13.invoke(new z1o(r4.c));
                                        }
                                    }
                                } else if (function10 != null) {
                                    function10.invoke(new z1o(r1.c));
                                }
                            }
                            return Unit.a;
                        }
                        function9.invoke(new z1o(ssqVar2.c));
                        odyVar.h = to6Var2;
                        odyVar.i = a4rVar4;
                        odyVar.j = m7hVar;
                        odyVar.k = r10;
                        odyVar.l = r10;
                        odyVar.m = r10;
                        odyVar.n = r10;
                        odyVar.o = r10;
                        odyVar.p = r10;
                        odyVar.r = 4;
                        if (d(swxVar3, odyVar) != vo6Var) {
                            to6Var4 = to6Var2;
                            a4rVar6 = a4rVar4;
                            r12 = r10;
                            g(to6Var4, m7hVar, new kdy(a4rVar6, r12, b));
                            return Unit.a;
                        }
                    }
                }
                return vo6Var;
            case 2:
                obj = null;
                m7hVar = (m7h) odyVar.o;
                function10 = (Function1) odyVar.n;
                y3eVar4 = (y3e) odyVar.m;
                function5 = (Function1) odyVar.l;
                function11 = odyVar.k;
                a4rVar5 = (a4r) odyVar.j;
                to6Var3 = (to6) odyVar.i;
                swxVar3 = (swx) odyVar.h;
                hzg.W(objJ2);
                z = false;
                a4rVar4 = a4rVar5;
                y3eVar5 = y3eVar4;
                r1 = (ssq) objJ2;
                r11 = z;
                if (r1 == 0) {
                    y1xVarG = g(to6Var3, m7hVar, new kdy(a4rVar4, r11, (byte) 2));
                } else {
                    r1.a();
                    y1xVarG = g(to6Var3, m7hVar, new kdy(a4rVar4, r11, (byte) 3));
                }
                if (r1 != 0) {
                    if (function11 == null) {
                        odyVar.h = swxVar3;
                        odyVar.i = to6Var3;
                        odyVar.j = a4rVar4;
                        odyVar.k = function11;
                        odyVar.l = function5;
                        odyVar.m = y3eVar5;
                        odyVar.n = function10;
                        odyVar.o = r1;
                        odyVar.p = y1xVarG;
                        odyVar.r = 5;
                        y1xVar = y1xVarG;
                        function12 = function10;
                        objH = swxVar3.h(swxVar3.f().a(), new idy((ssq) r1, (Continuation) null, (byte) 0), odyVar);
                        if (objH != vo6Var) {
                            function13 = function12;
                            r4 = r1;
                            swxVar4 = swxVar3;
                            objJ2 = objH;
                            m7hVar2 = y1xVar;
                            ssqVar3 = (ssq) objJ2;
                            if (ssqVar3 != null) {
                                r13 = 0;
                                z2 = false;
                                y1xVarF1 = ln1.f0(to6Var3, null, yo6.UNDISPATCHED, new moq(m7hVar2, a4rVar4, r13, (byte) 18), 1);
                                if (y3eVar5 != qxsVar) {
                                    y3e y3eVar15 = y3eVar5;
                                    a4r a4rVar19 = a4rVar4;
                                    a4rVar7 = a4rVar19;
                                    g(to6Var3, y1xVarF1, new pdy(y3eVar15, a4rVar19, ssqVar3, r13, (byte) 1));
                                } else {
                                    a4rVar7 = a4rVar4;
                                }
                                if (function5 == null) {
                                    odyVar.h = to6Var3;
                                    odyVar.i = a4rVar7;
                                    odyVar.j = function11;
                                    odyVar.k = function13;
                                    odyVar.l = y1xVarF1;
                                    odyVar.m = r4;
                                    odyVar.n = null;
                                    odyVar.o = null;
                                    odyVar.p = null;
                                    odyVar.r = 6;
                                    objJ2 = j(swxVar4, nsq.Main, odyVar);
                                    if (objJ2 != vo6Var) {
                                        m7hVar3 = y1xVarF1;
                                        r0 = r4;
                                        function11 = function11;
                                        to6Var3 = to6Var3;
                                        function13 = function13;
                                        r2 = r0;
                                        r15 = z2;
                                        r14 = (ssq) objJ2;
                                        if (r14 != 0) {
                                            r14.a();
                                            g(to6Var3, m7hVar3, new kdy(a4rVar7, r15, (byte) 4));
                                            function11.invoke(new z1o(r14.c));
                                        } else {
                                            g(to6Var3, m7hVar3, new kdy(a4rVar7, r15, (byte) 5));
                                            if (function13 != null) {
                                                function13.invoke(new z1o(r2.c));
                                            }
                                        }
                                    }
                                } else {
                                    odyVar.h = swxVar4;
                                    odyVar.i = to6Var3;
                                    odyVar.j = a4rVar7;
                                    odyVar.k = function11;
                                    odyVar.l = function5;
                                    odyVar.m = function13;
                                    odyVar.n = y1xVarF1;
                                    odyVar.o = r4;
                                    odyVar.p = r22;
                                    odyVar.r = 7;
                                    objI2 = i(swxVar4, nsq.Main, odyVar);
                                    if (objI2 != vo6Var) {
                                        function14 = function5;
                                        a4rVar8 = a4rVar7;
                                        m7hVar3 = y1xVarF1;
                                        ssqVar4 = ssqVar3;
                                        objJ2 = objI2;
                                        r5 = r4;
                                        fjjVar2 = (fjj) objJ2;
                                        if (!Intrinsics.f(fjjVar2, ejjVar)) {
                                            function14.invoke(new z1o(ssqVar4.c));
                                            odyVar.h = to6Var3;
                                            odyVar.i = a4rVar8;
                                            odyVar.j = m7hVar3;
                                            odyVar.k = r13;
                                            odyVar.l = r13;
                                            odyVar.m = r13;
                                            odyVar.n = r13;
                                            odyVar.o = r13;
                                            odyVar.p = r13;
                                            odyVar.r = 8;
                                            if (d(swxVar4, odyVar) != vo6Var) {
                                                m7hVar4 = m7hVar3;
                                                to6Var5 = to6Var3;
                                                a4rVar9 = a4rVar8;
                                                r16 = r13;
                                                g(to6Var5, m7hVar4, new kdy(a4rVar9, r16, (byte) 6));
                                                return Unit.a;
                                            }
                                        } else {
                                            if (fjjVar2 instanceof djj) {
                                                A2 = ((djj) fjjVar2).a();
                                            } else {
                                                if (fjjVar2 instanceof cjj) {
                                                    k530.a();
                                                    return obj;
                                                }
                                                A2 = r13;
                                            }
                                            a4rVar7 = a4rVar8;
                                            r2 = r5;
                                            r15 = r13;
                                            r14 = A2;
                                            if (r14 != 0) {
                                                r14.a();
                                                g(to6Var3, m7hVar3, new kdy(a4rVar7, r15, (byte) 4));
                                                function11.invoke(new z1o(r14.c));
                                            } else {
                                                g(to6Var3, m7hVar3, new kdy(a4rVar7, r15, (byte) 5));
                                                if (function13 != null) {
                                                    function13.invoke(new z1o(r2.c));
                                                }
                                            }
                                        }
                                    }
                                }
                            } else if (function13 != null) {
                                function13.invoke(new z1o(r4.c));
                            }
                        }
                        return vo6Var;
                    }
                    if (function10 != null) {
                        function10.invoke(new z1o(r1.c));
                    }
                }
                return Unit.a;
            case 3:
                obj = null;
                m7hVar = (m7h) odyVar.p;
                ssqVar2 = (ssq) odyVar.o;
                function7 = (Function1) odyVar.n;
                y3eVar3 = (y3e) odyVar.m;
                function9 = (Function1) odyVar.l;
                function8 = odyVar.k;
                a4rVar4 = (a4r) odyVar.j;
                to6Var2 = (to6) odyVar.i;
                swxVar3 = (swx) odyVar.h;
                hzg.W(objJ2);
                r10 = 0;
                fjjVar = (fjj) objJ2;
                if (!Intrinsics.f(fjjVar, ejjVar)) {
                    if (fjjVar instanceof djj) {
                        A = ((djj) fjjVar).a();
                    } else {
                        if (!(fjjVar instanceof cjj)) {
                            k530.a();
                            return obj;
                        }
                        A = r10;
                    }
                    to6 to6Var8 = to6Var2;
                    y3eVar5 = y3eVar3;
                    function5 = function9;
                    function11 = function8;
                    to6Var3 = to6Var8;
                    function10 = function7;
                    r1 = A;
                    r11 = r10;
                    if (r1 == 0) {
                        y1xVarG = g(to6Var3, m7hVar, new kdy(a4rVar4, r11, (byte) 2));
                    } else {
                        r1.a();
                        y1xVarG = g(to6Var3, m7hVar, new kdy(a4rVar4, r11, (byte) 3));
                    }
                    if (r1 != 0) {
                        if (function11 == null) {
                            odyVar.h = swxVar3;
                            odyVar.i = to6Var3;
                            odyVar.j = a4rVar4;
                            odyVar.k = function11;
                            odyVar.l = function5;
                            odyVar.m = y3eVar5;
                            odyVar.n = function10;
                            odyVar.o = r1;
                            odyVar.p = y1xVarG;
                            odyVar.r = 5;
                            y1xVar = y1xVarG;
                            function12 = function10;
                            objH = swxVar3.h(swxVar3.f().a(), new idy((ssq) r1, (Continuation) null, (byte) 0), odyVar);
                            if (objH != vo6Var) {
                                function13 = function12;
                                r4 = r1;
                                swxVar4 = swxVar3;
                                objJ2 = objH;
                                m7hVar2 = y1xVar;
                                ssqVar3 = (ssq) objJ2;
                                if (ssqVar3 != null) {
                                    r13 = 0;
                                    z2 = false;
                                    y1xVarF1 = ln1.f0(to6Var3, null, yo6.UNDISPATCHED, new moq(m7hVar2, a4rVar4, r13, (byte) 18), 1);
                                    if (y3eVar5 != qxsVar) {
                                        y3e y3eVar16 = y3eVar5;
                                        a4r a4rVar110 = a4rVar4;
                                        a4rVar7 = a4rVar110;
                                        g(to6Var3, y1xVarF1, new pdy(y3eVar16, a4rVar110, ssqVar3, r13, (byte) 1));
                                    } else {
                                        a4rVar7 = a4rVar4;
                                    }
                                    if (function5 == null) {
                                        odyVar.h = to6Var3;
                                        odyVar.i = a4rVar7;
                                        odyVar.j = function11;
                                        odyVar.k = function13;
                                        odyVar.l = y1xVarF1;
                                        odyVar.m = r4;
                                        odyVar.n = null;
                                        odyVar.o = null;
                                        odyVar.p = null;
                                        odyVar.r = 6;
                                        objJ2 = j(swxVar4, nsq.Main, odyVar);
                                        if (objJ2 != vo6Var) {
                                            m7hVar3 = y1xVarF1;
                                            r0 = r4;
                                            function11 = function11;
                                            to6Var3 = to6Var3;
                                            function13 = function13;
                                            r2 = r0;
                                            r15 = z2;
                                            r14 = (ssq) objJ2;
                                            if (r14 != 0) {
                                                r14.a();
                                                g(to6Var3, m7hVar3, new kdy(a4rVar7, r15, (byte) 4));
                                                function11.invoke(new z1o(r14.c));
                                            } else {
                                                g(to6Var3, m7hVar3, new kdy(a4rVar7, r15, (byte) 5));
                                                if (function13 != null) {
                                                    function13.invoke(new z1o(r2.c));
                                                }
                                            }
                                        }
                                    } else {
                                        odyVar.h = swxVar4;
                                        odyVar.i = to6Var3;
                                        odyVar.j = a4rVar7;
                                        odyVar.k = function11;
                                        odyVar.l = function5;
                                        odyVar.m = function13;
                                        odyVar.n = y1xVarF1;
                                        odyVar.o = r4;
                                        odyVar.p = r22;
                                        odyVar.r = 7;
                                        objI2 = i(swxVar4, nsq.Main, odyVar);
                                        if (objI2 != vo6Var) {
                                            function14 = function5;
                                            a4rVar8 = a4rVar7;
                                            m7hVar3 = y1xVarF1;
                                            ssqVar4 = ssqVar3;
                                            objJ2 = objI2;
                                            r5 = r4;
                                            fjjVar2 = (fjj) objJ2;
                                            if (!Intrinsics.f(fjjVar2, ejjVar)) {
                                                function14.invoke(new z1o(ssqVar4.c));
                                                odyVar.h = to6Var3;
                                                odyVar.i = a4rVar8;
                                                odyVar.j = m7hVar3;
                                                odyVar.k = r13;
                                                odyVar.l = r13;
                                                odyVar.m = r13;
                                                odyVar.n = r13;
                                                odyVar.o = r13;
                                                odyVar.p = r13;
                                                odyVar.r = 8;
                                                if (d(swxVar4, odyVar) != vo6Var) {
                                                    m7hVar4 = m7hVar3;
                                                    to6Var5 = to6Var3;
                                                    a4rVar9 = a4rVar8;
                                                    r16 = r13;
                                                    g(to6Var5, m7hVar4, new kdy(a4rVar9, r16, (byte) 6));
                                                    return Unit.a;
                                                }
                                            } else {
                                                if (fjjVar2 instanceof djj) {
                                                    A2 = ((djj) fjjVar2).a();
                                                } else {
                                                    if (fjjVar2 instanceof cjj) {
                                                        k530.a();
                                                        return obj;
                                                    }
                                                    A2 = r13;
                                                }
                                                a4rVar7 = a4rVar8;
                                                r2 = r5;
                                                r15 = r13;
                                                r14 = A2;
                                                if (r14 != 0) {
                                                    r14.a();
                                                    g(to6Var3, m7hVar3, new kdy(a4rVar7, r15, (byte) 4));
                                                    function11.invoke(new z1o(r14.c));
                                                } else {
                                                    g(to6Var3, m7hVar3, new kdy(a4rVar7, r15, (byte) 5));
                                                    if (function13 != null) {
                                                        function13.invoke(new z1o(r2.c));
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else if (function13 != null) {
                                    function13.invoke(new z1o(r4.c));
                                }
                            }
                        } else if (function10 != null) {
                            function10.invoke(new z1o(r1.c));
                        }
                    }
                    return Unit.a;
                }
                function9.invoke(new z1o(ssqVar2.c));
                odyVar.h = to6Var2;
                odyVar.i = a4rVar4;
                odyVar.j = m7hVar;
                odyVar.k = r10;
                odyVar.l = r10;
                odyVar.m = r10;
                odyVar.n = r10;
                odyVar.o = r10;
                odyVar.p = r10;
                odyVar.r = 4;
                if (d(swxVar3, odyVar) != vo6Var) {
                    to6Var4 = to6Var2;
                    a4rVar6 = a4rVar4;
                    r12 = r10;
                    g(to6Var4, m7hVar, new kdy(a4rVar6, r12, b));
                    return Unit.a;
                }
                return vo6Var;
            case 4:
                m7hVar = (m7h) odyVar.j;
                a4rVar6 = (a4r) odyVar.i;
                to6Var4 = (to6) odyVar.h;
                hzg.W(objJ2);
                r12 = 0;
                g(to6Var4, m7hVar, new kdy(a4rVar6, r12, b));
                return Unit.a;
            case 5:
                obj = null;
                m7hVar2 = (m7h) odyVar.p;
                ssq ssqVar5 = (ssq) odyVar.o;
                Function1 function19 = (Function1) odyVar.n;
                y3eVar5 = (y3e) odyVar.m;
                Function1 function20 = (Function1) odyVar.l;
                Function1 function21 = odyVar.k;
                a4rVar4 = (a4r) odyVar.j;
                to6 to6Var9 = (to6) odyVar.i;
                swx swxVar5 = (swx) odyVar.h;
                hzg.W(objJ2);
                function13 = function19;
                swxVar4 = swxVar5;
                function11 = function21;
                to6Var3 = to6Var9;
                function5 = function20;
                r4 = ssqVar5;
                ssqVar3 = (ssq) objJ2;
                if (ssqVar3 != null) {
                    r13 = 0;
                    z2 = false;
                    y1xVarF1 = ln1.f0(to6Var3, null, yo6.UNDISPATCHED, new moq(m7hVar2, a4rVar4, r13, (byte) 18), 1);
                    if (y3eVar5 != qxsVar) {
                        y3e y3eVar17 = y3eVar5;
                        a4r a4rVar111 = a4rVar4;
                        a4rVar7 = a4rVar111;
                        g(to6Var3, y1xVarF1, new pdy(y3eVar17, a4rVar111, ssqVar3, r13, (byte) 1));
                    } else {
                        a4rVar7 = a4rVar4;
                    }
                    if (function5 == null) {
                        odyVar.h = to6Var3;
                        odyVar.i = a4rVar7;
                        odyVar.j = function11;
                        odyVar.k = function13;
                        odyVar.l = y1xVarF1;
                        odyVar.m = r4;
                        odyVar.n = null;
                        odyVar.o = null;
                        odyVar.p = null;
                        odyVar.r = 6;
                        objJ2 = j(swxVar4, nsq.Main, odyVar);
                        if (objJ2 != vo6Var) {
                            m7hVar3 = y1xVarF1;
                            r0 = r4;
                            function11 = function11;
                            to6Var3 = to6Var3;
                            function13 = function13;
                            r2 = r0;
                            r15 = z2;
                            r14 = (ssq) objJ2;
                            if (r14 != 0) {
                                r14.a();
                                g(to6Var3, m7hVar3, new kdy(a4rVar7, r15, (byte) 4));
                                function11.invoke(new z1o(r14.c));
                            } else {
                                g(to6Var3, m7hVar3, new kdy(a4rVar7, r15, (byte) 5));
                                if (function13 != null) {
                                    function13.invoke(new z1o(r2.c));
                                }
                            }
                        }
                    } else {
                        odyVar.h = swxVar4;
                        odyVar.i = to6Var3;
                        odyVar.j = a4rVar7;
                        odyVar.k = function11;
                        odyVar.l = function5;
                        odyVar.m = function13;
                        odyVar.n = y1xVarF1;
                        odyVar.o = r4;
                        odyVar.p = r22;
                        odyVar.r = 7;
                        objI2 = i(swxVar4, nsq.Main, odyVar);
                        if (objI2 != vo6Var) {
                            function14 = function5;
                            a4rVar8 = a4rVar7;
                            m7hVar3 = y1xVarF1;
                            ssqVar4 = ssqVar3;
                            objJ2 = objI2;
                            r5 = r4;
                            fjjVar2 = (fjj) objJ2;
                            if (!Intrinsics.f(fjjVar2, ejjVar)) {
                                function14.invoke(new z1o(ssqVar4.c));
                                odyVar.h = to6Var3;
                                odyVar.i = a4rVar8;
                                odyVar.j = m7hVar3;
                                odyVar.k = r13;
                                odyVar.l = r13;
                                odyVar.m = r13;
                                odyVar.n = r13;
                                odyVar.o = r13;
                                odyVar.p = r13;
                                odyVar.r = 8;
                                if (d(swxVar4, odyVar) != vo6Var) {
                                    m7hVar4 = m7hVar3;
                                    to6Var5 = to6Var3;
                                    a4rVar9 = a4rVar8;
                                    r16 = r13;
                                    g(to6Var5, m7hVar4, new kdy(a4rVar9, r16, (byte) 6));
                                    return Unit.a;
                                }
                            } else {
                                if (fjjVar2 instanceof djj) {
                                    A2 = ((djj) fjjVar2).a();
                                } else {
                                    if (fjjVar2 instanceof cjj) {
                                        k530.a();
                                        return obj;
                                    }
                                    A2 = r13;
                                }
                                a4rVar7 = a4rVar8;
                                r2 = r5;
                                r15 = r13;
                                r14 = A2;
                                if (r14 != 0) {
                                    r14.a();
                                    g(to6Var3, m7hVar3, new kdy(a4rVar7, r15, (byte) 4));
                                    function11.invoke(new z1o(r14.c));
                                } else {
                                    g(to6Var3, m7hVar3, new kdy(a4rVar7, r15, (byte) 5));
                                    if (function13 != null) {
                                        function13.invoke(new z1o(r2.c));
                                    }
                                }
                            }
                        }
                    }
                    return vo6Var;
                }
                if (function13 != null) {
                    function13.invoke(new z1o(r4.c));
                }
                return Unit.a;
            case 6:
                ssq ssqVar6 = (ssq) odyVar.m;
                m7hVar3 = (m7h) odyVar.l;
                function13 = odyVar.k;
                function11 = (Function1) odyVar.j;
                a4rVar7 = (a4r) odyVar.i;
                to6Var3 = (to6) odyVar.h;
                hzg.W(objJ2);
                z2 = false;
                r0 = ssqVar6;
                r2 = r0;
                r15 = z2;
                r14 = (ssq) objJ2;
                if (r14 != 0) {
                    r14.a();
                    g(to6Var3, m7hVar3, new kdy(a4rVar7, r15, (byte) 4));
                    function11.invoke(new z1o(r14.c));
                } else {
                    g(to6Var3, m7hVar3, new kdy(a4rVar7, r15, (byte) 5));
                    if (function13 != null) {
                        function13.invoke(new z1o(r2.c));
                    }
                }
                return Unit.a;
            case 7:
                ssqVar4 = (ssq) odyVar.p;
                ssq ssqVar7 = (ssq) odyVar.o;
                m7hVar3 = (m7h) odyVar.n;
                function13 = (Function1) odyVar.m;
                function14 = (Function1) odyVar.l;
                Function1 function22 = odyVar.k;
                a4rVar8 = (a4r) odyVar.j;
                obj = null;
                to6Var3 = (to6) odyVar.i;
                swxVar4 = (swx) odyVar.h;
                hzg.W(objJ2);
                function11 = function22;
                r13 = 0;
                r5 = ssqVar7;
                fjjVar2 = (fjj) objJ2;
                if (!Intrinsics.f(fjjVar2, ejjVar)) {
                    if (fjjVar2 instanceof djj) {
                        A2 = ((djj) fjjVar2).a();
                    } else {
                        if (fjjVar2 instanceof cjj) {
                            k530.a();
                            return obj;
                        }
                        A2 = r13;
                    }
                    a4rVar7 = a4rVar8;
                    r2 = r5;
                    r15 = r13;
                    r14 = A2;
                    if (r14 != 0) {
                        r14.a();
                        g(to6Var3, m7hVar3, new kdy(a4rVar7, r15, (byte) 4));
                        function11.invoke(new z1o(r14.c));
                    } else {
                        g(to6Var3, m7hVar3, new kdy(a4rVar7, r15, (byte) 5));
                        if (function13 != null) {
                            function13.invoke(new z1o(r2.c));
                        }
                    }
                    return Unit.a;
                }
                function14.invoke(new z1o(ssqVar4.c));
                odyVar.h = to6Var3;
                odyVar.i = a4rVar8;
                odyVar.j = m7hVar3;
                odyVar.k = r13;
                odyVar.l = r13;
                odyVar.m = r13;
                odyVar.n = r13;
                odyVar.o = r13;
                odyVar.p = r13;
                odyVar.r = 8;
                if (d(swxVar4, odyVar) != vo6Var) {
                    m7hVar4 = m7hVar3;
                    to6Var5 = to6Var3;
                    a4rVar9 = a4rVar8;
                    r16 = r13;
                    g(to6Var5, m7hVar4, new kdy(a4rVar9, r16, (byte) 6));
                    return Unit.a;
                }
                return vo6Var;
            case 8:
                m7hVar4 = (m7h) odyVar.j;
                a4rVar9 = (a4r) odyVar.i;
                to6Var5 = (to6) odyVar.h;
                hzg.W(objJ2);
                r16 = 0;
                g(to6Var5, m7hVar4, new kdy(a4rVar9, r16, (byte) 6));
                return Unit.a;
            default:
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object i(swx swxVar, nsq nsqVar, yk6 yk6Var) {
        qdy qdyVar;
        els elsVar;
        if (yk6Var instanceof qdy) {
            qdyVar = (qdy) yk6Var;
            int i = qdyVar.j;
            if ((i & Level.ALL_INT) != 0) {
                qdyVar.j = i - Level.ALL_INT;
            } else {
                qdyVar = new qdy(yk6Var);
            }
        } else {
            qdyVar = new qdy(yk6Var);
        }
        Object obj = qdyVar.i;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = qdyVar.j;
        Continuation continuation = null;
        try {
            if (i2 == 0) {
                els elsVarC = d6e.c(obj);
                elsVarC.b = cjj.a;
                long jB = swxVar.f().b();
                Function2 ijjVar = new ijj(nsqVar, elsVarC, continuation, (byte) 2);
                qdyVar.h = elsVarC;
                qdyVar.j = 1;
                if (swxVar.g(jB, ijjVar, qdyVar) == obj2) {
                    return obj2;
                }
                elsVar = elsVarC;
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                elsVar = qdyVar.h;
                hzg.W(obj);
            }
            return elsVar.b;
        } catch (PointerEventTimeoutCancellationException unused) {
            return ejj.a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0073  */
    /* JADX WARN: Code duplicated, block: B:28:0x0089  */
    /* JADX WARN: Code duplicated, block: B:30:0x0095  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d7 A[LOOP:1: B:23:0x0071->B:44:0x00d7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:50:0x007f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x00d0 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00b3 -> B:13:0x0031). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object j(defpackage.swx r17, defpackage.nsq r18, defpackage.x23 r19) {
        /*
            Method dump skipped, instruction units count: 223
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sdy.j(swx, nsq, x23):java.lang.Object");
    }
}
