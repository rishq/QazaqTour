package defpackage;

import android.content.ComponentName;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mf4 extends bl20 implements azv {
    public final e89 c;
    public final qd4 d;
    public final String e;
    public final tnt f;
    public final e6x g;
    public final g1s h;
    public final e1s i;

    public mf4(e89 e89Var, qd4 qd4Var, String str) {
        e89Var.getClass();
        str.getClass();
        this.c = e89Var;
        this.d = qd4Var;
        this.e = str;
        tnt tntVar = new tnt(a930.G(this));
        this.f = tntVar;
        e6x e6xVarO = al6.O(nf4.d);
        this.g = e6xVarO;
        this.h = oo3.s(e6xVarO);
        this.i = (e1s) tntVar.d;
    }

    @Override // defpackage.azv
    public final void A2() {
        B6(new gq3((byte) 27));
    }

    @Override // defpackage.azv
    public final void B(uh4 uh4Var) {
        String packageName;
        ComponentName componentName = uh4Var.a;
        if (componentName == null || (packageName = componentName.getPackageName()) == null) {
            packageName = uh4Var.b;
        }
        String str = packageName;
        if (str != null) {
            this.d.a.b(new lyv(str, uh4Var.c, null, uh4Var.d, ys0.Challenge, 146));
        }
    }

    public final void B6(Function1 function1) {
        e6x e6xVar;
        Object value;
        l3w l3wVar;
        tfg tfgVar;
        l3w l3wVar2 = ((nf4) this.h.b.getValue()).b;
        if (l3wVar2 instanceof k3w) {
            do {
                e6xVar = this.g;
                value = e6xVar.getValue();
                l3wVar = (l3w) function1.invoke(l3wVar2);
                tfgVar = ((nf4) value).a;
                l3wVar.getClass();
            } while (!e6xVar.k(value, new nf4(tfgVar, l3wVar)));
        }
    }

    @Override // defpackage.azv
    public final void E() {
        B6(new gq3((byte) 28));
    }

    @Override // defpackage.azv
    public final void W3() {
        B6(new gq3((byte) 25));
    }

    @Override // defpackage.azv
    public final void W4() {
        this.d.a.b(new iyv(null, 3));
    }

    @Override // defpackage.azv
    public final void W5() {
        B6(new gq3((byte) 24));
    }

    @Override // defpackage.azv
    public final void b2() {
        B6(new gq3((byte) 26));
    }
}
