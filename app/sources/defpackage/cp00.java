package defpackage;

import androidx.compose.runtime.b;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class cp00 {
    public final o210 a;
    public final uhl b = b.d(null, vlf.t);
    public final /* synthetic */ pp00 c;

    public cp00(pp00 pp00Var, o210 o210Var, String str) {
        this.c = pp00Var;
        this.a = o210Var;
    }

    public final bp00 a(Function1 function1, Function1 function2) {
        uhl uhlVar = this.b;
        bp00 bp00Var = (bp00) ((nqw) uhlVar).getValue();
        pp00 pp00Var = this.c;
        if (bp00Var == null) {
            Object objInvoke = function2.invoke(pp00Var.a.j0());
            Object objInvoke2 = function2.invoke(pp00Var.a.j0());
            o210 o210Var = this.a;
            af1 af1Var = (af1) o210Var.a.invoke(objInvoke2);
            af1Var.d();
            ip00 ip00Var = new ip00(pp00Var, objInvoke, af1Var, o210Var);
            bp00Var = new bp00(this, ip00Var, function1, function2);
            ((nqw) uhlVar).setValue(bp00Var);
            pp00Var.i.add(ip00Var);
        }
        bp00Var.d = function2;
        bp00Var.c = function1;
        bp00Var.c(pp00Var.f());
        return bp00Var;
    }
}
