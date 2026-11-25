package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class c15 extends lwx implements Function2 {
    public Object[] h;
    public ch4 i;
    public byte[] j;
    public int k;
    public int l;
    public int m;
    public byte n;
    public /* synthetic */ Object o;
    public final /* synthetic */ ycd[] p;
    public final /* synthetic */ Function0 q;
    public final /* synthetic */ y3e r;
    public final /* synthetic */ add s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c15(add addVar, y3e y3eVar, Continuation continuation, Function0 function0, ycd[] ycdVarArr) {
        super(2, continuation);
        this.p = ycdVarArr;
        this.q = function0;
        this.r = y3eVar;
        this.s = addVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        c15 c15Var = new c15(this.s, this.r, continuation, this.q, this.p);
        c15Var.o = obj;
        return c15Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((c15) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0050  */
    /* JADX WARN: Code duplicated, block: B:25:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:28:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:30:0x00d0 A[LOOP:0: B:30:0x00d0->B:38:0x00f1, LOOP_START, PHI: r4 r14
  0x00d0: PHI (r4v4 int) = (r4v3 int), (r4v5 int) binds: [B:27:0x00cb, B:38:0x00f1] A[DONT_GENERATE, DONT_INLINE]
  0x00d0: PHI (r14v6 kotlin.collections.IndexedValue) = (r14v5 kotlin.collections.IndexedValue), (r14v10 kotlin.collections.IndexedValue) binds: [B:27:0x00cb, B:38:0x00f1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:32:0x00da  */
    /* JADX WARN: Code duplicated, block: B:35:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:40:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:42:0x0103  */
    /* JADX WARN: Code duplicated, block: B:46:0x011c  */
    /* JADX WARN: Code duplicated, block: B:50:0x013a  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f3 A[EDGE_INSN: B:52:0x00f3->B:39:0x00f3 BREAK  A[LOOP:0: B:30:0x00d0->B:38:0x00f1], SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x0135 -> B:8:0x002e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x013a -> B:45:0x011a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.x23
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instruction units count: 318
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c15.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
