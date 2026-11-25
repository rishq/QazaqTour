package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class yrt extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public byte i;
    public /* synthetic */ Object j;
    public final /* synthetic */ ast k;
    public final /* synthetic */ long l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yrt(ast astVar, long j, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = astVar;
        this.l = j;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                yrt yrtVar = new yrt(this.k, this.l, continuation, (byte) 0);
                yrtVar.j = obj;
                return yrtVar;
            case 1:
                yrt yrtVar2 = new yrt(this.k, this.l, continuation, (byte) 1);
                yrtVar2.j = obj;
                return yrtVar2;
            default:
                yrt yrtVar3 = new yrt(this.k, this.l, continuation, (byte) 2);
                yrtVar3.j = obj;
                return yrtVar3;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        add addVar = (add) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((yrt) create(addVar, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0065, code lost:
    
        if (r0.emit(r2, r11) == r9) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00c3, code lost:
    
        if (r0.emit(r2, r11) == r9) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0104, code lost:
    
        if (r0.emit(r12, r11) == r1) goto L56;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            Method dump skipped, instruction units count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yrt.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
