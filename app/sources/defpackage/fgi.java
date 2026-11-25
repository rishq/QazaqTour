package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class fgi extends lwx implements Function2 {
    public /* synthetic */ Object h;
    public final /* synthetic */ igi i;
    public final /* synthetic */ long j;
    public final /* synthetic */ int k;
    public final /* synthetic */ qzi l;
    public final /* synthetic */ String m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fgi(igi igiVar, long j, int i, qzi qziVar, String str, Continuation continuation) {
        super(2, continuation);
        this.i = igiVar;
        this.j = j;
        this.k = i;
        this.l = qziVar;
        this.m = str;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        fgi fgiVar = new fgi(this.i, this.j, this.k, this.l, this.m, continuation);
        fgiVar.h = obj;
        return fgiVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((fgi) create((egi) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x00fb, code lost:
    
        if ((r0 instanceof defpackage.cgi) != false) goto L15;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instruction units count: 260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fgi.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
