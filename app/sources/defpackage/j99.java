package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class j99 extends act implements Function2 {
    public final /* synthetic */ byte h;
    public byte i;
    public /* synthetic */ Object j;
    public final /* synthetic */ b4e k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ b4e n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j99(b4e b4eVar, Object obj, Object obj2, b4e b4eVar2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = b4eVar;
        this.l = obj;
        this.m = obj2;
        this.n = b4eVar2;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        b4e b4eVar = this.n;
        Object obj2 = this.m;
        Object obj3 = this.l;
        b4e b4eVar2 = this.k;
        switch (b) {
            case 0:
                j99 j99Var = new j99((y3e) b4eVar2, (to6) obj3, (z3r) obj2, (vf) b4eVar, continuation, (byte) 0);
                j99Var.j = obj;
                return j99Var;
            default:
                j99 j99Var2 = new j99((Function1) b4eVar2, (Function0) obj3, (Function0) obj2, (Function2) b4eVar, continuation, (byte) 1);
                j99Var2.j = obj;
                return j99Var2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        swx swxVar = (swx) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
        }
        return ((j99) create(swxVar, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0070 A[Catch: CancellationException -> 0x002f, TryCatch #0 {CancellationException -> 0x002f, blocks: (B:10:0x0028, B:33:0x0091, B:35:0x0099, B:37:0x00a8, B:39:0x00b4, B:40:0x00b7, B:41:0x00ba, B:42:0x00c0, B:16:0x003b, B:28:0x006c, B:30:0x0070, B:19:0x0045, B:25:0x005d, B:22:0x0052), top: B:71:0x001c }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0164  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x008d, code lost:
    
        if (r0 == r1) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x011f, code lost:
    
        if (r0 == r11) goto L63;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instruction units count: 370
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j99.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
