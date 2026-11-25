package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class yb20 implements yw3 {
    public final yw3 a;
    public final boolean b;
    public final hys c;

    /* JADX WARN: Code duplicated, block: B:102:0x019f  */
    /* JADX WARN: Code duplicated, block: B:113:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:114:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:119:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:122:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:124:0x0204  */
    /* JADX WARN: Code duplicated, block: B:130:0x021f  */
    /* JADX WARN: Code duplicated, block: B:135:0x0231 A[LOOP:2: B:133:0x022b->B:135:0x0231, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:146:0x0262  */
    /* JADX WARN: Code duplicated, block: B:147:0x0264  */
    /* JADX WARN: Code duplicated, block: B:149:0x0271  */
    /* JADX WARN: Code duplicated, block: B:153:0x027b  */
    /* JADX WARN: Code duplicated, block: B:168:0x01a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:172:0x0199 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:175:0x0179 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:176:0x0173 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:177:? A[LOOP:4: B:88:0x015f->B:177:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:178:0x008e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:179:0x00bc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:180:? A[LOOP:5: B:39:0x00a8->B:180:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0076  */
    /* JADX WARN: Code duplicated, block: B:27:0x0083  */
    /* JADX WARN: Code duplicated, block: B:29:0x0089  */
    /* JADX WARN: Code duplicated, block: B:32:0x008e A[EDGE_INSN: B:32:0x008e->B:57:0x00e0 BREAK  A[LOOP:5: B:39:0x00a8->B:180:?]] */
    /* JADX WARN: Code duplicated, block: B:33:0x0090  */
    /* JADX WARN: Code duplicated, block: B:35:0x009a  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:53:0x00db  */
    /* JADX WARN: Code duplicated, block: B:63:0x0101  */
    /* JADX WARN: Code duplicated, block: B:66:0x010e  */
    /* JADX WARN: Code duplicated, block: B:68:0x0112  */
    /* JADX WARN: Code duplicated, block: B:69:0x0115  */
    /* JADX WARN: Code duplicated, block: B:74:0x0120  */
    /* JADX WARN: Code duplicated, block: B:78:0x012f  */
    /* JADX WARN: Code duplicated, block: B:87:0x015b  */
    /* JADX WARN: Code duplicated, block: B:90:0x0165  */
    /* JADX WARN: Code duplicated, block: B:99:0x0194  */
    public yb20(yw3 yw3Var, dos dosVar, List list, boolean z) {
        Class clsN;
        Method declaredMethod;
        int i;
        List parameters;
        Iterator it;
        cfh cfhVarB;
        ieh iehVar;
        xjh xjhVarC0;
        String strE;
        ArrayList arrayList;
        ym4 ym4VarB;
        boolean z2;
        List listA;
        Iterator it2;
        int size;
        List<Type> listA2;
        int i2;
        int i3;
        int i4;
        int size2;
        boolean z3;
        IntRange intRangeL;
        Method[] methodArr;
        int i5;
        Iterator it3;
        hys hysVar;
        Member memberB;
        Class<?> declaringClass;
        boolean z4;
        Method methodV;
        Class clsN2;
        ceh cehVar;
        ceh cehVar2;
        fgh fghVarS;
        list.getClass();
        this.a = yw3Var;
        this.b = z;
        fgh returnType = dosVar.getReturnType();
        boolean z5 = dosVar instanceof gos;
        if ((z5 && ((gos) dosVar).isSuspend() && (fghVarS = xa20.s(returnType)) != null && iyi.x(fghVarS)) || (clsN = iyi.N(returnType)) == null) {
            declaredMethod = null;
        } else {
            try {
                declaredMethod = clsN.getDeclaredMethod("box-impl", iyi.v(clsN, dosVar).getReturnType());
                declaredMethod.getClass();
            } catch (NoSuchMethodException unused) {
                oa6.h("No box method found in inline class: ", clsN, " (calling ", dosVar);
                throw null;
            }
        }
        if (dosVar instanceof xfh) {
            dgh dghVarS = ((xfh) dosVar).s();
            dghVarS.getClass();
            if (iyi.z((ios) dghVarS)) {
                IntRange.f.getClass();
                hysVar = new hys(IntRange.g, new Method[0], declaredMethod);
            } else {
                i = -1;
                if ((yw3Var instanceof nx3) || ((nx3) yw3Var).f) {
                    if (!fos.I(dosVar)) {
                        parameters = dosVar.getParameters();
                        if (!(parameters instanceof Collection) && parameters.isEmpty()) {
                            i = 0;
                            break;
                        }
                        it = parameters.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (((vfh) it.next()).b() == ufh.INSTANCE) {
                                    cfhVarB = dosVar.B();
                                    if (cfhVarB instanceof ieh) {
                                        iehVar = (ieh) cfhVarB;
                                    } else {
                                        iehVar = null;
                                    }
                                    if (iehVar != null && iehVar.z()) {
                                        xjhVarC0 = iehVar.c0();
                                        if (xjhVarC0 != null) {
                                            strE = xjhVarC0.e();
                                        } else {
                                            strE = null;
                                        }
                                        if (strE != null) {
                                            break;
                                        }
                                    }
                                    i = 1;
                                    break;
                                }
                            }
                            i = 0;
                            break;
                        }
                    }
                    if (!(yw3Var instanceof wi3)) {
                        i = 0;
                        break;
                    }
                }
                this.a.b();
                arrayList = new ArrayList();
                ym4VarB = dosVar.B();
                if (!fos.I(dosVar) && (ym4VarB instanceof ceh)) {
                    cehVar2 = (ceh) ym4VarB;
                    if (cehVar2.z()) {
                        arrayList.add(cvt.t(cehVar2));
                    }
                }
                if (fos.I(dosVar)) {
                    if (ym4VarB instanceof ceh) {
                        cehVar = (ceh) ym4VarB;
                    } else {
                        cehVar = null;
                    }
                    if (cehVar == null && cehVar.g()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                } else {
                    z2 = false;
                }
                for (vfh vfhVar : dosVar.a()) {
                    if (vfhVar.b() == ufh.INSTANCE || z2) {
                        arrayList.add(vfhVar.getType());
                    }
                }
                listA = dosVar.a();
                if (!(listA instanceof Collection) && listA.isEmpty()) {
                    size = arrayList.size();
                    break;
                }
                it2 = listA.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (((vfh) it2.next()).b() == ufh.EXTENSION_RECEIVER) {
                            size = arrayList.size() - 1;
                            break;
                        }
                    } else {
                        size = arrayList.size();
                        break;
                    }
                }
                listA2 = this.a.a();
                if ((listA2 instanceof Collection) || !listA2.isEmpty()) {
                    i2 = 0;
                    for (Type type : listA2) {
                        if (!(type instanceof Class) && ((Class) type).getName().equals(pdh.a.a.a) && (i2 = i2 + 1) < 0) {
                            iz4.o();
                            throw null;
                        }
                    }
                } else {
                    i2 = 0;
                }
                if (this.b) {
                    i3 = (((size + i2) + 31) / 32) + 1;
                } else {
                    i3 = 0;
                }
                if (z5 || !((gos) dosVar).isSuspend()) {
                    i4 = 0;
                } else {
                    i4 = 1;
                }
                size2 = arrayList.size() + i + i3 + i4 + i2;
                z3 = this.b;
                if (a().size() == size2) {
                    StringBuilder sb = new StringBuilder("Inconsistent number of parameters in the descriptor and Java reflection object: ");
                    sb.append(this.a.a().size());
                    sb.append(" != ");
                    sb.append(size2);
                    sb.append("\nCalling: ");
                    sb.append(dosVar);
                    List listA3 = this.a.a();
                    sb.append("\nParameter types: ");
                    sb.append(listA3);
                    sb.append(")\nDefault: ");
                    sb.append(z3);
                    throw new zo6(sb.toString());
                }
                intRangeL = ixr.l(Math.max(i, 0), arrayList.size() + i);
                methodArr = new Method[size2];
                for (i5 = 0; i5 < size2; i5++) {
                    int i6 = intRangeL.b;
                    if (i5 <= intRangeL.c || i6 > i5 || (clsN2 = iyi.N((fgh) arrayList.get(i5 - i))) == null) {
                        methodV = null;
                    } else {
                        methodV = iyi.v(clsN2, dosVar);
                    }
                    methodArr[i5] = methodV;
                }
                it3 = list.iterator();
                while (it3.hasNext()) {
                    methodArr[((Number) it3.next()).intValue()] = null;
                }
                ym4 ym4VarB2 = dosVar.B();
                if (!fos.I(dosVar) && (ym4VarB2 instanceof ceh) && ((ceh) ym4VarB2).z() && (memberB = this.a.b()) != null) {
                    declaringClass = memberB.getDeclaringClass();
                    if (declaringClass == null) {
                        z4 = false;
                    } else {
                        z4 = !tos.a.b(declaringClass).z();
                    }
                    if (z4) {
                        methodArr[0] = null;
                    }
                }
                hysVar = new hys(intRangeL, methodArr, declaredMethod);
            }
        } else {
            i = -1;
            if (yw3Var instanceof nx3) {
                if (!fos.I(dosVar)) {
                    parameters = dosVar.getParameters();
                    if (!(parameters instanceof Collection)) {
                        it = parameters.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (((vfh) it.next()).b() == ufh.INSTANCE) {
                                    cfhVarB = dosVar.B();
                                    if (cfhVarB instanceof ieh) {
                                        iehVar = (ieh) cfhVarB;
                                    } else {
                                        iehVar = null;
                                    }
                                    if (iehVar != null) {
                                        xjhVarC0 = iehVar.c0();
                                        if (xjhVarC0 != null) {
                                            strE = xjhVarC0.e();
                                        } else {
                                            strE = null;
                                        }
                                        if (strE != null) {
                                            break;
                                        }
                                    }
                                    i = 1;
                                    break;
                                }
                            }
                            i = 0;
                            break;
                        }
                    }
                    it = parameters.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (((vfh) it.next()).b() == ufh.INSTANCE) {
                                cfhVarB = dosVar.B();
                                if (cfhVarB instanceof ieh) {
                                    iehVar = (ieh) cfhVarB;
                                } else {
                                    iehVar = null;
                                }
                                if (iehVar != null) {
                                    xjhVarC0 = iehVar.c0();
                                    if (xjhVarC0 != null) {
                                        strE = xjhVarC0.e();
                                    } else {
                                        strE = null;
                                    }
                                    if (strE != null) {
                                        break;
                                    }
                                }
                                i = 1;
                                break;
                            }
                        }
                        i = 0;
                        break;
                    }
                }
                if (!(yw3Var instanceof wi3)) {
                    i = 0;
                    break;
                }
            } else {
                if (!fos.I(dosVar)) {
                    parameters = dosVar.getParameters();
                    if (!(parameters instanceof Collection)) {
                        it = parameters.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (((vfh) it.next()).b() == ufh.INSTANCE) {
                                    cfhVarB = dosVar.B();
                                    if (cfhVarB instanceof ieh) {
                                        iehVar = (ieh) cfhVarB;
                                    } else {
                                        iehVar = null;
                                    }
                                    if (iehVar != null) {
                                        xjhVarC0 = iehVar.c0();
                                        if (xjhVarC0 != null) {
                                            strE = xjhVarC0.e();
                                        } else {
                                            strE = null;
                                        }
                                        if (strE != null) {
                                            break;
                                        }
                                    }
                                    i = 1;
                                    break;
                                }
                            }
                            i = 0;
                            break;
                        }
                    }
                    it = parameters.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (((vfh) it.next()).b() == ufh.INSTANCE) {
                                cfhVarB = dosVar.B();
                                if (cfhVarB instanceof ieh) {
                                    iehVar = (ieh) cfhVarB;
                                } else {
                                    iehVar = null;
                                }
                                if (iehVar != null) {
                                    xjhVarC0 = iehVar.c0();
                                    if (xjhVarC0 != null) {
                                        strE = xjhVarC0.e();
                                    } else {
                                        strE = null;
                                    }
                                    if (strE != null) {
                                        break;
                                    }
                                }
                                i = 1;
                                break;
                            }
                        }
                        i = 0;
                        break;
                    }
                }
                if (!(yw3Var instanceof wi3)) {
                    i = 0;
                    break;
                }
            }
            this.a.b();
            arrayList = new ArrayList();
            ym4VarB = dosVar.B();
            if (!fos.I(dosVar)) {
                cehVar2 = (ceh) ym4VarB;
                if (cehVar2.z()) {
                    arrayList.add(cvt.t(cehVar2));
                }
            }
            if (fos.I(dosVar)) {
                z2 = false;
            } else {
                if (ym4VarB instanceof ceh) {
                    cehVar = (ceh) ym4VarB;
                } else {
                    cehVar = null;
                }
                if (cehVar == null) {
                    z2 = false;
                } else {
                    z2 = false;
                }
            }
            while (r6.hasNext()) {
                if (vfhVar.b() == ufh.INSTANCE) {
                }
                arrayList.add(vfhVar.getType());
            }
            listA = dosVar.a();
            if (!(listA instanceof Collection)) {
                it2 = listA.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (((vfh) it2.next()).b() == ufh.EXTENSION_RECEIVER) {
                            size = arrayList.size() - 1;
                            break;
                        }
                    } else {
                        size = arrayList.size();
                        break;
                    }
                }
            } else {
                it2 = listA.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (((vfh) it2.next()).b() == ufh.EXTENSION_RECEIVER) {
                            size = arrayList.size() - 1;
                            break;
                        }
                    } else {
                        size = arrayList.size();
                        break;
                    }
                }
            }
            listA2 = this.a.a();
            if (listA2 instanceof Collection) {
                i2 = 0;
                while (r6.hasNext()) {
                    if (!(type instanceof Class)) {
                    }
                }
            } else {
                i2 = 0;
                while (r6.hasNext()) {
                    if (!(type instanceof Class)) {
                    }
                }
            }
            if (this.b) {
                i3 = (((size + i2) + 31) / 32) + 1;
            } else {
                i3 = 0;
            }
            if (z5) {
                i4 = 0;
            } else {
                i4 = 0;
            }
            size2 = arrayList.size() + i + i3 + i4 + i2;
            z3 = this.b;
            if (a().size() == size2) {
                StringBuilder sb2 = new StringBuilder("Inconsistent number of parameters in the descriptor and Java reflection object: ");
                sb2.append(this.a.a().size());
                sb2.append(" != ");
                sb2.append(size2);
                sb2.append("\nCalling: ");
                sb2.append(dosVar);
                List listA4 = this.a.a();
                sb2.append("\nParameter types: ");
                sb2.append(listA4);
                sb2.append(")\nDefault: ");
                sb2.append(z3);
                throw new zo6(sb2.toString());
            }
            intRangeL = ixr.l(Math.max(i, 0), arrayList.size() + i);
            methodArr = new Method[size2];
            while (i5 < size2) {
                int i7 = intRangeL.b;
                if (i5 <= intRangeL.c) {
                    methodV = null;
                } else {
                    methodV = null;
                }
                methodArr[i5] = methodV;
            }
            it3 = list.iterator();
            while (it3.hasNext()) {
                methodArr[((Number) it3.next()).intValue()] = null;
            }
            ym4 ym4VarB3 = dosVar.B();
            if (!fos.I(dosVar)) {
                declaringClass = memberB.getDeclaringClass();
                if (declaringClass == null) {
                    z4 = false;
                } else {
                    z4 = !tos.a.b(declaringClass).z();
                }
                if (z4) {
                    methodArr[0] = null;
                }
            }
            hysVar = new hys(intRangeL, methodArr, declaredMethod);
        }
        this.c = hysVar;
    }

    @Override // defpackage.yw3
    public final List a() {
        return this.a.a();
    }

    @Override // defpackage.yw3
    public final Member b() {
        return this.a.b();
    }

    @Override // defpackage.yw3
    public final boolean c() {
        return this.a instanceof lx3;
    }

    @Override // defpackage.yw3
    public final Object call(Object[] objArr) throws IllegalAccessException, InvocationTargetException {
        Object objInvoke;
        Method method;
        objArr.getClass();
        hys hysVar = this.c;
        IntRange intRange = (IntRange) hysVar.c;
        Method[] methodArr = (Method[]) hysVar.d;
        Method method2 = (Method) hysVar.e;
        int length = objArr.length;
        Object[] objArr2 = new Object[length];
        for (int i = 0; i < length; i++) {
            Object objF = objArr[i];
            int i2 = intRange.b;
            if (i <= intRange.c && i2 <= i && (method = methodArr[i]) != null) {
                if (objF != null) {
                    objF = method.invoke(objF, null);
                } else {
                    Class<?> returnType = method.getReturnType();
                    returnType.getClass();
                    objF = xa20.f(returnType);
                }
            }
            objArr2[i] = objF;
        }
        Object objCall = this.a.call(objArr2);
        return (objCall == vo6.COROUTINE_SUSPENDED || method2 == null || (objInvoke = method2.invoke(null, objCall)) == null) ? objCall : objInvoke;
    }

    @Override // defpackage.yw3
    public final Type getReturnType() {
        return this.a.getReturnType();
    }
}
