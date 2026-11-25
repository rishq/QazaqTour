package defpackage;

import android.util.Log;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mhj implements lhj, mat {
    public final xp30 b;
    public final kvf c;
    public afj d;
    public Function1 e;
    public final kvf f;
    public final api g;

    public mhj(xp30 xp30Var) {
        kvf kvfVar = new kvf((byte) 21);
        xp30Var.getClass();
        this.b = xp30Var;
        this.c = kvfVar;
        this.e = new r3j((byte) 6);
        this.f = new kvf((byte) 6);
        this.g = new api(this, (byte) 10);
    }

    @Override // defpackage.lhj
    public final void e(kco kcoVar) {
        this.e = kcoVar;
    }

    @Override // defpackage.mat
    public final void f(fco fcoVar) {
        this.c.f(fcoVar);
    }

    @Override // defpackage.lhj
    public final void h(Function1 function1) {
        if (this.d != null) {
            Log.d("OpenTelemetry", "export() should only be called once.");
            return;
        }
        this.b.getClass();
        this.d = (afj) ((fco) function1).invoke(new od5((byte) 1));
    }
}
