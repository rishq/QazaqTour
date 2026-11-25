package defpackage;

import android.view.InputDevice;
import android.view.KeyEvent;
import java.io.IOException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class xk6 implements jw3, Function1 {
    public final /* synthetic */ byte b;
    public final Object c;
    public final Object d;

    public /* synthetic */ xk6(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        Object obj2 = this.d;
        boolean zH = false;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                try {
                    ((n1s) ((xv3) obj3)).cancel();
                    break;
                } catch (Throwable unused) {
                }
                return Unit.a;
            case 1:
                KeyEvent keyEventB = ((ihh) obj).b();
                if (((x5i) obj3).b() == rhf.Selection && wv7.s(keyEventB)) {
                    ((lly) obj2).d(null);
                    zH = true;
                }
                return Boolean.valueOf(zH);
            default:
                KeyEvent keyEventB2 = ((ihh) obj).b();
                kmd kmdVar = (kmd) obj3;
                InputDevice device = keyEventB2.getDevice();
                if (device != null && device.supportsSource(513) && ((!device.isVirtual() || keyEventB2.getSource() == 33554433) && pjf.C(ta20.L(keyEventB2), 2) && keyEventB2.getSource() != 257)) {
                    if (bb20.b0(19, keyEventB2)) {
                        zH = ((omd) kmdVar).h(5, true);
                    } else if (bb20.b0(20, keyEventB2)) {
                        zH = ((omd) kmdVar).h(6, true);
                    } else if (bb20.b0(21, keyEventB2)) {
                        zH = ((omd) kmdVar).h(3, true);
                    } else if (bb20.b0(22, keyEventB2)) {
                        zH = ((omd) kmdVar).h(4, true);
                    } else if (bb20.b0(23, keyEventB2)) {
                        trw trwVarF = ((x5i) obj2).f();
                        if (trwVarF != null) {
                            ((ou8) trwVarF).b();
                        }
                        zH = true;
                    }
                }
                return Boolean.valueOf(zH);
        }
    }

    @Override // defpackage.jw3
    public void onFailure(xv3 xv3Var, IOException iOException) {
        if (((n1s) xv3Var).q) {
            return;
        }
        d74 d74Var = (d74) this.d;
        ect ectVar = gct.c;
        d74Var.resumeWith(new fct(iOException));
    }

    @Override // defpackage.jw3
    public void onResponse(xv3 xv3Var, kbt kbtVar) {
        d74 d74Var = (d74) this.d;
        ect ectVar = gct.c;
        d74Var.resumeWith(kbtVar);
    }
}
