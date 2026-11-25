package defpackage;

import ch.qos.logback.classic.Level;
import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;
import com.mapbox.maps.InteractionContext;
import com.mapbox.maps.interactions.FeaturesetFeature;
import io.netty.handler.codec.http.HttpConstants;
import java.io.File;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class a01 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public Object j;
    public Object k;
    public Object l;
    public /* synthetic */ Object m;
    public final /* synthetic */ Object n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a01(khc khcVar, obk obkVar, FeaturesetFeature featuresetFeature, Function2 function2, InteractionContext interactionContext, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 23;
        this.j = khcVar;
        this.k = obkVar;
        this.l = featuresetFeature;
        this.n = function2;
        this.m = interactionContext;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x003e  */
    /* JADX WARN: Code duplicated, block: B:13:0x004a  */
    /* JADX WARN: Code duplicated, block: B:15:0x006a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:17:0x0072  */
    /* JADX WARN: Code duplicated, block: B:19:0x0075  */
    /* JADX WARN: Code duplicated, block: B:20:0x0079  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0068 -> B:16:0x006b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0072 -> B:18:0x0073). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:11:0x003e
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private final java.lang.Object b(java.lang.Object r14) {
        /*
            r13 = this;
            vo6 r0 = defpackage.vo6.COROUTINE_SUSPENDED
            boolean r1 = r13.i
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L22
            if (r1 != r2) goto L1c
            java.lang.Object r1 = r13.l
            java.util.Iterator r1 = (java.util.Iterator) r1
            java.lang.Object r4 = r13.k
            java.util.Collection r4 = (java.util.Collection) r4
            java.util.Collection r4 = (java.util.Collection) r4
            java.lang.Object r5 = r13.j
            sum r5 = (defpackage.sum) r5
            defpackage.hzg.W(r14)
            goto L6b
        L1c:
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r13)
            return r3
        L22:
            defpackage.hzg.W(r14)
            java.lang.Object r14 = r13.m
            java.util.ArrayList r14 = (java.util.ArrayList) r14
            java.lang.Object r1 = r13.n
            sum r1 = (defpackage.sum) r1
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r14 = r14.iterator()
            r5 = r1
            r1 = r14
        L38:
            boolean r14 = r1.hasNext()
            if (r14 == 0) goto L79
            java.lang.Object r14 = r1.next()
            kotlin.Pair r14 = (kotlin.Pair) r14
            java.lang.Object r14 = r14.c
            v30 r14 = (defpackage.v30) r14
            if (r14 == 0) goto L72
            long r7 = r14.a
            ti00 r14 = r5.e
            yh00 r6 = new yh00
            oxe r9 = defpackage.oxe.NearbyTrailsOverlayMapController
            r11 = 0
            r12 = 28
            r10 = 0
            r6.<init>(r7, r9, r10, r11, r12)
            r13.j = r5
            r7 = r4
            java.util.Collection r7 = (java.util.Collection) r7
            r13.k = r7
            r13.l = r1
            r13.i = r2
            java.lang.Object r14 = r14.b(r6, r13)
            if (r14 != r0) goto L6b
            return r0
        L6b:
            xkz r14 = (defpackage.xkz) r14
            t60 r14 = defpackage.aij.O(r14)
            goto L73
        L72:
            r14 = r3
        L73:
            if (r14 == 0) goto L38
            r4.add(r14)
            goto L38
        L79:
            java.util.List r4 = (java.util.List) r4
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a01.b(java.lang.Object):java.lang.Object");
    }

    private final Object e(Object obj) {
        m2b m2bVarA;
        Object objC;
        m2b m2bVar;
        m2b m2bVar2;
        g8o g8oVar = (g8o) this.n;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.i;
        byte b = 2;
        if (!z) {
            hzg.W(obj);
            x1b x1bVar = new x1b(g8oVar.a);
            HashMap map = new HashMap();
            map.put(tiq.c.a, 144179200);
            ln1.F(!false);
            qo8.a("bufferForPlaybackMs", 0, 0, "0");
            qo8.a("bufferForPlaybackAfterRebufferMs", 0, 0, "0");
            qo8.a("minBufferMs", 0, 0, "bufferForPlaybackMs");
            qo8.a("minBufferMs", 0, 0, "bufferForPlaybackAfterRebufferMs");
            qo8.a("maxBufferMs", Level.TRACE_INT, 0, "minBufferMs");
            ln1.F(!false);
            qo8 qo8Var = new qo8(new m13(), 0, 0, Level.TRACE_INT, Level.TRACE_INT, 0, 0, 0, 0, false, map);
            ln1.F(!x1bVar.m);
            x1bVar.e = new mp8(qo8Var, b);
            m2bVarA = x1bVar.a();
            String str = (String) this.m;
            this.j = m2bVarA;
            this.k = m2bVarA;
            this.l = m2bVarA;
            this.i = true;
            objC = g8oVar.c(str, this);
            if (objC == vo6Var) {
                return vo6Var;
            }
            m2bVar = m2bVarA;
            m2bVar2 = m2bVar;
        } else {
            if (!z) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            m2bVar = (m2b) this.l;
            m2bVar2 = (m2b) this.k;
            m2b m2bVar3 = (m2b) this.j;
            hzg.W(obj);
            m2bVarA = m2bVar3;
            objC = obj;
        }
        m2bVar.X();
        List listSingletonList = Collections.singletonList((d53) objC);
        m2bVar.X();
        m2bVar.K(listSingletonList);
        m2bVar2.N(2);
        rxa rxaVar = new rxa();
        cl8 cl8Var = m2bVar2.s;
        cl8Var.getClass();
        cl8Var.g.a(rxaVar);
        return m2bVarA;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.n;
        switch (b) {
            case 0:
                return new a01((b01) this.k, continuation, (b01) this.l, (String) this.m, (Function2) obj2);
            case 1:
                a01 a01Var = new a01(this.k, this.l, this.m, obj2, continuation, (byte) 1);
                a01Var.j = obj;
                return a01Var;
            case 2:
                return new a01(this.k, this.l, this.m, obj2, continuation, (byte) 2);
            case 3:
                return new a01(this.m, obj2, continuation, (byte) 3);
            case 4:
                return new a01((un8) this.j, (k7i) this.k, (ycd) this.l, continuation, this.m, obj2, (byte) 4);
            case 5:
                return new a01((un8) this.j, (k7i) this.k, (ycd) this.l, continuation, this.m, obj2, (byte) 5);
            case 6:
                return new a01((un8) this.j, (k7i) this.k, (ycd) this.l, continuation, this.m, obj2, (byte) 6);
            case 7:
                return new a01((un8) this.j, (k7i) this.k, (ycd) this.l, continuation, this.m, obj2, (byte) 7);
            case 8:
                return new a01(this.j, this.k, this.l, this.m, obj2, continuation, (byte) 8);
            case 9:
                return new a01(this.j, this.k, this.l, this.m, obj2, continuation, (byte) 9);
            case 10:
                return new a01(this.m, obj2, continuation, (byte) 10);
            case 11:
                a01 a01Var2 = new a01((w07) obj2, continuation, (byte) 11);
                a01Var2.m = (n3l) obj;
                return a01Var2;
            case 12:
                a01 a01Var3 = new a01((w07) obj2, continuation, (byte) 12);
                a01Var3.m = obj;
                return a01Var3;
            case 13:
                a01 a01Var4 = new a01((els) this.l, (ymx) this.m, (UpsellTrigger) obj2, continuation);
                a01Var4.k = obj;
                return a01Var4;
            case 14:
                return new a01((un8) this.j, (k7i) this.k, (ycd) this.l, continuation, this.m, obj2, (byte) 14);
            case 15:
                return new a01((un8) this.j, (k7i) this.k, (ycd) this.l, continuation, this.m, obj2, (byte) 15);
            case 16:
                a01 a01Var5 = new a01(this.k, this.l, this.m, obj2, continuation, (byte) 16);
                a01Var5.j = obj;
                return a01Var5;
            case 17:
                return new a01(this.j, this.k, this.l, this.m, obj2, continuation, (byte) 17);
            case 18:
                return new a01(this.j, this.k, this.l, this.m, obj2, continuation, (byte) 18);
            case 19:
                a01 a01Var6 = new a01(this.k, this.l, this.m, obj2, continuation, (byte) 19);
                a01Var6.j = obj;
                return a01Var6;
            case 20:
                return new a01(this.k, this.l, this.m, obj2, continuation, (byte) 20);
            case 21:
                return new a01((un8) this.j, (k7i) this.k, (ycd) this.l, continuation, this.m, obj2, (byte) 21);
            case 22:
                a01 a01Var7 = new a01(this.m, obj2, continuation, (byte) 22);
                a01Var7.l = obj;
                return a01Var7;
            case 23:
                return new a01((khc) this.j, (obk) this.k, (FeaturesetFeature) this.l, (Function2) obj2, (InteractionContext) this.m, continuation);
            case 24:
                a01 a01Var8 = new a01(this.k, this.l, this.m, obj2, continuation, (byte) 24);
                a01Var8.j = obj;
                return a01Var8;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                a01 a01Var9 = new a01((xil) this.k, (String) this.m, (File) this.l, (String) obj2, continuation);
                a01Var9.j = obj;
                return a01Var9;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new a01(this.m, obj2, continuation, (byte) 26);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new a01((ycd) this.j, continuation, (xme) this.k, (pw9) this.l, (w7i) this.m, (l8i) obj2);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new a01((g8o) obj2, (String) this.m, continuation);
            default:
                return new a01((un8) this.j, (k7i) this.k, (ycd) this.l, continuation, this.m, obj2, (byte) 29);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((a01) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((a01) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((a01) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((a01) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((a01) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((a01) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((a01) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((a01) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((a01) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((a01) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((a01) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((a01) create((n3l) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((a01) create((quq) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                return ((a01) create((Map) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 14:
                return ((a01) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 15:
                return ((a01) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 16:
                return ((a01) create((ybr) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 17:
                return ((a01) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 18:
                return ((a01) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 19:
                return ((a01) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 20:
                return ((a01) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 21:
                return ((a01) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 22:
                return ((a01) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 23:
                return ((a01) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 24:
                return ((a01) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return ((a01) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return ((a01) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return ((a01) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return ((a01) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((a01) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:356:0x08fc  */
    /* JADX WARN: Code duplicated, block: B:359:0x0906  */
    /* JADX WARN: Code duplicated, block: B:362:0x0929  */
    /* JADX WARN: Code duplicated, block: B:364:0x0931  */
    /* JADX WARN: Code duplicated, block: B:366:0x093b  */
    /* JADX WARN: Code duplicated, block: B:367:0x093d  */
    /* JADX WARN: Code duplicated, block: B:368:0x093f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:370:0x0942  */
    /* JADX WARN: Code duplicated, block: B:371:0x0946  */
    /* JADX WARN: Code duplicated, block: B:372:0x094a  */
    /* JADX WARN: Code duplicated, block: B:373:0x094e  */
    /* JADX WARN: Code duplicated, block: B:375:0x0954  */
    /* JADX WARN: Code duplicated, block: B:376:0x0959  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:215:0x058d -> B:217:0x0591). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:228:0x05de -> B:230:0x05e2). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:355:0x08fa -> B:357:0x08fe). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.x23
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
        /*
            Method dump skipped, instruction units count: 2634
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a01.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a01(w07 w07Var, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.n = w07Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a01(un8 un8Var, k7i k7iVar, ycd ycdVar, Continuation continuation, Object obj, Object obj2, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = un8Var;
        this.k = k7iVar;
        this.l = ycdVar;
        this.m = obj;
        this.n = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a01(b01 b01Var, Continuation continuation, b01 b01Var2, String str, Function2 function2) {
        super(2, continuation);
        this.h = (byte) 0;
        this.k = b01Var;
        this.l = b01Var2;
        this.m = str;
        this.n = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a01(ycd ycdVar, Continuation continuation, xme xmeVar, pw9 pw9Var, w7i w7iVar, l8i l8iVar) {
        super(2, continuation);
        this.h = (byte) 27;
        this.j = ycdVar;
        this.k = xmeVar;
        this.l = pw9Var;
        this.m = w7iVar;
        this.n = l8iVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a01(xil xilVar, String str, File file, String str2, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 25;
        this.k = xilVar;
        this.m = str;
        this.l = file;
        this.n = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a01(g8o g8oVar, String str, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 28;
        this.n = g8oVar;
        this.m = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a01(els elsVar, ymx ymxVar, UpsellTrigger upsellTrigger, Continuation continuation) {
        super(2, continuation);
        this.h = HttpConstants.CR;
        this.l = elsVar;
        this.m = ymxVar;
        this.n = upsellTrigger;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a01(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = obj;
        this.k = obj2;
        this.l = obj3;
        this.m = obj4;
        this.n = obj5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a01(Object obj, Object obj2, Object obj3, Object obj4, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = obj;
        this.l = obj2;
        this.m = obj3;
        this.n = obj4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a01(Object obj, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.m = obj;
        this.n = obj2;
    }
}
