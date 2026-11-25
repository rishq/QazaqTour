package defpackage;

import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class zwc implements r0s {
    public final File a;
    public final AtomicBoolean b = new AtomicBoolean(false);

    public zwc(File file) {
        this.a = file;
    }

    @Override // defpackage.r0s
    public final Object a(v61 v61Var) {
        Continuation continuation = null;
        if (this.b.get()) {
            k530.f("This scope has already been closed.");
            return null;
        }
        return b0f.E(this.a, new rm7(this, continuation, (byte) 2), v61Var);
    }

    @Override // defpackage.lr4
    public final void close() {
        this.b.set(true);
    }
}
