package io.ktor.server.netty.cio;

import defpackage.ct10;
import defpackage.lwx;
import defpackage.pf8;
import defpackage.to6;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lto6;", "", "<anonymous>", "(Lto6;)V"}, k = 3, mv = {2, 1, 0})
@pf8(c = "io.ktor.server.netty.cio.RequestBodyHandler$job$1", f = "RequestBodyHandler.kt", l = {ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER, ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER, 47, 50, 58, 63, 76, 76, 76}, m = "invokeSuspend")
public final class RequestBodyHandler$job$1 extends lwx implements Function2<to6, Continuation<? super Unit>, Object> {
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ RequestBodyHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RequestBodyHandler$job$1(RequestBodyHandler requestBodyHandler, Continuation<? super RequestBodyHandler$job$1> continuation) {
        super(2, continuation);
        this.this$0 = requestBodyHandler;
    }

    @Override // defpackage.x23
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RequestBodyHandler$job$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(to6 to6Var, Continuation<? super Unit> continuation) {
        return ((RequestBodyHandler$job$1) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00af A[PHI: r1 r5 r9
  0x00af: PHI (r1v14 int) = (r1v16 int), (r1v18 int) binds: [B:38:0x00ab, B:30:0x0080] A[DONT_GENERATE, DONT_INLINE]
  0x00af: PHI (r5v16 io.ktor.utils.io.ByteWriteChannel) = (r5v17 io.ktor.utils.io.ByteWriteChannel), (r5v19 io.ktor.utils.io.ByteWriteChannel) binds: [B:38:0x00ab, B:30:0x0080] A[DONT_GENERATE, DONT_INLINE]
  0x00af: PHI (r9v17 java.lang.Object) = (r9v34 java.lang.Object), (r9v41 java.lang.Object) binds: [B:38:0x00ab, B:30:0x0080] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:46:0x00d3 A[Catch: all -> 0x002a, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x002a, blocks: (B:9:0x0025, B:78:0x0154, B:29:0x0072, B:32:0x0084, B:35:0x0094, B:38:0x00ab, B:46:0x00d3, B:50:0x00db, B:54:0x00f3, B:56:0x00f7, B:60:0x0109, B:61:0x0110, B:62:0x0115, B:63:0x0116, B:66:0x011c, B:69:0x0131, B:70:0x0138, B:71:0x013d, B:72:0x013e, B:75:0x0144, B:79:0x015a, B:14:0x0034, B:17:0x0040, B:20:0x004d, B:23:0x0059, B:26:0x0068), top: B:104:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0116 A[Catch: all -> 0x002a, TryCatch #1 {all -> 0x002a, blocks: (B:9:0x0025, B:78:0x0154, B:29:0x0072, B:32:0x0084, B:35:0x0094, B:38:0x00ab, B:46:0x00d3, B:50:0x00db, B:54:0x00f3, B:56:0x00f7, B:60:0x0109, B:61:0x0110, B:62:0x0115, B:63:0x0116, B:66:0x011c, B:69:0x0131, B:70:0x0138, B:71:0x013d, B:72:0x013e, B:75:0x0144, B:79:0x015a, B:14:0x0034, B:17:0x0040, B:20:0x004d, B:23:0x0059, B:26:0x0068), top: B:104:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x013e A[Catch: all -> 0x002a, TryCatch #1 {all -> 0x002a, blocks: (B:9:0x0025, B:78:0x0154, B:29:0x0072, B:32:0x0084, B:35:0x0094, B:38:0x00ab, B:46:0x00d3, B:50:0x00db, B:54:0x00f3, B:56:0x00f7, B:60:0x0109, B:61:0x0110, B:62:0x0115, B:63:0x0116, B:66:0x011c, B:69:0x0131, B:70:0x0138, B:71:0x013d, B:72:0x013e, B:75:0x0144, B:79:0x015a, B:14:0x0034, B:17:0x0040, B:20:0x004d, B:23:0x0059, B:26:0x0068), top: B:104:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x015a A[Catch: all -> 0x002a, TRY_LEAVE, TryCatch #1 {all -> 0x002a, blocks: (B:9:0x0025, B:78:0x0154, B:29:0x0072, B:32:0x0084, B:35:0x0094, B:38:0x00ab, B:46:0x00d3, B:50:0x00db, B:54:0x00f3, B:56:0x00f7, B:60:0x0109, B:61:0x0110, B:62:0x0115, B:63:0x0116, B:66:0x011c, B:69:0x0131, B:70:0x0138, B:71:0x013d, B:72:0x013e, B:75:0x0144, B:79:0x015a, B:14:0x0034, B:17:0x0040, B:20:0x004d, B:23:0x0059, B:26:0x0068), top: B:104:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x015e  */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x016a: IF  (r5 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:88:0x0172 (LINE:363), block:B:83:0x016a */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0186: IF  (r5 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:100:0x0199 (LINE:391), block:B:94:0x0186 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x0109 -> B:29:0x0072). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:74:0x0142 -> B:78:0x0154). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:76:0x0151 -> B:78:0x0154). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:80:0x015c -> B:29:0x0072). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:81:0x015e -> B:29:0x0072). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.x23
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            Method dump skipped, instruction units count: 448
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.server.netty.cio.RequestBodyHandler$job$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
