package defpackage;

import io.ktor.server.routing.RoutingContext;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class m3i extends lwx implements Function2 {
    public byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ o3i j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m3i(o3i o3iVar, Continuation continuation) {
        super(2, continuation);
        this.j = o3iVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        m3i m3iVar = new m3i(this.j, continuation);
        m3iVar.i = obj;
        return m3iVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((m3i) create((RoutingContext) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x0161, code lost:
    
        if (io.ktor.server.response.ApplicationResponseFunctionsKt.respondBytes$default(r0, r2, r1, null, null, r17, 12, null) == r8) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0188, code lost:
    
        if (r0.respond(r1, r4, r17) == r8) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x01d0, code lost:
    
        if (r0.respond(r1, r7, r17) == r8) goto L74;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instruction units count: 470
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m3i.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
