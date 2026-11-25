package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class xa20 {
    public static final evd a = new evd("kotlin.jvm.JvmStatic");
    public static final String b;

    static {
        StringBuilder sb = new StringBuilder();
        z4e z4eVar = z4e.d;
        sb.append(z4eVar.a.a.a);
        sb.append(CoreConstants.DOT);
        sb.append(z4eVar.b);
        b = sb.toString();
    }

    public static final dos a(aeh aehVar) {
        if (aehVar instanceof kyh) {
            return a(((kyh) aehVar).s());
        }
        if (aehVar instanceof dos) {
            return (dos) aehVar;
        }
        if (aehVar instanceof hw3) {
            aeh aehVarCompute = ((hw3) aehVar).compute();
            if (aehVarCompute == aehVar) {
                aehVarCompute = null;
            }
            if (aehVarCompute != null) {
                return a(aehVarCompute);
            }
        }
        return null;
    }

    public static final gos b(Object obj) {
        if (obj instanceof gos) {
            return (gos) obj;
        }
        if (obj instanceof u4e) {
            aeh aehVarCompute = ((u4e) obj).compute();
            if (aehVarCompute instanceof gos) {
                return (gos) aehVarCompute;
            }
        }
        return null;
    }

    public static final ios c(Object obj) {
        if (obj instanceof kyh) {
            return c(((kyh) obj).s());
        }
        if (obj instanceof ios) {
            return (ios) obj;
        }
        if (obj instanceof okr) {
            aeh aehVarCompute = ((okr) obj).compute();
            if (aehVarCompute == obj) {
                aehVarCompute = null;
            }
            if (aehVarCompute != null) {
                return c(aehVarCompute);
            }
        }
        return null;
    }

    public static final List d(bf1 bf1Var) {
        Annotation annotationP;
        bf1Var.getClass();
        zg1<hg1> annotations = bf1Var.getAnnotations();
        ArrayList arrayList = new ArrayList();
        for (hg1 hg1Var : annotations) {
            ysw yswVarC = hg1Var.c();
            if (yswVarC instanceof xms) {
                annotationP = ((xms) yswVarC).b;
            } else if (yswVarC instanceof oeu) {
                pns pnsVar = ((oeu) yswVarC).b;
                ans ansVar = pnsVar instanceof ans ? (ans) pnsVar : null;
                annotationP = ansVar != null ? ansVar.b() : null;
            } else {
                annotationP = p(hg1Var);
            }
            if (annotationP != null) {
                arrayList.add(annotationP);
            }
        }
        return t(arrayList);
    }

    public static final Class e(Class cls) {
        cls.getClass();
        return Array.newInstance((Class<?>) cls, 0).getClass();
    }

    public static final Object f(Type type) {
        type.getClass();
        if (type instanceof Class) {
            Class cls = (Class) type;
            if (cls.isPrimitive()) {
                if (cls.equals(Boolean.TYPE)) {
                    return Boolean.FALSE;
                }
                if (cls.equals(Character.TYPE)) {
                    return (char) 0;
                }
                if (cls.equals(Byte.TYPE)) {
                    return (byte) 0;
                }
                if (cls.equals(Short.TYPE)) {
                    return (short) 0;
                }
                if (cls.equals(Integer.TYPE)) {
                    return 0;
                }
                if (cls.equals(Float.TYPE)) {
                    return Float.valueOf(0.0f);
                }
                if (cls.equals(Long.TYPE)) {
                    return 0L;
                }
                if (cls.equals(Double.TYPE)) {
                    return Double.valueOf(0.0d);
                }
                if (cls.equals(Void.TYPE)) {
                    k530.f("Parameter with void type is illegal");
                    return null;
                }
                qfu.k(type, "Unknown primitive: ");
            }
        }
        return null;
    }

    public static final cw3 g(Class cls, p79 p79Var, she sheVar, dkl dklVar, p410 p410Var, mb3 mb3Var, Function2 function2) {
        List list;
        cls.getClass();
        sheVar.getClass();
        dklVar.getClass();
        mb3Var.getClass();
        neu neuVarA = y9l.a(cls);
        if (sheVar instanceof xlr) {
            list = ((xlr) sheVar).j;
        } else {
            if (!(sheVar instanceof emr)) {
                lr6.i(sheVar, "Unsupported message: ");
                return null;
            }
            list = ((emr) sheVar).j;
        }
        List list2 = list;
        b79 b79Var = neuVarA.a;
        z9l z9lVar = b79Var.b;
        of20 of20Var = of20.b;
        list2.getClass();
        return (cw3) function2.invoke(new cuk(new iu(b79Var, dklVar, z9lVar, p410Var, of20Var, mb3Var, p79Var, null, list2)), sheVar);
    }

    public static final e3s h(t49 t49Var) {
        x9l x9lVarB0;
        t49Var.getClass();
        fw3 fw3VarI = t49Var.I();
        if (!t49Var.C().c() || !r9c.f(t49Var)) {
            if (t49Var.C().c() && !r9c.f(t49Var)) {
                cfh cfhVarB = t49Var.B();
                ieh iehVar = cfhVarB instanceof ieh ? (ieh) cfhVarB : null;
                if (iehVar != null && (x9lVarB0 = iehVar.b0()) != null) {
                    return x9lVarB0.f0();
                }
            } else {
                if (fw3VarI instanceof n96) {
                    return ((s4e) ((n96) fw3VarI)).l;
                }
                if (fw3VarI.A() != null) {
                    eh8 eh8VarH = fw3VarI.h();
                    eh8VarH.getClass();
                    return ((x9l) eh8VarH).f0();
                }
            }
        }
        return null;
    }

    public static final boolean i(fgh fghVar) {
        fghVar.getClass();
        peh pehVarO = fghVar.o();
        ieh iehVar = pehVarO instanceof ieh ? (ieh) pehVarO : null;
        if (iehVar != null && iehVar.z()) {
            xjh xjhVarC0 = iehVar.c0();
            if ((xjhVarC0 != null ? xjhVarC0.e() : null) != null) {
                return true;
            }
        }
        return false;
    }

    public static final boolean j(ceh cehVar) {
        Method declaredMethod;
        Class<?> componentType;
        Annotation annotation;
        Object objInvoke;
        Class clsE = vbh.E(cehVar);
        try {
            declaredMethod = clsE.getDeclaredMethod("value", (Class[]) Arrays.copyOf(new Class[0], 0));
        } catch (NoSuchMethodException unused) {
            declaredMethod = null;
        }
        if (declaredMethod != null && (componentType = declaredMethod.getReturnType().getComponentType()) != null && componentType.isAnnotation()) {
            Annotation[] annotations = componentType.getAnnotations();
            annotations.getClass();
            int length = annotations.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    annotation = null;
                    break;
                }
                annotation = annotations[i];
                if (vbh.E(vbh.A(annotation)).getName().equals(bbh.g.a.a)) {
                    break;
                }
                i++;
            }
            if (annotation != null && (objInvoke = vbh.E(vbh.A(annotation)).getMethod("value", null).invoke(annotation, null)) != null) {
                return clsE.equals(objInvoke);
            }
        }
        return false;
    }

    public static final boolean k(fgh fghVar) {
        fghVar.getClass();
        if (fghVar.f()) {
            return true;
        }
        p3 p3Var = (p3) fghVar;
        p3 p3VarM = p3Var.M();
        if (p3VarM != null && k(p3VarM)) {
            return true;
        }
        if (p3Var.C()) {
            return false;
        }
        peh pehVarO = fghVar.o();
        if (pehVarO instanceof igh) {
            List upperBounds = ((igh) pehVarO).getUpperBounds();
            if (!(upperBounds instanceof Collection) || !upperBounds.isEmpty()) {
                Iterator it = upperBounds.iterator();
                while (it.hasNext()) {
                    if (k((fgh) it.next())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final Class l(ClassLoader classLoader, jn4 jn4Var, int i) {
        classLoader.getClass();
        jn4Var.getClass();
        fvd fvdVar = jn4Var.a().a;
        String str = fvdVar.a;
        Integer intOrNull = StringsKt.toIntOrNull(StringsKt.j0(str, b, str));
        if (intOrNull != null) {
            int iIntValue = intOrNull.intValue();
            w4e w4eVar = w4e.d;
            return l(classLoader, new jn4(w4eVar.a, w4eVar.a(iIntValue + 1)), i);
        }
        String str2 = v6h.a;
        jn4 jn4VarG = v6h.g(fvdVar);
        if (jn4VarG == null) {
            jn4VarG = jn4Var;
        }
        if (!jn4VarG.equals(jn4Var)) {
            classLoader = zms.d(Unit.class);
        }
        String str3 = jn4VarG.a.a.a;
        String str4 = jn4VarG.b.a.a;
        if (Intrinsics.f(str3, "kotlin")) {
            switch (str4.hashCode()) {
                case -901856463:
                    if (str4.equals("BooleanArray")) {
                        return boolean[].class;
                    }
                    break;
                case -763279523:
                    if (str4.equals("ShortArray")) {
                        return short[].class;
                    }
                    break;
                case -755911549:
                    if (str4.equals("CharArray")) {
                        return char[].class;
                    }
                    break;
                case -74930671:
                    if (str4.equals("ByteArray")) {
                        return byte[].class;
                    }
                    break;
                case 22374632:
                    if (str4.equals("DoubleArray")) {
                        return double[].class;
                    }
                    break;
                case 63537721:
                    if (str4.equals("Array")) {
                        return Object[].class;
                    }
                    break;
                case 601811914:
                    if (str4.equals("IntArray")) {
                        return int[].class;
                    }
                    break;
                case 948852093:
                    if (str4.equals("FloatArray")) {
                        return float[].class;
                    }
                    break;
                case 2104330525:
                    if (str4.equals("LongArray")) {
                        return long[].class;
                    }
                    break;
            }
        }
        StringBuilder sb = new StringBuilder();
        if (i > 0) {
            for (int i2 = 0; i2 < i; i2++) {
                sb.append("[");
            }
            sb.append("L");
        }
        if (str3.length() > 0) {
            sb.append(str3.concat("."));
        }
        sb.append(c.r(str4, CoreConstants.DOT, CoreConstants.DOLLAR));
        if (i > 0) {
            sb.append(";");
        }
        return eo1.N(classLoader, sb.toString());
    }

    public static final ijc m(ClassLoader classLoader, String str, boolean z) {
        Class clsN;
        classLoader.getClass();
        str.getClass();
        tab tabVarO = o(str);
        List<String> listJ = tabVarO.j();
        ArrayList arrayList = new ArrayList(jz4.q(10, listJ));
        for (String str2 : listJ) {
            arrayList.add(n(classLoader, str2, 0, str2.length()));
        }
        if (z) {
            String strK = tabVarO.k();
            clsN = n(classLoader, strK, 0, strK.length());
        } else {
            clsN = null;
        }
        return new ijc(arrayList, clsN);
    }

    public static final Class n(ClassLoader classLoader, String str, int i, int i2) throws ClassNotFoundException {
        char cCharAt = str.charAt(i);
        if (cCharAt == 'F') {
            return Float.TYPE;
        }
        if (cCharAt == 'L') {
            String strReplace = str.substring(i + 1, i2 - 1).replace('/', CoreConstants.DOT);
            strReplace.getClass();
            Class<?> clsLoadClass = classLoader.loadClass(strReplace);
            clsLoadClass.getClass();
            return clsLoadClass;
        }
        if (cCharAt == 'S') {
            return Short.TYPE;
        }
        if (cCharAt == 'V') {
            Class cls = Void.TYPE;
            cls.getClass();
            return cls;
        }
        if (cCharAt == 'I') {
            return Integer.TYPE;
        }
        if (cCharAt == 'J') {
            return Long.TYPE;
        }
        if (cCharAt == 'Z') {
            return Boolean.TYPE;
        }
        if (cCharAt == '[') {
            return e(n(classLoader, str, i + 1, i2));
        }
        switch (cCharAt) {
            case 'B':
                return Byte.TYPE;
            case 'C':
                return Character.TYPE;
            case 'D':
                return Double.TYPE;
            default:
                throw new zo6("Unknown type prefix in the method signature: ".concat(str));
        }
    }

    public static final tab o(String str) {
        int iQ;
        str.getClass();
        ArrayList arrayList = new ArrayList();
        int i = 1;
        while (str.charAt(i) != ')') {
            int i2 = i;
            while (str.charAt(i2) == '[') {
                i2++;
            }
            char cCharAt = str.charAt(i2);
            if (StringsKt.M("VZCBSIFJD", cCharAt)) {
                iQ = i2 + 1;
            } else {
                if (cCharAt != 'L') {
                    throw new zo6("Unknown type prefix in the method signature: ".concat(str));
                }
                iQ = StringsKt.Q(str, ';', i, 4) + 1;
            }
            arrayList.add(str.substring(i, iQ));
            i = iQ;
        }
        return new tab(arrayList, str.substring(i + 1));
    }

    public static final Annotation p(hg1 hg1Var) {
        x9l x9lVarD = y69.d(hg1Var);
        Class clsQ = x9lVarD != null ? q(x9lVarD) : null;
        if (clsQ == null) {
            clsQ = null;
        }
        if (clsQ == null) {
            return null;
        }
        Set<Map.Entry> setEntrySet = hg1Var.d().entrySet();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : setEntrySet) {
            ckl cklVar = (ckl) entry.getKey();
            Object objR = r((z66) entry.getValue(), zms.d(clsQ));
            Pair pair = objR != null ? new Pair(cklVar.b(), objR) : null;
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        return (Annotation) mwr.E(clsQ, sjk.l(arrayList));
    }

    public static final Class q(x9l x9lVar) {
        ysw yswVarC = x9lVar.c();
        yswVarC.getClass();
        if (yswVarC instanceof olh) {
            return ((olh) yswVarC).b.a;
        }
        if (yswVarC instanceof oeu) {
            pns pnsVar = ((oeu) yswVarC).b;
            pnsVar.getClass();
            return ((kns) pnsVar).b();
        }
        jn4 jn4VarF = y69.f(x9lVar);
        if (jn4VarF == null) {
            return null;
        }
        return l(zms.d(x9lVar.getClass()), jn4VarF, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object r(z66 z66Var, ClassLoader classLoader) {
        vmh vmhVarC;
        Class clsL;
        if (z66Var instanceof xg1) {
            return p((hg1) ((xg1) z66Var).b());
        }
        int i = 0;
        if (z66Var instanceof p52) {
            p52 p52Var = (p52) z66Var;
            x410 x410Var = p52Var instanceof x410 ? (x410) p52Var : null;
            if (x410Var != null && (vmhVarC = x410Var.c()) != null) {
                Iterable iterable = (Iterable) p52Var.b();
                ArrayList arrayList = new ArrayList(jz4.q(10, iterable));
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(r((z66) it.next(), classLoader));
                }
                ckl cklVar = zkh.e;
                do4 do4VarC = vmhVarC.c0().C();
                l5r l5rVarS = do4VarC == null ? null : zkh.s(do4VarC);
                switch (l5rVarS == null ? -1 : wa20.a[l5rVarS.ordinal()]) {
                    case -1:
                        if (!zkh.z(vmhVarC)) {
                            bwm.m(vmhVarC, "Not an array type: ");
                            return null;
                        }
                        vmh vmhVarB = ((c410) CollectionsKt.x0(vmhVarC.R())).b();
                        vmhVarB.getClass();
                        do4 do4VarC2 = vmhVarB.c0().C();
                        x9l x9lVar = do4VarC2 instanceof x9l ? (x9l) do4VarC2 : null;
                        if (x9lVar == null) {
                            lr6.i(vmhVarB, "Not a class type: ");
                            return null;
                        }
                        if (zkh.I(vmhVarB)) {
                            int size = ((List) p52Var.b()).size();
                            String[] strArr = new String[size];
                            while (i < size) {
                                Object obj = arrayList.get(i);
                                obj.getClass();
                                strArr[i] = obj;
                                i++;
                            }
                            return strArr;
                        }
                        if (zkh.b(x9lVar, j2x.Q)) {
                            int size2 = ((List) p52Var.b()).size();
                            Class[] clsArr = new Class[size2];
                            while (i < size2) {
                                Object obj2 = arrayList.get(i);
                                obj2.getClass();
                                clsArr[i] = obj2;
                                i++;
                            }
                            return clsArr;
                        }
                        jn4 jn4VarF = y69.f(x9lVar);
                        if (jn4VarF != null && (clsL = l(classLoader, jn4VarF, 0)) != null) {
                            Object objNewInstance = Array.newInstance((Class<?>) clsL, ((List) p52Var.b()).size());
                            objNewInstance.getClass();
                            Object[] objArr = (Object[]) objNewInstance;
                            int size3 = arrayList.size();
                            while (i < size3) {
                                objArr[i] = arrayList.get(i);
                                i++;
                            }
                            return objArr;
                        }
                        break;
                    case 0:
                    default:
                        k530.a();
                        return null;
                    case 1:
                        int size4 = ((List) p52Var.b()).size();
                        boolean[] zArr = new boolean[size4];
                        while (i < size4) {
                            Object obj3 = arrayList.get(i);
                            obj3.getClass();
                            zArr[i] = ((Boolean) obj3).booleanValue();
                            i++;
                        }
                        return zArr;
                    case 2:
                        int size5 = ((List) p52Var.b()).size();
                        char[] cArr = new char[size5];
                        while (i < size5) {
                            Object obj4 = arrayList.get(i);
                            obj4.getClass();
                            cArr[i] = ((Character) obj4).charValue();
                            i++;
                        }
                        return cArr;
                    case 3:
                        int size6 = ((List) p52Var.b()).size();
                        byte[] bArr = new byte[size6];
                        while (i < size6) {
                            Object obj5 = arrayList.get(i);
                            obj5.getClass();
                            bArr[i] = ((Byte) obj5).byteValue();
                            i++;
                        }
                        return bArr;
                    case 4:
                        int size7 = ((List) p52Var.b()).size();
                        short[] sArr = new short[size7];
                        while (i < size7) {
                            Object obj6 = arrayList.get(i);
                            obj6.getClass();
                            sArr[i] = ((Short) obj6).shortValue();
                            i++;
                        }
                        return sArr;
                    case 5:
                        int size8 = ((List) p52Var.b()).size();
                        int[] iArr = new int[size8];
                        while (i < size8) {
                            Object obj7 = arrayList.get(i);
                            obj7.getClass();
                            iArr[i] = ((Integer) obj7).intValue();
                            i++;
                        }
                        return iArr;
                    case 6:
                        int size9 = ((List) p52Var.b()).size();
                        float[] fArr = new float[size9];
                        while (i < size9) {
                            Object obj8 = arrayList.get(i);
                            obj8.getClass();
                            fArr[i] = ((Float) obj8).floatValue();
                            i++;
                        }
                        return fArr;
                    case 7:
                        int size10 = ((List) p52Var.b()).size();
                        long[] jArr = new long[size10];
                        while (i < size10) {
                            Object obj9 = arrayList.get(i);
                            obj9.getClass();
                            jArr[i] = ((Long) obj9).longValue();
                            i++;
                        }
                        return jArr;
                    case 8:
                        int size11 = ((List) p52Var.b()).size();
                        double[] dArr = new double[size11];
                        while (i < size11) {
                            Object obj10 = arrayList.get(i);
                            obj10.getClass();
                            dArr[i] = ((Double) obj10).doubleValue();
                            i++;
                        }
                        return dArr;
                }
            }
        } else if (z66Var instanceof fsa) {
            Pair pair = (Pair) ((fsa) z66Var).b();
            jn4 jn4Var = (jn4) pair.b;
            ckl cklVar2 = (ckl) pair.c;
            Class clsL2 = l(classLoader, jn4Var, 0);
            if (clsL2 != null) {
                return thj.K(clsL2, cklVar2.b());
            }
        } else {
            if (!(z66Var instanceof oeh)) {
                if ((z66Var instanceof pua) || (z66Var instanceof ren)) {
                    return null;
                }
                return z66Var.b();
            }
            neh nehVar = (neh) ((oeh) z66Var).b();
            if (nehVar instanceof meh) {
                meh mehVar = (meh) nehVar;
                return l(classLoader, mehVar.b(), mehVar.a());
            }
            if (!(nehVar instanceof leh)) {
                k530.a();
                return null;
            }
            do4 do4VarC3 = ((leh) nehVar).a().c0().C();
            x9l x9lVar2 = do4VarC3 instanceof x9l ? (x9l) do4VarC3 : null;
            if (x9lVar2 != null) {
                return q(x9lVar2);
            }
        }
        return null;
    }

    public static final fgh s(fgh fghVar) {
        fghVar.getClass();
        peh pehVarO = fghVar.o();
        ieh iehVar = pehVarO instanceof ieh ? (ieh) pehVarO : null;
        if (iehVar != null) {
            return (fgh) ((geh) iehVar.d.getValue()).o.getValue();
        }
        return null;
    }

    public static final List t(List list) throws IllegalAccessException, InvocationTargetException {
        List listC;
        list.getClass();
        List<Annotation> list2 = list;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                if (vbh.E(vbh.A((Annotation) it.next())).getSimpleName().equals("Container")) {
                    list = new ArrayList();
                    for (Annotation annotation : list2) {
                        ceh cehVarA = vbh.A(annotation);
                        Class clsE = vbh.E(cehVarA);
                        if (!clsE.getSimpleName().equals("Container") || clsE.getAnnotation(a3t.class) == null) {
                            listC = a.c(annotation);
                        } else {
                            Object objInvoke = vbh.E(cehVarA).getDeclaredMethod("value", null).invoke(annotation, null);
                            objInvoke.getClass();
                            listC = Arrays.asList((Annotation[]) objInvoke);
                            listC.getClass();
                        }
                        oz4.w(list, listC);
                    }
                    break;
                }
            }
        }
        return list;
    }
}
