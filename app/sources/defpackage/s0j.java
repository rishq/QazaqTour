package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class s0j extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public add i;
    public byte j;
    public /* synthetic */ Object k;
    public final /* synthetic */ m45 l;
    public final /* synthetic */ long m;
    public final /* synthetic */ long n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s0j(m45 m45Var, long j, long j2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.l = m45Var;
        this.m = j;
        this.n = j2;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                s0j s0jVar = new s0j(this.l, this.m, this.n, continuation, (byte) 0);
                s0jVar.k = obj;
                return s0jVar;
            case 1:
                s0j s0jVar2 = new s0j(this.l, this.m, this.n, continuation, (byte) 1);
                s0jVar2.k = obj;
                return s0jVar2;
            default:
                s0j s0jVar3 = new s0j(this.l, this.m, this.n, continuation, (byte) 2);
                s0jVar3.k = obj;
                return s0jVar3;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        add addVar = (add) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((s0j) create(addVar, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0054, code lost:
    
        if (r0.emit(r14, r12) == r6) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a2, code lost:
    
        if (r13.emit(r14, r13) == r0) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0100, code lost:
    
        if (r13.emit(r1, r13) == r0) goto L49;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instruction units count: 272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s0j.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
