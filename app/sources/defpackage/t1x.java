package defpackage;

import android.content.ComponentName;
import ch.qos.logback.classic.Level;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class t1x extends bl20 implements azv {
    public final e89 c;
    public final qf4 d;
    public final skd e;
    public final xib f;
    public final Long g;
    public final tnt h;
    public final e6x i;
    public final g1s j;
    public final e1s k;

    public t1x(e89 e89Var, qf4 qf4Var, skd skdVar, xib xibVar, Long l) {
        e89Var.getClass();
        this.c = e89Var;
        this.d = qf4Var;
        this.e = skdVar;
        this.f = xibVar;
        this.g = l;
        tnt tntVar = new tnt(a930.G(this));
        this.h = tntVar;
        e6x e6xVarO = al6.O(u1x.d);
        this.i = e6xVarO;
        this.j = oo3.s(e6xVarO);
        this.k = (e1s) tntVar.d;
    }

    @Override // defpackage.azv
    public final void A2() {
        C6(new o0x((byte) 1));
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
            this.f.a.b(new lyv(str, uh4Var.c, null, uh4Var.d, ys0.ParkPassport, 146));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object B6(yk6 yk6Var) {
        s1x s1xVar;
        if (yk6Var instanceof s1x) {
            s1xVar = (s1x) yk6Var;
            int i = s1xVar.k;
            if ((i & Level.ALL_INT) != 0) {
                s1xVar.k = i - Level.ALL_INT;
            } else {
                s1xVar = new s1x(this, yk6Var);
            }
        } else {
            s1xVar = new s1x(this, yk6Var);
        }
        Object objB = s1xVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = s1xVar.k;
        if (i2 == 0) {
            hzg.W(objB);
            s1xVar.h = this;
            s1xVar.k = 1;
            objB = this.d.a.b(ggc.CopyStickerFromActivityShare, s1xVar);
            if (objB == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            this = s1xVar.h;
            hzg.W(objB);
        }
        boolean zBooleanValue = ((Boolean) objB).booleanValue();
        vyv[] vyvVarArr = {nyv.e, qyv.e, ryv.e, pyv.e, uyv.e, syv.e};
        tfg tfgVarA = this.c.a(false, true, false, zBooleanValue, zBooleanValue);
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < 6; i3++) {
            vyv vyvVar = vyvVarArr[i3];
            if (tfgVarA.b.contains(vyvVar)) {
                arrayList.add(vyvVar);
            }
        }
        return isg.c0(arrayList);
    }

    public final void C6(Function1 function1) {
        e6x e6xVar;
        Object value;
        l3w l3wVar;
        tfg tfgVar;
        l3w l3wVar2 = ((u1x) this.j.b.getValue()).b;
        if (l3wVar2 instanceof k3w) {
            do {
                e6xVar = this.i;
                value = e6xVar.getValue();
                l3wVar = (l3w) function1.invoke(l3wVar2);
                tfgVar = ((u1x) value).a;
                l3wVar.getClass();
            } while (!e6xVar.k(value, new u1x(tfgVar, l3wVar)));
        }
    }

    @Override // defpackage.azv
    public final void E() {
        C6(new o0x((byte) 3));
    }

    @Override // defpackage.azv
    public final void W3() {
        C6(new o0x((byte) 5));
    }

    @Override // defpackage.azv
    public final void W4() {
        this.f.a.b(new iyv(null, 3));
    }

    @Override // defpackage.azv
    public final void W5() {
        C6(new o0x((byte) 4));
    }

    @Override // defpackage.azv
    public final void b2() {
        C6(new o0x((byte) 2));
    }
}
