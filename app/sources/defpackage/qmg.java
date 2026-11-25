package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class qmg extends luk {
    public final kuk b;

    public qmg(kuk kukVar) {
        kukVar.getClass();
        this.b = kukVar;
    }

    @Override // defpackage.luk, defpackage.kuk
    public final Set a() {
        return this.b.a();
    }

    @Override // defpackage.luk, defpackage.kuk
    public final do4 c(ckl cklVar, y3n y3nVar) {
        cklVar.getClass();
        y3nVar.getClass();
        do4 do4VarC = this.b.c(cklVar, y3nVar);
        if (do4VarC != null) {
            x9l x9lVar = do4VarC instanceof x9l ? (x9l) do4VarC : null;
            if (x9lVar != null) {
                return x9lVar;
            }
            if (do4VarC instanceof b89) {
                return (b89) do4VarC;
            }
        }
        return null;
    }

    @Override // defpackage.luk, defpackage.kuk
    public final Collection e(g69 g69Var, Function1 function1) {
        Collection collection;
        g69Var.getClass();
        int i = g69.l & g69Var.b;
        g69 g69Var2 = i == 0 ? null : new g69(i, g69Var.a);
        if (g69Var2 == null) {
            collection = y9a.b;
        } else {
            Collection collectionE = this.b.e(g69Var2, function1);
            ArrayList arrayList = new ArrayList();
            for (Object obj : collectionE) {
                if (obj instanceof eo4) {
                    arrayList.add(obj);
                }
            }
            collection = arrayList;
        }
        return collection;
    }

    @Override // defpackage.luk, defpackage.kuk
    public final Set f() {
        return this.b.f();
    }

    @Override // defpackage.luk, defpackage.kuk
    public final Set g() {
        return this.b.g();
    }

    public final String toString() {
        return "Classes from " + this.b;
    }
}
