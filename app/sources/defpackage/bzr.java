package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bzr extends lwx implements Function2 {
    public Object h;
    public byte i;
    public /* synthetic */ Object j;
    public final /* synthetic */ fzr k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bzr(fzr fzrVar, Continuation continuation) {
        super(2, continuation);
        this.k = fzrVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        bzr bzrVar = new bzr(this.k, continuation);
        bzrVar.j = obj;
        return bzrVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((bzr) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:54:0x0107  */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x011f, code lost:
    
        if (defpackage.ln1.K0(r3, r4, r16) == r2) goto L56;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instruction units count: 293
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bzr.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
