package defpackage;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xo1 {
    public final g0r a;
    public final hz0 b;
    public final io6 c;
    public final to6 d;
    public final q2h e;
    public final q2h f;
    public final AtomicBoolean g = new AtomicBoolean(false);
    public final AtomicBoolean h = new AtomicBoolean(true);

    public xo1(g0r g0rVar, hz0 hz0Var, io6 io6Var, to6 to6Var, q2h q2hVar, q2h q2hVar2) {
        this.a = g0rVar;
        this.b = hz0Var;
        this.c = io6Var;
        this.d = to6Var;
        this.e = q2hVar;
        this.f = q2hVar2;
    }

    public final uo1 a() {
        Object next;
        String string = this.a.a.getString("current_tab", "");
        Iterator<E> it = uo1.getEntries().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (Intrinsics.f(((uo1) next).name(), string)) {
                return (uo1) next;
            }
        }
        next = null;
        return (uo1) next;
    }

    public final double b() {
        long j = this.a.a.getLong("current_tab_start_time", 0L);
        if (j == 0) {
            return 0.0d;
        }
        return (System.currentTimeMillis() - j) / 1000.0d;
    }

    public final void c() {
        ln1.f0(this.d, this.c, null, new or(this, null, (byte) 2), 2);
    }

    public final void d(uo1 uo1Var, boolean z) {
        uo1Var.getClass();
        ln1.f0(this.d, this.c, null, new vo1(this, uo1Var, z, null), 2);
    }
}
