package defpackage;

import androidx.compose.runtime.b;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class hb1 {
    public final o210 a;
    public final Object b;
    public final ue1 c;
    public final uhl d;
    public final uhl e;
    public final lil f;
    public final qzw g;
    public final af1 h;
    public final af1 i;
    public final af1 j;
    public final af1 k;

    public hb1(Object obj, o210 o210Var, Object obj2) {
        this.a = o210Var;
        this.b = obj2;
        ue1 ue1Var = new ue1(o210Var, obj, null, 60);
        this.c = ue1Var;
        Boolean bool = Boolean.FALSE;
        vlf vlfVar = vlf.t;
        this.d = b.d(bool, vlfVar);
        this.e = b.d(obj, vlfVar);
        this.f = new lil();
        this.g = new qzw(3, obj2);
        af1 af1Var = ue1Var.d;
        boolean z = af1Var instanceof we1;
        af1 af1Var2 = z ? cn3.e : af1Var instanceof xe1 ? cn3.f : af1Var instanceof ye1 ? cn3.g : cn3.h;
        this.h = af1Var2;
        af1 af1Var3 = z ? cn3.a : af1Var instanceof xe1 ? cn3.b : af1Var instanceof ye1 ? cn3.c : cn3.d;
        this.i = af1Var3;
        this.j = af1Var2;
        this.k = af1Var3;
    }

    public static Object b(hb1 hb1Var, Object obj, te1 te1Var, Function1 function1, Continuation continuation, int i) {
        if ((i & 2) != 0) {
            te1Var = hb1Var.g;
        }
        te1 te1Var2 = te1Var;
        Object objInvoke = hb1Var.a.b.invoke(hb1Var.c.d);
        if ((i & 8) != 0) {
            function1 = null;
        }
        return hb1Var.a(obj, te1Var2, objInvoke, function1, continuation);
    }

    public final Object a(Object obj, te1 te1Var, Object obj2, Function1 function1, Continuation continuation) {
        Object objE = e();
        o210 o210Var = this.a;
        return lil.a(this.f, new eb1(this, obj2, new aey(te1Var, o210Var, objE, obj, (af1) o210Var.a.invoke(obj2)), this.c.e, function1, null), continuation);
    }

    public final Object c(Object obj) {
        af1 af1Var = this.h;
        af1 af1Var2 = this.j;
        boolean zF = Intrinsics.f(af1Var2, af1Var);
        af1 af1Var3 = this.k;
        if (!zF || !Intrinsics.f(af1Var3, this.i)) {
            o210 o210Var = this.a;
            af1 af1Var4 = (af1) o210Var.a.invoke(obj);
            int iB = af1Var4.b();
            boolean z = false;
            for (int i = 0; i < iB; i++) {
                if (af1Var4.a(i) < af1Var2.a(i) || af1Var4.a(i) > af1Var3.a(i)) {
                    af1Var4.e(i, ixr.c(af1Var4.a(i), af1Var2.a(i), af1Var3.a(i)));
                    z = true;
                }
            }
            if (z) {
                return o210Var.b.invoke(af1Var4);
            }
        }
        return obj;
    }

    public final void d() {
        ue1 ue1Var = this.c;
        ue1Var.d.d();
        ue1Var.e = Long.MIN_VALUE;
        ((nqw) this.d).setValue(Boolean.FALSE);
    }

    public final Object e() {
        return ((nqw) this.c.c).getValue();
    }

    public final Object f(Object obj, Continuation continuation) {
        Object objA = lil.a(this.f, new fb1(this, obj, null), continuation);
        return objA == vo6.COROUTINE_SUSPENDED ? objA : Unit.a;
    }

    public final Object g(lwx lwxVar) {
        Object objA = lil.a(this.f, new gb1(this, null, (byte) 0), lwxVar);
        return objA == vo6.COROUTINE_SUSPENDED ? objA : Unit.a;
    }

    public /* synthetic */ hb1(Object obj, o210 o210Var, Object obj2, int i) {
        this(obj, o210Var, (i & 4) != 0 ? null : obj2);
    }
}
