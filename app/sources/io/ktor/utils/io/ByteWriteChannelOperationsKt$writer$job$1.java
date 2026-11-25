package io.ktor.utils.io;

import ch.qos.logback.core.net.SyslogConstants;
import defpackage.cn3;
import defpackage.ect;
import defpackage.gct;
import defpackage.hzg;
import defpackage.k530;
import defpackage.le5;
import defpackage.lwx;
import defpackage.n7h;
import defpackage.pf8;
import defpackage.to6;
import defpackage.u7h;
import defpackage.vo6;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lto6;", "", "<anonymous>", "(Lto6;)V"}, k = 3, mv = {2, 1, 0})
@pf8(c = "io.ktor.utils.io.ByteWriteChannelOperationsKt$writer$job$1", f = "ByteWriteChannelOperations.kt", l = {173, 183, SyslogConstants.LOG_LOCAL7, 183, SyslogConstants.LOG_LOCAL7, 183, SyslogConstants.LOG_LOCAL7}, m = "invokeSuspend")
public final class ByteWriteChannelOperationsKt$writer$job$1 extends lwx implements Function2<to6, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function2<WriterScope, Continuation<? super Unit>, Object> $block;
    final /* synthetic */ ByteChannel $channel;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ByteWriteChannelOperationsKt$writer$job$1(Function2<? super WriterScope, ? super Continuation<? super Unit>, ? extends Object> function2, ByteChannel byteChannel, Continuation<? super ByteWriteChannelOperationsKt$writer$job$1> continuation) {
        super(2, continuation);
        this.$block = function2;
        this.$channel = byteChannel;
    }

    @Override // defpackage.x23
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ByteWriteChannelOperationsKt$writer$job$1 byteWriteChannelOperationsKt$writer$job$1 = new ByteWriteChannelOperationsKt$writer$job$1(this.$block, this.$channel, continuation);
        byteWriteChannelOperationsKt$writer$job$1.L$0 = obj;
        return byteWriteChannelOperationsKt$writer$job$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(to6 to6Var, Continuation<? super Unit> continuation) {
        return ((ByteWriteChannelOperationsKt$writer$job$1) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0099 A[Catch: all -> 0x00ab, TRY_LEAVE, TryCatch #4 {all -> 0x00ab, blocks: (B:26:0x008b, B:28:0x0099), top: B:78:0x008b }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:50:0x0100  */
    /* JADX WARN: Code duplicated, block: B:63:0x012a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v2, types: [m7h] */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r9v16 */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) throws Throwable {
        ByteChannel byteChannel;
        ByteChannel byteChannel2;
        Throwable th;
        to6 to6Var;
        n7h n7hVar;
        ByteChannel byteChannel3;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        ?? r1 = this.label;
        try {
            try {
                switch (r1) {
                    case 0:
                        hzg.W(obj);
                        to6Var = (to6) this.L$0;
                        n7h n7hVar2 = new n7h(cn3.U(to6Var.getCoroutineContext()));
                        Function2<WriterScope, Continuation<? super Unit>, Object> function2 = this.$block;
                        WriterScope writerScope = new WriterScope(this.$channel, to6Var.getCoroutineContext().plus(n7hVar2));
                        this.L$0 = to6Var;
                        this.L$1 = n7hVar2;
                        this.label = 1;
                        r1 = n7hVar2;
                        if (function2.invoke(writerScope, this) != vo6Var) {
                            n7hVar = (n7h) r1;
                            n7hVar.f0();
                            try {
                                if (cn3.U(to6Var.getCoroutineContext()).isCancelled()) {
                                    this.$channel.cancel(cn3.U(to6Var.getCoroutineContext()).f());
                                }
                                this.L$0 = to6Var;
                                this.L$1 = null;
                                this.label = 2;
                                if (n7hVar.w(this) != vo6Var) {
                                    byteChannel3 = this.$channel;
                                    ect ectVar = gct.c;
                                    this.L$0 = null;
                                    this.label = 3;
                                    if (byteChannel3.flushAndClose(this) == vo6Var) {
                                    }
                                    Unit unit = Unit.a;
                                    ect ectVar2 = gct.c;
                                    return Unit.a;
                                }
                                break;
                            } catch (Throwable th2) {
                                r1 = n7hVar;
                                th = th2;
                                try {
                                    cn3.x(r1, "Exception thrown while writing to channel", th);
                                    this.$channel.cancel(th);
                                    this.L$0 = to6Var;
                                    this.L$1 = null;
                                    this.label = 4;
                                    if (((u7h) r1).w(this) != vo6Var) {
                                        byteChannel = this.$channel;
                                        ect ectVar3 = gct.c;
                                        this.L$0 = null;
                                        this.label = 5;
                                        if (byteChannel.flushAndClose(this) == vo6Var) {
                                        }
                                        Unit unit2 = Unit.a;
                                        ect ectVar4 = gct.c;
                                        return Unit.a;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    this.L$0 = to6Var;
                                    this.L$1 = th;
                                    this.label = 6;
                                    if (((u7h) r1).w(this) != vo6Var) {
                                        byteChannel2 = this.$channel;
                                        try {
                                            ect ectVar5 = gct.c;
                                            this.L$0 = th;
                                            this.L$1 = null;
                                            this.label = 7;
                                            if (byteChannel2.flushAndClose(this) != vo6Var) {
                                                th = th;
                                                Unit unit3 = Unit.a;
                                                ect ectVar6 = gct.c;
                                                throw th;
                                            }
                                        } catch (Throwable unused) {
                                            th = th;
                                            ect ectVar7 = gct.c;
                                        }
                                    }
                                }
                            }
                        }
                        return vo6Var;
                    case 1:
                        le5 le5Var = (le5) this.L$1;
                        to6Var = (to6) this.L$0;
                        hzg.W(obj);
                        r1 = le5Var;
                        n7hVar = (n7h) r1;
                        n7hVar.f0();
                        if (cn3.U(to6Var.getCoroutineContext()).isCancelled()) {
                            this.$channel.cancel(cn3.U(to6Var.getCoroutineContext()).f());
                            break;
                        }
                        this.L$0 = to6Var;
                        this.L$1 = null;
                        this.label = 2;
                        if (n7hVar.w(this) != vo6Var) {
                            byteChannel3 = this.$channel;
                            ect ectVar8 = gct.c;
                            this.L$0 = null;
                            this.label = 3;
                            if (byteChannel3.flushAndClose(this) == vo6Var) {
                            }
                            Unit unit4 = Unit.a;
                            ect ectVar9 = gct.c;
                            return Unit.a;
                        }
                        return vo6Var;
                    case 2:
                        hzg.W(obj);
                        byteChannel3 = this.$channel;
                        ect ectVar10 = gct.c;
                        this.L$0 = null;
                        this.label = 3;
                        if (byteChannel3.flushAndClose(this) == vo6Var) {
                            return vo6Var;
                        }
                        Unit unit5 = Unit.a;
                        ect ectVar11 = gct.c;
                        return Unit.a;
                    case 3:
                        hzg.W(obj);
                        Unit unit6 = Unit.a;
                        ect ectVar12 = gct.c;
                        return Unit.a;
                    case 4:
                        hzg.W(obj);
                        byteChannel = this.$channel;
                        ect ectVar13 = gct.c;
                        this.L$0 = null;
                        this.label = 5;
                        if (byteChannel.flushAndClose(this) == vo6Var) {
                            return vo6Var;
                        }
                        Unit unit7 = Unit.a;
                        ect ectVar14 = gct.c;
                        return Unit.a;
                    case 5:
                        hzg.W(obj);
                        Unit unit8 = Unit.a;
                        ect ectVar15 = gct.c;
                        return Unit.a;
                    case 6:
                        Throwable th4 = (Throwable) this.L$1;
                        hzg.W(obj);
                        th = th4;
                        byteChannel2 = this.$channel;
                        ect ectVar16 = gct.c;
                        this.L$0 = th;
                        this.L$1 = null;
                        this.label = 7;
                        if (byteChannel2.flushAndClose(this) != vo6Var) {
                            th = th;
                            Unit unit9 = Unit.a;
                            ect ectVar17 = gct.c;
                            throw th;
                        }
                        return vo6Var;
                    case 7:
                        th = (Throwable) this.L$0;
                        try {
                            hzg.W(obj);
                            Unit unit10 = Unit.a;
                            ect ectVar18 = gct.c;
                            break;
                        } catch (Throwable unused2) {
                            ect ectVar19 = gct.c;
                        }
                        throw th;
                    default:
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                }
            } catch (Throwable unused3) {
                ect ectVar20 = gct.c;
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }
}
