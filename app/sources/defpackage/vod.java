package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vod extends lwx implements y3e {
    public add h;
    public byte i;
    public /* synthetic */ add j;
    public /* synthetic */ Object k;
    public final /* synthetic */ cpd l;
    public final /* synthetic */ long m;
    public wq10 n;
    public ycd o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vod(Continuation continuation, cpd cpdVar, long j) {
        super(3, continuation);
        this.l = cpdVar;
        this.m = j;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        vod vodVar = new vod((Continuation) obj3, this.l, this.m);
        vodVar.j = (add) obj;
        vodVar.k = obj2;
        return vodVar.invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x00e0, code lost:
    
        if (r14 == r2) goto L30;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vod.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
