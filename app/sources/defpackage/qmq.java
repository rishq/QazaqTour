package defpackage;

import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class qmq extends lwx implements Function2 {
    public final /* synthetic */ byte h = 0;
    public boolean i;
    public Object j;
    public Map k;
    public Map l;
    public boolean m;
    public boolean n;
    public Object o;
    public final /* synthetic */ Object p;
    public Object q;
    public final /* synthetic */ Object r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qmq(Map map, Map map2, stt sttVar, ntt nttVar, boolean z, wf9 wf9Var, boolean z2, Map map3, Continuation continuation) {
        super(2, continuation);
        this.k = map;
        this.l = map2;
        this.o = sttVar;
        this.p = nttVar;
        this.m = z;
        this.q = wf9Var;
        this.n = z2;
        this.r = map3;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.r;
        Object obj3 = this.p;
        switch (b) {
            case 0:
                return new qmq((List) obj2, (rmq) obj3, continuation);
            default:
                qmq qmqVar = new qmq(this.k, this.l, (stt) this.o, (ntt) obj3, this.m, (wf9) this.q, this.n, (Map) obj2, continuation);
                qmqVar.j = obj;
                return qmqVar;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((qmq) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((qmq) create((wzs) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:37:0x0116  */
    /* JADX WARN: Code duplicated, block: B:38:0x0118  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x0118 -> B:39:0x0119). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.x23
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instruction units count: 296
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qmq.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qmq(List list, rmq rmqVar, Continuation continuation) {
        super(2, continuation);
        this.r = list;
        this.p = rmqVar;
    }
}
