package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lip extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public byte i;
    public final /* synthetic */ nip j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lip(nip nipVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = nipVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        nip nipVar = this.j;
        switch (b) {
            case 0:
                return new lip(nipVar, continuation, (byte) 0);
            case 1:
                return new lip(nipVar, continuation, (byte) 1);
            default:
                return new lip(nipVar, continuation, (byte) 2);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        to6 to6Var = (to6) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((lip) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x003e, code lost:
    
        if (defpackage.uq50.r((defpackage.ycd) r9, r1, r8) == r0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0090, code lost:
    
        if (defpackage.uq50.r((defpackage.ycd) r9, r1, r8) == r0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00df, code lost:
    
        if (r9.send(r1, r8) == r0) goto L53;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            Method dump skipped, instruction units count: 238
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lip.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
