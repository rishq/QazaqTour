package defpackage;

import com.qazaqtour.cmty.saving.ui.SaveToListItem;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wc1 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public byte i;
    public long j;
    public Object k;
    public final /* synthetic */ Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wc1(long j, Object obj, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = j;
        this.k = obj;
        this.l = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x003d, code lost:
    
        if (r1.d(r3, r7, r6) == r2) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0046, code lost:
    
        if (r1.e(r6) == r2) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0048, code lost:
    
        return r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object b(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = r6.k
            n500 r0 = (defpackage.n500) r0
            cwz r1 = r0.e
            vo6 r2 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r3 = r6.i
            r4 = 2
            r5 = 1
            if (r3 == 0) goto L1e
            if (r3 == r5) goto L1a
            if (r3 != r4) goto L13
            goto L1a
        L13:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r6)
            r6 = 0
            return r6
        L1a:
            defpackage.hzg.W(r7)
            goto L49
        L1e:
            defpackage.hzg.W(r7)
            g1s r7 = r0.P
            c6x r7 = r7.b
            java.lang.Object r7 = r7.getValue()
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L40
            long r3 = r6.j
            java.lang.Object r7 = r6.l
            dyz r7 = (defpackage.dyz) r7
            r6.i = r5
            java.lang.Object r6 = r1.d(r3, r7, r6)
            if (r6 != r2) goto L49
            goto L48
        L40:
            r6.i = r4
            java.lang.Object r6 = r1.e(r6)
            if (r6 != r2) goto L49
        L48:
            return r2
        L49:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wc1.b(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x007f, code lost:
    
        if (r0.emit(r11, r10) == r7) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object e(java.lang.Object r11) throws java.lang.Exception {
        /*
            r10 = this;
            java.lang.Object r0 = r10.l
            r2 = r0
            mxt r2 = (defpackage.mxt) r2
            java.lang.Object r0 = r10.k
            add r0 = (defpackage.add) r0
            vo6 r7 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r1 = r10.i
            r8 = 2
            r9 = 1
            r5 = 0
            if (r1 == 0) goto L25
            if (r1 == r9) goto L21
            if (r1 != r8) goto L1a
            defpackage.hzg.W(r11)
            goto L82
        L1a:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r10)
            r10 = 0
            return r10
        L21:
            defpackage.hzg.W(r11)
            goto L48
        L25:
            defpackage.hzg.W(r11)
            java.lang.Object r11 = r2.c
            s0o r11 = (defpackage.s0o) r11
            boolean r11 = r11.isConnected()
            if (r11 == 0) goto L9b
            uds r1 = new uds
            long r3 = r10.j
            r6 = 10
            r1.<init>(r2, r3, r5, r6)
            r10.k = r0
            r10.i = r9
            r2 = 5000(0x1388, double:2.4703E-320)
            java.lang.Object r11 = defpackage.isi.Y(r2, r1, r10)
            if (r11 != r7) goto L48
            goto L81
        L48:
            lbt r11 = (defpackage.lbt) r11
            java.lang.Object r1 = r11.b
            kbt r11 = r11.a
            java.util.List r1 = (java.util.List) r1
            boolean r2 = r11.b()
            if (r2 == 0) goto L85
            r2 = r1
            java.util.Collection r2 = (java.util.Collection) r2
            if (r2 == 0) goto L85
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L62
            goto L85
        L62:
            oyi r11 = new oyi
            gun r2 = new gun
            r3 = 0
            java.lang.Object r1 = r1.get(r3)
            kq00 r1 = (defpackage.kq00) r1
            java.lang.String r1 = r1.getTranslatedText()
            r2.<init>(r1)
            r11.<init>(r2)
            r10.k = r5
            r10.i = r8
            java.lang.Object r10 = r0.emit(r11, r10)
            if (r10 != r7) goto L82
        L81:
            return r7
        L82:
            kotlin.Unit r10 = kotlin.Unit.a
            return r10
        L85:
            boolean r10 = r11.b()
            if (r10 == 0) goto L93
            java.lang.Exception r10 = new java.lang.Exception
            java.lang.String r11 = "error retrieving safety translation"
            r10.<init>(r11)
            throw r10
        L93:
            java.lang.Exception r10 = new java.lang.Exception
            java.lang.String r11 = r11.d
            r10.<init>(r11)
            throw r10
        L9b:
            com.qazaqtour.infra.network.offline.NoConnectionException r10 = new com.qazaqtour.infra.network.offline.NoConnectionException
            r10.<init>()
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wc1.e(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x007f, code lost:
    
        if (r0.emit(r11, r10) == r7) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object f(java.lang.Object r11) throws java.lang.Exception {
        /*
            r10 = this;
            java.lang.Object r0 = r10.l
            r2 = r0
            hys r2 = (defpackage.hys) r2
            java.lang.Object r0 = r10.k
            add r0 = (defpackage.add) r0
            vo6 r7 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r1 = r10.i
            r8 = 2
            r9 = 1
            r5 = 0
            if (r1 == 0) goto L25
            if (r1 == r9) goto L21
            if (r1 != r8) goto L1a
            defpackage.hzg.W(r11)
            goto L82
        L1a:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r10)
            r10 = 0
            return r10
        L21:
            defpackage.hzg.W(r11)
            goto L48
        L25:
            defpackage.hzg.W(r11)
            java.lang.Object r11 = r2.d
            s0o r11 = (defpackage.s0o) r11
            boolean r11 = r11.isConnected()
            if (r11 == 0) goto L9b
            uds r1 = new uds
            long r3 = r10.j
            r6 = 11
            r1.<init>(r2, r3, r5, r6)
            r10.k = r0
            r10.i = r9
            r2 = 5000(0x1388, double:2.4703E-320)
            java.lang.Object r11 = defpackage.isi.Y(r2, r1, r10)
            if (r11 != r7) goto L48
            goto L81
        L48:
            lbt r11 = (defpackage.lbt) r11
            java.lang.Object r1 = r11.b
            kbt r11 = r11.a
            java.util.List r1 = (java.util.List) r1
            boolean r2 = r11.b()
            if (r2 == 0) goto L85
            r2 = r1
            java.util.Collection r2 = (java.util.Collection) r2
            if (r2 == 0) goto L85
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L62
            goto L85
        L62:
            oyi r11 = new oyi
            hq00 r2 = new hq00
            r3 = 0
            java.lang.Object r1 = r1.get(r3)
            kq00 r1 = (defpackage.kq00) r1
            java.lang.String r1 = r1.getTranslatedText()
            r2.<init>(r1)
            r11.<init>(r2)
            r10.k = r5
            r10.i = r8
            java.lang.Object r10 = r0.emit(r11, r10)
            if (r10 != r7) goto L82
        L81:
            return r7
        L82:
            kotlin.Unit r10 = kotlin.Unit.a
            return r10
        L85:
            boolean r10 = r11.b()
            if (r10 == 0) goto L93
            java.lang.Exception r10 = new java.lang.Exception
            java.lang.String r11 = "error retrieving comment translation"
            r10.<init>(r11)
            throw r10
        L93:
            java.lang.Exception r10 = new java.lang.Exception
            java.lang.String r11 = r11.d
            r10.<init>(r11)
            throw r10
        L9b:
            com.qazaqtour.infra.network.offline.NoConnectionException r10 = new com.qazaqtour.infra.network.offline.NoConnectionException
            r10.<init>()
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wc1.f(java.lang.Object):java.lang.Object");
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.l;
        switch (b) {
            case 0:
                return new wc1(this.j, this.k, obj2, continuation, (byte) 0);
            case 1:
                return new wc1((ao6) obj2, this.j, continuation, (byte) 1);
            case 2:
                return new wc1((uy6) obj2, continuation, (byte) 2);
            case 3:
                return new wc1(this.k, obj2, this.j, continuation, (byte) 3);
            case 4:
                return new wc1(this.k, this.j, obj2, continuation, (byte) 4);
            case 5:
                wc1 wc1Var = new wc1((ov9) obj2, this.j, continuation, (byte) 5);
                wc1Var.k = obj;
                return wc1Var;
            case 6:
                return new wc1(this.j, this.k, obj2, continuation, (byte) 6);
            case 7:
                wc1 wc1Var2 = new wc1((p9b) obj2, this.j, continuation, (byte) 7);
                wc1Var2.k = obj;
                return wc1Var2;
            case 8:
                return new wc1((skd) obj2, this.j, continuation, (byte) 8);
            case 9:
                wc1 wc1Var3 = new wc1((vl40) obj2, this.j, continuation, (byte) 9);
                wc1Var3.k = obj;
                return wc1Var3;
            case 10:
                return new wc1((zt9) obj2, this.j, continuation, (byte) 10);
            case 11:
                wc1 wc1Var4 = new wc1((hmq) obj2, this.j, continuation, (byte) 11);
                wc1Var4.k = obj;
                return wc1Var4;
            case 12:
                return new wc1(this.k, obj2, this.j, continuation, (byte) 12);
            case 13:
                return new wc1((g1t) this.k, (SaveToListItem) obj2, this.j, continuation, HttpConstants.CR);
            case 14:
                wc1 wc1Var5 = new wc1((gtt) obj2, this.j, continuation, (byte) 14);
                wc1Var5.k = obj;
                return wc1Var5;
            case 15:
                return new wc1((d7x) obj2, continuation, (byte) 15);
            case 16:
                return new wc1((b9y) obj2, this.j, continuation, (byte) 16);
            case 17:
                return new wc1((n500) obj2, continuation, (byte) 17);
            case 18:
                return new wc1(this.k, this.j, obj2, continuation, (byte) 18);
            case 19:
                wc1 wc1Var6 = new wc1((mxt) obj2, this.j, continuation, (byte) 19);
                wc1Var6.k = obj;
                return wc1Var6;
            case 20:
                wc1 wc1Var7 = new wc1((hys) obj2, this.j, continuation, (byte) 20);
                wc1Var7.k = obj;
                return wc1Var7;
            default:
                return new wc1((m230) obj2, this.j, continuation, (byte) 21);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((wc1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((wc1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((wc1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((wc1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((wc1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((wc1) create((acr) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((wc1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((wc1) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((wc1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((wc1) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((wc1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((wc1) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((wc1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                return ((wc1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 14:
                return ((wc1) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 15:
                return ((wc1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 16:
                return ((wc1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 17:
                return ((wc1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 18:
                return ((wc1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 19:
                return ((wc1) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 20:
                return ((wc1) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((wc1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:276:0x057f  */
    /* JADX WARN: Code duplicated, block: B:279:0x05b0  */
    /* JADX WARN: Code duplicated, block: B:382:0x078d  */
    /* JADX WARN: Code duplicated, block: B:440:0x0917  */
    /* JADX WARN: Code duplicated, block: B:442:0x091b  */
    /* JADX WARN: Code duplicated, block: B:445:0x092e  */
    /* JADX WARN: Code duplicated, block: B:447:0x0932  */
    /* JADX WARN: Code duplicated, block: B:451:0x0956  */
    /* JADX WARN: Code duplicated, block: B:453:0x095a  */
    /* JADX WARN: Code duplicated, block: B:489:0x0a1a A[Catch: Exception -> 0x0a22, TryCatch #1 {Exception -> 0x0a22, blocks: (B:476:0x09e6, B:478:0x09ea, B:479:0x09fb, B:481:0x0a01, B:484:0x0a0f, B:487:0x0a16, B:489:0x0a1a, B:495:0x0a24), top: B:527:0x09e6 }] */
    /* JADX WARN: Code duplicated, block: B:491:0x0a1e  */
    /* JADX WARN: Code duplicated, block: B:518:0x0aad  */
    /* JADX WARN: Code duplicated, block: B:521:0x0ab7  */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0275, code lost:
    
        if (r0.b(true, r33) == r12) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x0305, code lost:
    
        if (r3.C6(r1, (defpackage.oxz) r4, true) == r0) goto L137;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x035b, code lost:
    
        if (r1.emit(r2, r33) == r4) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0052, code lost:
    
        if (r6 == r4) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x036b, code lost:
    
        if (r1.emit(r2, r33) == r4) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x03e2, code lost:
    
        if (r0 == r6) goto L182;
     */
    /* JADX WARN: Code restructure failed: missing block: B:217:0x047e, code lost:
    
        if (((defpackage.l91) r2).i(r3, r4) == r1) goto L218;
     */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x04c6, code lost:
    
        if (r0.emit((defpackage.tlq) r2, r33) == r1) goto L234;
     */
    /* JADX WARN: Code restructure failed: missing block: B:277:0x05ad, code lost:
    
        if (defpackage.uq50.B(r0, r2, r33) == r1) goto L281;
     */
    /* JADX WARN: Code restructure failed: missing block: B:280:0x05ba, code lost:
    
        if (r0.emit(defpackage.mwk.a, r33) == r1) goto L281;
     */
    /* JADX WARN: Code restructure failed: missing block: B:323:0x0690, code lost:
    
        if (r0.emit((java.lang.Boolean) r2, r33) == r1) goto L324;
     */
    /* JADX WARN: Code restructure failed: missing block: B:339:0x06cd, code lost:
    
        if (((defpackage.m4w) ((defpackage.ijc) r33.k).b).emit((defpackage.jld) r3, r33) == r0) goto L340;
     */
    /* JADX WARN: Code restructure failed: missing block: B:357:0x071c, code lost:
    
        if (r4.send(r0, r33) == r6) goto L358;
     */
    /* JADX WARN: Code restructure failed: missing block: B:383:0x07a3, code lost:
    
        if (defpackage.p45.m(r0, r33) == r6) goto L384;
     */
    /* JADX WARN: Code restructure failed: missing block: B:410:0x0812, code lost:
    
        if (defpackage.cn1.I(250, r33) == r4) goto L411;
     */
    /* JADX WARN: Code restructure failed: missing block: B:443:0x092a, code lost:
    
        if (r0.send(defpackage.my6.a, r33) == r1) goto L444;
     */
    /* JADX WARN: Code restructure failed: missing block: B:522:0x0ac3, code lost:
    
        if (defpackage.cn1.I(800, r33) == r0) goto L523;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0153, code lost:
    
        if (r0 == r1) goto L70;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r34) {
        /*
            Method dump skipped, instruction units count: 2808
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wc1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wc1(bl20 bl20Var, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.l = bl20Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wc1(Object obj, long j, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = obj;
        this.j = j;
        this.l = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wc1(Object obj, long j, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.l = obj;
        this.j = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wc1(Object obj, Object obj2, long j, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = obj;
        this.l = obj2;
        this.j = j;
    }
}
