package defpackage;

import java.util.Arrays;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class oua {
    public static final oua a = new oua();
    public static final uta b = uta.b;
    public static final bta c = new bta(ckl.g(String.format(pta.ERROR_CLASS.getDebugText(), Arrays.copyOf(new Object[]{"unknown class"}, 1))));
    public static final jua d = c(mua.CYCLIC_SUPERTYPES, new String[0]);
    public static final jua e = c(mua.ERROR_PROPERTY_TYPE, new String[0]);
    public static final Set f = luv.b(new vta());

    public static final fua a(gua guaVar, boolean z, String... strArr) {
        guaVar.getClass();
        return z ? new esy(guaVar, (String[]) Arrays.copyOf(strArr, strArr.length)) : new fua(guaVar, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public static final fua b(gua guaVar, String... strArr) {
        guaVar.getClass();
        return a(guaVar, false, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public static final jua c(mua muaVar, String... strArr) {
        muaVar.getClass();
        y9a y9aVar = y9a.b;
        String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
        y9aVar.getClass();
        return e(muaVar, y9aVar, d(muaVar, (String[]) Arrays.copyOf(strArr2, strArr2.length)), (String[]) Arrays.copyOf(strArr2, strArr2.length));
    }

    public static lua d(mua muaVar, String... strArr) {
        muaVar.getClass();
        return new lua(muaVar, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public static jua e(mua muaVar, List list, y210 y210Var, String... strArr) {
        muaVar.getClass();
        list.getClass();
        return new jua(y210Var, b(gua.ERROR_TYPE_SCOPE, y210Var.toString()), muaVar, list, false, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public static final boolean f(eh8 eh8Var) {
        if (eh8Var != null) {
            return (eh8Var instanceof bta) || (eh8Var.h() instanceof bta) || eh8Var == b;
        }
        return false;
    }
}
