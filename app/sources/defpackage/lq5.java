package defpackage;

import java.util.Iterator;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public interface lq5 {
    static ebo O(lq5 lq5Var, lq5 lq5Var2) {
        if (lq5Var == null && lq5Var2 == null) {
            return ebo.d;
        }
        zgl zglVarK = lq5Var2 != null ? zgl.k(lq5Var2) : zgl.j();
        if (lq5Var != null) {
            Iterator it = lq5Var.c().iterator();
            while (it.hasNext()) {
                t(zglVarK, lq5Var2, lq5Var, (er2) it.next());
            }
        }
        return ebo.i(zglVarK);
    }

    static void t(zgl zglVar, lq5 lq5Var, lq5 lq5Var2, er2 er2Var) {
        if (!Objects.equals(er2Var, dcg.J0)) {
            zglVar.l(er2Var, lq5Var2.f(er2Var), lq5Var2.g(er2Var));
            return;
        }
        i8t i8tVar = (i8t) lq5Var2.b(er2Var, null);
        i8t i8tVar2 = (i8t) lq5Var.b(er2Var, null);
        jq5 jq5VarF = lq5Var2.f(er2Var);
        if (i8tVar == null) {
            i8tVar = i8tVar2;
        } else if (i8tVar2 != null) {
            gjk gjkVar = i8tVar2.a;
            s2l s2lVar = i8tVar2.b;
            int i = i8tVar2.c;
            gjk gjkVar2 = i8tVar.a;
            if (gjkVar2 != null) {
                gjkVar = gjkVar2;
            }
            s2l s2lVar2 = i8tVar.b;
            if (s2lVar2 != null) {
                s2lVar = s2lVar2;
            }
            int i2 = i8tVar.c;
            if (i2 != 0) {
                i = i2;
            }
            i8tVar = new i8t(gjkVar, s2lVar, i);
        }
        zglVar.l(er2Var, jq5VarF, i8tVar);
    }

    void a(e30 e30Var);

    Object b(er2 er2Var, Object obj);

    Set c();

    Set d(er2 er2Var);

    boolean e(er2 er2Var);

    jq5 f(er2 er2Var);

    Object g(er2 er2Var);

    Object h(er2 er2Var, jq5 jq5Var);
}
