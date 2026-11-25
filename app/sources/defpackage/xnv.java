package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class xnv {
    public final lng a;
    public final f26 b;
    public final p7t c;
    public final p7t d;
    public volatile int e;
    public final Context f;
    public final String g;

    public xnv(Context context, d860 d860Var) {
        f26 f26Var;
        synchronized (gsv.p) {
            f26Var = gsv.q;
            if (f26Var == null) {
                Context applicationContext = context.getApplicationContext();
                HandlerThread handlerThread = new HandlerThread("ProviderConnectionManager", 9);
                handlerThread.start();
                Looper looper = handlerThread.getLooper();
                looper.getClass();
                f26Var = new f26(applicationContext, looper);
                gsv.q = f26Var;
            }
        }
        p7t p7tVar = new p7t((byte) 7);
        p7t p7tVar2 = new p7t((byte) 8);
        this.e = -1;
        this.a = new lng(d860Var.c, new e63(this, p7tVar2, p7tVar), (byte) 16);
        this.b = f26Var;
        this.c = p7tVar;
        this.d = p7tVar2;
        this.f = context;
        this.g = context.getPackageName();
    }

    public final ouv a(int i, izs izsVar) {
        lpi efgVar;
        ouv ouvVar = new ouv();
        if (this.e != -1) {
            efgVar = new efg(Integer.valueOf(this.e));
        } else {
            f84 f84Var = new f84(this.d, (byte) 3);
            ouv ouvVar2 = new ouv();
            f26 f26Var = this.b;
            eq4 eq4Var = new eq4(this, this.a, f84Var, ouvVar2);
            Handler handler = f26Var.c;
            handler.sendMessage(handler.obtainMessage(3, eq4Var));
            f84 f84Var2 = new f84(this, (byte) 2);
            ng9 ng9Var = ng9.INSTANCE;
            b6 b6Var = new b6();
            b6Var.i = ouvVar2;
            b6Var.j = f84Var2;
            ng9Var.getClass();
            ouvVar2.k(b6Var, ng9Var);
            efgVar = b6Var;
        }
        uc50 uc50Var = new uc50(this, i, ouvVar, izsVar);
        efgVar.k(new a6e(efgVar, uc50Var, (byte) 0), ng9.INSTANCE);
        return ouvVar;
    }
}
