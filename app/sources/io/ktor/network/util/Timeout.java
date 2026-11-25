package io.ktor.network.util;

import ch.qos.logback.core.joran.action.Action;
import defpackage.cn1;
import defpackage.gr00;
import defpackage.hzg;
import defpackage.k530;
import defpackage.ln1;
import defpackage.lwx;
import defpackage.m7h;
import defpackage.oo6;
import defpackage.pf8;
import defpackage.to6;
import defpackage.vo6;
import io.netty.handler.codec.rtsp.RtspHeaders;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u001c\u0010\r\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u0011\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\f¢\u0006\u0004\b\u0015\u0010\u0014J\r\u0010\u0016\u001a\u00020\f¢\u0006\u0004\b\u0016\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0019R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001aR*\u0010\r\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001bR\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lio/ktor/network/util/Timeout;", "", "", "name", "", "timeoutMs", "Lkotlin/Function0;", RtspHeaders.Values.CLOCK, "Lto6;", Action.SCOPE_ATTRIBUTE, "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "onTimeout", "<init>", "(Ljava/lang/String;JLkotlin/jvm/functions/Function0;Lto6;Lkotlin/jvm/functions/Function1;)V", "Lm7h;", "initTimeoutJob", "()Lm7h;", "start", "()V", "stop", "finish", "Ljava/lang/String;", "J", "Lkotlin/jvm/functions/Function0;", "Lto6;", "Lkotlin/jvm/functions/Function1;", "workerJob", "Lm7h;", "ktor-network"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Timeout {
    private final Function0<Long> clock;
    volatile /* synthetic */ int isStarted;
    volatile /* synthetic */ long lastActivityTime;
    private final String name;
    private final Function1<Continuation<? super Unit>, Object> onTimeout;
    private final to6 scope;
    private final long timeoutMs;
    private m7h workerJob;

    /* JADX INFO: renamed from: io.ktor.network.util.Timeout$initTimeoutJob$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lto6;", "", "<anonymous>", "(Lto6;)V"}, k = 3, mv = {2, 1, 0})
    @pf8(c = "io.ktor.network.util.Timeout$initTimeoutJob$1", f = "Utils.kt", l = {55, 57, 58}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends lwx implements Function2<to6, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // defpackage.x23
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Timeout.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(to6 to6Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(to6Var, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code duplicated, block: B:27:0x007d A[EDGE_INSN: B:27:0x007d->B:30:0x0086 BREAK  A[LOOP:0: B:15:0x0026->B:38:?]] */
        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            long jLongValue;
            Function1 function1;
            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
            int i = this.label;
            try {
                if (i == 0 || i == 1) {
                    hzg.W(obj);
                    do {
                        if (Timeout.this.isStarted == 0) {
                            Timeout timeout = Timeout.this;
                            timeout.lastActivityTime = ((Number) timeout.clock.invoke()).longValue();
                        }
                        jLongValue = (Timeout.this.lastActivityTime + Timeout.this.timeoutMs) - ((Number) Timeout.this.clock.invoke()).longValue();
                        if (jLongValue <= 0 && Timeout.this.isStarted != 0) {
                            this.label = 2;
                            if (gr00.h(this) != vo6Var) {
                                function1 = Timeout.this.onTimeout;
                                this.label = 3;
                                if (function1.invoke(this) == vo6Var) {
                                    break;
                                }
                            } else {
                                break;
                            }
                        } else {
                            this.label = 1;
                        }
                    } while (cn1.I(jLongValue, this) != vo6Var);
                    return vo6Var;
                }
                if (i == 2) {
                    hzg.W(obj);
                    function1 = Timeout.this.onTimeout;
                    this.label = 3;
                    if (function1.invoke(this) == vo6Var) {
                        break;
                        return vo6Var;
                    }
                } else {
                    if (i != 3) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
            } catch (Throwable unused) {
            }
            return Unit.a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Timeout(String str, long j, Function0<Long> function0, to6 to6Var, Function1<? super Continuation<? super Unit>, ? extends Object> function1) {
        str.getClass();
        function0.getClass();
        to6Var.getClass();
        function1.getClass();
        this.name = str;
        this.timeoutMs = j;
        this.clock = function0;
        this.scope = to6Var;
        this.onTimeout = function1;
        this.lastActivityTime = 0L;
        this.isStarted = 0;
        this.workerJob = initTimeoutJob();
    }

    private final m7h initTimeoutJob() {
        if (this.timeoutMs == Long.MAX_VALUE) {
            return null;
        }
        to6 to6Var = this.scope;
        return ln1.f0(to6Var, to6Var.getCoroutineContext().plus(new oo6("Timeout " + this.name)), null, new AnonymousClass1(null), 2);
    }

    public final void finish() {
        m7h m7hVar = this.workerJob;
        if (m7hVar != null) {
            m7hVar.a(null);
        }
    }

    public final void start() {
        this.lastActivityTime = ((Number) this.clock.invoke()).longValue();
        this.isStarted = 1;
    }

    public final void stop() {
        this.isStarted = 0;
    }
}
