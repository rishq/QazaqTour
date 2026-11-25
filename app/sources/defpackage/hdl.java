package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class hdl extends lwx implements Function2 {
    public final /* synthetic */ byte h = 0;
    public byte i;
    public /* synthetic */ Object j;
    public final /* synthetic */ ftg k;
    public final /* synthetic */ co4 l;
    public gel m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hdl(ftg ftgVar, co4 co4Var, gel gelVar, Continuation continuation) {
        super(2, continuation);
        this.k = ftgVar;
        this.l = co4Var;
        this.m = gelVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        co4 co4Var = this.l;
        ftg ftgVar = this.k;
        switch (b) {
            case 0:
                hdl hdlVar = new hdl(co4Var, ftgVar, continuation);
                hdlVar.j = obj;
                return hdlVar;
            default:
                hdl hdlVar2 = new hdl(ftgVar, co4Var, this.m, continuation);
                hdlVar2.j = obj;
                return hdlVar2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        add addVar = (add) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
        }
        return ((hdl) create(addVar, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x009e, code lost:
    
        if (r1.emit(r2, r18) == r8) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0109, code lost:
    
        if (defpackage.uq50.B(r8, r1, r18) == r9) goto L47;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instruction units count: 278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hdl.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hdl(co4 co4Var, ftg ftgVar, Continuation continuation) {
        super(2, continuation);
        this.l = co4Var;
        this.k = ftgVar;
    }
}
