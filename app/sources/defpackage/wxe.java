package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wxe extends lwx implements Function2 {
    public byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ p9b j;
    public final /* synthetic */ long k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wxe(p9b p9bVar, long j, Continuation continuation) {
        super(2, continuation);
        this.j = p9bVar;
        this.k = j;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        wxe wxeVar = new wxe(this.j, this.k, continuation);
        wxeVar.i = obj;
        return wxeVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((wxe) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005c A[Catch: Exception -> 0x0027, TryCatch #0 {Exception -> 0x0027, blocks: (B:11:0x0022, B:14:0x002a, B:23:0x0054, B:25:0x005c, B:26:0x0067, B:28:0x006d, B:30:0x0075, B:32:0x007b, B:35:0x0088, B:37:0x008e, B:36:0x008c, B:20:0x0041), top: B:45:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:28:0x006d A[Catch: Exception -> 0x0027, TryCatch #0 {Exception -> 0x0027, blocks: (B:11:0x0022, B:14:0x002a, B:23:0x0054, B:25:0x005c, B:26:0x0067, B:28:0x006d, B:30:0x0075, B:32:0x007b, B:35:0x0088, B:37:0x008e, B:36:0x008c, B:20:0x0041), top: B:45:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0085  */
    /* JADX WARN: Code duplicated, block: B:36:0x008c A[Catch: Exception -> 0x0027, TryCatch #0 {Exception -> 0x0027, blocks: (B:11:0x0022, B:14:0x002a, B:23:0x0054, B:25:0x005c, B:26:0x0067, B:28:0x006d, B:30:0x0075, B:32:0x007b, B:35:0x0088, B:37:0x008e, B:36:0x008c, B:20:0x0041), top: B:45:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:46:0x0088 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x0067 A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00a0, code lost:
    
        if (r0.emit(r11, r10) == r1) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00b0, code lost:
    
        if (r0.emit(r2, r10) == r1) goto L42;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [y9a] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.ArrayList] */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r0 = r10.i
            add r0 = (defpackage.add) r0
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            byte r2 = r10.h
            r3 = 4
            r4 = 3
            r5 = 2
            r6 = 1
            r7 = 0
            if (r2 == 0) goto L32
            if (r2 == r6) goto L2e
            if (r2 == r5) goto L2a
            if (r2 == r4) goto L22
            if (r2 != r3) goto L1c
            defpackage.hzg.W(r11)
            goto Lb3
        L1c:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r10)
            return r7
        L22:
            defpackage.hzg.W(r11)     // Catch: java.lang.Exception -> L27
            goto Lb3
        L27:
            r11 = move-exception
            goto La3
        L2a:
            defpackage.hzg.W(r11)     // Catch: java.lang.Exception -> L27
            goto L54
        L2e:
            defpackage.hzg.W(r11)
            goto L41
        L32:
            defpackage.hzg.W(r11)
            r10.i = r0
            r10.h = r6
            java.lang.Object r11 = r0.emit(r7, r10)
            if (r11 != r1) goto L41
            goto Lb2
        L41:
            p9b r11 = r10.j     // Catch: java.lang.Exception -> L27
            java.lang.Object r11 = r11.d     // Catch: java.lang.Exception -> L27
            com.alltrails.alltrails.apiclient.IAllTrailsService r11 = (com.alltrails.alltrails.apiclient.IAllTrailsService) r11     // Catch: java.lang.Exception -> L27
            long r8 = r10.k     // Catch: java.lang.Exception -> L27
            r10.i = r0     // Catch: java.lang.Exception -> L27
            r10.h = r5     // Catch: java.lang.Exception -> L27
            java.lang.Object r11 = r11.elevationProfile(r8, r10)     // Catch: java.lang.Exception -> L27
            if (r11 != r1) goto L54
            goto Lb2
        L54:
            y2a r11 = (defpackage.y2a) r11     // Catch: java.lang.Exception -> L27
            java.util.List r11 = r11.getSmoothedElevations()     // Catch: java.lang.Exception -> L27
            if (r11 == 0) goto L8c
            java.lang.Iterable r11 = (java.lang.Iterable) r11     // Catch: java.lang.Exception -> L27
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Exception -> L27
            r2.<init>()     // Catch: java.lang.Exception -> L27
            java.util.Iterator r11 = r11.iterator()     // Catch: java.lang.Exception -> L27
        L67:
            boolean r5 = r11.hasNext()     // Catch: java.lang.Exception -> L27
            if (r5 == 0) goto L8e
            java.lang.Object r5 = r11.next()     // Catch: java.lang.Exception -> L27
            y2a$a r5 = (y2a.a) r5     // Catch: java.lang.Exception -> L27
            if (r5 == 0) goto L85
            java.lang.Double r5 = r5.getElevationInMeters()     // Catch: java.lang.Exception -> L27
            if (r5 == 0) goto L85
            double r5 = r5.doubleValue()     // Catch: java.lang.Exception -> L27
            n3l r8 = new n3l     // Catch: java.lang.Exception -> L27
            r8.<init>(r5)     // Catch: java.lang.Exception -> L27
            goto L86
        L85:
            r8 = r7
        L86:
            if (r8 == 0) goto L67
            r2.add(r8)     // Catch: java.lang.Exception -> L27
            goto L67
        L8c:
            y9a r2 = defpackage.y9a.b     // Catch: java.lang.Exception -> L27
        L8e:
            oyi r11 = new oyi     // Catch: java.lang.Exception -> L27
            x2a r5 = new x2a     // Catch: java.lang.Exception -> L27
            r5.<init>(r2)     // Catch: java.lang.Exception -> L27
            r11.<init>(r5)     // Catch: java.lang.Exception -> L27
            r10.i = r0     // Catch: java.lang.Exception -> L27
            r10.h = r4     // Catch: java.lang.Exception -> L27
            java.lang.Object r10 = r0.emit(r11, r10)     // Catch: java.lang.Exception -> L27
            if (r10 != r1) goto Lb3
            goto Lb2
        La3:
            lyi r2 = new lyi
            r2.<init>(r11)
            r10.i = r7
            r10.h = r3
            java.lang.Object r10 = r0.emit(r2, r10)
            if (r10 != r1) goto Lb3
        Lb2:
            return r1
        Lb3:
            kotlin.Unit r10 = kotlin.Unit.a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wxe.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
