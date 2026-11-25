package defpackage;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public abstract class m5h {
    public static final l5h a;
    public static final l5h b;
    public static final l5h c;
    public static final HashMap d;

    static {
        g7h g7hVar = g7h.c;
        l5h l5hVar = new l5h(g7hVar, (byte) 0);
        a = l5hVar;
        i7h i7hVar = i7h.c;
        l5h l5hVar2 = new l5h(i7hVar, (byte) 1);
        b = l5hVar2;
        h7h h7hVar = h7h.c;
        l5h l5hVar3 = new l5h(h7hVar, (byte) 2);
        c = l5hVar3;
        HashMap map = new HashMap();
        d = map;
        map.put(g7hVar, l5hVar);
        map.put(i7hVar, l5hVar2);
        map.put(h7hVar, l5hVar3);
    }

    public static boolean a(jh8 jh8Var, eh8 eh8Var) {
        if (jh8Var != null) {
            nro nroVar = (nro) w69.i(jh8Var, nro.class, false);
            nro nroVar2 = (nro) w69.i(eh8Var, nro.class, false);
            return (nroVar2 == null || nroVar == null || !((oro) nroVar).g.equals(((oro) nroVar2).g)) ? false : true;
        }
        Object[] objArr = new Object[3];
        switch (2) {
            case 1:
                objArr[0] = "from";
                break;
            case 2:
                objArr[0] = "first";
                break;
            case 3:
                objArr[0] = "second";
                break;
            case 4:
                objArr[0] = "visibility";
                break;
            case 5:
            case 6:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities";
                break;
            default:
                objArr[0] = "what";
                break;
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities";
        objArr[2] = "areInSamePackage";
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    public static boolean b(f3s f3sVar, jh8 jh8Var, eh8 eh8Var) {
        jh8 jh8VarR;
        if (jh8Var instanceof fw3) {
            jh8VarR = w69.r((fw3) jh8Var);
        } else {
            int i = w69.a;
            jh8VarR = jh8Var;
        }
        if (a(jh8VarR, eh8Var)) {
            return true;
        }
        return a79.c.a(f3sVar, jh8Var, eh8Var);
    }
}
