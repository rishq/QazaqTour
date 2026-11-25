package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class pm7 extends lwx implements Function1 {
    public int h;
    public byte i;
    public final /* synthetic */ ua7 j;
    public final /* synthetic */ yq7 k;
    public final /* synthetic */ z67 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pm7(ua7 ua7Var, yq7 yq7Var, z67 z67Var, Continuation continuation) {
        super(1, continuation);
        this.j = ua7Var;
        this.k = yq7Var;
        this.l = z67Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        return new pm7(this.j, this.k, this.l, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((pm7) create((Continuation) obj)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:64:0x0182 A[Catch: Exception -> 0x008e, TryCatch #0 {Exception -> 0x008e, blocks: (B:62:0x017b, B:64:0x0182, B:68:0x0193, B:67:0x0190, B:59:0x016e, B:25:0x0065, B:26:0x0071, B:28:0x0077, B:30:0x007f, B:32:0x0087, B:36:0x0093, B:37:0x00d0, B:38:0x00d1, B:39:0x00d4, B:40:0x00d5, B:41:0x00e6, B:43:0x00ec, B:44:0x00fa, B:48:0x0111, B:49:0x0113, B:51:0x0133, B:52:0x014c, B:54:0x0152, B:55:0x0160, B:31:0x0083), top: B:86:0x0065, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x018f  */
    /* JADX WARN: Code duplicated, block: B:67:0x0190 A[Catch: Exception -> 0x008e, TryCatch #0 {Exception -> 0x008e, blocks: (B:62:0x017b, B:64:0x0182, B:68:0x0193, B:67:0x0190, B:59:0x016e, B:25:0x0065, B:26:0x0071, B:28:0x0077, B:30:0x007f, B:32:0x0087, B:36:0x0093, B:37:0x00d0, B:38:0x00d1, B:39:0x00d4, B:40:0x00d5, B:41:0x00e6, B:43:0x00ec, B:44:0x00fa, B:48:0x0111, B:49:0x0113, B:51:0x0133, B:52:0x014c, B:54:0x0152, B:55:0x0160, B:31:0x0083), top: B:86:0x0065, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0196 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:81:0x01cc  */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01ce, code lost:
    
        if (r0 == r5) goto L83;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r27) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 468
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pm7.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
