package defpackage;

import androidx.compose.foundation.lazy.layout.a;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class m0i extends a {
    public final pl1 a = new pl1((byte) 4);
    public igl b;

    public m0i(Function1 function1) {
        function1.invoke(this);
    }

    public static /* synthetic */ void e(m0i m0iVar, Object obj, Object obj2, y3e y3eVar, int i) {
        if ((i & 1) != 0) {
            obj = null;
        }
        if ((i & 2) != 0) {
            obj2 = null;
        }
        m0iVar.d(obj, obj2, y3eVar);
    }

    public static /* synthetic */ void g(m0i m0iVar, int i, Function1 function1, gh5 gh5Var, int i2) {
        if ((i2 & 2) != 0) {
            function1 = null;
        }
        m0iVar.f(i, function1, dy8.w, gh5Var);
    }

    public static /* synthetic */ void i(m0i m0iVar, String str, gh5 gh5Var, int i) {
        if ((i & 1) != 0) {
            str = null;
        }
        m0iVar.h(str, null, gh5Var);
    }

    @Override // androidx.compose.foundation.lazy.layout.a
    public final pl1 b() {
        return this.a;
    }

    public final void d(Object obj, Object obj2, y3e y3eVar) {
        byte b = 15;
        this.a.a(1, new l0i(obj != null ? new vz(obj, b) : null, new vz(obj2, b), new gh5(true, -857469575, new t71(y3eVar, (byte) 2))));
    }

    public final void f(int i, Function1 function1, Function1 function2, gh5 gh5Var) {
        this.a.a(i, new l0i(function1, function2, gh5Var));
    }

    public final void h(Object obj, gi6 gi6Var, gh5 gh5Var) {
        igl iglVar = this.b;
        if (iglVar == null) {
            iglVar = new igl();
            this.b = iglVar;
        }
        pl1 pl1Var = this.a;
        iglVar.b(pl1Var.b);
        d(obj, gi6Var, new gh5(true, -1588696110, new ni5(gh5Var, pl1Var.b)));
    }
}
