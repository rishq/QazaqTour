package defpackage;

import java.io.Closeable;
import java.io.File;
import java.io.Flushable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ys3 implements Closeable, Flushable {
    public final yh9 b;

    public ys3(long j, File file) {
        file.getClass();
        this.b = new yh9(file, j, mey.h);
    }

    public final void a(n6t n6tVar) {
        n6tVar.getClass();
        yh9 yh9Var = this.b;
        String strD = e78.D(n6tVar.a);
        synchronized (yh9Var) {
            strD.getClass();
            yh9Var.f();
            yh9Var.a();
            yh9.w(strD);
            rh9 rh9Var = (rh9) yh9Var.i.get(strD);
            if (rh9Var == null) {
                return;
            }
            yh9Var.q(rh9Var);
            if (yh9Var.g <= yh9Var.c) {
                yh9Var.o = false;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.b.close();
    }

    @Override // java.io.Flushable
    public final void flush() {
        this.b.flush();
    }
}
