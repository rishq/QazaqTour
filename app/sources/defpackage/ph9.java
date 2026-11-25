package defpackage;

import java.io.IOException;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class ph9 extends avd {
    public boolean b;
    public final /* synthetic */ yh9 c;
    public final /* synthetic */ rh9 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ph9(d82 d82Var, yh9 yh9Var, rh9 rh9Var) {
        super(d82Var);
        this.c = yh9Var;
        this.d = rh9Var;
    }

    @Override // defpackage.avd, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        super.close();
        if (this.b) {
            return;
        }
        this.b = true;
        yh9 yh9Var = this.c;
        rh9 rh9Var = this.d;
        synchronized (yh9Var) {
            try {
                int i = rh9Var.h - 1;
                rh9Var.h = i;
                if (i == 0 && rh9Var.f) {
                    yh9Var.q(rh9Var);
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
