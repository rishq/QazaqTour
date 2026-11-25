package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vo1 extends lwx implements Function2 {
    public boolean h;
    public byte i;
    public final /* synthetic */ xo1 j;
    public final /* synthetic */ uo1 k;
    public final /* synthetic */ boolean l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vo1(xo1 xo1Var, uo1 uo1Var, boolean z, Continuation continuation) {
        super(2, continuation);
        this.j = xo1Var;
        this.k = uo1Var;
        this.l = z;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new vo1(this.j, this.k, this.l, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((vo1) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0057 A[Catch: all -> 0x006e, TryCatch #0 {all -> 0x006e, blocks: (B:19:0x0051, B:21:0x0057, B:24:0x0071, B:27:0x008f, B:28:0x00a3, B:29:0x00a7, B:31:0x00af), top: B:37:0x0051 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x008d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x008f A[Catch: all -> 0x006e, TryCatch #0 {all -> 0x006e, blocks: (B:19:0x0051, B:21:0x0057, B:24:0x0071, B:27:0x008f, B:28:0x00a3, B:29:0x00a7, B:31:0x00af), top: B:37:0x0051 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x00af A[Catch: all -> 0x006e, TRY_LEAVE, TryCatch #0 {all -> 0x006e, blocks: (B:19:0x0051, B:21:0x0057, B:24:0x0071, B:27:0x008f, B:28:0x00a3, B:29:0x00a7, B:31:0x00af), top: B:37:0x0051 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0051 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        boolean z;
        boolean zBooleanValue;
        xo1 xo1Var;
        uo1 uo1Var;
        boolean z2;
        uo1 uo1VarA;
        AtomicBoolean atomicBoolean;
        AtomicBoolean atomicBoolean2;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        byte b = this.i;
        if (b == 0) {
            hzg.W(obj);
            q2h q2hVar = this.j.e;
            this.i = (byte) 1;
            obj = q2hVar.a(this);
            if (obj != vo6Var) {
            }
            return vo6Var;
        }
        if (b == 1) {
            hzg.W(obj);
        } else {
            if (b != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = this.h;
            hzg.W(obj);
        }
        zBooleanValue = ((Boolean) obj).booleanValue();
        xo1Var = this.j;
        uo1Var = this.k;
        z2 = this.l;
        synchronized (xo1Var) {
            try {
                uo1VarA = xo1Var.a();
                if (uo1VarA != null) {
                    double dB = xo1Var.b();
                    ln1.f0(xo1Var.d, null, null, new wo1(xo1Var.h.get(), uo1VarA, uo1Var, xo1Var, dB, null), 3);
                }
                g0r g0rVar = xo1Var.a;
                g0rVar.k("current_tab", uo1Var.name());
                g0rVar.j(System.currentTimeMillis(), "current_tab_start_time");
                atomicBoolean = xo1Var.h;
                if (atomicBoolean.get()) {
                    if (z2) {
                        xo1Var.b.b(new vm1(xo1Var.g.get(), z, zBooleanValue, uo1Var.getAnalyticsId()));
                    }
                    atomicBoolean.set(false);
                }
                atomicBoolean2 = xo1Var.g;
                if (!atomicBoolean2.get()) {
                    atomicBoolean2.set(true);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return Unit.a;
        boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
        q2h q2hVar2 = this.j.f;
        this.h = zBooleanValue2;
        this.i = (byte) 2;
        Object objA = q2hVar2.a(this);
        if (objA != vo6Var) {
            z = zBooleanValue2;
            obj = objA;
            zBooleanValue = ((Boolean) obj).booleanValue();
            xo1Var = this.j;
            uo1Var = this.k;
            z2 = this.l;
            synchronized (xo1Var) {
                uo1VarA = xo1Var.a();
                if (uo1VarA != null) {
                    double dB2 = xo1Var.b();
                    ln1.f0(xo1Var.d, null, null, new wo1(xo1Var.h.get(), uo1VarA, uo1Var, xo1Var, dB2, null), 3);
                }
                g0r g0rVar2 = xo1Var.a;
                g0rVar2.k("current_tab", uo1Var.name());
                g0rVar2.j(System.currentTimeMillis(), "current_tab_start_time");
                atomicBoolean = xo1Var.h;
                if (atomicBoolean.get()) {
                    if (z2) {
                        xo1Var.b.b(new vm1(xo1Var.g.get(), z, zBooleanValue, uo1Var.getAnalyticsId()));
                    }
                    atomicBoolean.set(false);
                }
                atomicBoolean2 = xo1Var.g;
                if (!atomicBoolean2.get()) {
                    atomicBoolean2.set(true);
                }
                return Unit.a;
            }
        }
        return vo6Var;
    }
}
