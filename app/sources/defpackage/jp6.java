package defpackage;

import com.google.firebase.perf.util.Timer;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class jp6 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ kp6 c;
    public final /* synthetic */ Timer d;

    public /* synthetic */ jp6(kp6 kp6Var, Timer timer, byte b) {
        this.b = b;
        this.c = kp6Var;
        this.d = timer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        Timer timer = this.d;
        kp6 kp6Var = this.c;
        switch (b) {
            case 0:
                np6 np6VarF = kp6Var.f(timer);
                if (np6VarF != null) {
                    kp6Var.a.add(np6VarF);
                }
                break;
            default:
                np6 np6VarF2 = kp6Var.f(timer);
                if (np6VarF2 != null) {
                    kp6Var.a.add(np6VarF2);
                }
                break;
        }
    }
}
