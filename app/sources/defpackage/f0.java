package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class f0 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public byte j;
    public final /* synthetic */ Object k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public f0(gxj gxjVar, int i, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 2;
        this.k = gxjVar;
        this.j = i;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.k;
        switch (b) {
            case 0:
                return new f0(this.i, (m0) obj2, continuation, (byte) 0);
            case 1:
                return new f0((bl20) obj2, continuation, (byte) 1);
            case 2:
                return new f0((gxj) obj2, this.j, continuation);
            case 3:
                return new f0((bl20) obj2, continuation, (byte) 3);
            case 4:
                return new f0(this.i, (hb1) obj2, continuation, (byte) 4);
            case 5:
                return new f0(this.i, (nmx) obj2, continuation, (byte) 5);
            default:
                return new f0((pcz) obj2, this.i, continuation);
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
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
        }
        return ((f0) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:133:0x0267  */
    /* JADX WARN: Code duplicated, block: B:136:0x0272  */
    /* JADX WARN: Code duplicated, block: B:140:0x029f  */
    /* JADX WARN: Code duplicated, block: B:142:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:144:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ba  */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x0300, code lost:
    
        if (r3 == r2) goto L160;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0052, code lost:
    
        if (r0.w(r2, r22) == r1) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005b, code lost:
    
        if (r0.b(r22) == r1) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00b6, code lost:
    
        if (r0.I6((defpackage.j920) r3, r22) == r1) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0146, code lost:
    
        if (r0 == r9) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0163, code lost:
    
        if (r0 == r9) goto L70;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r23) {
        /*
            Method dump skipped, instruction units count: 998
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f0.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(pcz pczVar, boolean z, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 6;
        this.k = pczVar;
        this.i = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f0(bl20 bl20Var, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = bl20Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f0(boolean z, Object obj, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.i = z;
        this.k = obj;
    }
}
