package defpackage;

import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class xhl implements rgn {
    public final AtomicReference c;
    public final Object b = new Object();
    public int d = 0;
    public boolean e = false;
    public final HashMap f = new HashMap();
    public final CopyOnWriteArraySet g = new CopyOnWriteArraySet();

    public xhl(Object obj) {
        this.c = new AtomicReference(obj);
    }

    @Override // defpackage.rgn
    public final void d(pgn pgnVar) {
        synchronized (this.b) {
            m6x m6xVar = (m6x) this.f.remove(pgnVar);
            if (m6xVar != null) {
                m6xVar.d.set(false);
                this.g.remove(m6xVar);
            }
        }
    }

    @Override // defpackage.rgn
    public final void f(Executor executor, pgn pgnVar) {
        m6x m6xVar;
        synchronized (this.b) {
            m6x m6xVar2 = (m6x) this.f.remove(pgnVar);
            if (m6xVar2 != null) {
                m6xVar2.d.set(false);
                this.g.remove(m6xVar2);
            }
            m6xVar = new m6x(this.c, executor, pgnVar);
            this.f.put(pgnVar, m6xVar);
            this.g.add(m6xVar);
        }
        m6xVar.a(0);
    }
}
