package defpackage;

import com.alltrails.alltrails.ui.recordingdetail.RecordingDetailActivity;
import com.alltrails.cmty.saving.ui.SaveToListItem;
import com.mapbox.maps.MapView;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class moq extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public byte i;
    public Object j;
    public final /* synthetic */ Object k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ moq(Object obj, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
        this.k = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x005a, code lost:
    
        if (r12 == r1) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0080, code lost:
    
        if (r13.emit(defpackage.m5v.a, r12) == r1) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object b(java.lang.Object r13) throws java.lang.Throwable {
        /*
            r12 = this;
            java.lang.Object r0 = r12.j
            o6v r0 = (defpackage.o6v) r0
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r2 = r12.i
            r3 = 0
            r4 = 3
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L23
            if (r2 == r6) goto L1f
            if (r2 == r5) goto L1b
            if (r2 != r4) goto L15
            goto L1b
        L15:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r12)
            return r3
        L1b:
            defpackage.hzg.W(r13)
            goto L83
        L1f:
            defpackage.hzg.W(r13)
            goto L37
        L23:
            defpackage.hzg.W(r13)
            zxm r13 = r0.d
            java.lang.Object r2 = r12.k
            j7v r2 = (defpackage.j7v) r2
            y3v r2 = r2.a
            r12.i = r6
            java.lang.Object r13 = r13.B(r2, r12)
            if (r13 != r1) goto L37
            goto L82
        L37:
            p4v r13 = (defpackage.p4v) r13
            if (r13 == 0) goto L86
            boolean r2 = r13 instanceof defpackage.o4v
            if (r2 == 0) goto L5d
            o4v r13 = (defpackage.o4v) r13
            r12.i = r5
            r6v r2 = defpackage.o6v.m
            r0.getClass()
            o5v r2 = new o5v
            u5v r13 = r13.a
            r2.<init>(r13)
            m4w r13 = r0.k
            java.lang.Object r12 = r13.emit(r2, r12)
            if (r12 != r1) goto L58
            goto L5a
        L58:
            kotlin.Unit r12 = kotlin.Unit.a
        L5a:
            if (r12 != r1) goto L83
            goto L82
        L5d:
            boolean r2 = r13 instanceof defpackage.n4v
            if (r2 == 0) goto L86
            ofy r2 = r0.e
            tfj r5 = r2.a()
            n4v r13 = (defpackage.n4v) r13
            java.lang.Throwable r8 = r13.a
            r10 = 0
            r11 = 24
            java.lang.String r6 = "SearchSuggestionsListViewModel"
            java.lang.String r7 = "Something went wrong."
            r9 = 0
            defpackage.tfj.k(r5, r6, r7, r8, r9, r10, r11)
            m4w r13 = r0.k
            r12.i = r4
            m5v r0 = defpackage.m5v.a
            java.lang.Object r12 = r13.emit(r0, r12)
            if (r12 != r1) goto L83
        L82:
            return r1
        L83:
            kotlin.Unit r12 = kotlin.Unit.a
            return r12
        L86:
            defpackage.k530.a()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.moq.b(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0043, code lost:
    
        if (r0.D6(r1, r8) == r2) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object e(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = r8.j
            p1w r0 = (defpackage.p1w) r0
            java.lang.Object r1 = r8.k
            h0w r1 = (defpackage.h0w) r1
            vo6 r2 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r3 = r8.i
            r4 = 0
            r5 = 2
            r6 = 1
            if (r3 == 0) goto L23
            if (r3 == r6) goto L1f
            if (r3 != r5) goto L19
            defpackage.hzg.W(r9)
            goto L4e
        L19:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r8)
            return r4
        L1f:
            defpackage.hzg.W(r9)
            goto L35
        L23:
            defpackage.hzg.W(r9)
            w2h r9 = r0.p
            vpn r3 = r0.v
            vyv r7 = r1.a
            r8.i = r6
            java.io.Serializable r9 = r9.a(r3, r7, r8)
            if (r9 != r2) goto L35
            goto L45
        L35:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto L46
            r8.i = r5
            java.lang.Object r8 = r0.D6(r1, r8)
            if (r8 != r2) goto L4e
        L45:
            return r2
        L46:
            e6x r8 = r0.y
            r8.getClass()
            r8.m(r4, r1)
        L4e:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.moq.e(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:40:0x0117  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00e7, code lost:
    
        if (r3.I6((defpackage.j920) r21, r22) == r2) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object f(java.lang.Object r23) {
        /*
            Method dump skipped, instruction units count: 285
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.moq.f(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0035, code lost:
    
        if (r5.d(r4) == r0) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object g(java.lang.Object r5) {
        /*
            r4 = this;
            vo6 r0 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r1 = r4.i
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1b
            if (r1 == r3) goto L17
            if (r1 != r2) goto L10
            defpackage.hzg.W(r5)
            goto L38
        L10:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r4)
            r4 = 0
            return r4
        L17:
            defpackage.hzg.W(r5)
            goto L2b
        L1b:
            defpackage.hzg.W(r5)
            java.lang.Object r5 = r4.j
            m7h r5 = (defpackage.m7h) r5
            r4.i = r3
            java.lang.Object r5 = r5.w(r4)
            if (r5 != r0) goto L2b
            goto L37
        L2b:
            java.lang.Object r5 = r4.k
            a4r r5 = (defpackage.a4r) r5
            r4.i = r2
            java.lang.Object r4 = r5.d(r4)
            if (r4 != r0) goto L38
        L37:
            return r0
        L38:
            kotlin.Unit r4 = kotlin.Unit.a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.moq.g(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0061, code lost:
    
        if (defpackage.uq50.B(r1, r8, r7) == r2) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object h(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = r7.k
            qty r0 = (defpackage.qty) r0
            java.lang.Object r1 = r7.j
            add r1 = (defpackage.add) r1
            vo6 r2 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r3 = r7.i
            r4 = 0
            r5 = 2
            r6 = 1
            if (r3 == 0) goto L23
            if (r3 == r6) goto L1f
            if (r3 != r5) goto L19
            defpackage.hzg.W(r8)
            goto L64
        L19:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r7)
            return r4
        L1f:
            defpackage.hzg.W(r8)
            goto L3d
        L23:
            defpackage.hzg.W(r8)
            v93 r8 = r0.e
            de5 r8 = defpackage.uq50.k(r8)
            kotlin.Unit r3 = kotlin.Unit.a
            xe5 r8 = r8.l(r3)
            r7.j = r1
            r7.i = r6
            java.lang.Object r8 = defpackage.p45.n(r8, r7)
            if (r8 != r2) goto L3d
            goto L63
        L3d:
            com.alltrails.infra.map.data.offline.DatabaseOfflineTileCache r8 = r0.d()
            s58 r8 = r8.z()
            bvt r8 = r8.a
            java.lang.String r0 = "MAP_LAYER_DOWNLOAD"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            tt7 r3 = new tt7
            r6 = 19
            r3.<init>(r6)
            r6 = 0
            dgd r8 = defpackage.mwr.F(r8, r6, r0, r3)
            r7.j = r4
            r7.i = r5
            java.lang.Object r7 = defpackage.uq50.B(r1, r8, r7)
            if (r7 != r2) goto L64
        L63:
            return r2
        L64:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.moq.h(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x00ca, code lost:
    
        if (r11.z(r10, r24) == r14) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x018b, code lost:
    
        if (r11.z(r10, r24) == r14) goto L68;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object j(java.lang.Object r25) {
        /*
            Method dump skipped, instruction units count: 524
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.moq.j(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0051  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005f, code lost:
    
        if (defpackage.p45.m(r7, r6) == r1) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object k(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = r6.j
            tez r0 = (defpackage.tez) r0
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r2 = r6.i
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L26
            if (r2 == r5) goto L22
            if (r2 == r4) goto L1e
            if (r2 != r3) goto L17
            defpackage.hzg.W(r7)
            goto L62
        L17:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r6)
            r6 = 0
            return r6
        L1e:
            defpackage.hzg.W(r7)
            goto L51
        L22:
            defpackage.hzg.W(r7)
            goto L3e
        L26:
            defpackage.hzg.W(r7)
            sfk r7 = r0.a
            java.lang.Object r2 = r6.k
            b40 r2 = (defpackage.b40) r2
            vf3 r7 = r7.n0(r2)
            r6.i = r5
            k6l r2 = defpackage.k6l.FIRST
            java.lang.Object r7 = defpackage.p45.o(r7, r2, r6)
            if (r7 != r1) goto L3e
            goto L61
        L3e:
            b40 r7 = (defpackage.b40) r7
            com.alltrails.alltrails.community.service.privacy.a r2 = r7.getPrivacyLevel()
            if (r2 != 0) goto L51
            k8r r2 = r0.c
            r6.i = r4
            java.lang.Object r7 = r2.a(r7, r6)
            if (r7 != r1) goto L51
            goto L61
        L51:
            vyx r7 = r0.d
            p2y r0 = defpackage.p2y.RecordingSaved
            de5 r7 = r7.t(r0)
            r6.i = r3
            java.lang.Object r6 = defpackage.p45.m(r7, r6)
            if (r6 != r1) goto L62
        L61:
            return r1
        L62:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.moq.k(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x003e, code lost:
    
        if (r6.e.a(r5) == r0) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object l(java.lang.Object r6) {
        /*
            r5 = this;
            vo6 r0 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r1 = r5.i
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1b
            if (r1 == r3) goto L17
            if (r1 != r2) goto L10
            defpackage.hzg.W(r6)
            goto L41
        L10:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r5)
            r5 = 0
            return r5
        L17:
            defpackage.hzg.W(r6)
            goto L32
        L1b:
            defpackage.hzg.W(r6)
            java.lang.Object r6 = r5.j
            h000 r6 = (defpackage.h000) r6
            s600 r6 = r6.t
            r6.B6()
            r5.i = r3
            r3 = 250(0xfa, double:1.235E-321)
            java.lang.Object r6 = defpackage.cn1.I(r3, r5)
            if (r6 != r0) goto L32
            goto L40
        L32:
            java.lang.Object r6 = r5.k
            n500 r6 = (defpackage.n500) r6
            r5.i = r2
            cwz r6 = r6.e
            java.lang.Object r5 = r6.a(r5)
            if (r5 != r0) goto L41
        L40:
            return r0
        L41:
            kotlin.Unit r5 = kotlin.Unit.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.moq.l(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0057, code lost:
    
        if (defpackage.uq50.r((defpackage.ycd) r11, r2, r10) == r1) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object m(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r0 = r10.j
            s600 r0 = (defpackage.s600) r0
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r2 = r10.i
            r7 = 0
            r9 = 2
            r3 = 1
            if (r2 == 0) goto L20
            if (r2 == r3) goto L1c
            if (r2 != r9) goto L15
            defpackage.hzg.W(r11)
            goto L5a
        L15:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r10)
            r10 = 0
            return r10
        L1c:
            defpackage.hzg.W(r11)
            goto L48
        L20:
            defpackage.hzg.W(r11)
            xst r11 = r0.d
            java.lang.Object r2 = r10.k
            v30 r2 = (defpackage.v30) r2
            long r5 = r2.a
            r10.i = r3
            r4 = r11
            gtt r4 = (defpackage.gtt) r4
            r4.getClass()
            wc1 r3 = new wc1
            r8 = 14
            r3.<init>(r4, r5, r7, r8)
            cgu r11 = new cgu
            r11.<init>(r3)
            io6 r2 = r4.i
            ycd r11 = defpackage.p45.G(r11, r2)
            if (r11 != r1) goto L48
            goto L59
        L48:
            ycd r11 = (defpackage.ycd) r11
            h7x r2 = new h7x
            r3 = 20
            r2.<init>(r0, r7, r3)
            r10.i = r9
            java.lang.Object r10 = defpackage.uq50.r(r11, r2, r10)
            if (r10 != r1) goto L5a
        L59:
            return r1
        L5a:
            kotlin.Unit r10 = kotlin.Unit.a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.moq.m(java.lang.Object):java.lang.Object");
    }

    private final Object o(Object obj) {
        i1r i1rVar;
        t60 t60Var;
        b6x b6xVar;
        e6x e6xVar;
        Object value;
        cm00 cm00Var = (cm00) this.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        byte b = this.i;
        if (b == 0) {
            hzg.W(obj);
            kpe kpeVar = cm00Var.i;
            xfe xfeVar = xfe.b;
            this.i = (byte) 1;
            obj = kpeVar.a(xfeVar, this);
            if (obj != vo6Var) {
            }
            return vo6Var;
        }
        if (b == 1) {
            hzg.W(obj);
        } else {
            if (b != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i1rVar = (i1r) this.j;
            hzg.W(obj);
        }
        t60Var = (t60) obj;
        b6xVar = cm00Var.c;
        b6xVar.getClass();
        e6xVar = b6xVar.c;
        do {
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, cm00Var.E6(t60Var, true, i1rVar)));
        return Unit.a;
        i1r i1rVar2 = (i1r) obj;
        this.j = i1rVar2;
        this.i = (byte) 2;
        Object objC6 = cm00Var.C6(bi00.c, this);
        if (objC6 != vo6Var) {
            obj = objC6;
            i1rVar = i1rVar2;
            t60Var = (t60) obj;
            b6xVar = cm00Var.c;
            b6xVar.getClass();
            e6xVar = b6xVar.c;
            do {
                value = e6xVar.getValue();
            } while (!e6xVar.k(value, cm00Var.E6(t60Var, true, i1rVar)));
            return Unit.a;
        }
        return vo6Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0052, code lost:
    
        if (r8 == r0) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object p(java.lang.Object r8) {
        /*
            r7 = this;
            vo6 r0 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r1 = r7.i
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L1f
            if (r1 == r4) goto L17
            if (r1 != r3) goto L11
            defpackage.hzg.W(r8)     // Catch: android.database.SQLException -> L58
            goto L55
        L11:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r7)
            return r2
        L17:
            java.lang.Object r1 = r7.j
            un00 r1 = (defpackage.un00) r1
            defpackage.hzg.W(r8)
            goto L32
        L1f:
            defpackage.hzg.W(r8)
            java.lang.Object r8 = r7.j
            r1 = r8
            un00 r1 = (defpackage.un00) r1
            r7.j = r1
            r7.i = r4
            java.lang.Boolean r8 = r1.c(r7)
            if (r8 != r0) goto L32
            goto L54
        L32:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L3d
            jaa r7 = defpackage.jaa.b
            return r7
        L3d:
            tn00 r8 = defpackage.tn00.IMMEDIATE     // Catch: android.database.SQLException -> L58
            sey r4 = new sey     // Catch: android.database.SQLException -> L58
            java.lang.Object r5 = r7.k     // Catch: android.database.SQLException -> L58
            ps00 r5 = (defpackage.ps00) r5     // Catch: android.database.SQLException -> L58
            r6 = 28
            r4.<init>(r5, r2, r6)     // Catch: android.database.SQLException -> L58
            r7.j = r2     // Catch: android.database.SQLException -> L58
            r7.i = r3     // Catch: android.database.SQLException -> L58
            java.lang.Object r8 = r1.a(r8, r4, r7)     // Catch: android.database.SQLException -> L58
            if (r8 != r0) goto L55
        L54:
            return r0
        L55:
            java.util.Set r8 = (java.util.Set) r8     // Catch: android.database.SQLException -> L58
            return r8
        L58:
            jaa r7 = defpackage.jaa.b
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.moq.p(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0052, code lost:
    
        if (r2.c.send(r0, r5) == r1) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object q(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = r5.j
            jx10 r0 = (defpackage.jx10) r0
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r2 = r5.i
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L1f
            if (r2 == r4) goto L1b
            if (r2 != r3) goto L14
            defpackage.hzg.W(r6)
            goto L55
        L14:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r5)
            r5 = 0
            return r5
        L1b:
            defpackage.hzg.W(r6)
            goto L2d
        L1f:
            defpackage.hzg.W(r6)
            ecf r6 = r0.D
            r5.i = r4
            java.lang.Object r6 = r6.h(r5)
            if (r6 != r1) goto L2d
            goto L54
        L2d:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            cl20 r2 = r0.H
            iv10 r0 = r0.d
            java.lang.Object r4 = r5.k
            utk r4 = (defpackage.utk) r4
            rtk r4 = (defpackage.rtk) r4
            agj r4 = r4.a
            r0.getClass()
            r4.getClass()
            lv10 r0 = new lv10
            r0.<init>(r6, r4)
            r5.i = r3
            sm3 r6 = r2.c
            java.lang.Object r5 = r6.send(r0, r5)
            if (r5 != r1) goto L55
        L54:
            return r1
        L55:
            kotlin.Unit r5 = kotlin.Unit.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.moq.q(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0087 A[Catch: Exception -> 0x0022, TRY_ENTER, TryCatch #0 {Exception -> 0x0022, blocks: (B:8:0x001d, B:14:0x002b, B:32:0x009a, B:34:0x00ad, B:35:0x00c5, B:29:0x0087), top: B:41:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0099  */
    /* JADX WARN: Code duplicated, block: B:32:0x009a A[Catch: Exception -> 0x0022, PHI: r13
  0x009a: PHI (r13v17 java.lang.Object) = (r13v16 java.lang.Object), (r13v0 java.lang.Object) binds: [B:30:0x0097, B:14:0x002b] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x0022, blocks: (B:8:0x001d, B:14:0x002b, B:32:0x009a, B:34:0x00ad, B:35:0x00c5, B:29:0x0087), top: B:41:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00ad A[Catch: Exception -> 0x0022, TryCatch #0 {Exception -> 0x0022, blocks: (B:8:0x001d, B:14:0x002b, B:32:0x009a, B:34:0x00ad, B:35:0x00c5, B:29:0x0087), top: B:41:0x0013 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00c5 A[Catch: Exception -> 0x0022, TRY_LEAVE, TryCatch #0 {Exception -> 0x0022, blocks: (B:8:0x001d, B:14:0x002b, B:32:0x009a, B:34:0x00ad, B:35:0x00c5, B:29:0x0087), top: B:41:0x0013 }] */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00cd, code lost:
    
        if (r1.emit(r13, r12) == r2) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object s(java.lang.Object r13) {
        /*
            Method dump skipped, instruction units count: 216
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.moq.s(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0096, code lost:
    
        if (r0.j(r11) == r1) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object t(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r0 = r12.k
            tg30 r0 = (defpackage.tg30) r0
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r2 = r12.i
            r3 = 1
            r4 = 2
            r5 = 0
            if (r2 == 0) goto L26
            if (r2 == r3) goto L1c
            if (r2 != r4) goto L16
            defpackage.hzg.W(r13)
            goto L99
        L16:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r12)
            return r5
        L1c:
            java.lang.Object r0 = r12.j
            tg30 r0 = (defpackage.tg30) r0
            defpackage.hzg.W(r13)
            r11 = r12
            goto L8c
        L26:
            defpackage.hzg.W(r13)
            int r13 = defpackage.tg30.y
            android.view.View r13 = defpackage.pi30.n()
            if (r13 == 0) goto L36
            android.content.Context r13 = r13.getContext()
            goto L37
        L36:
            r13 = r5
        L37:
            if (r13 != 0) goto L4c
            dl30 r6 = r0.u
            r10 = 0
            r11 = 58
            java.lang.String r7 = "Cannot start recording session"
            r8 = 0
            java.lang.String r9 = "Context is null"
            defpackage.dl30.i(r6, r7, r8, r9, r10, r11)
            r12 = 0
            r0.h = r12
            kotlin.Unit r12 = kotlin.Unit.a
            return r12
        L4c:
            android.view.View r13 = defpackage.pi30.n()
            if (r13 == 0) goto L57
            android.content.Context r13 = r13.getContext()
            goto L58
        L57:
            r13 = r5
        L58:
            if (r13 != 0) goto L5d
            kotlin.Unit r12 = kotlin.Unit.a
            return r12
        L5d:
            sb60 r2 = r0.n
            if (r2 != 0) goto L68
            sb60 r2 = new sb60
            r2.<init>(r13)
            r0.n = r2
        L68:
            sb60 r13 = r0.z()
            java.io.File r2 = r13.o()
            if (r2 != 0) goto L74
            r6 = r5
            goto L75
        L74:
            r6 = r13
        L75:
            if (r6 == 0) goto L99
            r0.n = r6
            long r7 = java.lang.System.currentTimeMillis()
            r12.j = r0
            r12.i = r3
            r9 = 600000(0x927c0, double:2.964394E-318)
            r11 = r12
            java.lang.Object r12 = r6.z(r7, r9, r11)
            if (r12 != r1) goto L8c
            goto L98
        L8c:
            r11.j = r5
            r11.i = r4
            int r12 = defpackage.tg30.y
            java.lang.Object r12 = r0.j(r11)
            if (r12 != r1) goto L99
        L98:
            return r1
        L99:
            kotlin.Unit r12 = kotlin.Unit.a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.moq.t(java.lang.Object):java.lang.Object");
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.k;
        switch (b) {
            case 0:
                return new moq((MapView) this.j, (uhl) obj2, continuation, (byte) 0);
            case 1:
                return new moq((zrr) this.j, (yqr) obj2, continuation, (byte) 1);
            case 2:
                return new moq((myr) obj2, continuation, (byte) 2);
            case 3:
                return new moq((RecordingDetailActivity) this.j, (b40) obj2, continuation, (byte) 3);
            case 4:
                return new moq((RecordingDetailActivity) this.j, (oit) obj2, continuation, (byte) 4);
            case 5:
                return new moq((mgs) obj2, continuation, (byte) 5);
            case 6:
                return new moq((fvs) obj2, continuation, (byte) 6);
            case 7:
                return new moq((oss) this.j, (fvs) obj2, continuation, (byte) 7);
            case 8:
                return new moq((b030) this.j, (fvs) obj2, continuation, (byte) 8);
            case 9:
                moq moqVar = new moq((nst) obj2, continuation, (byte) 9);
                moqVar.j = obj;
                return moqVar;
            case 10:
                return new moq((Function0) this.j, (hb1) obj2, continuation, (byte) 10);
            case 11:
                return new moq((y3u) this.j, (i4u) obj2, continuation, (byte) 11);
            case 12:
                return new moq((bju) this.j, (h020) obj2, continuation, (byte) 12);
            case 13:
                return new moq((bju) this.j, (SaveToListItem) obj2, continuation, HttpConstants.CR);
            case 14:
                moq moqVar2 = new moq((xxu) obj2, continuation, (byte) 14);
                moqVar2.j = obj;
                return moqVar2;
            case 15:
                return new moq((o6v) this.j, (j7v) obj2, continuation, (byte) 15);
            case 16:
                return new moq((p1w) this.j, (h0w) obj2, continuation, (byte) 16);
            case 17:
                return new moq((nmx) obj2, continuation, (byte) 17);
            case 18:
                return new moq((m7h) this.j, (a4r) obj2, continuation, (byte) 18);
            case 19:
                moq moqVar3 = new moq((qty) obj2, continuation, (byte) 19);
                moqVar3.j = obj;
                return moqVar3;
            case 20:
                return new moq((pcz) this.j, (b9m) obj2, continuation, (byte) 20);
            case 21:
                return new moq((tez) this.j, (b40) obj2, continuation, (byte) 21);
            case 22:
                return new moq((h000) this.j, (n500) obj2, continuation, (byte) 22);
            case 23:
                return new moq((s600) this.j, (v30) obj2, continuation, (byte) 23);
            case 24:
                return new moq((cm00) obj2, continuation, (byte) 24);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                moq moqVar4 = new moq((ps00) obj2, continuation, (byte) 25);
                moqVar4.j = obj;
                return moqVar4;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new moq((jx10) this.j, (utk) obj2, continuation, (byte) 26);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                moq moqVar5 = new moq((ba20) obj2, continuation, (byte) 27);
                moqVar5.j = obj;
                return moqVar5;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new moq((tg30) obj2, continuation, (byte) 28);
            default:
                moq moqVar6 = new moq((gk30) obj2, continuation, (byte) 29);
                moqVar6.j = obj;
                return moqVar6;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((moq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((moq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((moq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((moq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((moq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((moq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((moq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((moq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((moq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((moq) create((lst) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((moq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((moq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((moq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                return ((moq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 14:
                return ((moq) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 15:
                return ((moq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 16:
                return ((moq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 17:
                return ((moq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 18:
                return ((moq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 19:
                return ((moq) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 20:
                return ((moq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 21:
                return ((moq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 22:
                return ((moq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 23:
                return ((moq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 24:
                return ((moq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return ((moq) create((un00) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return ((moq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return ((moq) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return ((moq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((moq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x021a A[PHI: r2
  0x021a: PHI (r2v98 add) = (r2v99 add), (r2v101 add) binds: [B:100:0x0217, B:94:0x01f7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:104:0x0226  */
    /* JADX WARN: Code duplicated, block: B:408:0x09c9  */
    /* JADX WARN: Code duplicated, block: B:96:0x0206 A[PHI: r2
  0x0206: PHI (r2v99 add) = (r2v97 add), (r2v98 add), (r2v98 add), (r2v103 add) binds: [B:95:0x01ff, B:103:0x0224, B:105:0x022e, B:92:0x01e9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:98:0x020a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:103:0x0224 -> B:96:0x0206). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:105:0x022e -> B:96:0x0206). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x00ab -> B:16:0x007d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.x23
    public final java.lang.Object invokeSuspend(java.lang.Object r24) {
        /*
            Method dump skipped, instruction units count: 3212
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.moq.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ moq(Object obj, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = obj;
    }
}
