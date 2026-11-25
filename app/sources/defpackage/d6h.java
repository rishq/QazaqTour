package defpackage;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class d6h implements Function0 {
    public final /* synthetic */ byte b;
    public final f6h c;

    public /* synthetic */ d6h(f6h f6hVar, byte b) {
        this.b = b;
        this.c = f6hVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ox3 ox3Var;
        byte b = this.b;
        f6h f6hVar = this.c;
        switch (b) {
            case 0:
                return ml6.z(f6hVar);
            case 1:
                return f6hVar.J().getTypeParameters();
            case 2:
                dd5 dd5Var = r9c.a;
                beh behVar = f6hVar.b;
                if (!behVar.c()) {
                    cfh cfhVar = f6hVar.d;
                    ieh iehVar = cfhVar instanceof ieh ? (ieh) cfhVar : null;
                    return iehVar == null ? y9a.b : r9c.b(iehVar, r9c.h(f6hVar, wsa.j));
                }
                List<dos> list = behVar.f;
                ArrayList arrayList = new ArrayList(jz4.q(10, list));
                for (dos dosVar : list) {
                    dosVar.getClass();
                    arrayList.add((gos) dosVar);
                }
                return arrayList;
            default:
                if (Modifier.isStatic(f6hVar.J().getModifiers())) {
                    Method methodJ = f6hVar.J();
                    if (fos.H(f6hVar)) {
                        return new nx3(methodJ, false, fos.y(f6hVar));
                    }
                    ox3Var = new ox3((byte) 2, 6, methodJ, false);
                } else {
                    Method methodJ2 = f6hVar.J();
                    if (fos.H(f6hVar)) {
                        return new lx3(methodJ2, fos.y(f6hVar));
                    }
                    ox3Var = new ox3((byte) 0, 6, methodJ2, false);
                }
                return ox3Var;
        }
    }
}
