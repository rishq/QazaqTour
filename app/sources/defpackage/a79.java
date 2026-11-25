package defpackage;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.ServiceConfigurationError;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class a79 {
    public static final z69 a;
    public static final z69 b;
    public static final z69 c;
    public static final z69 d;
    public static final z69 e;
    public static final z69 f;
    public static final z69 g;
    public static final z69 h;
    public static final z69 i;
    public static final Set j;
    public static final Map k;
    public static final z69 l;
    public static final c56 m;
    public static final c66 n;
    public static final ug5 o;
    public static final fal p;
    public static final HashMap q;

    static {
        uo20 uo20Var = uo20.c;
        z69 z69Var = new z69(uo20Var, (byte) 0);
        a = z69Var;
        vo20 vo20Var = vo20.c;
        z69 z69Var2 = new z69(vo20Var, (byte) 1);
        b = z69Var2;
        wo20 wo20Var = wo20.c;
        z69 z69Var3 = new z69(wo20Var, (byte) 2);
        c = z69Var3;
        ro20 ro20Var = ro20.c;
        byte b2 = 3;
        z69 z69Var4 = new z69(ro20Var, b2);
        d = z69Var4;
        xo20 xo20Var = xo20.c;
        z69 z69Var5 = new z69(xo20Var, (byte) 4);
        e = z69Var5;
        to20 to20Var = to20.c;
        z69 z69Var6 = new z69(to20Var, (byte) 5);
        f = z69Var6;
        qo20 qo20Var = qo20.c;
        z69 z69Var7 = new z69(qo20Var, (byte) 6);
        g = z69Var7;
        so20 so20Var = so20.c;
        z69 z69Var8 = new z69(so20Var, (byte) 7);
        h = z69Var8;
        yo20 yo20Var = yo20.c;
        z69 z69Var9 = new z69(yo20Var, (byte) 8);
        i = z69Var9;
        j = Collections.unmodifiableSet(w52.a0(new zt8[]{z69Var, z69Var2, z69Var4, z69Var6}));
        HashMap map = new HashMap(6);
        map.put(z69Var2, 0);
        map.put(z69Var, 0);
        map.put(z69Var4, 1);
        map.put(z69Var3, 1);
        map.put(z69Var5, 2);
        k = Collections.unmodifiableMap(map);
        l = z69Var5;
        m = new c56(b2);
        n = new c66(b2);
        o = new ug5();
        try {
            Iterator it = Arrays.asList(new fal[0]).iterator();
            p = it.hasNext() ? (fal) it.next() : fal.a;
            HashMap map2 = new HashMap();
            q = map2;
            map2.put(uo20Var, z69Var);
            map2.put(vo20Var, z69Var2);
            map2.put(wo20Var, z69Var3);
            map2.put(ro20Var, z69Var4);
            map2.put(xo20Var, z69Var5);
            map2.put(to20Var, z69Var6);
            map2.put(qo20Var, z69Var7);
            map2.put(so20Var, z69Var8);
            map2.put(yo20Var, z69Var9);
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003a  */
    public static /* synthetic */ void a(int i2) {
        String str = i2 != 16 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i2 != 16 ? 3 : 2];
        if (i2 != 1 && i2 != 3 && i2 != 5 && i2 != 7) {
            switch (i2) {
                case 9:
                    objArr[0] = "from";
                    break;
                case 10:
                case 12:
                    objArr[0] = "first";
                    break;
                case 11:
                case 13:
                    objArr[0] = "second";
                    break;
                case 14:
                case 15:
                    objArr[0] = "visibility";
                    break;
                case 16:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities";
                    break;
                default:
                    objArr[0] = "what";
                    break;
            }
        } else {
            objArr[0] = "from";
        }
        if (i2 != 16) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities";
        } else {
            objArr[1] = "toDescriptorVisibility";
        }
        switch (i2) {
            case 2:
            case 3:
                objArr[2] = "isVisibleIgnoringReceiver";
                break;
            case 4:
            case 5:
                objArr[2] = "isVisibleWithAnyReceiver";
                break;
            case 6:
            case 7:
                objArr[2] = "inSameFile";
                break;
            case 8:
            case 9:
                objArr[2] = "findInvisibleMember";
                break;
            case 10:
            case 11:
                objArr[2] = "compareLocal";
                break;
            case 12:
            case 13:
                objArr[2] = "compare";
                break;
            case 14:
                objArr[2] = "isPrivate";
                break;
            case 15:
                objArr[2] = "toDescriptorVisibility";
                break;
            case 16:
                break;
            default:
                objArr[2] = "isVisible";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i2 == 16) {
            throw new IllegalStateException(str2);
        }
    }

    public static Integer b(zt8 zt8Var, zt8 zt8Var2) {
        if (zt8Var == null) {
            a(12);
            throw null;
        }
        dp20 dp20Var = zt8Var.a;
        if (zt8Var2 == null) {
            a(13);
            throw null;
        }
        dp20 dp20Var2 = zt8Var2.a;
        Integer numA = dp20Var.a(dp20Var2);
        if (numA != null) {
            return numA;
        }
        Integer numA2 = dp20Var2.a(dp20Var);
        if (numA2 != null) {
            return Integer.valueOf(-numA2.intValue());
        }
        return null;
    }

    public static jh8 c(f3s f3sVar, fw3 fw3Var, eh8 eh8Var) {
        jh8 jh8VarC;
        if (fw3Var == null) {
            a(8);
            throw null;
        }
        for (jh8 jh8Var = (jh8) fw3Var.q0(); jh8Var != null && jh8Var.getVisibility() != f; jh8Var = (jh8) w69.i(jh8Var, jh8.class, true)) {
            if (!jh8Var.getVisibility().a(f3sVar, jh8Var, eh8Var)) {
                return jh8Var;
            }
        }
        if (!(fw3Var instanceof p210) || (jh8VarC = c(f3sVar, ((p210) fw3Var).A0(), eh8Var)) == null) {
            return null;
        }
        return jh8VarC;
    }

    public static boolean d(eh8 eh8Var, eh8 eh8Var2) {
        e3o e3oVarE = w69.e(eh8Var2);
        return e3oVarE != e3o.s && e3oVarE == w69.e(eh8Var);
    }

    public static boolean e(zt8 zt8Var) {
        if (zt8Var != null) {
            return zt8Var == a || zt8Var == b;
        }
        a(14);
        throw null;
    }

    public static boolean f(fw3 fw3Var, eh8 eh8Var) {
        return c(n, fw3Var, eh8Var) == null;
    }

    public static zt8 g(dp20 dp20Var) {
        if (dp20Var == null) {
            a(15);
            throw null;
        }
        zt8 zt8Var = (zt8) q.get(dp20Var);
        if (zt8Var != null) {
            return zt8Var;
        }
        i1f.i(dp20Var, "Inapplicable visibility: ");
        return null;
    }
}
