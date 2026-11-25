package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vl4 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public long i;
    public byte j;
    public long k;
    public Object l;
    public Object m;
    public final /* synthetic */ Object n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vl4(p320 p320Var, long j, long j2, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 4;
        this.n = p320Var;
        this.i = j;
        this.k = j2;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.n;
        switch (b) {
            case 0:
                vl4 vl4Var = new vl4(obj2, this.k, continuation, (byte) 0);
                vl4Var.m = obj;
                return vl4Var;
            case 1:
                return new vl4(obj2, this.k, continuation, (byte) 1);
            case 2:
                return new vl4(obj2, this.k, continuation, (byte) 2);
            case 3:
                return new vl4((x9y) obj2, continuation);
            default:
                vl4 vl4Var2 = new vl4((p320) obj2, this.i, this.k, continuation);
                vl4Var2.m = obj;
                return vl4Var2;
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
        }
        return ((vl4) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00e8 A[PHI: r2 r6
  0x00e8: PHI (r2v15 java.util.Iterator) = (r2v13 java.util.Iterator), (r2v14 java.util.Iterator), (r2v16 java.util.Iterator) binds: [B:40:0x00d9, B:48:0x0112, B:53:0x013e] A[DONT_GENERATE, DONT_INLINE]
  0x00e8: PHI (r6v10 x9y) = (r6v8 x9y), (r6v9 x9y), (r6v11 x9y) binds: [B:40:0x00d9, B:48:0x0112, B:53:0x013e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:43:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:46:0x010b  */
    /* JADX WARN: Code duplicated, block: B:49:0x0114  */
    /* JADX WARN: Code duplicated, block: B:52:0x013d  */
    /* JADX WARN: Code duplicated, block: B:74:0x0197  */
    /* JADX WARN: Code duplicated, block: B:75:0x019a  */
    /* JADX WARN: Code duplicated, block: B:78:0x01a3  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x0112 -> B:41:0x00e8). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x013d -> B:53:0x013e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.x23
    public final java.lang.Object invokeSuspend(java.lang.Object r32) {
        /*
            Method dump skipped, instruction units count: 860
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vl4.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vl4(x9y x9yVar, Continuation continuation) {
        super(2, continuation);
        this.h = (byte) 3;
        this.n = x9yVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vl4(Object obj, long j, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.n = obj;
        this.k = j;
    }
}
