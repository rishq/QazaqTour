package io.ktor.http.cio;

import defpackage.bs3;
import defpackage.lwx;
import defpackage.pf8;
import io.ktor.utils.io.CountedByteReadChannel;
import io.ktor.utils.io.WriterScope;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/utils/io/WriterScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@pf8(c = "io.ktor.http.cio.MultipartKt$parseMultipart$1$preambleData$1", f = "Multipart.kt", l = {207, 208}, m = "invokeSuspend")
public final class MultipartKt$parseMultipart$1$preambleData$1 extends lwx implements Function2<WriterScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ CountedByteReadChannel $countedInput;
    final /* synthetic */ bs3 $firstBoundary;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultipartKt$parseMultipart$1$preambleData$1(bs3 bs3Var, CountedByteReadChannel countedByteReadChannel, Continuation<? super MultipartKt$parseMultipart$1$preambleData$1> continuation) {
        super(2, continuation);
        this.$firstBoundary = bs3Var;
        this.$countedInput = countedByteReadChannel;
    }

    @Override // defpackage.x23
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MultipartKt$parseMultipart$1$preambleData$1 multipartKt$parseMultipart$1$preambleData$1 = new MultipartKt$parseMultipart$1$preambleData$1(this.$firstBoundary, this.$countedInput, continuation);
        multipartKt$parseMultipart$1$preambleData$1.L$0 = obj;
        return multipartKt$parseMultipart$1$preambleData$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(WriterScope writerScope, Continuation<? super Unit> continuation) {
        return ((MultipartKt$parseMultipart$1$preambleData$1) create(writerScope, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x004a, code lost:
    
        if (r11.flushAndClose(r10) == r0) goto L15;
     */
    @Override // defpackage.x23
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            vo6 r0 = defpackage.vo6.COROUTINE_SUSPENDED
            int r1 = r11.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L20
            if (r1 == r4) goto L17
            if (r1 != r3) goto L11
            defpackage.hzg.W(r12)
            goto L4d
        L11:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r11)
            return r2
        L17:
            java.lang.Object r1 = r11.L$0
            io.ktor.utils.io.WriterScope r1 = (io.ktor.utils.io.WriterScope) r1
            defpackage.hzg.W(r12)
            r10 = r11
            goto L3e
        L20:
            defpackage.hzg.W(r12)
            java.lang.Object r12 = r11.L$0
            r1 = r12
            io.ktor.utils.io.WriterScope r1 = (io.ktor.utils.io.WriterScope) r1
            bs3 r5 = r11.$firstBoundary
            io.ktor.utils.io.CountedByteReadChannel r6 = r11.$countedInput
            io.ktor.utils.io.ByteWriteChannel r7 = r1.getChannel()
            r11.L$0 = r1
            r11.label = r4
            r8 = 8193(0x2001, double:4.048E-320)
            r10 = r11
            java.lang.Object r11 = io.ktor.http.cio.MultipartKt.access$parsePreambleImpl(r5, r6, r7, r8, r10)
            if (r11 != r0) goto L3e
            goto L4c
        L3e:
            io.ktor.utils.io.ByteWriteChannel r11 = r1.getChannel()
            r10.L$0 = r2
            r10.label = r3
            java.lang.Object r11 = r11.flushAndClose(r10)
            if (r11 != r0) goto L4d
        L4c:
            return r0
        L4d:
            kotlin.Unit r11 = kotlin.Unit.a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.MultipartKt$parseMultipart$1$preambleData$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
