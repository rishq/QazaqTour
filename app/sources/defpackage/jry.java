package defpackage;

import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class jry implements dxu {
    public final ri6 b;
    public final ri6 c;
    public boolean d;
    public final /* synthetic */ kry e;

    public jry(kry kryVar, ri6 ri6Var, ri6 ri6Var2) {
        this.e = kryVar;
        this.b = ri6Var;
        this.c = ri6Var2;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (this.d || this.e.current() != this.c) {
            kry.b.log(Level.FINE, " Trying to close scope which does not represent current context. Ignoring the call.");
        } else {
            this.d = true;
            kry.c.set(this.b);
        }
    }
}
