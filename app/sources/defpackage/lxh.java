package defpackage;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class lxh implements Function0 {
    public final /* synthetic */ byte b = 1;
    public final opv c;
    public final oxh d;

    public lxh(oxh oxhVar, opv opvVar) {
        this.d = oxhVar;
        this.c = opvVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [g5h, s4e, zm4] */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [oxh] */
    /* JADX WARN: Type inference failed for: r8v6, types: [oxh] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v6 */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws IllegalAccessException, InvocationTargetException {
        Class cls;
        x9l x9lVar;
        ArrayList arrayList;
        List listK;
        ?? arrayList2;
        ?? r9;
        ?? r8;
        Pair pair;
        List listE;
        byte b = this.b;
        opv opvVar = this.c;
        switch (b) {
            case 0:
                yg1 yg1Var = ofj.d;
                oxh oxhVar = this.d;
                f5h f5hVar = oxhVar.o;
                opv opvVar2 = oxhVar.b;
                x9l x9lVar2 = oxhVar.n;
                kns knsVar = (kns) f5hVar;
                Constructor<?>[] declaredConstructors = knsVar.a.getDeclaredConstructors();
                declaredConstructors.getClass();
                List listR = zlv.r(zlv.o(zlv.i(w52.s(declaredConstructors), fns.b), gns.b));
                ArrayList arrayList3 = new ArrayList(listR.size());
                Iterator it = listR.iterator();
                while (true) {
                    boolean z = true;
                    if (!it.hasNext()) {
                        oxh oxhVar2 = oxhVar;
                        f5h f5hVar2 = f5hVar;
                        boolean zJ = knsVar.j();
                        Class cls2 = knsVar.a;
                        if (zJ) {
                            Object obj = opvVar2.b;
                            g5h g5hVarH0 = g5h.H0(x9lVar2, yg1Var, true, jy9.J(f5hVar2));
                            ArrayList<xns> arrayListH = ((kns) f5hVar2).h();
                            ArrayList arrayList4 = new ArrayList(arrayListH.size());
                            boolean z2 = false;
                            Object obj2 = null;
                            z6h z6hVarI = oie.I(q410.COMMON, false, null, 6);
                            ArrayList arrayList5 = arrayList3;
                            int i = 0;
                            for (xns xnsVar : arrayListH) {
                                ArrayList arrayList6 = arrayList4;
                                g5h g5hVar = g5hVarH0;
                                arrayList6.add(new lc20(g5hVar, null, i, yg1Var, xnsVar.d(), ((rt60) opvVar2.e).N(xnsVar.j(), z6hVarI), false, false, false, null, jy9.J(xnsVar)));
                                arrayList5 = arrayList5;
                                arrayList4 = arrayList6;
                                g5hVarH0 = g5hVar;
                                i++;
                                cls2 = cls2;
                                z6hVarI = z6hVarI;
                                x9lVar2 = x9lVar2;
                                z = true;
                                z2 = false;
                                obj2 = null;
                            }
                            zm4 zm4Var = g5hVarH0;
                            cls = cls2;
                            x9lVar = x9lVar2;
                            arrayList = arrayList5;
                            ArrayList arrayList7 = arrayList4;
                            zm4Var.y0(z2);
                            zt8 visibility = x9lVar.getVisibility();
                            visibility.getClass();
                            if (visibility.equals(m5h.b)) {
                                visibility = m5h.c;
                                visibility.getClass();
                            }
                            zm4Var.E0(arrayList7, visibility);
                            zm4Var.x0(z2);
                            zm4Var.z0(x9lVar.H());
                            String strF = rzi.F(zm4Var, 2);
                            if (arrayList.isEmpty()) {
                                arrayList.add(zm4Var);
                                Object obj3 = opvVar.b;
                            } else {
                                Iterator it2 = arrayList.iterator();
                                do {
                                    if (!it2.hasNext()) {
                                        arrayList.add(zm4Var);
                                        Object obj4 = opvVar.b;
                                    }
                                } while (!rzi.F((zm4) it2.next(), 2).equals(strF));
                            }
                        } else {
                            cls = cls2;
                            x9lVar = x9lVar2;
                            arrayList = arrayList3;
                        }
                        x9l x9lVar3 = x9lVar;
                        ((pl5) ((y2y) ((b00) opvVar.b).o)).a(x9lVar3, arrayList, opvVar);
                        c66 c66Var = (c66) ((b00) opvVar.b).k;
                        if (arrayList.isEmpty()) {
                            boolean zIsAnnotation = cls.isAnnotation();
                            if (!cls.isInterface()) {
                                f5hVar2.getClass();
                            }
                            if (zIsAnnotation) {
                                Object obj5 = opvVar2.b;
                                rt60 rt60Var = (rt60) opvVar2.e;
                                ?? H0 = g5h.H0(x9lVar3, yg1Var, true, jy9.J(f5hVar2));
                                if (zIsAnnotation) {
                                    Collection collectionE = ((kns) f5hVar2).e();
                                    arrayList2 = new ArrayList(collectionE.size());
                                    z6h z6hVarI2 = oie.I(q410.COMMON, true, null, 6);
                                    ArrayList arrayList8 = new ArrayList();
                                    ArrayList<uns> arrayList9 = new ArrayList();
                                    for (Object obj6 : collectionE) {
                                        if (Intrinsics.f(((uns) obj6).d(), bbh.b)) {
                                            arrayList8.add(obj6);
                                        } else {
                                            arrayList9.add(obj6);
                                        }
                                    }
                                    arrayList8.size();
                                    uns unsVar = (uns) CollectionsKt.firstOrNull(arrayList8);
                                    if (unsVar != null) {
                                        yns ynsVarK = unsVar.k();
                                        if (ynsVarK instanceof ens) {
                                            ens ensVar = (ens) ynsVarK;
                                            pair = new Pair(rt60Var.M(ensVar, z6hVarI2, true), rt60Var.N(ensVar.b, z6hVarI2));
                                        } else {
                                            pair = new Pair(rt60Var.N(ynsVarK, z6hVarI2), null);
                                        }
                                        ?? r10 = oxhVar2;
                                        r10.v(arrayList2, H0, 0, unsVar, (vmh) pair.b, (vmh) pair.c);
                                        r8 = r10;
                                    } else {
                                        r8 = oxhVar2;
                                    }
                                    int i2 = unsVar != null ? 1 : 0;
                                    int i3 = 0;
                                    for (uns unsVar2 : arrayList9) {
                                        r8.v(arrayList2, H0, i3 + i2, unsVar2, rt60Var.N(unsVar2.k(), z6hVarI2), null);
                                        i3++;
                                    }
                                } else {
                                    arrayList2 = Collections.EMPTY_LIST;
                                }
                                H0.y0(false);
                                zt8 visibility2 = x9lVar3.getVisibility();
                                visibility2.getClass();
                                if (visibility2.equals(m5h.b)) {
                                    visibility2 = m5h.c;
                                    visibility2.getClass();
                                }
                                H0.E0(arrayList2, visibility2);
                                H0.x0(true);
                                H0.z0(x9lVar3.H());
                                r9 = H0;
                            } else {
                                r9 = 0;
                            }
                            listK = iz4.k(r9);
                        } else {
                            listK = arrayList;
                        }
                        return CollectionsKt.M0(c66Var.g(opvVar, listK));
                    }
                    ons onsVar = (ons) it.next();
                    g5h g5hVarH1 = g5h.H0(x9lVar2, o41.R(opvVar2, onsVar), false, jy9.J(onsVar));
                    opv opvVar3 = new opv((b00) opvVar2.b, new zez(opvVar2, g5hVarH1, onsVar, x9lVar2.K().size()), (xvh) opvVar2.d);
                    Constructor constructor = onsVar.a;
                    Type[] genericParameterTypes = constructor.getGenericParameterTypes();
                    genericParameterTypes.getClass();
                    if (genericParameterTypes.length == 0) {
                        listE = y9a.b;
                    } else {
                        Class declaringClass = constructor.getDeclaringClass();
                        if (declaringClass.getDeclaringClass() != null && !Modifier.isStatic(declaringClass.getModifiers())) {
                            genericParameterTypes = (Type[]) t52.k(1, genericParameterTypes.length, genericParameterTypes);
                        }
                        Annotation[][] parameterAnnotations = constructor.getParameterAnnotations();
                        if (parameterAnnotations.length < genericParameterTypes.length) {
                            qfu.h(constructor, "Illegal generic signature: ");
                            return null;
                        }
                        if (parameterAnnotations.length > genericParameterTypes.length) {
                            parameterAnnotations = (Annotation[][]) t52.k(parameterAnnotations.length - genericParameterTypes.length, parameterAnnotations.length, parameterAnnotations);
                        }
                        parameterAnnotations.getClass();
                        listE = onsVar.e(genericParameterTypes, parameterAnnotations, constructor.isVarArgs());
                    }
                    ayh ayhVarU = byh.u(opvVar3, g5hVarH1, listE);
                    List listK2 = x9lVar2.K();
                    listK2.getClass();
                    List list = listK2;
                    ArrayList typeParameters = onsVar.getTypeParameters();
                    ArrayList arrayList10 = new ArrayList(jz4.q(10, typeParameters));
                    Iterator it3 = typeParameters.iterator();
                    while (it3.hasNext()) {
                        f5h f5hVar3 = f5hVar;
                        t310 t310VarO = ((z310) opvVar3.c).o((zns) it3.next());
                        t310VarO.getClass();
                        arrayList10.add(t310VarO);
                        f5hVar = f5hVar3;
                    }
                    g5hVarH1.F0(ayhVarU.b, qri.Y(onsVar.f()), CollectionsKt.s0(list, arrayList10));
                    g5hVarH1.x0(false);
                    g5hVarH1.y0(ayhVarU.a);
                    g5hVarH1.z0(x9lVar2.H());
                    arrayList3.add(g5hVarH1);
                    oxhVar = oxhVar;
                    f5hVar = f5hVar;
                }
                break;
            default:
                return CollectionsKt.Q0(((pl5) ((y2y) ((b00) opvVar.b).o)).f(this.d.n, opvVar));
        }
    }

    public lxh(opv opvVar, oxh oxhVar) {
        this.c = opvVar;
        this.d = oxhVar;
    }
}
