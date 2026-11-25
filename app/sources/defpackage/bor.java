package defpackage;

import androidx.compose.runtime.b;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class bor {
    public final h2i a;

    public bor(Function0 function0) {
        this.a = new h2i(function0);
    }

    public cor a(Object obj) {
        return new cor(this, obj, obj == null, null, true);
    }

    public ec20 b() {
        return this.a;
    }

    public final ec20 c(cor corVar, ec20 ec20Var) {
        ec20 ec20Var2 = null;
        ec20Var2 = null;
        ec20Var2 = null;
        ec20Var2 = null;
        ec20Var2 = null;
        ec20Var2 = null;
        if (ec20Var instanceof jx9) {
            if (corVar.d) {
                jx9 jx9Var = (jx9) ec20Var;
                ((nqw) jx9Var.b()).setValue(corVar.a());
                ec20Var2 = jx9Var;
            }
        } else if (ec20Var instanceof e7x) {
            if ((corVar.b || corVar.e != null) && !corVar.d) {
                e7x e7xVar = (e7x) ec20Var;
                if (Intrinsics.f(corVar.a(), e7xVar.a)) {
                    ec20Var2 = e7xVar;
                }
            }
        } else if (ec20Var instanceof wm5) {
            corVar.getClass();
        }
        if (ec20Var2 != null) {
            return ec20Var2;
        }
        if (!corVar.d) {
            return new e7x(corVar.a());
        }
        Object obj = corVar.e;
        oqw oqwVar = corVar.c;
        if (oqwVar == null) {
            oqwVar = vlf.t;
        }
        return new jx9(b.d(obj, oqwVar));
    }
}
