package defpackage;

import android.view.View;
import ch.qos.logback.classic.Level;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class e81 implements to6 {
    public final View b;
    public final jmy c;
    public final to6 d;
    public final AtomicReference e = new AtomicReference(null);

    public e81(View view, jmy jmyVar, to6 to6Var) {
        this.b = view;
        this.c = jmyVar;
        this.d = to6Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final vo6 a(z5i z5iVar, yk6 yk6Var) {
        c81 c81Var;
        if (yk6Var instanceof c81) {
            c81Var = (c81) yk6Var;
            int i = c81Var.j;
            if ((i & Level.ALL_INT) != 0) {
                c81Var.j = i - Level.ALL_INT;
            } else {
                c81Var = new c81(this, yk6Var);
            }
        } else {
            c81Var = new c81(this, yk6Var);
        }
        Object obj = c81Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = c81Var.j;
        if (i2 == 0) {
            hzg.W(obj);
            d81 d81Var = new d81(z5iVar, this, (byte) 0);
            Continuation continuation = null;
            e0 e0Var = new e0(this, continuation, (byte) 26);
            c81Var.j = 1;
            if (al6.a0(new yz0(d81Var, this.e, e0Var, continuation, (byte) 27), c81Var) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        lr6.f();
        return null;
    }

    @Override // defpackage.to6
    public final CoroutineContext getCoroutineContext() {
        return this.d.getCoroutineContext();
    }
}
