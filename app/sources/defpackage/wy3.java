package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class wy3 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ko40 c;

    public /* synthetic */ wy3(ko40 ko40Var, byte b) {
        this.b = b;
        this.c = ko40Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        ko40 ko40Var = this.c;
        switch (b) {
            case 0:
                byte b2 = 1;
                if (!((AtomicBoolean) ko40Var.d).getAndSet(true)) {
                    ((bz3) ((i550) ko40Var.e).d).d.execute(new wy3(ko40Var, b2));
                    break;
                }
                break;
            default:
                xy3 xy3Var = ((bz3) ((i550) ko40Var.e).d).f;
                xy3 xy3Var2 = xy3.OPENING;
                i550 i550Var = (i550) ko40Var.e;
                if (xy3Var == xy3Var2) {
                    ((bz3) i550Var.d).u("Camera onError timeout, reopen it.", null);
                    ((bz3) ((i550) ko40Var.e).d).E(xy3.REOPENING);
                    ((bz3) ((i550) ko40Var.e).d).j.b();
                } else {
                    ((bz3) i550Var.d).u("Camera skip reopen at state: " + ((bz3) ((i550) ko40Var.e).d).f, null);
                }
                break;
        }
    }
}
