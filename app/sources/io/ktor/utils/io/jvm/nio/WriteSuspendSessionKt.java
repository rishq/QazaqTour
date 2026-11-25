package io.ktor.utils.io.jvm.nio;

import ch.qos.logback.classic.Level;
import ch.qos.logback.core.net.SyslogConstants;
import defpackage.ct10;
import defpackage.em3;
import defpackage.fbu;
import defpackage.hzg;
import defpackage.k530;
import defpackage.obv;
import defpackage.pf8;
import defpackage.vaz;
import defpackage.vo6;
import defpackage.waj;
import defpackage.yk6;
import defpackage.zks;
import io.ktor.utils.io.ByteWriteChannel;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a=\u0010\b\u001a\u00020\u0004*\u00020\u00002'\u0010\u0007\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0001¢\u0006\u0002\b\u0006H\u0087@¢\u0006\u0004\b\b\u0010\t\u001a*\u0010\r\u001a\u00020\u0004*\u00020\u00002\u0014\b\u0004\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0086H¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lio/ktor/utils/io/ByteWriteChannel;", "Lkotlin/Function2;", "Lio/ktor/utils/io/jvm/nio/WriteSuspendSession;", "Lkotlin/coroutines/Continuation;", "", "", "Lr5c;", "block", "writeSuspendSession", "(Lio/ktor/utils/io/ByteWriteChannel;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function1;", "Ljava/nio/ByteBuffer;", "", "writeWhile", "(Lio/ktor/utils/io/ByteWriteChannel;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ktor-io"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class WriteSuspendSessionKt {

    /* JADX INFO: renamed from: io.ktor.utils.io.jvm.nio.WriteSuspendSessionKt$writeSuspendSession$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.utils.io.jvm.nio.WriteSuspendSessionKt", f = "WriteSuspendSession.kt", l = {ct10.UUID_FIELD_NUMBER, 45, 45}, m = "writeSuspendSession")
    public static final class AnonymousClass1 extends yk6 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return WriteSuspendSessionKt.writeSuspendSession(null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.jvm.nio.WriteSuspendSessionKt$writeWhile$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = SyslogConstants.LOG_LOCAL6)
    @pf8(c = "io.ktor.utils.io.jvm.nio.WriteSuspendSessionKt", f = "WriteSuspendSession.kt", l = {59}, m = "writeWhile")
    public static final class C04891 extends yk6 {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C04891(Continuation<? super C04891> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return WriteSuspendSessionKt.writeWhile(null, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0064, code lost:
    
        if (r8 == r1) goto L33;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [io.ktor.utils.io.ByteWriteChannel, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v3, types: [io.ktor.utils.io.ByteWriteChannel] */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v2, types: [io.ktor.utils.io.ByteWriteChannel] */
    @defpackage.v39
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object writeSuspendSession(io.ktor.utils.io.ByteWriteChannel r8, kotlin.jvm.functions.Function2<? super io.ktor.utils.io.jvm.nio.WriteSuspendSession, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) throws java.lang.Throwable {
        /*
            boolean r0 = r10 instanceof io.ktor.utils.io.jvm.nio.WriteSuspendSessionKt.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r10
            io.ktor.utils.io.jvm.nio.WriteSuspendSessionKt$writeSuspendSession$1 r0 = (io.ktor.utils.io.jvm.nio.WriteSuspendSessionKt.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.utils.io.jvm.nio.WriteSuspendSessionKt$writeSuspendSession$1 r0 = new io.ktor.utils.io.jvm.nio.WriteSuspendSessionKt$writeSuspendSession$1
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.result
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 0
            r4 = 3
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L49
            if (r2 == r6) goto L3c
            if (r2 == r5) goto L38
            if (r2 == r4) goto L30
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r8)
            return r3
        L30:
            java.lang.Object r8 = r0.L$0
            java.lang.Throwable r8 = (java.lang.Throwable) r8
            defpackage.hzg.W(r10)
            goto L75
        L38:
            defpackage.hzg.W(r10)
            goto L67
        L3c:
            java.lang.Object r8 = r0.L$0
            io.ktor.utils.io.ByteWriteChannel r8 = (io.ktor.utils.io.ByteWriteChannel) r8
            defpackage.hzg.W(r10)     // Catch: java.lang.Throwable -> L44
            goto L5c
        L44:
            r9 = move-exception
            r7 = r9
            r9 = r8
            r8 = r7
            goto L6a
        L49:
            defpackage.hzg.W(r10)
            io.ktor.utils.io.jvm.nio.WriteSuspendSession r10 = new io.ktor.utils.io.jvm.nio.WriteSuspendSession     // Catch: java.lang.Throwable -> L44
            r10.<init>(r8)     // Catch: java.lang.Throwable -> L44
            r0.L$0 = r8     // Catch: java.lang.Throwable -> L44
            r0.label = r6     // Catch: java.lang.Throwable -> L44
            java.lang.Object r9 = r9.invoke(r10, r0)     // Catch: java.lang.Throwable -> L44
            if (r9 != r1) goto L5c
            goto L74
        L5c:
            r0.L$0 = r3
            r0.label = r5
            java.lang.Object r8 = r8.flush(r0)
            if (r8 != r1) goto L67
            goto L74
        L67:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        L6a:
            r0.L$0 = r8
            r0.label = r4
            java.lang.Object r9 = r9.flush(r0)
            if (r9 != r1) goto L75
        L74:
            return r1
        L75:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.jvm.nio.WriteSuspendSessionKt.writeSuspendSession(io.ktor.utils.io.ByteWriteChannel, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object writeWhile(ByteWriteChannel byteWriteChannel, Function1<? super ByteBuffer, Boolean> function1, Continuation<? super Unit> continuation) {
        C04891 c04891;
        ByteWriteChannel byteWriteChannel2;
        zks zksVar;
        Function1<? super ByteBuffer, Boolean> function2;
        if (continuation instanceof C04891) {
            c04891 = (C04891) continuation;
            int i = c04891.label;
            if ((i & Level.ALL_INT) != 0) {
                c04891.label = i - Level.ALL_INT;
            } else {
                c04891 = new C04891(continuation);
            }
        } else {
            c04891 = new C04891(continuation);
        }
        Object obj = c04891.result;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = c04891.label;
        if (i2 == 0) {
            hzg.W(obj);
            byteWriteChannel2 = byteWriteChannel;
            zksVar = new zks();
            function2 = function1;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            zksVar = (zks) c04891.L$2;
            Function1<? super ByteBuffer, Boolean> function3 = (Function1) c04891.L$1;
            ByteWriteChannel byteWriteChannel3 = (ByteWriteChannel) c04891.L$0;
            hzg.W(obj);
            function2 = function3;
            byteWriteChannel2 = byteWriteChannel3;
        }
        while (!zksVar.b) {
            em3 buffer = byteWriteChannel2.getWriteBuffer().getBuffer();
            obv obvVarF = buffer.f(1);
            byte[] bArr = obvVarF.a;
            int i3 = obvVarF.c;
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, i3, bArr.length - i3);
            byteBufferWrap.getClass();
            zksVar.b = !((Boolean) function2.invoke(byteBufferWrap)).booleanValue();
            int iPosition = byteBufferWrap.position() - i3;
            if (iPosition == 1) {
                obvVarF.c += iPosition;
                buffer.d += (long) iPosition;
            } else {
                if (iPosition < 0 || iPosition > obvVarF.a()) {
                    vaz.k(obvVarF.a(), fbu.o(iPosition, "Invalid number of bytes written: ", ". Should be in 0.."));
                    return null;
                }
                if (iPosition != 0) {
                    obvVarF.c += iPosition;
                    buffer.d += (long) iPosition;
                } else if (waj.U(obvVarF)) {
                    buffer.c();
                }
            }
            c04891.L$0 = byteWriteChannel2;
            c04891.L$1 = function2;
            c04891.L$2 = zksVar;
            c04891.label = 1;
            if (byteWriteChannel2.flush(c04891) == vo6Var) {
                return vo6Var;
            }
        }
        return Unit.a;
    }

    private static final Object writeWhile$$forInline(ByteWriteChannel byteWriteChannel, Function1<? super ByteBuffer, Boolean> function1, Continuation<? super Unit> continuation) {
        zks zksVar = new zks();
        while (!zksVar.b) {
            em3 buffer = byteWriteChannel.getWriteBuffer().getBuffer();
            obv obvVarF = buffer.f(1);
            byte[] bArr = obvVarF.a;
            int i = obvVarF.c;
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, i, bArr.length - i);
            byteBufferWrap.getClass();
            zksVar.b = !((Boolean) function1.invoke(byteBufferWrap)).booleanValue();
            int iPosition = byteBufferWrap.position() - i;
            if (iPosition == 1) {
                obvVarF.c += iPosition;
                buffer.d += (long) iPosition;
            } else {
                if (iPosition < 0 || iPosition > obvVarF.a()) {
                    vaz.k(obvVarF.a(), fbu.o(iPosition, "Invalid number of bytes written: ", ". Should be in 0.."));
                    return null;
                }
                if (iPosition != 0) {
                    obvVarF.c += iPosition;
                    buffer.d += (long) iPosition;
                } else if (waj.U(obvVarF)) {
                    buffer.c();
                }
            }
            byteWriteChannel.flush(continuation);
        }
        return Unit.a;
    }
}
