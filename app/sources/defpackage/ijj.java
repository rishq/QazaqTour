package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ijj extends act implements Function2 {
    public final /* synthetic */ byte h;
    public byte i;
    public /* synthetic */ Object j;
    public Object k;
    public final /* synthetic */ Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ijj(Object obj, Object obj2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = obj;
        this.l = obj2;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.l;
        switch (b) {
            case 0:
                ijj ijjVar = new ijj((aky) obj2, continuation);
                ijjVar.j = obj;
                return ijjVar;
            case 1:
                ijj ijjVar2 = new ijj((rgv) this.k, (ofv) obj2, continuation, (byte) 1);
                ijjVar2.j = obj;
                return ijjVar2;
            default:
                ijj ijjVar3 = new ijj((nsq) this.k, (els) obj2, continuation, (byte) 2);
                ijjVar3.j = obj;
                return ijjVar3;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        swx swxVar = (swx) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((ijj) create(swxVar, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x005b  */
    /* JADX WARN: Code duplicated, block: B:21:0x006b  */
    /* JADX WARN: Code duplicated, block: B:22:0x0071  */
    /* JADX WARN: Code duplicated, block: B:26:0x0087  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ca A[LOOP:1: B:16:0x0059->B:40:0x00ca, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:91:0x00cd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x0067 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x0099 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00a6 -> B:34:0x00aa). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:77:0x018c -> B:79:0x0190). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.x23
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instruction units count: 452
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ijj.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ijj(aky akyVar, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 0;
        this.l = akyVar;
    }
}
