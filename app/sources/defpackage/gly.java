package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class gly extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public byte i;
    public final /* synthetic */ lly j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gly(lly llyVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = llyVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        lly llyVar = this.j;
        switch (b) {
            case 0:
                gly glyVar = new gly(llyVar, continuation, (byte) 0);
                long j = ((z1o) obj).a;
                return glyVar;
            default:
                return new gly(llyVar, continuation, (byte) 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                long j = ((z1o) obj).a;
                return new gly(this.j, (Continuation) obj2, (byte) 0).invokeSuspend(Unit.a);
            default:
                return ((gly) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:69:0x0140  */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x02b0, code lost:
    
        if (r0 == r1) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x0374, code lost:
    
        if (r0 == r1) goto L175;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r46) {
        /*
            Method dump skipped, instruction units count: 898
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gly.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
