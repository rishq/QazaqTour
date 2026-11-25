package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class zub extends lwx implements Function2 {
    public add h;
    public byte i;
    public /* synthetic */ Object j;
    public final /* synthetic */ zoe k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zub(zoe zoeVar, Continuation continuation) {
        super(2, continuation);
        this.k = zoeVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        zub zubVar = new zub(this.k, continuation);
        zubVar.j = obj;
        return zubVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((zub) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x00e2, code lost:
    
        if (defpackage.uq50.B(r0, (defpackage.ycd) r14, r13) == r1) goto L15;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instruction units count: 232
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zub.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
