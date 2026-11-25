package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class v1c extends lwx implements Function2 {
    public q3c h;
    public osc i;
    public ruc j;
    public wc5 k;
    public int l;
    public boolean m;
    public byte n;
    public /* synthetic */ Object o;
    public final /* synthetic */ q3c p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1c(q3c q3cVar, Continuation continuation) {
        super(2, continuation);
        this.p = q3cVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        v1c v1cVar = new v1c(this.p, continuation);
        v1cVar.o = obj;
        return v1cVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((v1c) create((q0c) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x007a  */
    /* JADX WARN: Code duplicated, block: B:63:0x016b  */
    /* JADX WARN: Code duplicated, block: B:67:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:72:0x01ef  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x008d, code lost:
    
        if (kotlin.Unit.a == r7) goto L66;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r25) {
        /*
            Method dump skipped, instruction units count: 513
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v1c.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
