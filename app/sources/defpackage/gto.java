package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class gto extends lwx implements y3e {
    public byte h;
    public /* synthetic */ add i;
    public /* synthetic */ Object j;
    public final /* synthetic */ sto k;
    public final /* synthetic */ h1j l;
    public oil m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gto(Continuation continuation, sto stoVar, h1j h1jVar) {
        super(3, continuation);
        this.k = stoVar;
        this.l = h1jVar;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        gto gtoVar = new gto((Continuation) obj3, this.k, this.l);
        gtoVar.i = (add) obj;
        gtoVar.j = obj2;
        return gtoVar.invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00c0, code lost:
    
        if (defpackage.uq50.B(r9, r0, r11) == r1) goto L34;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            Method dump skipped, instruction units count: 202
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gto.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
