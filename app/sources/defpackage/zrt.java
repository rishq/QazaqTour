package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zrt extends lwx implements Function2 {
    public hvp h;
    public byte i;
    public /* synthetic */ Object j;
    public final /* synthetic */ fet k;
    public final /* synthetic */ ast l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zrt(fet fetVar, ast astVar, Continuation continuation) {
        super(2, continuation);
        this.k = fetVar;
        this.l = astVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        zrt zrtVar = new zrt(this.k, this.l, continuation);
        zrtVar.j = obj;
        return zrtVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((zrt) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x00b0, code lost:
    
        if (r2 == r6) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00ed, code lost:
    
        if (r2 == r6) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x013f, code lost:
    
        if (r5.emit(r4, r28) == r6) goto L44;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r29) {
        /*
            Method dump skipped, instruction units count: 370
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zrt.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
