package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class keu extends lwx implements Function2 {
    public byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ leu j;
    public final /* synthetic */ boolean k;
    public final /* synthetic */ nnx l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public keu(leu leuVar, boolean z, nnx nnxVar, Continuation continuation) {
        super(2, continuation);
        this.j = leuVar;
        this.k = z;
        this.l = nnxVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        keu keuVar = new keu(this.j, this.k, this.l, continuation);
        keuVar.i = obj;
        return keuVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((keu) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:70:0x01cc  */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0196, code lost:
    
        if (r0 == r2) goto L64;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
        /*
            Method dump skipped, instruction units count: 470
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.keu.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
