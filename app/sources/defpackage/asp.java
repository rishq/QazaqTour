package defpackage;

import android.os.Trace;
import ch.qos.logback.core.CoreConstants;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.KotlinNothingValueException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class asp {
    public final cm5 a;
    public final wl5 b;
    public final wce c;
    public final Function2 d;
    public final boolean e;
    public final b1 f;
    public final Object g;
    public final AtomicReference h = new AtomicReference(csp.InitialPending);
    public long i = zfj.F();
    public ohl j;
    public final i60 k;
    public final tuc l;

    public asp(cm5 cm5Var, wl5 wl5Var, wce wceVar, qhl qhlVar, Function2 function2, boolean z, b1 b1Var, Object obj) {
        this.a = cm5Var;
        this.b = wl5Var;
        this.c = wceVar;
        this.d = function2;
        this.e = z;
        this.f = b1Var;
        this.g = obj;
        ohl ohlVar = kuu.a;
        ohlVar.getClass();
        this.j = ohlVar;
        i60 i60Var = new i60();
        i60Var.n(qhlVar, wceVar.T());
        this.k = i60Var;
        this.l = new tuc(b1Var.d);
    }

    public final void a() throws Exception {
        AtomicReference atomicReference = this.h;
        try {
            switch (zrp.a[((csp) atomicReference.get()).ordinal()]) {
                case 1:
                case 2:
                case 3:
                    throw new IllegalStateException("The paused composition has not completed yet");
                case 4:
                    b();
                    csp cspVar = csp.ApplyPending;
                    csp cspVar2 = csp.Applied;
                    while (!atomicReference.compareAndSet(cspVar, cspVar2)) {
                        if (atomicReference.get() != cspVar) {
                            fyq.b("Unexpected state change from: " + cspVar + " to: " + cspVar2 + CoreConstants.DOT);
                            return;
                        }
                    }
                    return;
                case 5:
                    throw new IllegalStateException("The paused composition has already been applied");
                case 6:
                    throw new IllegalStateException("The paused composition has been cancelled");
                case 7:
                    throw new IllegalStateException("The paused composition is invalid because of a previous exception");
                default:
                    throw new NoWhenBranchMatchedException();
            }
        } catch (Exception e) {
            atomicReference.set(csp.Invalid);
            throw e;
        }
    }

    public final void b() {
        Trace.beginSection("PausedComposition:applyChanges");
        try {
            synchronized (this.g) {
                try {
                    this.l.Q(this.f, this.k);
                    this.k.e();
                    this.k.f();
                    this.k.d();
                    this.a.r = null;
                    Unit unit = Unit.a;
                } catch (Throwable th) {
                    this.k.d();
                    this.a.r = null;
                    throw th;
                }
            }
            Trace.endSection();
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    public final void c() {
        ohl ohlVar;
        this.h.set(csp.Cancelled);
        i60 i60Var = this.k;
        if (((ohl) i60Var.f).h()) {
            ohlVar = (ohl) i60Var.f;
            ohl ohlVar2 = kuu.a;
            i60Var.f = new ohl();
            ((cil) i60Var.e).i();
        } else {
            ohlVar = null;
        }
        i60Var.d();
        cm5 cm5Var = this.a;
        cm5Var.r = null;
        if (ohlVar != null) {
            cm5Var.v.l = ohlVar;
            cm5Var.x = (byte) 2;
        }
    }

    public final tuc d() {
        return this.l;
    }

    public final i60 e() {
        return this.k;
    }

    public final boolean f() {
        return ((csp) this.h.get()).compareTo(csp.ApplyPending) >= 0;
    }

    public final boolean g() {
        return this.h.get() == csp.Recomposing && this.i == zfj.F();
    }

    public final void h() {
        AtomicReference atomicReference;
        csp cspVar = csp.RecomposePending;
        csp cspVar2 = csp.ApplyPending;
        do {
            atomicReference = this.h;
            if (atomicReference.compareAndSet(cspVar, cspVar2)) {
                return;
            }
        } while (atomicReference.get() == cspVar);
        fyq.b("Unexpected state change from: " + cspVar + " to: " + cspVar2 + CoreConstants.DOT);
    }

    public final void i() {
        AtomicReference atomicReference;
        csp cspVar = csp.ApplyPending;
        csp cspVar2 = csp.RecomposePending;
        do {
            atomicReference = this.h;
            if (atomicReference.compareAndSet(cspVar, cspVar2)) {
                return;
            }
        } while (atomicReference.get() == cspVar);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x009a A[Catch: Exception -> 0x0023, TryCatch #2 {Exception -> 0x0023, blocks: (B:3:0x0002, B:6:0x001d, B:7:0x0022, B:10:0x0026, B:11:0x002d, B:12:0x002e, B:13:0x0035, B:14:0x0036, B:15:0x003d, B:16:0x003e, B:17:0x0045, B:18:0x0046, B:19:0x0050, B:20:0x0051, B:21:0x0055, B:27:0x007d, B:29:0x008d, B:30:0x0093, B:36:0x00bb, B:38:0x00c3, B:33:0x009a, B:35:0x00a0, B:40:0x00c9, B:41:0x00cf, B:43:0x00d5, B:46:0x00dc, B:47:0x00f7, B:24:0x005c, B:26:0x0062, B:50:0x00fe, B:53:0x010b, B:54:0x010e, B:55:0x0112, B:61:0x013a, B:63:0x0142, B:58:0x0119, B:60:0x011f, B:68:0x014d, B:69:0x0150, B:28:0x007f, B:51:0x0101), top: B:76:0x0002, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00c3 A[Catch: Exception -> 0x0023, TryCatch #2 {Exception -> 0x0023, blocks: (B:3:0x0002, B:6:0x001d, B:7:0x0022, B:10:0x0026, B:11:0x002d, B:12:0x002e, B:13:0x0035, B:14:0x0036, B:15:0x003d, B:16:0x003e, B:17:0x0045, B:18:0x0046, B:19:0x0050, B:20:0x0051, B:21:0x0055, B:27:0x007d, B:29:0x008d, B:30:0x0093, B:36:0x00bb, B:38:0x00c3, B:33:0x009a, B:35:0x00a0, B:40:0x00c9, B:41:0x00cf, B:43:0x00d5, B:46:0x00dc, B:47:0x00f7, B:24:0x005c, B:26:0x0062, B:50:0x00fe, B:53:0x010b, B:54:0x010e, B:55:0x0112, B:61:0x013a, B:63:0x0142, B:58:0x0119, B:60:0x011f, B:68:0x014d, B:69:0x0150, B:28:0x007f, B:51:0x0101), top: B:76:0x0002, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0142 A[Catch: Exception -> 0x0023, TRY_LEAVE, TryCatch #2 {Exception -> 0x0023, blocks: (B:3:0x0002, B:6:0x001d, B:7:0x0022, B:10:0x0026, B:11:0x002d, B:12:0x002e, B:13:0x0035, B:14:0x0036, B:15:0x003d, B:16:0x003e, B:17:0x0045, B:18:0x0046, B:19:0x0050, B:20:0x0051, B:21:0x0055, B:27:0x007d, B:29:0x008d, B:30:0x0093, B:36:0x00bb, B:38:0x00c3, B:33:0x009a, B:35:0x00a0, B:40:0x00c9, B:41:0x00cf, B:43:0x00d5, B:46:0x00dc, B:47:0x00f7, B:24:0x005c, B:26:0x0062, B:50:0x00fe, B:53:0x010b, B:54:0x010e, B:55:0x0112, B:61:0x013a, B:63:0x0142, B:58:0x0119, B:60:0x011f, B:68:0x014d, B:69:0x0150, B:28:0x007f, B:51:0x0101), top: B:76:0x0002, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x00a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:? A[LOOP:1: B:30:0x0093->B:82:?, LOOP_END, SYNTHETIC] */
    public final boolean j(g8w g8wVar) throws Exception {
        long j;
        csp cspVar;
        csp cspVar2;
        AtomicReference atomicReference = this.h;
        try {
            int i = zrp.a[((csp) atomicReference.get()).ordinal()];
            cm5 cm5Var = this.a;
            wl5 wl5Var = this.b;
            switch (i) {
                case 1:
                    wce wceVar = this.c;
                    boolean z = this.e;
                    if (z) {
                        wceVar.K0();
                    }
                    try {
                        this.j = wl5Var.b(cm5Var, g8wVar, this.d);
                        if (z) {
                            wceVar.G();
                        }
                        csp cspVar3 = csp.InitialPending;
                        csp cspVar4 = csp.RecomposePending;
                        while (!atomicReference.compareAndSet(cspVar3, cspVar4)) {
                            if (atomicReference.get() != cspVar3) {
                                fyq.b("Unexpected state change from: " + cspVar3 + " to: " + cspVar4 + CoreConstants.DOT);
                                if (this.j.g()) {
                                    h();
                                }
                                return f();
                            }
                        }
                        if (this.j.g()) {
                            h();
                        }
                        return f();
                    } catch (Throwable th) {
                        if (z) {
                            wceVar.G();
                        }
                        throw th;
                    }
                case 2:
                    csp cspVar5 = csp.RecomposePending;
                    csp cspVar6 = csp.Recomposing;
                    try {
                        while (!atomicReference.compareAndSet(cspVar5, cspVar6)) {
                            if (atomicReference.get() != cspVar5) {
                                fyq.b("Unexpected state change from: " + cspVar5 + " to: " + cspVar6 + CoreConstants.DOT);
                                j = this.i;
                                this.i = zfj.F();
                                this.j = wl5Var.q(cm5Var, g8wVar, this.j);
                                this.i = j;
                                cspVar = csp.Recomposing;
                                cspVar2 = csp.RecomposePending;
                                while (!atomicReference.compareAndSet(cspVar, cspVar2)) {
                                    if (atomicReference.get() != cspVar) {
                                        fyq.b("Unexpected state change from: " + cspVar + " to: " + cspVar2 + CoreConstants.DOT);
                                        if (this.j.g()) {
                                            h();
                                        }
                                        return f();
                                    }
                                }
                                if (this.j.g()) {
                                    h();
                                }
                                return f();
                            }
                        }
                        this.i = zfj.F();
                        this.j = wl5Var.q(cm5Var, g8wVar, this.j);
                        this.i = j;
                        cspVar = csp.Recomposing;
                        cspVar2 = csp.RecomposePending;
                        while (!atomicReference.compareAndSet(cspVar, cspVar2)) {
                            if (atomicReference.get() != cspVar) {
                                fyq.b("Unexpected state change from: " + cspVar + " to: " + cspVar2 + CoreConstants.DOT);
                                if (this.j.g()) {
                                    h();
                                }
                                return f();
                            }
                        }
                        if (this.j.g()) {
                            h();
                        }
                        return f();
                    } catch (Throwable th2) {
                        this.i = j;
                        csp cspVar7 = csp.Recomposing;
                        csp cspVar8 = csp.RecomposePending;
                        while (!atomicReference.compareAndSet(cspVar7, cspVar8)) {
                            if (atomicReference.get() != cspVar7) {
                                fyq.b("Unexpected state change from: " + cspVar7 + " to: " + cspVar8 + CoreConstants.DOT);
                                throw th2;
                            }
                        }
                        throw th2;
                    }
                    j = this.i;
                case 3:
                    wk5.b("Recursive call to resume()");
                    throw new KotlinNothingValueException();
                case 4:
                    throw new IllegalStateException("Pausable composition is complete and apply() should be applied");
                case 5:
                    throw new IllegalStateException("The paused composition has been applied");
                case 6:
                    throw new IllegalStateException("The paused composition has been cancelled");
                case 7:
                    throw new IllegalStateException("The paused composition is invalid because of a previous exception");
                default:
                    throw new NoWhenBranchMatchedException();
            }
        } catch (Exception e) {
            atomicReference.set(csp.Invalid);
            throw e;
        }
    }
}
