package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class gbx extends act implements Function2 {
    public ssq h;
    public int i;
    public byte j;
    public /* synthetic */ Object k;
    public final /* synthetic */ Function1 l;
    public final /* synthetic */ Function1 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gbx(Function1 function1, Function1 function2, Continuation continuation) {
        super(2, continuation);
        this.l = function1;
        this.m = function2;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        gbx gbxVar = new gbx(this.l, this.m, continuation);
        gbxVar.k = obj;
        return gbxVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((gbx) create((swx) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0071 A[Catch: all -> 0x001c, TryCatch #0 {all -> 0x001c, blocks: (B:7:0x0016, B:21:0x0052, B:23:0x005d, B:33:0x0093, B:35:0x00a0, B:36:0x00a8, B:38:0x00ae, B:41:0x00bc, B:43:0x00c2, B:46:0x00cc, B:47:0x00d0, B:49:0x00d6, B:18:0x0043, B:65:0x0126, B:66:0x012b, B:26:0x0067, B:27:0x006b, B:29:0x0071), top: B:69:0x0016 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0091 A[LOOP:2: B:27:0x006b->B:32:0x0091, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:80:0x008f A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x004f -> B:21:0x0052). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.x23
    public final java.lang.Object invokeSuspend(java.lang.Object r16) {
        /*
            Method dump skipped, instruction units count: 306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gbx.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
