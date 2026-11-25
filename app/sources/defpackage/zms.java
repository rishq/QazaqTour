package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class zms {
    public static final List a;
    public static final LinkedHashMap b;
    public static final LinkedHashMap c;
    public static final Map d;

    static {
        uos uosVar = tos.a;
        int i = 0;
        List listJ = iz4.j(uosVar.b(Boolean.TYPE), uosVar.b(Byte.TYPE), uosVar.b(Character.TYPE), uosVar.b(Double.TYPE), uosVar.b(Float.TYPE), uosVar.b(Integer.TYPE), uosVar.b(Long.TYPE), uosVar.b(Short.TYPE));
        a = listJ;
        List<ceh> list = listJ;
        int iA = rjk.a(jz4.q(10, list));
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
        for (ceh cehVar : list) {
            linkedHashMap.put(vbh.F(cehVar), vbh.G(cehVar));
        }
        b = linkedHashMap;
        List<ceh> list2 = a;
        int iA2 = rjk.a(jz4.q(10, list2));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iA2 >= 16 ? iA2 : 16);
        for (ceh cehVar2 : list2) {
            linkedHashMap2.put(vbh.G(cehVar2), vbh.F(cehVar2));
        }
        c = linkedHashMap2;
        List listJ2 = iz4.j(Function0.class, Function1.class, Function2.class, y3e.class, a4e.class, c4e.class, d4e.class, e4e.class, f4e.class, g4e.class, j3e.class, k3e.class, l3e.class, m3e.class, n3e.class, o3e.class, p3e.class, q3e.class, r3e.class, s3e.class, u3e.class, v3e.class, w3e.class);
        ArrayList arrayList = new ArrayList(jz4.q(10, listJ2));
        for (Object obj : listJ2) {
            int i2 = i + 1;
            if (i < 0) {
                iz4.p();
                throw null;
            }
            arrayList.add(new Pair((Class) obj, Integer.valueOf(i)));
            i = i2;
        }
        d = sjk.l(arrayList);
    }

    public static final jn4 a(Class cls) {
        cls.getClass();
        if (cls.isPrimitive()) {
            k530.l(fbu.i(cls, "Can't compute ClassId for primitive type: "));
            return null;
        }
        if (cls.isArray()) {
            k530.l(fbu.i(cls, "Can't compute ClassId for array type: "));
            return null;
        }
        if (cls.getEnclosingMethod() == null && cls.getEnclosingConstructor() == null && cls.getSimpleName().length() != 0) {
            Class<?> declaringClass = cls.getDeclaringClass();
            return declaringClass != null ? a(declaringClass).d(ckl.e(cls.getSimpleName())) : oie.L(new evd(cls.getName()));
        }
        evd evdVar = new evd(cls.getName());
        return new jn4(evdVar.b(), ta20.Y(evdVar.a.g()), true);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final String b(Class cls) {
        cls.getClass();
        if (!cls.isPrimitive()) {
            if (cls.isArray()) {
                String strReplace = cls.getName().replace(CoreConstants.DOT, '/');
                strReplace.getClass();
                return strReplace;
            }
            StringBuilder sb = new StringBuilder("L");
            String strReplace2 = cls.getName().replace(CoreConstants.DOT, '/');
            strReplace2.getClass();
            sb.append(strReplace2);
            sb.append(';');
            return sb.toString();
        }
        String name = cls.getName();
        switch (name.hashCode()) {
            case -1325958191:
                if (name.equals("double")) {
                    return "D";
                }
                break;
            case 104431:
                if (name.equals("int")) {
                    return "I";
                }
                break;
            case 3039496:
                if (name.equals("byte")) {
                    return "B";
                }
                break;
            case 3052374:
                if (name.equals("char")) {
                    return "C";
                }
                break;
            case 3327612:
                if (name.equals("long")) {
                    return "J";
                }
                break;
            case 3625364:
                if (name.equals("void")) {
                    return "V";
                }
                break;
            case 64711720:
                if (name.equals("boolean")) {
                    return "Z";
                }
                break;
            case 97526364:
                if (name.equals("float")) {
                    return "F";
                }
                break;
            case 109413500:
                if (name.equals("short")) {
                    return "S";
                }
                break;
        }
        k530.l(fbu.i(cls, "Unsupported primitive type: "));
        return null;
    }

    public static final List c(Type type) {
        type.getClass();
        if (!(type instanceof ParameterizedType)) {
            return y9a.b;
        }
        ParameterizedType parameterizedType = (ParameterizedType) type;
        if (parameterizedType.getOwnerType() != null) {
            return zlv.r(zlv.k(vlv.e(type, mxn.n), mxn.o));
        }
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        actualTypeArguments.getClass();
        return w52.X(actualTypeArguments);
    }

    public static final ClassLoader d(Class cls) {
        cls.getClass();
        ClassLoader classLoader = cls.getClassLoader();
        if (classLoader != null) {
            return classLoader;
        }
        ClassLoader systemClassLoader = ClassLoader.getSystemClassLoader();
        systemClassLoader.getClass();
        return systemClassLoader;
    }

    public static final Class e(Class cls) {
        cls.getClass();
        return (Class) c.get(cls);
    }
}
