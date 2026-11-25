package defpackage;

import io.ktor.server.routing.RoutingContext;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class l3i extends lwx implements Function2 {
    public byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ o3i j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l3i(o3i o3iVar, Continuation continuation) {
        super(2, continuation);
        this.j = o3iVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        l3i l3iVar = new l3i(this.j, continuation);
        l3iVar.i = obj;
        return l3iVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((l3i) create((RoutingContext) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0067, code lost:
    
        if (io.ktor.server.response.ApplicationResponseFunctionsJvmKt.respondFile$default(r9, r10, null, r15, 2, null) == r3) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00c6, code lost:
    
        if (io.ktor.server.response.ApplicationResponseFunctionsKt.respondText$default(r4, r0, null, null, null, r15, 14, null) == r3) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00ee, code lost:
    
        if (r0.respond(r1, r6, r15) == r3) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00f0, code lost:
    
        return r3;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r16) {
        /*
            Method dump skipped, instruction units count: 244
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l3i.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
