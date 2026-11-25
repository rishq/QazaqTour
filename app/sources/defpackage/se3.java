package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class se3 extends Handler {
    public final vy2 a;
    public final cr4 b;
    public final z0 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public se3(Looper looper, vy2 vy2Var, cr4 cr4Var, z0 z0Var) {
        super(looper);
        looper.getClass();
        vy2Var.getClass();
        this.a = vy2Var;
        this.b = cr4Var;
        this.c = z0Var;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        message.getClass();
        try {
            ect ectVar = gct.c;
            if (message.what == 34593) {
                long jD = this.b.d();
                vy2 vy2Var = this.a;
                vy2Var.a.submit(new rd2(this, jD, (byte) 1)).getClass();
            }
            Unit unit = Unit.a;
        } catch (Throwable unused) {
            ect ectVar2 = gct.c;
        }
    }
}
