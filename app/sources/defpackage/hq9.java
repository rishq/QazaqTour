package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class hq9 extends act implements Function2 {
    public msq h;
    public int i;
    public byte j;
    public /* synthetic */ Object k;
    public final /* synthetic */ zks l;
    public final /* synthetic */ els m;
    public final /* synthetic */ els n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hq9(zks zksVar, els elsVar, els elsVar2, Continuation continuation) {
        super(2, continuation);
        this.l = zksVar;
        this.m = elsVar;
        this.n = elsVar2;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        hq9 hq9Var = new hq9(this.l, this.m, this.n, continuation);
        hq9Var.k = obj;
        return hq9Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((hq9) create((swx) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x005a  */
    /* JADX WARN: Code duplicated, block: B:20:0x0067 A[LOOP:2: B:16:0x0058->B:20:0x0067, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:73:0x006a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x006b A[EDGE_INSN: B:74:0x006b->B:22:0x006b BREAK  A[LOOP:2: B:16:0x0058->B:20:0x0067], SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00b3 -> B:38:0x00b6). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.x23
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instruction units count: 320
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hq9.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
