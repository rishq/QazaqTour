package io.ktor.client.plugins.internal;

import defpackage.lwx;
import defpackage.pf8;
import io.ktor.utils.io.WriterScope;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/utils/io/WriterScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@pf8(c = "io.ktor.client.plugins.internal.ByteChannelReplay$CopyFromSourceTask$receiveBody$1", f = "ByteChannelReplay.kt", l = {58, 59, 63, 64}, m = "invokeSuspend")
public final class ByteChannelReplay$CopyFromSourceTask$receiveBody$1 extends lwx implements Function2<WriterScope, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ ByteChannelReplay this$0;
    final /* synthetic */ ByteChannelReplay.CopyFromSourceTask this$1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ByteChannelReplay$CopyFromSourceTask$receiveBody$1(ByteChannelReplay byteChannelReplay, ByteChannelReplay.CopyFromSourceTask copyFromSourceTask, Continuation<? super ByteChannelReplay$CopyFromSourceTask$receiveBody$1> continuation) {
        super(2, continuation);
        this.this$0 = byteChannelReplay;
        this.this$1 = copyFromSourceTask;
    }

    @Override // defpackage.x23
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ByteChannelReplay$CopyFromSourceTask$receiveBody$1 byteChannelReplay$CopyFromSourceTask$receiveBody$1 = new ByteChannelReplay$CopyFromSourceTask$receiveBody$1(this.this$0, this.this$1, continuation);
        byteChannelReplay$CopyFromSourceTask$receiveBody$1.L$0 = obj;
        return byteChannelReplay$CopyFromSourceTask$receiveBody$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(WriterScope writerScope, Continuation<? super Unit> continuation) {
        return ((ByteChannelReplay$CopyFromSourceTask$receiveBody$1) create(writerScope, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x004a A[PHI: r1 r7 r11
  0x004a: PHI (r1v2 io.ktor.utils.io.WriterScope) = (r1v5 io.ktor.utils.io.WriterScope), (r1v16 io.ktor.utils.io.WriterScope) binds: [B:34:0x00b0, B:19:0x0047] A[DONT_GENERATE, DONT_INLINE]
  0x004a: PHI (r7v2 zgw) = (r7v3 zgw), (r7v10 zgw) binds: [B:34:0x00b0, B:19:0x0047] A[DONT_GENERATE, DONT_INLINE]
  0x004a: PHI (r11v4 java.lang.Object) = (r11v11 java.lang.Object), (r11v0 java.lang.Object) binds: [B:34:0x00b0, B:19:0x0047] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:28:0x0074 A[Catch: all -> 0x0024, TRY_ENTER, TryCatch #0 {all -> 0x0024, blocks: (B:9:0x001f, B:45:0x00ea, B:25:0x0066, B:28:0x0074, B:30:0x007e, B:33:0x0094, B:36:0x00b3, B:37:0x00b6, B:39:0x00c0, B:42:0x00d7, B:46:0x00f0, B:48:0x00fa, B:51:0x0110, B:16:0x0039, B:19:0x0047, B:22:0x0055), top: B:55:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x007e A[Catch: all -> 0x0024, TryCatch #0 {all -> 0x0024, blocks: (B:9:0x001f, B:45:0x00ea, B:25:0x0066, B:28:0x0074, B:30:0x007e, B:33:0x0094, B:36:0x00b3, B:37:0x00b6, B:39:0x00c0, B:42:0x00d7, B:46:0x00f0, B:48:0x00fa, B:51:0x0110, B:16:0x0039, B:19:0x0047, B:22:0x0055), top: B:55:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0093  */
    /* JADX WARN: Code duplicated, block: B:33:0x0094 A[Catch: all -> 0x0024, PHI: r1 r7
  0x0094: PHI (r1v5 io.ktor.utils.io.WriterScope) = (r1v6 io.ktor.utils.io.WriterScope), (r1v6 io.ktor.utils.io.WriterScope), (r1v13 io.ktor.utils.io.WriterScope) binds: [B:29:0x007c, B:31:0x0091, B:22:0x0055] A[DONT_GENERATE, DONT_INLINE]
  0x0094: PHI (r7v3 zgw) = (r7v4 zgw), (r7v4 zgw), (r7v8 zgw) binds: [B:29:0x007c, B:31:0x0091, B:22:0x0055] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0024, blocks: (B:9:0x001f, B:45:0x00ea, B:25:0x0066, B:28:0x0074, B:30:0x007e, B:33:0x0094, B:36:0x00b3, B:37:0x00b6, B:39:0x00c0, B:42:0x00d7, B:46:0x00f0, B:48:0x00fa, B:51:0x0110, B:16:0x0039, B:19:0x0047, B:22:0x0055), top: B:55:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c0 A[Catch: all -> 0x0024, Exception -> 0x00ea, TryCatch #0 {all -> 0x0024, blocks: (B:9:0x001f, B:45:0x00ea, B:25:0x0066, B:28:0x0074, B:30:0x007e, B:33:0x0094, B:36:0x00b3, B:37:0x00b6, B:39:0x00c0, B:42:0x00d7, B:46:0x00f0, B:48:0x00fa, B:51:0x0110, B:16:0x0039, B:19:0x0047, B:22:0x0055), top: B:55:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d7 A[Catch: all -> 0x0024, Exception -> 0x00ea, PHI: r1 r7 r8
  0x00d7: PHI (r1v1 ??) = (r1v21 ??), (r1v22 ??) binds: [B:40:0x00d4, B:16:0x0039] A[DONT_GENERATE, DONT_INLINE]
  0x00d7: PHI (r7v1 zgw) = (r7v2 zgw), (r7v12 zgw) binds: [B:40:0x00d4, B:16:0x0039] A[DONT_GENERATE, DONT_INLINE]
  0x00d7: PHI (r8v0 io.ktor.utils.io.WriterScope) = (r8v1 io.ktor.utils.io.WriterScope), (r8v9 io.ktor.utils.io.WriterScope) binds: [B:40:0x00d4, B:16:0x0039] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #0 {all -> 0x0024, blocks: (B:9:0x001f, B:45:0x00ea, B:25:0x0066, B:28:0x0074, B:30:0x007e, B:33:0x0094, B:36:0x00b3, B:37:0x00b6, B:39:0x00c0, B:42:0x00d7, B:46:0x00f0, B:48:0x00fa, B:51:0x0110, B:16:0x0039, B:19:0x0047, B:22:0x0055), top: B:55:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00ea A[Catch: all -> 0x0024, PHI: r1 r7 r8
  0x00ea: PHI (r1v7 ??) = (r1v0 ??), (r1v1 ??), (r1v4 ??), (r1v4 ??), (r1v20 ??) binds: [B:57:0x00ea, B:43:0x00e7, B:54:0x00ea, B:38:0x00be, B:9:0x001f] A[DONT_GENERATE, DONT_INLINE]
  0x00ea: PHI (r7v5 zgw) = (r7v1 zgw), (r7v2 zgw), (r7v2 zgw), (r7v14 zgw) binds: [B:43:0x00e7, B:54:0x00ea, B:38:0x00be, B:9:0x001f] A[DONT_GENERATE, DONT_INLINE]
  0x00ea: PHI (r8v7 io.ktor.utils.io.WriterScope) = 
  (r8v0 io.ktor.utils.io.WriterScope)
  (r8v1 io.ktor.utils.io.WriterScope)
  (r8v1 io.ktor.utils.io.WriterScope)
  (r8v11 io.ktor.utils.io.WriterScope)
 binds: [B:43:0x00e7, B:54:0x00ea, B:38:0x00be, B:9:0x001f] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #0 {all -> 0x0024, blocks: (B:9:0x001f, B:45:0x00ea, B:25:0x0066, B:28:0x0074, B:30:0x007e, B:33:0x0094, B:36:0x00b3, B:37:0x00b6, B:39:0x00c0, B:42:0x00d7, B:46:0x00f0, B:48:0x00fa, B:51:0x0110, B:16:0x0039, B:19:0x0047, B:22:0x0055), top: B:55:0x0009 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0111: INVOKE (r7 I:mzr) INTERFACE call: mzr.close():void A[MD:():void (m)] (LINE:274), block:B:52:0x0111 */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v20, types: [ssw] */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object, ssw] */
    /* JADX WARN: Type inference failed for: r1v7, types: [ssw] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x00be -> B:45:0x00ea). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x00e7 -> B:45:0x00ea). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.x23
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            Method dump skipped, instruction units count: 288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.internal.ByteChannelReplay$CopyFromSourceTask$receiveBody$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
