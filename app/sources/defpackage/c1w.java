package defpackage;

import android.graphics.Bitmap;
import java.time.ZonedDateTime;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class c1w extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public byte i;
    public Object j;
    public Object k;
    public Object l;
    public final /* synthetic */ Object m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public c1w(f000 f000Var, sb60 sb60Var, String str, Bitmap bitmap, int i, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 10;
        this.j = f000Var;
        this.k = sb60Var;
        this.m = str;
        this.l = bitmap;
        this.i = i;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.m;
        switch (b) {
            case 0:
                return new c1w(this.k, this.l, obj2, continuation, (byte) 0);
            case 1:
                c1w c1wVar = new c1w((add) this.l, (Function2) obj2, continuation, (byte) 1);
                c1wVar.j = obj;
                return c1wVar;
            case 2:
                return new c1w((b4x) this.j, (s0k) this.k, (ogk) this.l, (m22) obj2, continuation);
            case 3:
                c1w c1wVar2 = new c1w((xdy) obj2, continuation, (byte) 3);
                c1wVar2.j = obj;
                return c1wVar2;
            case 4:
                return new c1w((odz) obj2, continuation, (byte) 4);
            case 5:
                c1w c1wVar3 = new c1w((jfz) obj2, continuation, (byte) 5);
                c1wVar3.j = obj;
                return c1wVar3;
            case 6:
                c1w c1wVar4 = new c1w((qkz) this.l, (ZonedDateTime) obj2, continuation, (byte) 6);
                c1wVar4.k = obj;
                return c1wVar4;
            case 7:
                c1w c1wVar5 = new c1w(this.k, this.l, obj2, continuation, (byte) 7);
                c1wVar5.j = obj;
                return c1wVar5;
            case 8:
                c1w c1wVar6 = new c1w((no00) obj2, continuation, (byte) 8);
                c1wVar6.j = obj;
                return c1wVar6;
            case 9:
                return new c1w((List) this.l, (kp10) obj2, continuation, (byte) 9);
            default:
                return new c1w((f000) this.j, (sb60) this.k, (String) obj2, (Bitmap) this.l, this.i, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((c1w) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((c1w) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((c1w) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((c1w) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((c1w) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((c1w) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((c1w) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((c1w) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((c1w) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((c1w) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((c1w) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:216:0x04de  */
    /* JADX WARN: Code duplicated, block: B:219:0x04f4  */
    /* JADX WARN: Code duplicated, block: B:224:0x0511  */
    /* JADX WARN: Code duplicated, block: B:227:0x0519 A[Catch: CancellationException -> 0x0524, TryCatch #8 {CancellationException -> 0x0524, blocks: (B:209:0x04b5, B:225:0x0513, B:227:0x0519, B:230:0x051f), top: B:409:0x04b5 }] */
    /* JADX WARN: Code duplicated, block: B:228:0x051c  */
    /* JADX WARN: Code duplicated, block: B:230:0x051f A[Catch: CancellationException -> 0x0524, TRY_LEAVE, TryCatch #8 {CancellationException -> 0x0524, blocks: (B:209:0x04b5, B:225:0x0513, B:227:0x0519, B:230:0x051f), top: B:409:0x04b5 }] */
    /* JADX WARN: Code duplicated, block: B:258:0x05f0  */
    /* JADX WARN: Code duplicated, block: B:260:0x05f5  */
    /* JADX WARN: Code duplicated, block: B:263:0x0602  */
    /* JADX WARN: Code duplicated, block: B:265:0x0607  */
    /* JADX WARN: Code duplicated, block: B:269:0x062d  */
    /* JADX WARN: Code duplicated, block: B:272:0x0632  */
    /* JADX WARN: Code duplicated, block: B:275:0x0637  */
    /* JADX WARN: Code duplicated, block: B:298:0x06bb  */
    /* JADX WARN: Code duplicated, block: B:319:0x0708  */
    /* JADX WARN: Code duplicated, block: B:365:0x08af  */
    /* JADX WARN: Code duplicated, block: B:368:0x08bc  */
    /* JADX WARN: Code duplicated, block: B:371:0x08d2  */
    /* JADX WARN: Code duplicated, block: B:393:0x0937  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v16, types: [java.util.concurrent.CountDownLatch] */
    /* JADX WARN: Type inference failed for: r12v23, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r29v0, types: [c1w, kotlin.coroutines.Continuation, yk6] */
    /* JADX WARN: Type inference failed for: r29v1 */
    /* JADX WARN: Type inference failed for: r29v2, types: [java.util.concurrent.CountDownLatch] */
    /* JADX WARN: Type inference failed for: r29v3 */
    /* JADX WARN: Type inference failed for: r29v4 */
    /* JADX WARN: Type inference failed for: r29v5 */
    /* JADX WARN: Type inference failed for: r8v26, types: [y9a] */
    /* JADX WARN: Type inference failed for: r8v27, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v28, types: [java.util.ArrayList] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:102:0x029f -> B:103:0x02a1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:178:0x040f -> B:169:0x03dc). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:224:0x0511 -> B:225:0x0513). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:369:0x08ce -> B:358:0x086a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.x23
    public final java.lang.Object invokeSuspend(java.lang.Object r30) {
        /*
            Method dump skipped, instruction units count: 2416
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c1w.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1w(b4x b4xVar, s0k s0kVar, ogk ogkVar, m22 m22Var, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 2;
        this.j = b4xVar;
        this.k = s0kVar;
        this.l = ogkVar;
        this.m = m22Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c1w(Object obj, Object obj2, Object obj3, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = obj;
        this.l = obj2;
        this.m = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c1w(Object obj, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.l = obj;
        this.m = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c1w(Object obj, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.m = obj;
    }
}
