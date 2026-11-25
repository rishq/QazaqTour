package defpackage;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.reflect.KTypeProjection;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public abstract class r9c {
    public static final dd5 a = ed5.a(a29.y, a29.z);

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0027, code lost:
    
        if (defpackage.hzg.D(r0) == true) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final defpackage.fgh a(defpackage.fgh r7, java.lang.String r8) {
        /*
            boolean r0 = r7 instanceof defpackage.p3
            r1 = 0
            if (r0 == 0) goto L9
            r0 = r7
            p3 r0 = (defpackage.p3) r0
            goto La
        L9:
            r0 = r1
        La:
            if (r0 == 0) goto L2a
            peh r2 = r0.o()
            boolean r2 = r2 instanceof defpackage.nua
            if (r2 != 0) goto L29
            boolean r2 = r0 instanceof defpackage.b69
            if (r2 == 0) goto L1b
            b69 r0 = (defpackage.b69) r0
            goto L1c
        L1b:
            r0 = r1
        L1c:
            if (r0 == 0) goto L2a
            vmh r0 = r0.c
            if (r0 == 0) goto L2a
            boolean r0 = defpackage.hzg.D(r0)
            r2 = 1
            if (r0 != r2) goto L2a
        L29:
            return r7
        L2a:
            peh r0 = r7.o()
            if (r0 == 0) goto L72
            java.util.List r2 = r7.getArguments()
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.ArrayList r3 = new java.util.ArrayList
            r4 = 10
            int r4 = defpackage.jz4.q(r4, r2)
            r3.<init>(r4)
            java.util.Iterator r2 = r2.iterator()
        L45:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L66
            java.lang.Object r4 = r2.next()
            kotlin.reflect.KTypeProjection r4 = (kotlin.reflect.KTypeProjection) r4
            fgh r5 = r4.b
            if (r5 == 0) goto L5a
            fgh r5 = a(r5, r8)
            goto L5b
        L5a:
            r5 = r1
        L5b:
            rgh r4 = r4.a
            kotlin.reflect.KTypeProjection r6 = new kotlin.reflect.KTypeProjection
            r6.<init>(r5, r4)
            r3.add(r6)
            goto L45
        L66:
            java.util.List r7 = r7.getAnnotations()
            r8 = 8
            r1 = 0
            p3 r7 = defpackage.e78.v(r0, r3, r1, r7, r8)
            return r7
        L72:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Non-denotable parameter types are not possible. Some parameter types appear non-denotable for type '"
            r1.<init>(r2)
            r1.append(r7)
            java.lang.Class r7 = r7.getClass()
            uos r2 = defpackage.tos.a
            ceh r7 = r2.b(r7)
            java.lang.String r2 = "' ("
            r1.append(r2)
            r1.append(r7)
            java.lang.String r7 = ") which belongs to member '"
            r1.append(r7)
            r1.append(r8)
            r7 = 39
            r1.append(r7)
            java.lang.String r7 = r1.toString()
            java.lang.String r7 = r7.toString()
            r0.<init>(r7)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r9c.a(fgh, java.lang.String):fgh");
    }

    public static final ArrayList b(ieh iehVar, xsa xsaVar) {
        iehVar.getClass();
        ArrayList arrayList = new ArrayList();
        for (fgh fghVar : iehVar.c()) {
            peh pehVarO = fghVar.o();
            ceh cehVar = pehVarO instanceof ceh ? (ceh) pehVarO : null;
            if (cehVar != null) {
                pgh pghVar = pgh.c;
                pgh pghVarR = sm30.r(fghVar);
                Iterator it = c(cehVar).entrySet().iterator();
                while (it.hasNext()) {
                    dos dosVar = (dos) ((Map.Entry) it.next()).getValue();
                    if (dosVar instanceof gos) {
                        dos dosVar2 = (gos) dosVar;
                        if (xsaVar.equals(h(dosVar2.y(iehVar, beh.a(((eos) dosVar2).b.d(pghVarR), null, null, Boolean.valueOf(f(dosVar)), d(dosVar), dosVar2.getTypeParameters(), null, false, false, false, false, 995)), wsa.j))) {
                            arrayList.add(dosVar);
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    public static final Map c(ceh cehVar) {
        if (cehVar instanceof ieh) {
            mos mosVar = ((geh) ((ieh) cehVar).d.getValue()).s;
            dgh dghVar = geh.u[12];
            Object objInvoke = mosVar.invoke();
            objInvoke.getClass();
            return (Map) objInvoke;
        }
        if (cehVar instanceof cgl) {
            return c(((cgl) cehVar).u());
        }
        bwm.v(tos.a.b(cehVar.getClass()), "Unknown type ");
        return null;
    }

    public static final cfh d(dos dosVar) {
        cfh cfhVar = ((eos) dosVar).b.d;
        return cfhVar == null ? dosVar.B() : cfhVar;
    }

    public static final boolean e(ieh iehVar, dos dosVar) {
        Field fieldK;
        Class<?> declaringClass;
        iehVar.getClass();
        dosVar.getClass();
        if (dosVar.getVisibility() == sgh.PRIVATE) {
            return true;
        }
        if (f(dosVar) && iehVar.a0() == kn4.INTERFACE) {
            return !(dosVar instanceof dgh) || (fieldK = d3j.K((dgh) dosVar)) == null || (declaringClass = fieldK.getDeclaringClass()) == null || declaringClass.getAnnotation(Metadata.class) != null;
        }
        return false;
    }

    public static final boolean f(dos dosVar) {
        List listA;
        dosVar.getClass();
        Boolean bool = ((eos) dosVar).b.c;
        if (bool != null) {
            return bool.booleanValue();
        }
        f6h f6hVar = dosVar instanceof f6h ? (f6h) dosVar : null;
        if (f6hVar == null || (listA = (List) f6hVar.i.getValue()) == null) {
            listA = dosVar.a();
        }
        vfh vfhVar = (vfh) CollectionsKt.firstOrNull(listA);
        return (vfhVar != null ? vfhVar.b() : null) != ufh.INSTANCE;
    }

    public static final pgh g(List list, List list2) {
        list.getClass();
        list2.getClass();
        if (list.size() != list2.size()) {
            return null;
        }
        if (list.isEmpty()) {
            return pgh.c;
        }
        ArrayList<Pair> arrayListU0 = CollectionsKt.U0(list, list2);
        int iA = rjk.a(jz4.q(10, arrayListU0));
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
        for (Pair pair : arrayListU0) {
            igh ighVar = (igh) pair.b;
            igh ighVar2 = (igh) pair.c;
            mgh mghVar = KTypeProjection.c;
            p3 p3VarT = e78.t(ighVar2, null, 7);
            mghVar.getClass();
            linkedHashMap.put(ighVar, mgh.a(p3VarT));
        }
        return new pgh(linkedHashMap, false);
    }

    public static final xsa h(dos dosVar, c0f c0fVar) {
        List listA;
        jbw jbwVar;
        Field fieldK;
        Class<?> declaringClass;
        dosVar.getClass();
        f6h f6hVar = dosVar instanceof f6h ? (f6h) dosVar : null;
        if (f6hVar == null || (listA = (List) f6hVar.i.getValue()) == null) {
            listA = dosVar.a();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listA) {
            if (((vfh) obj).b() != ufh.INSTANCE) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((vfh) it.next()).getType());
        }
        boolean z = dosVar instanceof dgh;
        if (z && (fieldK = d3j.K((dgh) dosVar)) != null && (declaringClass = fieldK.getDeclaringClass()) != null && declaringClass.getAnnotation(Metadata.class) == null) {
            jbwVar = jbw.FIELD_IN_JAVA_CLASS;
        } else if (z) {
            jbwVar = jbw.PROPERTY;
        } else {
            if (!(dosVar instanceof dfh)) {
                bwm.v(tos.a.b(dosVar.getClass()), "Unknown kind for ");
                return null;
            }
            jbwVar = jbw.FUNCTION;
        }
        jbw jbwVar2 = jbwVar;
        dfh dfhVar = dosVar instanceof dfh ? (dfh) dosVar : null;
        Method methodL = dfhVar != null ? d3j.L(dfhVar) : null;
        Type[] genericParameterTypes = methodL != null ? methodL.getGenericParameterTypes() : null;
        if (genericParameterTypes == null) {
            genericParameterTypes = new Type[0];
        }
        List listX = w52.X(genericParameterTypes);
        Class<?>[] parameterTypes = methodL != null ? methodL.getParameterTypes() : null;
        if (parameterTypes == null) {
            parameterTypes = new Class[0];
        }
        return new xsa(jbwVar2, dosVar.getName(), methodL != null ? methodL.getName() : null, dosVar.getTypeParameters(), arrayList2, w52.X(parameterTypes), listX, f(dosVar), c0fVar);
    }
}
