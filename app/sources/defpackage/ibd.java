package defpackage;

import com.alltrails.alltrails.ui.navigator.a;
import com.alltrails.alltrails.ui.parks.b;
import com.alltrails.alltrails.ui.util.LocationPromptFragment;
import com.alltrails.infra.parks.downloads.worker.ParkDownloadContentWorker;
import io.netty.handler.codec.http.HttpConstants;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ibd extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public byte i;
    public Object j;
    public final /* synthetic */ Object k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ibd(Object obj, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
        this.k = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x00ce, code lost:
    
        if (defpackage.uq50.r(r3, r4, r16) == r2) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object b(java.lang.Object r17) {
        /*
            Method dump skipped, instruction units count: 212
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ibd.b(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0055  */
    /* JADX WARN: Code duplicated, block: B:26:0x006e  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0070, code lost:
    
        if (r8 == r1) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object e(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = r8.k
            htn r0 = (defpackage.htn) r0
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r2 = r8.i
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L28
            if (r2 == r4) goto L20
            if (r2 != r3) goto L1a
            java.lang.Object r8 = r8.j
            htn r8 = (defpackage.htn) r8
            defpackage.hzg.W(r9)
            r0 = r8
            goto L73
        L1a:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r8)
            return r5
        L20:
            java.lang.Object r0 = r8.j
            htn r0 = (defpackage.htn) r0
            defpackage.hzg.W(r9)
            goto L50
        L28:
            defpackage.hzg.W(r9)
            e6x r9 = r0.w
            java.lang.Object r9 = r9.getValue()
            boolean r2 = r9 instanceof defpackage.vtn
            if (r2 == 0) goto L38
            vtn r9 = (defpackage.vtn) r9
            goto L39
        L38:
            r9 = r5
        L39:
            if (r9 == 0) goto L89
            boolean r2 = r9.e
            if (r2 != 0) goto L73
            long r6 = r9.a
            r8.j = r0
            r8.i = r4
            dsn r9 = r0.j
            jnn r9 = (defpackage.jnn) r9
            java.lang.Object r9 = r9.j(r6, r8)
            if (r9 != r1) goto L50
            goto L72
        L50:
            zjn r9 = (defpackage.zjn) r9
            if (r9 != 0) goto L55
            goto L89
        L55:
            mq50 r2 = r0.d
            java.lang.String r9 = r9.c
            r8.j = r0
            r8.i = r3
            java.lang.Object r3 = r2.d
            io6 r3 = (defpackage.io6) r3
            le3 r4 = new le3
            r6 = 6
            r4.<init>(r2, r9, r5, r6)
            java.lang.Object r8 = defpackage.ln1.K0(r3, r4, r8)
            if (r8 != r1) goto L6e
            goto L70
        L6e:
            kotlin.Unit r8 = kotlin.Unit.a
        L70:
            if (r8 != r1) goto L73
        L72:
            return r1
        L73:
            arn r8 = r0.p
            ofy r8 = r8.a
            tfj r9 = r8.a()
            java.lang.String r0 = "Loading/Backend process end process"
            r1 = 12
            java.lang.String r2 = "ObservationPerformanceLogger"
            defpackage.tfj.i(r9, r2, r0, r5, r1)
            zqn r9 = defpackage.zqn.LoadingFlow
            r8.c(r9)
        L89:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ibd.e(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0075  */
    /* JADX WARN: Code duplicated, block: B:25:0x0079  */
    /* JADX WARN: Code duplicated, block: B:28:0x0094  */
    /* JADX WARN: Code duplicated, block: B:30:0x0098  */
    /* JADX WARN: Code duplicated, block: B:33:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:38:0x00cc  */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0051, code lost:
    
        if (r4.send(r13, r12) == r5) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00d3, code lost:
    
        if (r1.H6(r12) == r5) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00fb, code lost:
    
        if (r4.send(r13, r12) == r5) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0117, code lost:
    
        if (r4.send(r13, r12) == r5) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0131, code lost:
    
        if (r4.send(r13, r12) == r5) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0157, code lost:
    
        if (r4.send(r13, r12) == r5) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x017d, code lost:
    
        if (r4.send(r13, r12) == r5) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x01a4, code lost:
    
        if (r4.send(r13, r12) == r5) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01d6, code lost:
    
        if (r4.send(r13, r12) == r5) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01ef, code lost:
    
        if (r4.send(r13, r12) == r5) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0212, code lost:
    
        if (r4.send(r13, r12) == r5) goto L87;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object f(java.lang.Object r13) {
        /*
            Method dump skipped, instruction units count: 582
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ibd.f(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0075, code lost:
    
        if (r1.emit(r2, r18) == r9) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object g(java.lang.Object r19) {
        /*
            r18 = this;
            r0 = r18
            java.lang.Object r1 = r0.k
            r3 = r1
            pdo r3 = (defpackage.pdo) r3
            java.lang.Object r1 = r0.j
            geo r1 = (defpackage.geo) r1
            vo6 r9 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r2 = r0.i
            r10 = 2
            r11 = 1
            if (r2 == 0) goto L26
            if (r2 == r11) goto L22
            if (r2 != r10) goto L1b
            defpackage.hzg.W(r19)
            goto L78
        L1b:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r0)
            r0 = 0
            return r0
        L22:
            defpackage.hzg.W(r19)
            goto L4d
        L26:
            defpackage.hzg.W(r19)
            e6x r12 = r1.d
        L2b:
            java.lang.Object r13 = r12.getValue()
            r2 = r13
            heo r2 = (defpackage.heo) r2
            r7 = 1
            r8 = 14
            r4 = 0
            r5 = 0
            r6 = 0
            heo r2 = defpackage.heo.a(r2, r3, r4, r5, r6, r7, r8)
            boolean r2 = r12.k(r13, r2)
            if (r2 == 0) goto L2b
            r0.i = r11
            r4 = 600(0x258, double:2.964E-321)
            java.lang.Object r2 = defpackage.cn1.I(r4, r0)
            if (r2 != r9) goto L4d
            goto L77
        L4d:
            e6x r2 = r1.d
        L4f:
            java.lang.Object r4 = r2.getValue()
            r11 = r4
            heo r11 = (defpackage.heo) r11
            r16 = 0
            r17 = 15
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            heo r5 = defpackage.heo.a(r11, r12, r13, r14, r15, r16, r17)
            boolean r4 = r2.k(r4, r5)
            if (r4 == 0) goto L4f
            m4w r1 = r1.f
            sdo r2 = new sdo
            r2.<init>(r3)
            r0.i = r10
            java.lang.Object r0 = r1.emit(r2, r0)
            if (r0 != r9) goto L78
        L77:
            return r9
        L78:
            kotlin.Unit r0 = kotlin.Unit.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ibd.g(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x006b, code lost:
    
        if (r8 == r1) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object h(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = r8.j
            cyo r0 = (defpackage.cyo) r0
            y72 r0 = r0.j
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r2 = r8.i
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L21
            if (r2 == r4) goto L1d
            if (r2 != r3) goto L16
            defpackage.hzg.W(r9)
            goto L6e
        L16:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r8)
            r8 = 0
            return r8
        L1d:
            defpackage.hzg.W(r9)
            goto L55
        L21:
            defpackage.hzg.W(r9)
            p0p r9 = new p0p
            rso r2 = new rso
            y9a r5 = defpackage.y9a.b
            r2.<init>(r5)
            gv6 r5 = new gv6
            r5.<init>(r2, r3)
            vpo r2 = new vpo
            r6 = 10
            r2.<init>(r6)
            fv5 r6 = defpackage.p0p.e
            cv5 r7 = defpackage.p0p.f
            r9.<init>(r5, r6, r7, r2)
            r8.i = r4
            java.util.concurrent.atomic.AtomicInteger r2 = r0.i
            r2.incrementAndGet()
            v72 r2 = r0.h
            java.lang.Object r9 = r2.a(r9, r8)
            if (r9 != r1) goto L50
            goto L52
        L50:
            kotlin.Unit r9 = kotlin.Unit.a
        L52:
            if (r9 != r1) goto L55
            goto L6d
        L55:
            java.lang.Object r9 = r8.k
            p0p r9 = (defpackage.p0p) r9
            r8.i = r3
            java.util.concurrent.atomic.AtomicInteger r2 = r0.i
            r2.incrementAndGet()
            v72 r0 = r0.h
            java.lang.Object r8 = r0.a(r9, r8)
            if (r8 != r1) goto L69
            goto L6b
        L69:
            kotlin.Unit r8 = kotlin.Unit.a
        L6b:
            if (r8 != r1) goto L6e
        L6d:
            return r1
        L6e:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ibd.h(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0034  */
    /* JADX WARN: Code duplicated, block: B:14:0x0041  */
    /* JADX WARN: Code duplicated, block: B:17:0x004c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0061 -> B:12:0x0034). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private final java.lang.Object j(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = r8.k
            h0p r0 = (defpackage.h0p) r0
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r2 = r8.i
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L1f
            if (r2 == r5) goto L1b
            if (r2 != r4) goto L15
            defpackage.hzg.W(r9)
            goto L34
        L15:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r8)
            return r3
        L1b:
            defpackage.hzg.W(r9)
            goto L4c
        L1f:
            defpackage.hzg.W(r9)
            java.lang.Object r9 = r8.j
            pp00 r9 = (defpackage.pp00) r9
            df1 r9 = r9.a
            java.lang.Object r9 = r9.j0()
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto L64
        L34:
            xzo r9 = r0.d
            int r9 = r9.c()
            int r2 = r0.m()
            int r2 = r2 - r5
            if (r9 >= r2) goto L64
            r8.i = r5
            r6 = 4000(0xfa0, double:1.9763E-320)
            java.lang.Object r9 = defpackage.cn1.I(r6, r8)
            if (r9 != r1) goto L4c
            goto L63
        L4c:
            xzo r9 = r0.d
            int r9 = r9.c()
            int r9 = r9 + r5
            r2 = 0
            r6 = 6
            r7 = 1200(0x4b0, float:1.682E-42)
            j210 r2 = defpackage.uq50.o0(r7, r2, r3, r6)
            r8.i = r4
            java.lang.Object r9 = defpackage.h0p.g(r0, r9, r2, r8, r4)
            if (r9 != r1) goto L34
        L63:
            return r1
        L64:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ibd.j(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x003d, code lost:
    
        if (r1.d(r9, r8) == r3) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004c, code lost:
    
        if (r1.c(r8) == r3) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object k(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = r8.k
            com.alltrails.infra.parks.downloads.worker.ParkDownloadContentWorker r0 = (com.alltrails.infra.parks.downloads.worker.ParkDownloadContentWorker) r0
            cap r1 = r0.z
            java.lang.Object r2 = r8.j
            g4x r2 = (defpackage.g4x) r2
            vo6 r3 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r4 = r8.i
            r5 = 0
            r6 = 2
            r7 = 1
            if (r4 == 0) goto L25
            if (r4 == r7) goto L21
            if (r4 != r6) goto L1b
            defpackage.hzg.W(r9)
            goto L4f
        L1b:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r8)
            return r5
        L21:
            defpackage.hzg.W(r9)
            goto L50
        L25:
            defpackage.hzg.W(r9)
            r0.b()
            if (r2 == 0) goto L5f
            boolean r9 = r2 instanceof defpackage.f4x
            if (r9 == 0) goto L40
            f4x r2 = (defpackage.f4x) r2
            int r9 = r2.a
            r8.j = r5
            r8.i = r7
            java.lang.Object r8 = r1.d(r9, r8)
            if (r8 != r3) goto L50
            goto L4e
        L40:
            boolean r9 = r2 instanceof defpackage.d4x
            if (r9 == 0) goto L55
            r8.j = r5
            r8.i = r6
            java.lang.Object r8 = r1.c(r8)
            if (r8 != r3) goto L4f
        L4e:
            return r3
        L4f:
            r7 = 0
        L50:
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r7)
            return r8
        L55:
            boolean r8 = r2 instanceof defpackage.e4x
            if (r8 == 0) goto L5f
            java.lang.String r8 = "Park map tile download failed"
            defpackage.k530.f(r8)
            return r5
        L5f:
            defpackage.k530.a()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ibd.k(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0032, code lost:
    
        if (r0.L6(r7) == r2) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0043, code lost:
    
        if (r8 == r2) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object l(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = r7.k
            com.alltrails.alltrails.ui.parks.b r0 = (com.alltrails.alltrails.ui.parks.b) r0
            java.lang.Object r1 = r7.j
            nhp r1 = (defpackage.nhp) r1
            vo6 r2 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r3 = r7.i
            r4 = 2
            r5 = 0
            r6 = 1
            if (r3 == 0) goto L23
            if (r3 == r6) goto L1f
            if (r3 != r4) goto L19
            defpackage.hzg.W(r8)
            goto L46
        L19:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r7)
            return r5
        L1f:
            defpackage.hzg.W(r8)
            goto L5c
        L23:
            defpackage.hzg.W(r8)
            boolean r8 = r1.g
            if (r8 == 0) goto L35
            r7.j = r5
            r7.i = r6
            java.lang.Object r7 = r0.L6(r7)
            if (r7 != r2) goto L5c
            goto L45
        L35:
            yif r8 = r0.q
            ffe r1 = defpackage.ffe.b
            r7.j = r5
            r7.i = r4
            zif r8 = (defpackage.zif) r8
            java.lang.Object r8 = r8.b(r1, r7)
            if (r8 != r2) goto L46
        L45:
            return r2
        L46:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r7 = r8.booleanValue()
            if (r7 != 0) goto L5c
            mr4 r7 = defpackage.a930.G(r0)
            zlp r8 = new zlp
            r1 = 0
            r8.<init>(r1, r0, r5)
            r1 = 3
            defpackage.ln1.f0(r7, r5, r5, r8, r1)
        L5c:
            spu r7 = r0.d
            java.lang.String r8 = "ParkAutoDownloadHandledKey"
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r7.c(r0, r8)
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ibd.l(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0041, code lost:
    
        if (r9.invoke(r8) == r1) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object m(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = r8.j
            com.alltrails.alltrails.ui.parks.b r0 = (com.alltrails.alltrails.ui.parks.b) r0
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r2 = r8.i
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L1f
            if (r2 == r5) goto L1b
            if (r2 != r4) goto L15
            defpackage.hzg.W(r9)
            goto L6e
        L15:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r8)
            return r3
        L1b:
            defpackage.hzg.W(r9)
            goto L31
        L1f:
            defpackage.hzg.W(r9)
            dgn r9 = r0.m
            long r6 = r0.C6()
            r8.i = r5
            java.lang.Object r9 = r9.v(r6, r8)
            if (r9 != r1) goto L31
            goto L43
        L31:
            dcp r9 = (defpackage.dcp) r9
            boolean r2 = r9 instanceof defpackage.acp
            if (r2 == 0) goto L44
            java.lang.Object r9 = r8.k
            kotlin.jvm.functions.Function1 r9 = (kotlin.jvm.functions.Function1) r9
            r8.i = r4
            java.lang.Object r8 = r9.invoke(r8)
            if (r8 != r1) goto L6e
        L43:
            return r1
        L44:
            boolean r8 = r9 instanceof defpackage.zbp
            if (r8 == 0) goto L4e
            a9p r8 = defpackage.a9p.a
            r0.K6(r8)
            goto L6e
        L4e:
            boolean r8 = r9 instanceof defpackage.bcp
            if (r8 == 0) goto L61
            f9p r8 = new f9p
            bcp r9 = (defpackage.bcp) r9
            ntk r9 = r9.a
            double r1 = r9.a
            r8.<init>(r1)
            r0.K6(r8)
            goto L6e
        L61:
            ccp r8 = defpackage.ccp.a
            boolean r8 = kotlin.jvm.internal.Intrinsics.f(r9, r8)
            if (r8 == 0) goto L71
            g9p r8 = defpackage.g9p.a
            r0.K6(r8)
        L6e:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        L71:
            defpackage.k530.a()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ibd.m(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x003b, code lost:
    
        if (r6.a(r1, r5) == r0) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object o(java.lang.Object r6) {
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
            goto L3e
        L10:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r5)
            r5 = 0
            return r5
        L17:
            defpackage.hzg.W(r6)
            goto L29
        L1b:
            defpackage.hzg.W(r6)
            r5.i = r3
            r3 = 200(0xc8, double:9.9E-322)
            java.lang.Object r6 = defpackage.cn1.I(r3, r5)
            if (r6 != r0) goto L29
            goto L3d
        L29:
            java.lang.Object r6 = r5.j
            skq r6 = (defpackage.skq) r6
            nkq r6 = r6.f
            java.lang.Object r1 = r5.k
            qkq r1 = (defpackage.qkq) r1
            ikq r1 = r1.a
            r5.i = r2
            java.lang.Object r5 = r6.a(r1, r5)
            if (r5 != r0) goto L3e
        L3d:
            return r0
        L3e:
            kotlin.Unit r5 = kotlin.Unit.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ibd.o(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x004f, code lost:
    
        if (defpackage.cn1.I(r4, r7) == r1) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object p(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = r7.k
            uhl r0 = (defpackage.uhl) r0
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r2 = r7.i
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L1f
            if (r2 == r4) goto L1b
            if (r2 != r3) goto L14
            defpackage.hzg.W(r8)
            goto L52
        L14:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r7)
            r7 = 0
            return r7
        L1b:
            defpackage.hzg.W(r8)
            goto L3a
        L1f:
            defpackage.hzg.W(r8)
            blq r8 = defpackage.blq.Grow
            r0.setValue(r8)
            java.lang.Object r8 = r0.getValue()
            blq r8 = (defpackage.blq) r8
            long r5 = r8.getTotalStateDurationMillis()
            r7.i = r4
            java.lang.Object r8 = defpackage.cn1.I(r5, r7)
            if (r8 != r1) goto L3a
            goto L51
        L3a:
            blq r8 = defpackage.blq.Shrink
            r0.setValue(r8)
            java.lang.Object r8 = r0.getValue()
            blq r8 = (defpackage.blq) r8
            long r4 = r8.getTotalStateDurationMillis()
            r7.i = r3
            java.lang.Object r8 = defpackage.cn1.I(r4, r7)
            if (r8 != r1) goto L52
        L51:
            return r1
        L52:
            java.lang.Object r7 = r7.j
            kotlin.jvm.functions.Function0 r7 = (kotlin.jvm.functions.Function0) r7
            r7.invoke()
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ibd.p(java.lang.Object):java.lang.Object");
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.k;
        switch (b) {
            case 0:
                return new ibd((gw7) this.j, (hbd) obj2, continuation, (byte) 0);
            case 1:
                ibd ibdVar = new ibd((xqi) obj2, continuation, (byte) 1);
                ibdVar.j = obj;
                return ibdVar;
            case 2:
                ibd ibdVar2 = new ibd((p9b) obj2, continuation, (byte) 2);
                ibdVar2.j = obj;
                return ibdVar2;
            case 3:
                return new ibd((k98) this.j, (sq20) obj2, continuation, (byte) 3);
            case 4:
                ibd ibdVar3 = new ibd((s7f) obj2, continuation, (byte) 4);
                ibdVar3.j = obj;
                return ibdVar3;
            case 5:
                return new ibd((h0p) this.j, (gpf) obj2, continuation, (byte) 5);
            case 6:
                ibd ibdVar4 = new ibd((wwi) obj2, continuation, (byte) 6);
                ibdVar4.j = obj;
                return ibdVar4;
            case 7:
                return new ibd((gyi) obj2, continuation, (byte) 7);
            case 8:
                return new ibd((LocationPromptFragment) this.j, (String) obj2, continuation, (byte) 8);
            case 9:
                return new ibd((xdj) this.j, (r4g) obj2, continuation, (byte) 9);
            case 10:
                return new ibd((gxj) this.j, (arj) obj2, continuation, (byte) 10);
            case 11:
                ibd ibdVar5 = new ibd((bcl) obj2, continuation, (byte) 11);
                ibdVar5.j = obj;
                return ibdVar5;
            case 12:
                return new ibd((a) obj2, continuation, (byte) 12);
            case 13:
                ibd ibdVar6 = new ibd((qum) obj2, continuation, HttpConstants.CR);
                ibdVar6.j = obj;
                return ibdVar6;
            case 14:
                ibd ibdVar7 = new ibd((aen) obj2, continuation, (byte) 14);
                ibdVar7.j = obj;
                return ibdVar7;
            case 15:
                return new ibd((emn) obj2, continuation, (byte) 15);
            case 16:
                ibd ibdVar8 = new ibd((jnn) obj2, continuation, (byte) 16);
                ibdVar8.j = obj;
                return ibdVar8;
            case 17:
                return new ibd((wpn) obj2, continuation, (byte) 17);
            case 18:
                return new ibd((htn) obj2, continuation, (byte) 18);
            case 19:
                return new ibd((v13) this.j, (myn) obj2, continuation, (byte) 19);
            case 20:
                return new ibd((geo) this.j, (pdo) obj2, continuation, (byte) 20);
            case 21:
                ibd ibdVar9 = new ibd((szs) obj2, continuation, (byte) 21);
                ibdVar9.j = obj;
                return ibdVar9;
            case 22:
                return new ibd((cyo) this.j, (p0p) obj2, continuation, (byte) 22);
            case 23:
                return new ibd((pp00) this.j, (h0p) obj2, continuation, (byte) 23);
            case 24:
                ibd ibdVar10 = new ibd((ParkDownloadContentWorker) obj2, continuation, (byte) 24);
                ibdVar10.j = obj;
                return ibdVar10;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ibd ibdVar11 = new ibd((b) obj2, continuation, (byte) 25);
                ibdVar11.j = obj;
                return ibdVar11;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new ibd((b) this.j, (Function1) obj2, continuation, (byte) 26);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new ibd((skq) this.j, (qkq) obj2, continuation, (byte) 27);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new ibd((Function0) this.j, (uhl) obj2, continuation, (byte) 28);
            default:
                return new ibd((Map) this.j, (hmq) obj2, continuation, (byte) 29);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((ibd) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((ibd) create((acr) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((ibd) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((ibd) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((ibd) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((ibd) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((ibd) create((lvw) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((ibd) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((ibd) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((ibd) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((ibd) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((ibd) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((ibd) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                return ((ibd) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 14:
                return ((ibd) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 15:
                return ((ibd) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 16:
                return ((ibd) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 17:
                return ((ibd) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 18:
                return ((ibd) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 19:
                return ((ibd) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 20:
                return ((ibd) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 21:
                return ((ibd) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 22:
                return ((ibd) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 23:
                return ((ibd) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 24:
                return ((ibd) create((g4x) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return ((ibd) create((nhp) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return ((ibd) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return ((ibd) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return ((ibd) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((ibd) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:444:0x0863  */
    /* JADX WARN: Code duplicated, block: B:447:0x086e  */
    /* JADX WARN: Code duplicated, block: B:513:0x09b1  */
    /* JADX WARN: Code duplicated, block: B:516:0x09c2  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v184 */
    /* JADX WARN: Type inference failed for: r2v185 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:217:0x0450 -> B:211:0x0431). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:285:0x05bd -> B:277:0x0586). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:448:0x0887 -> B:444:0x0863). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.x23
    public final java.lang.Object invokeSuspend(java.lang.Object r30) {
        /*
            Method dump skipped, instruction units count: 2906
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ibd.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ibd(Object obj, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = obj;
    }
}
