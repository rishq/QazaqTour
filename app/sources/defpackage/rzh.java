package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class rzh extends act implements Function2 {
    public final /* synthetic */ byte h;
    public byte i;
    public /* synthetic */ Object j;
    public Object k;
    public Object l;
    public final /* synthetic */ Object m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rzh(pl1 pl1Var, ubl ublVar, aky akyVar, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 1;
        this.k = pl1Var;
        this.l = ublVar;
        this.m = akyVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.m;
        switch (b) {
            case 0:
                rzh rzhVar = new rzh((h0p) obj2, continuation, (byte) 0);
                rzhVar.j = obj;
                return rzhVar;
            case 1:
                rzh rzhVar2 = new rzh((pl1) this.k, (ubl) this.l, (aky) obj2, continuation);
                rzhVar2.j = obj;
                return rzhVar2;
            default:
                rzh rzhVar3 = new rzh((bgx) obj2, continuation, (byte) 2);
                rzhVar3.j = obj;
                return rzhVar3;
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
        return ((rzh) create(swxVar, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:222:0x03db  */
    /* JADX WARN: Code duplicated, block: B:225:0x03e8 A[LOOP:9: B:221:0x03d9->B:225:0x03e8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:273:0x03eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:274:0x03b9 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:137:0x023b -> B:139:0x023f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:218:0x03c9 -> B:220:0x03cd). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x00ce -> B:40:0x00d2). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.x23
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instruction units count: 1046
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rzh.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rzh(Object obj, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.m = obj;
    }
}
