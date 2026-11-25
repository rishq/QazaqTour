package defpackage;

import android.net.ConnectivityManager;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class pwm implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ qwm c;

    public /* synthetic */ pwm(qwm qwmVar, byte b) {
        this.b = b;
        this.c = qwmVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object fctVar;
        ConnectivityManager connectivityManager;
        Object fctVar2;
        byte b = this.b;
        qwm qwmVar = this.c;
        switch (b) {
            case 0:
                try {
                    ect ectVar = gct.c;
                    if (qwmVar.h.getAndSet(false) && (connectivityManager = (ConnectivityManager) qwmVar.d.getValue()) != null) {
                        connectivityManager.unregisterNetworkCallback(qwmVar);
                    }
                    Unit unit = Unit.a;
                    fctVar = Unit.a;
                } catch (Throwable th) {
                    ect ectVar2 = gct.c;
                    fctVar = new fct(th);
                }
                Throwable thB = gct.b(fctVar);
                if (thB != null) {
                    ((zxg) qwmVar.c).c(pwg.d, thB);
                }
                break;
            default:
                ConnectivityManager connectivityManager2 = (ConnectivityManager) qwmVar.d.getValue();
                if (connectivityManager2 != null && !qwmVar.h.getAndSet(true)) {
                    nam namVar = new nam(connectivityManager2, qwmVar, (byte) 16);
                    try {
                        ect ectVar3 = gct.c;
                        namVar.invoke();
                        fctVar2 = Unit.a;
                    } catch (Throwable th2) {
                        ect ectVar4 = gct.c;
                        fctVar2 = new fct(th2);
                    }
                    Throwable thB2 = gct.b(fctVar2);
                    if (thB2 != null) {
                        ((zxg) qwmVar.c).c(pwg.d, thB2);
                    }
                    break;
                }
                break;
        }
    }
}
