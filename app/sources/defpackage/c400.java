package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class c400 extends lwx implements y3e {
    public add h;
    public byte i;
    public /* synthetic */ add j;
    public /* synthetic */ Object[] k;
    public final /* synthetic */ n500 l;
    public final /* synthetic */ long m;
    public final /* synthetic */ t60 n;
    public oxz o;
    public hel p;
    public i1r q;
    public w700 r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c400(Continuation continuation, n500 n500Var, long j, t60 t60Var) {
        super(3, continuation);
        this.l = n500Var;
        this.m = j;
        this.n = t60Var;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        c400 c400Var = new c400((Continuation) obj3, this.l, this.m, this.n);
        c400Var.j = (add) obj;
        c400Var.k = (Object[]) obj2;
        return c400Var.invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x010c  */
    /* JADX WARN: Code duplicated, block: B:31:0x012a  */
    /* JADX WARN: Code duplicated, block: B:34:0x0134  */
    /* JADX WARN: Code duplicated, block: B:37:0x014a A[LOOP:0: B:32:0x012e->B:37:0x014a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:43:0x0158  */
    /* JADX WARN: Code duplicated, block: B:48:0x0168  */
    /* JADX WARN: Code duplicated, block: B:56:0x0183  */
    /* JADX WARN: Code duplicated, block: B:59:0x0189  */
    /* JADX WARN: Code duplicated, block: B:61:0x018e  */
    /* JADX WARN: Code duplicated, block: B:68:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:73:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:76:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:77:0x01be  */
    /* JADX WARN: Code duplicated, block: B:83:0x0127 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x0148 A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x01e6, code lost:
    
        if (r1.emit(r19, r30) == r3) goto L80;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r31) {
        /*
            Method dump skipped, instruction units count: 492
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c400.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
