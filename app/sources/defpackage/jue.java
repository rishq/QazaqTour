package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class jue extends lwx implements Function2 {
    public final /* synthetic */ byte h = 1;
    public long i;
    public long j;
    public byte k;
    public Object l;
    public Object m;
    public Object n;
    public /* synthetic */ Object o;
    public final /* synthetic */ Object p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jue(jrn jrnVar, yon yonVar, String str, Continuation continuation) {
        super(2, continuation);
        this.n = jrnVar;
        this.o = yonVar;
        this.p = str;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.p;
        switch (b) {
            case 0:
                jue jueVar = new jue((siv) obj2, (skd) this.n, this.j, continuation);
                jueVar.o = obj;
                return jueVar;
            case 1:
                return new jue((jrn) this.n, (yon) this.o, (String) obj2, continuation);
            default:
                jue jueVar2 = new jue((k3l) obj2, this.j, continuation);
                jueVar2.o = obj;
                return jueVar2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        to6 to6Var = (to6) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((jue) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0296  */
    /* JADX WARN: Code duplicated, block: B:108:0x029b  */
    /* JADX WARN: Code duplicated, block: B:110:0x029f  */
    /* JADX WARN: Code duplicated, block: B:111:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:113:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:115:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:25:0x00a8 A[Catch: all -> 0x0039, TryCatch #1 {all -> 0x0039, blocks: (B:9:0x0032, B:35:0x00ef, B:23:0x00a2, B:25:0x00a8, B:29:0x00d2, B:30:0x00dc, B:31:0x00e1, B:32:0x00e2, B:38:0x00f7, B:39:0x010f, B:41:0x0115, B:42:0x0128, B:37:0x00f3, B:15:0x0047, B:22:0x0085, B:18:0x0056), top: B:122:0x001c }] */
    /* JADX WARN: Code duplicated, block: B:27:0x00ce A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:32:0x00e2 A[Catch: all -> 0x0039, TryCatch #1 {all -> 0x0039, blocks: (B:9:0x0032, B:35:0x00ef, B:23:0x00a2, B:25:0x00a8, B:29:0x00d2, B:30:0x00dc, B:31:0x00e1, B:32:0x00e2, B:38:0x00f7, B:39:0x010f, B:41:0x0115, B:42:0x0128, B:37:0x00f3, B:15:0x0047, B:22:0x0085, B:18:0x0056), top: B:122:0x001c }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00f3 A[Catch: all -> 0x0039, TryCatch #1 {all -> 0x0039, blocks: (B:9:0x0032, B:35:0x00ef, B:23:0x00a2, B:25:0x00a8, B:29:0x00d2, B:30:0x00dc, B:31:0x00e1, B:32:0x00e2, B:38:0x00f7, B:39:0x010f, B:41:0x0115, B:42:0x0128, B:37:0x00f3, B:15:0x0047, B:22:0x0085, B:18:0x0056), top: B:122:0x001c }] */
    /* JADX WARN: Code duplicated, block: B:72:0x01f5 A[PHI: r5
  0x01f5: PHI (r5v3 jue) = (r5v0 jue), (r5v0 jue), (r5v2 jue), (r5v0 jue) binds: [B:60:0x019d, B:61:0x019f, B:70:0x01f2, B:57:0x0174] A[DONT_GENERATE, DONT_INLINE]] */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.x23
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instruction units count: 774
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jue.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jue(k3l k3lVar, long j, Continuation continuation) {
        super(2, continuation);
        this.p = k3lVar;
        this.j = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jue(siv sivVar, skd skdVar, long j, Continuation continuation) {
        super(2, continuation);
        this.p = sivVar;
        this.n = skdVar;
        this.j = j;
    }
}
