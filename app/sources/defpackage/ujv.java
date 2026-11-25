package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ujv extends lwx implements Function2 {
    public byte h;
    public final /* synthetic */ vjv i;
    public final /* synthetic */ r30 j;
    public final /* synthetic */ v30 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ujv(vjv vjvVar, r30 r30Var, v30 v30Var, Continuation continuation) {
        super(2, continuation);
        this.i = vjvVar;
        this.j = r30Var;
        this.k = v30Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new ujv(this.i, this.j, this.k, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ujv) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x004b, code lost:
    
        if (r11.emit(defpackage.rjv.a, r10) == r2) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x009c, code lost:
    
        if (r11 == r2) goto L36;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            Method dump skipped, instruction units count: 281
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ujv.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
