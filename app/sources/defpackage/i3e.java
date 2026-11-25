package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Executor;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class i3e {
    public final Executor a;
    public final Object b;
    public boolean c;
    public final ArrayList d;

    public i3e(Executor executor, in3 in3Var) {
        executor.getClass();
        this.a = executor;
        this.b = new Object();
        this.d = new ArrayList();
    }

    public final void a() {
        synchronized (this.b) {
            try {
                this.c = true;
                Iterator it = this.d.iterator();
                while (it.hasNext()) {
                    ((Function0) it.next()).invoke();
                }
                this.d.clear();
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean b() {
        boolean z;
        synchronized (this.b) {
            z = this.c;
        }
        return z;
    }
}
