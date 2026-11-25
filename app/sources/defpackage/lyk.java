package defpackage;

import com.google.firebase.perf.util.Timer;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class lyk implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ myk c;
    public final /* synthetic */ Timer d;

    public /* synthetic */ lyk(myk mykVar, Timer timer, byte b) {
        this.b = b;
        this.c = mykVar;
        this.d = timer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        Timer timer = this.d;
        myk mykVar = this.c;
        switch (b) {
            case 0:
                f71 f71VarF = mykVar.f(timer);
                if (f71VarF != null) {
                    mykVar.b.add(f71VarF);
                }
                break;
            default:
                f71 f71VarF2 = mykVar.f(timer);
                if (f71VarF2 != null) {
                    mykVar.b.add(f71VarF2);
                }
                break;
        }
    }
}
