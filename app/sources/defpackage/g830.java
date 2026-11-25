package defpackage;

import ch.qos.logback.classic.Level;
import java.time.Instant;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class g830 {
    public final yif a;
    public final d2h b;
    public final aa c;
    public final h2r d;
    public final v9 e;
    public final tf10 f;
    public final hz0 g;
    public final wea h;
    public final yza i;
    public final ofy j;
    public final g4y k;
    public final vk2 l;
    public final j6b m;
    public final io6 n;

    public g830(yif yifVar, d2h d2hVar, aa aaVar, h2r h2rVar, ga6 ga6Var, v9 v9Var, tf10 tf10Var, hz0 hz0Var, wea weaVar, yza yzaVar, ofy ofyVar, g4y g4yVar, vk2 vk2Var, j6b j6bVar, io6 io6Var) {
        yifVar.getClass();
        d2hVar.getClass();
        h2rVar.getClass();
        tf10Var.getClass();
        hz0Var.getClass();
        yzaVar.getClass();
        ofyVar.getClass();
        g4yVar.getClass();
        vk2Var.getClass();
        j6bVar.getClass();
        io6Var.getClass();
        this.a = yifVar;
        this.b = d2hVar;
        this.c = aaVar;
        this.d = h2rVar;
        this.e = v9Var;
        this.f = tf10Var;
        this.g = hz0Var;
        this.h = weaVar;
        this.i = yzaVar;
        this.j = ofyVar;
        this.k = g4yVar;
        this.l = vk2Var;
        this.m = j6bVar;
        this.n = io6Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x007f, code lost:
    
        if (r10.invoke(r0) == r1) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0095, code lost:
    
        if (r11.invoke(r0) == r1) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00ab, code lost:
    
        if (r12.invoke(r13, r0) == r1) goto L43;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r11v1, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r12v0, types: [kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r12v1, types: [kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r8v0, types: [g830] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object g(defpackage.g830 r8, defpackage.pee r9, kotlin.jvm.functions.Function1 r10, kotlin.jvm.functions.Function1 r11, kotlin.jvm.functions.Function2 r12, kotlin.coroutines.Continuation r13) {
        /*
            boolean r0 = r13 instanceof defpackage.n730
            if (r0 == 0) goto L13
            r0 = r13
            n730 r0 = (defpackage.n730) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            n730 r0 = new n730
            r0.<init>(r8, r13)
        L18:
            java.lang.Object r13 = r0.k
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.m
            r3 = 4
            r4 = 3
            r5 = 2
            r6 = 1
            r7 = 0
            if (r2 == 0) goto L53
            if (r2 == r6) goto L40
            if (r2 == r5) goto L3c
            if (r2 == r4) goto L38
            if (r2 != r3) goto L32
            defpackage.hzg.W(r13)
            goto Lae
        L32:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r8)
            return r7
        L38:
            defpackage.hzg.W(r13)
            goto L98
        L3c:
            defpackage.hzg.W(r13)
            goto L82
        L40:
            lwx r8 = r0.j
            r12 = r8
            kotlin.jvm.functions.Function2 r12 = (kotlin.jvm.functions.Function2) r12
            lwx r8 = r0.i
            r11 = r8
            kotlin.jvm.functions.Function1 r11 = (kotlin.jvm.functions.Function1) r11
            java.lang.Object r8 = r0.h
            r10 = r8
            kotlin.jvm.functions.Function1 r10 = (kotlin.jvm.functions.Function1) r10
            defpackage.hzg.W(r13)
            goto L6b
        L53:
            defpackage.hzg.W(r13)
            r0.h = r10
            r13 = r11
            lwx r13 = (defpackage.lwx) r13
            r0.i = r13
            r13 = r12
            lwx r13 = (defpackage.lwx) r13
            r0.j = r13
            r0.m = r6
            java.lang.Object r13 = r8.b(r9, r0)
            if (r13 != r1) goto L6b
            goto Lad
        L6b:
            w1r r13 = (defpackage.w1r) r13
            if (r13 == 0) goto Lb1
            boolean r8 = r13 instanceof defpackage.s1r
            if (r8 == 0) goto L85
            r0.h = r7
            r0.i = r7
            r0.j = r7
            r0.m = r5
            java.lang.Object r8 = r10.invoke(r0)
            if (r8 != r1) goto L82
            goto Lad
        L82:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        L85:
            boolean r8 = r13 instanceof defpackage.v1r
            if (r8 == 0) goto L9b
            r0.h = r7
            r0.i = r7
            r0.j = r7
            r0.m = r4
            java.lang.Object r8 = r11.invoke(r0)
            if (r8 != r1) goto L98
            goto Lad
        L98:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        L9b:
            boolean r8 = r13 instanceof defpackage.t1r
            if (r8 == 0) goto Lb1
            r0.h = r7
            r0.i = r7
            r0.j = r7
            r0.m = r3
            java.lang.Object r8 = r12.invoke(r13, r0)
            if (r8 != r1) goto Lae
        Lad:
            return r1
        Lae:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        Lb1:
            defpackage.k530.a()
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g830.g(g830, pee, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0070, code lost:
    
        if (r10.invoke(r0) == r1) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0086, code lost:
    
        if (r11.invoke(r0) == r1) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x009c, code lost:
    
        if (r12.invoke(r13, r0) == r1) goto L43;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object h(defpackage.g830 r8, defpackage.vfe r9, defpackage.a6b r10, defpackage.gb1 r11, defpackage.hkd r12, defpackage.yk6 r13) {
        /*
            boolean r0 = r13 instanceof defpackage.m730
            if (r0 == 0) goto L13
            r0 = r13
            m730 r0 = (defpackage.m730) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            m730 r0 = new m730
            r0.<init>(r8, r13)
        L18:
            java.lang.Object r13 = r0.k
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.m
            r3 = 4
            r4 = 3
            r5 = 2
            r6 = 1
            r7 = 0
            if (r2 == 0) goto L4a
            if (r2 == r6) goto L40
            if (r2 == r5) goto L3c
            if (r2 == r4) goto L38
            if (r2 != r3) goto L32
            defpackage.hzg.W(r13)
            goto L9f
        L32:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r8)
            return r7
        L38:
            defpackage.hzg.W(r13)
            goto L89
        L3c:
            defpackage.hzg.W(r13)
            goto L73
        L40:
            hkd r12 = r0.j
            gb1 r11 = r0.i
            a6b r10 = r0.h
            defpackage.hzg.W(r13)
            goto L5c
        L4a:
            defpackage.hzg.W(r13)
            r0.h = r10
            r0.i = r11
            r0.j = r12
            r0.m = r6
            java.lang.Object r13 = r8.c(r9, r0)
            if (r13 != r1) goto L5c
            goto L9e
        L5c:
            y1r r13 = (defpackage.y1r) r13
            if (r13 == 0) goto La2
            boolean r8 = r13 instanceof defpackage.s1r
            if (r8 == 0) goto L76
            r0.h = r7
            r0.i = r7
            r0.j = r7
            r0.m = r5
            java.lang.Object r8 = r10.invoke(r0)
            if (r8 != r1) goto L73
            goto L9e
        L73:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        L76:
            boolean r8 = r13 instanceof defpackage.v1r
            if (r8 == 0) goto L8c
            r0.h = r7
            r0.i = r7
            r0.j = r7
            r0.m = r4
            java.lang.Object r8 = r11.invoke(r0)
            if (r8 != r1) goto L89
            goto L9e
        L89:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        L8c:
            boolean r8 = r13 instanceof defpackage.u1r
            if (r8 == 0) goto La2
            r0.h = r7
            r0.i = r7
            r0.j = r7
            r0.m = r3
            java.lang.Object r8 = r12.invoke(r13, r0)
            if (r8 != r1) goto L9f
        L9e:
            return r1
        L9f:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        La2:
            defpackage.k530.a()
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g830.h(g830, vfe, a6b, gb1, hkd, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006e, code lost:
    
        if (r9.invoke(r0) == r1) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0082, code lost:
    
        if (r10.invoke(r0) == r1) goto L34;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r10v1, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r7v0, types: [g830] */
    /* JADX WARN: Type inference failed for: r9v0, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r9v1, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object i(defpackage.g830 r7, defpackage.bge r8, kotlin.jvm.functions.Function1 r9, kotlin.jvm.functions.Function1 r10, kotlin.coroutines.Continuation r11) {
        /*
            boolean r0 = r11 instanceof defpackage.o730
            if (r0 == 0) goto L13
            r0 = r11
            o730 r0 = (defpackage.o730) r0
            int r1 = r0.l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.l = r1
            goto L18
        L13:
            o730 r0 = new o730
            r0.<init>(r7, r11)
        L18:
            java.lang.Object r11 = r0.j
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.l
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L46
            if (r2 == r5) goto L38
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2e
            defpackage.hzg.W(r11)
            goto L85
        L2e:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r7)
            return r6
        L34:
            defpackage.hzg.W(r11)
            goto L71
        L38:
            lwx r7 = r0.i
            r10 = r7
            kotlin.jvm.functions.Function1 r10 = (kotlin.jvm.functions.Function1) r10
            lwx r7 = r0.h
            r9 = r7
            kotlin.jvm.functions.Function1 r9 = (kotlin.jvm.functions.Function1) r9
            defpackage.hzg.W(r11)
            goto L5c
        L46:
            defpackage.hzg.W(r11)
            r11 = r9
            lwx r11 = (defpackage.lwx) r11
            r0.h = r11
            r11 = r10
            lwx r11 = (defpackage.lwx) r11
            r0.i = r11
            r0.l = r5
            java.lang.Object r11 = r7.d(r8, r0)
            if (r11 != r1) goto L5c
            goto L84
        L5c:
            x1r r11 = (defpackage.x1r) r11
            if (r11 == 0) goto L88
            boolean r7 = r11 instanceof defpackage.s1r
            if (r7 == 0) goto L74
            r0.h = r6
            r0.i = r6
            r0.l = r4
            java.lang.Object r7 = r9.invoke(r0)
            if (r7 != r1) goto L71
            goto L84
        L71:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        L74:
            boolean r7 = r11 instanceof defpackage.v1r
            if (r7 == 0) goto L88
            r0.h = r6
            r0.i = r6
            r0.l = r3
            java.lang.Object r7 = r10.invoke(r0)
            if (r7 != r1) goto L85
        L84:
            return r1
        L85:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        L88:
            defpackage.k530.a()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g830.i(g830, bge, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final ycd a(long j, pee peeVar) {
        ycd[] ycdVarArr = {new cgu(new q1((Object) this, (Object) peeVar, j, (Continuation) null, (byte) 21)), new qm(new yw10(this.l.g, peeVar, (byte) 7), this, peeVar, (byte) 25)};
        int i = ued.a;
        return p45.G(new ced(ued.b(w52.r(ycdVarArr)), new dpu((Object) this, (Object) peeVar, (Continuation) null, (byte) 16), (byte) 2), this.n);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0082 A[PHI: r11 r12
  0x0082: PHI (r11v3 pee) = (r11v1 pee), (r11v5 pee) binds: [B:34:0x007f, B:22:0x0044] A[DONT_GENERATE, DONT_INLINE]
  0x0082: PHI (r12v12 java.lang.Object) = (r12v8 java.lang.Object), (r12v1 java.lang.Object) binds: [B:34:0x007f, B:22:0x0044] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:38:0x008e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x0090 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x0092  */
    /* JADX WARN: Code duplicated, block: B:45:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:51:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:54:0x00bd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0067, code lost:
    
        if (r12 == r1) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x009c, code lost:
    
        if (r3.i(r10, r0) == r1) goto L53;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(defpackage.pee r11, defpackage.yk6 r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof defpackage.w730
            if (r0 == 0) goto L13
            r0 = r12
            w730 r0 = (defpackage.w730) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            w730 r0 = new w730
            r0.<init>(r10, r12)
        L18:
            java.lang.Object r12 = r0.i
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.k
            j6b r3 = r10.m
            r4 = 5
            r5 = 4
            r6 = 0
            r7 = 3
            r8 = 2
            r9 = 1
            if (r2 == 0) goto L50
            if (r2 == r9) goto L4a
            if (r2 == r8) goto L44
            if (r2 == r7) goto L40
            if (r2 == r5) goto L3c
            if (r2 != r4) goto L36
            defpackage.hzg.W(r12)
            goto L9f
        L36:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r10)
            return r6
        L3c:
            defpackage.hzg.W(r12)
            return r12
        L40:
            defpackage.hzg.W(r12)
            return r12
        L44:
            pee r11 = r0.h
            defpackage.hzg.W(r12)
            goto L82
        L4a:
            pee r11 = r0.h
            defpackage.hzg.W(r12)
            goto L6a
        L50:
            defpackage.hzg.W(r12)
            aa r12 = r10.c
            boolean r12 = r12.a()
            if (r12 == 0) goto L75
            r0.h = r11
            r0.k = r9
            yif r12 = r10.a
            zif r12 = (defpackage.zif) r12
            java.lang.Object r12 = r12.b(r11, r0)
            if (r12 != r1) goto L6a
            goto Lbc
        L6a:
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            if (r12 == 0) goto L75
            s1r r10 = defpackage.s1r.a
            return r10
        L75:
            hn2 r12 = defpackage.hn2.h
            r0.h = r11
            r0.k = r8
            java.lang.Object r12 = r3.f(r12, r0)
            if (r12 != r1) goto L82
            goto Lbc
        L82:
            gn2 r12 = (defpackage.gn2) r12
            int[] r2 = defpackage.p730.a
            int r12 = r12.ordinal()
            r12 = r2[r12]
            if (r12 == r9) goto Lb2
            if (r12 == r8) goto La6
            if (r12 != r7) goto La2
            hn2 r10 = defpackage.hn2.h
            r0.h = r6
            r0.k = r4
            java.lang.Object r10 = r3.i(r10, r0)
            if (r10 != r1) goto L9f
            goto Lbc
        L9f:
            v1r r10 = defpackage.v1r.a
            return r10
        La2:
            defpackage.k530.a()
            return r6
        La6:
            r0.h = r6
            r0.k = r5
            java.lang.Object r10 = r10.l(r11, r0)
            if (r10 != r1) goto Lb1
            goto Lbc
        Lb1:
            return r10
        Lb2:
            r0.h = r6
            r0.k = r7
            java.lang.Object r10 = r10.m(r11, r0)
            if (r10 != r1) goto Lbd
        Lbc:
            return r1
        Lbd:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g830.b(pee, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0067 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004e, code lost:
    
        if (r8 == r1) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(defpackage.vfe r7, defpackage.yk6 r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof defpackage.v730
            if (r0 == 0) goto L13
            r0 = r8
            v730 r0 = (defpackage.v730) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            v730 r0 = new v730
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.i
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.k
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L37
            if (r2 == r5) goto L31
            if (r2 != r4) goto L2b
            defpackage.hzg.W(r8)
            return r8
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r6)
            return r3
        L31:
            vfe r7 = r0.h
            defpackage.hzg.W(r8)
            goto L51
        L37:
            defpackage.hzg.W(r8)
            aa r8 = r6.c
            boolean r8 = r8.a()
            if (r8 == 0) goto L5c
            r0.h = r7
            r0.k = r5
            yif r8 = r6.a
            zif r8 = (defpackage.zif) r8
            java.lang.Object r8 = r8.b(r7, r0)
            if (r8 != r1) goto L51
            goto L66
        L51:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L5c
            s1r r6 = defpackage.s1r.a
            return r6
        L5c:
            r0.h = r3
            r0.k = r4
            java.lang.Object r6 = r6.n(r7, r0)
            if (r6 != r1) goto L67
        L66:
            return r1
        L67:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g830.c(vfe, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(bge bgeVar, yk6 yk6Var) {
        u730 u730Var;
        if (yk6Var instanceof u730) {
            u730Var = (u730) yk6Var;
            int i = u730Var.j;
            if ((i & Level.ALL_INT) != 0) {
                u730Var.j = i - Level.ALL_INT;
            } else {
                u730Var = new u730(this, yk6Var);
            }
        } else {
            u730Var = new u730(this, yk6Var);
        }
        Object objB = u730Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = u730Var.j;
        if (i2 == 0) {
            hzg.W(objB);
            if (this.c.a()) {
                u730Var.j = 1;
                objB = ((zif) this.a).b(bgeVar, u730Var);
                if (objB == vo6Var) {
                    return vo6Var;
                }
            }
            return v1r.a;
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(objB);
        if (((Boolean) objB).booleanValue()) {
            return s1r.a;
        }
        return v1r.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r5v1, types: [xty] */
    /* JADX WARN: Type inference failed for: r5v3 */
    public final Comparable e(pee peeVar, yk6 yk6Var) {
        x730 x730Var;
        Object objA;
        Instant instant;
        long j;
        if (yk6Var instanceof x730) {
            x730Var = (x730) yk6Var;
            int i = x730Var.k;
            if ((i & Level.ALL_INT) != 0) {
                x730Var.k = i - Level.ALL_INT;
            } else {
                x730Var = new x730(this, yk6Var);
            }
        } else {
            x730Var = new x730(this, yk6Var);
        }
        Object obj = x730Var.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = x730Var.k;
        byte b = 0;
        xty xtyVar = 0;
        xtyVar = 0;
        if (i2 == 0) {
            hzg.W(obj);
            y730 y730Var = new y730(this, peeVar, xtyVar, b);
            lpn lpnVar = new lpn(2, xtyVar, (byte) 28);
            x730Var.h = peeVar;
            x730Var.k = 1;
            objA = this.i.a(y730Var, lpnVar, x730Var);
            if (objA == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            peeVar = x730Var.h;
            hzg.W(obj);
            objA = ((gct) obj).b;
        }
        ect ectVar = gct.c;
        if (objA instanceof fct) {
            objA = null;
        }
        Pair pair = (Pair) objA;
        if (pair == null) {
            return null;
        }
        String str = (String) pair.b;
        String str2 = (String) pair.c;
        int i3 = xty.b;
        if (str2 != null) {
            try {
                instant = (Instant) DateTimeFormatter.ISO_DATE_TIME.parse(str2, new vty((byte) 0));
            } catch (DateTimeParseException unused) {
                instant = null;
            }
            if (instant != null) {
                vu9 vu9Var = wu9.c;
                xtyVar = new xty(bb20.H0(instant.toEpochMilli(), cv9.MILLISECONDS));
            }
        }
        if (xtyVar != 0) {
            j = xtyVar.a;
        } else {
            int i4 = xty.b;
            j = 0;
        }
        z1r z1rVarA = peeVar.a();
        h2r h2rVar = this.d;
        h2rVar.getClass();
        ozq ozqVar = h2rVar.b;
        z1rVarA.getClass();
        str.getClass();
        ozqVar.f(new t9(d6e.m(z1rVarA.name(), "TokenKey"), (byte) 3), str, kzq.Apply);
        ozqVar.f(new t9(d6e.m(z1rVarA.name(), "TokenExpiryKey"), (byte) 3), Long.valueOf(wu9.f(j)), kzq.Apply);
        return new wu9(wu9.m(j, ((duy) this.k).a()));
    }

    public oh4 f(bge bgeVar) {
        return ((zif) this.a).a(bgeVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j(pee peeVar, yk6 yk6Var) {
        z730 z730Var;
        if (yk6Var instanceof z730) {
            z730Var = (z730) yk6Var;
            int i = z730Var.k;
            if ((i & Level.ALL_INT) != 0) {
                z730Var.k = i - Level.ALL_INT;
            } else {
                z730Var = new z730(this, yk6Var);
            }
        } else {
            z730Var = new z730(this, yk6Var);
        }
        Object obj = z730Var.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = z730Var.k;
        if (i2 == 0) {
            hzg.W(obj);
            hn2 hn2Var = hn2.h;
            z730Var.h = peeVar;
            z730Var.k = 1;
            if (this.m.i(hn2Var, z730Var) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            peeVar = z730Var.h;
            hzg.W(obj);
        }
        this.l.c(peeVar, true);
        o(peeVar);
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object k(pee peeVar, yk6 yk6Var) {
        a830 a830Var;
        if (yk6Var instanceof a830) {
            a830Var = (a830) yk6Var;
            int i = a830Var.k;
            if ((i & Level.ALL_INT) != 0) {
                a830Var.k = i - Level.ALL_INT;
            } else {
                a830Var = new a830(this, yk6Var);
            }
        } else {
            a830Var = new a830(this, yk6Var);
        }
        Object obj = a830Var.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = a830Var.k;
        if (i2 == 0) {
            hzg.W(obj);
            tfj.i(this.j.a(), "WithPremiumFeatureImpl", "onPreviewManuallyCancelled for " + peeVar, null, 12);
            a830Var.h = peeVar;
            a830Var.k = 1;
            if (this.f.a(peeVar, a830Var) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            peeVar = a830Var.h;
            hzg.W(obj);
        }
        this.l.c(peeVar, false);
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x008a  */
    /* JADX WARN: Code duplicated, block: B:32:0x009f  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:35:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:36:0x0105  */
    /* JADX WARN: Code duplicated, block: B:39:0x010c  */
    /* JADX WARN: Code duplicated, block: B:42:0x011a  */
    /* JADX WARN: Code duplicated, block: B:44:0x011e  */
    /* JADX WARN: Code duplicated, block: B:46:0x012e  */
    /* JADX WARN: Code duplicated, block: B:48:0x0138  */
    /* JADX WARN: Code duplicated, block: B:50:0x0144  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object l(pee peeVar, yk6 yk6Var) {
        b830 b830Var;
        long j;
        z1r z1rVarA;
        String strB;
        d2r d2rVar;
        e2r e2rVar;
        Continuation continuation;
        Object obj;
        long jLongValue;
        e2r e2rVar2;
        long jCurrentTimeMillis;
        Object f2rVar;
        pee peeVar2;
        pee peeVar3 = peeVar;
        if (yk6Var instanceof b830) {
            b830Var = (b830) yk6Var;
            int i = b830Var.k;
            if ((i & Level.ALL_INT) != 0) {
                b830Var.k = i - Level.ALL_INT;
            } else {
                b830Var = new b830(this, yk6Var);
            }
        } else {
            b830Var = new b830(this, yk6Var);
        }
        Object objA = b830Var.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = b830Var.k;
        v1r v1rVar = v1r.a;
        h2r h2rVar = this.d;
        if (i2 == 0) {
            hzg.W(objA);
            b830Var.h = peeVar3;
            b830Var.k = 1;
            objA = this.b.a(peeVar3, b830Var);
            if (objA != vo6Var) {
            }
            return vo6Var;
        }
        if (i2 == 1) {
            peeVar3 = b830Var.h;
            hzg.W(objA);
        } else {
            if (i2 != 2) {
                if (i2 == 3) {
                    hzg.W(objA);
                    return v1rVar;
                }
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            peeVar3 = b830Var.h;
            hzg.W(objA);
        }
        j = ((wu9) objA).b;
        wu9.c.getClass();
        if (!wu9.d(j, 0L)) {
            z1rVarA = peeVar3.a();
            h2rVar.getClass();
            z1rVarA.getClass();
            strB = h2rVar.b(z1rVarA);
            d2rVar = d2r.a;
            e2rVar = e2r.a;
            continuation = null;
            if (strB == null) {
                obj = null;
                e2rVar2 = e2rVar;
                f2rVar = e2rVar2;
            } else {
                obj = null;
                jLongValue = ((Number) h2rVar.b.a(new t9(d6e.m(z1rVarA.name(), "TokenExpiryKey"), (byte) 3), 0L, kzq.Apply)).longValue();
                ((duy) h2rVar.c).getClass();
                e2rVar2 = e2rVar;
                jCurrentTimeMillis = System.currentTimeMillis();
                tfj tfjVarA = h2rVar.d.a();
                StringBuilder sbP = fbu.p(jLongValue, "tokenExpiration=", ", systemTime=");
                sbP.append(jCurrentTimeMillis);
                tfj.i(tfjVarA, "PremiumFeaturePreviewRepository", sbP.toString(), null, 12);
                if (jLongValue > jCurrentTimeMillis) {
                    f2rVar = new f2r(strB, bb20.H0(jLongValue - jCurrentTimeMillis, cv9.MILLISECONDS));
                } else {
                    f2rVar = d2rVar;
                }
            }
            if (f2rVar.equals(d2rVar)) {
                if (f2rVar instanceof f2r) {
                    return new t1r(new gqp((f2r) f2rVar, this, peeVar3, continuation, (byte) 2));
                }
                peeVar2 = peeVar3;
                if (f2rVar.equals(e2rVar2)) {
                    return new t1r(new y730(this, peeVar2, continuation, (byte) 1));
                }
                k530.a();
                return obj;
            }
            b830Var.h = null;
            b830Var.k = 3;
            if (this.f.a(peeVar3, b830Var) == vo6Var) {
                return vo6Var;
            }
        }
        return v1rVar;
        if (((Boolean) objA).booleanValue()) {
            c2r fallbackForControlBehavior = peeVar3.a().getFallbackForControlBehavior();
            b830Var.h = peeVar3;
            b830Var.k = 2;
            objA = h2rVar.a(fallbackForControlBehavior, b830Var);
            if (objA != vo6Var) {
                j = ((wu9) objA).b;
                wu9.c.getClass();
                if (!wu9.d(j, 0L)) {
                    z1rVarA = peeVar3.a();
                    h2rVar.getClass();
                    z1rVarA.getClass();
                    strB = h2rVar.b(z1rVarA);
                    d2rVar = d2r.a;
                    e2rVar = e2r.a;
                    continuation = null;
                    if (strB == null) {
                        obj = null;
                        e2rVar2 = e2rVar;
                        f2rVar = e2rVar2;
                    } else {
                        obj = null;
                        jLongValue = ((Number) h2rVar.b.a(new t9(d6e.m(z1rVarA.name(), "TokenExpiryKey"), (byte) 3), 0L, kzq.Apply)).longValue();
                        ((duy) h2rVar.c).getClass();
                        e2rVar2 = e2rVar;
                        jCurrentTimeMillis = System.currentTimeMillis();
                        tfj tfjVarA2 = h2rVar.d.a();
                        StringBuilder sbP2 = fbu.p(jLongValue, "tokenExpiration=", ", systemTime=");
                        sbP2.append(jCurrentTimeMillis);
                        tfj.i(tfjVarA2, "PremiumFeaturePreviewRepository", sbP2.toString(), null, 12);
                        if (jLongValue > jCurrentTimeMillis) {
                            f2rVar = new f2r(strB, bb20.H0(jLongValue - jCurrentTimeMillis, cv9.MILLISECONDS));
                        } else {
                            f2rVar = d2rVar;
                        }
                    }
                    if (f2rVar.equals(d2rVar)) {
                        if (f2rVar instanceof f2r) {
                            return new t1r(new gqp((f2r) f2rVar, this, peeVar3, continuation, (byte) 2));
                        }
                        peeVar2 = peeVar3;
                        if (f2rVar.equals(e2rVar2)) {
                            return new t1r(new y730(this, peeVar2, continuation, (byte) 1));
                        }
                        k530.a();
                        return obj;
                    }
                    b830Var.h = null;
                    b830Var.k = 3;
                    if (this.f.a(peeVar3, b830Var) == vo6Var) {
                    }
                }
            }
            return vo6Var;
        }
        return v1rVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object m(pee peeVar, yk6 yk6Var) {
        c830 c830Var;
        pee peeVar2;
        c2r c2rVar;
        pee peeVar3;
        if (yk6Var instanceof c830) {
            c830Var = (c830) yk6Var;
            int i = c830Var.l;
            if ((i & Level.ALL_INT) != 0) {
                c830Var.l = i - Level.ALL_INT;
            } else {
                c830Var = new c830(this, yk6Var);
            }
        } else {
            c830Var = new c830(this, yk6Var);
        }
        Object objA = c830Var.j;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = c830Var.l;
        h2r h2rVar = this.d;
        if (i2 == 0) {
            hzg.W(objA);
            c2r fallbackForControlBehavior = peeVar.a().getFallbackForControlBehavior();
            c830Var.h = peeVar;
            c830Var.i = fallbackForControlBehavior;
            c830Var.l = 1;
            Object objA2 = h2rVar.a(fallbackForControlBehavior, c830Var);
            if (objA2 != obj) {
                peeVar2 = peeVar;
                c2rVar = fallbackForControlBehavior;
                objA = objA2;
            }
            return obj;
        }
        if (i2 == 1) {
            c2rVar = c830Var.i;
            peeVar2 = c830Var.h;
            hzg.W(objA);
        } else {
            if (i2 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            c2rVar = c830Var.i;
            pee peeVar4 = c830Var.h;
            hzg.W(objA);
            peeVar3 = peeVar4;
        }
        return new t1r(new d830(this, peeVar3, c2rVar, ((wu9) objA).b, null));
        long j = ((wu9) objA).b;
        wu9.c.getClass();
        if (wu9.c(j, 0L) <= 0) {
            return v1r.a;
        }
        c830Var.h = peeVar2;
        c830Var.i = c2rVar;
        c830Var.l = 2;
        objA = h2rVar.a(c2rVar, c830Var);
        if (objA != obj) {
            peeVar3 = peeVar2;
            return new t1r(new d830(this, peeVar3, c2rVar, ((wu9) objA).b, null));
        }
        return obj;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object n(vfe vfeVar, yk6 yk6Var) {
        e830 e830Var;
        vfe vfeVar2;
        c2r c2rVar;
        vfe vfeVar3;
        if (yk6Var instanceof e830) {
            e830Var = (e830) yk6Var;
            int i = e830Var.l;
            if ((i & Level.ALL_INT) != 0) {
                e830Var.l = i - Level.ALL_INT;
            } else {
                e830Var = new e830(this, yk6Var);
            }
        } else {
            e830Var = new e830(this, yk6Var);
        }
        Object objA = e830Var.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = e830Var.l;
        if (i2 == 0) {
            hzg.W(objA);
            c2r c2rVarA = vfeVar.a();
            e830Var.h = vfeVar;
            e830Var.i = c2rVarA;
            e830Var.l = 1;
            Object objB = this.b.b(vfeVar, e830Var);
            if (objB != vo6Var) {
                vfeVar2 = vfeVar;
                c2rVar = c2rVarA;
                objA = objB;
            }
            return vo6Var;
        }
        if (i2 == 1) {
            c2rVar = e830Var.i;
            vfeVar2 = e830Var.h;
            hzg.W(objA);
        } else {
            if (i2 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            c2rVar = e830Var.i;
            vfe vfeVar4 = e830Var.h;
            hzg.W(objA);
            vfeVar3 = vfeVar4;
        }
        return new u1r(new f830(this, vfeVar3, c2rVar, ((wu9) objA).b, (Continuation) null));
        if (!((Boolean) objA).booleanValue()) {
            return v1r.a;
        }
        e830Var.h = vfeVar2;
        e830Var.i = c2rVar;
        e830Var.l = 2;
        objA = this.d.a(c2rVar, e830Var);
        if (objA != vo6Var) {
            vfeVar3 = vfeVar2;
            return new u1r(new f830(this, vfeVar3, c2rVar, ((wu9) objA).b, (Continuation) null));
        }
        return vo6Var;
    }

    public final void o(bge bgeVar) {
        Enum enumA;
        wp0 wp0Var;
        if (bgeVar != null) {
            if (bgeVar instanceof sfe) {
                enumA = null;
            } else if (bgeVar instanceof vfe) {
                enumA = ((vfe) bgeVar).a();
            } else if (bgeVar instanceof pee) {
                enumA = ((pee) bgeVar).a();
            } else if (bgeVar instanceof qee) {
                enumA = qee.d;
            }
            if (enumA != null) {
                if (enumA == c2r.TrailFlyover) {
                    wp0Var = wp0.TrailFlyovers;
                } else if (enumA == z1r.CustomRoutes) {
                    wp0Var = wp0.CustomRoutes;
                } else if (enumA == z1r.AdvancedConditions) {
                    wp0Var = wp0.TrailConditions;
                } else if (enumA == c2r.PhotoTour) {
                    wp0Var = wp0.PhotoTour;
                } else if (enumA == c2r.CustomRoutes) {
                    wp0Var = wp0.CustomRoutes;
                } else if (enumA == c2r.AdvancedConditions) {
                    wp0Var = wp0.TrailConditions;
                } else {
                    if (enumA != a2r.CachedOfflineMaps) {
                        k530.a();
                        return;
                    }
                    wp0Var = wp0.Unknown;
                }
                this.g.b(new tbc(wp0Var));
                return;
            }
            return;
        }
        k530.a();
    }
}
