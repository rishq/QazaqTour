package defpackage;

import android.content.ComponentName;
import ch.qos.logback.core.CoreConstants;
import com.qazaqtour.qazaqtour.ui.guides.GuidesLandingPageActivity;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class c1 implements Function1 {
    public final /* synthetic */ byte b;
    public final Object c;

    public c1(x9l x9lVar, qzr qzrVar, vcw vcwVar, z6h z6hVar) {
        this.b = (byte) 27;
        this.c = x9lVar;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0032  */
    /* JADX WARN: Code duplicated, block: B:188:0x0445  */
    /* JADX WARN: Code duplicated, block: B:20:0x0054  */
    /* JADX WARN: Code duplicated, block: B:227:0x0506  */
    /* JADX WARN: Code duplicated, block: B:229:0x0512  */
    /* JADX WARN: Code duplicated, block: B:259:0x05b2  */
    /* JADX WARN: Code duplicated, block: B:373:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws InvocationTargetException {
        boolean zIsEmpty;
        evd evdVarD;
        Object next;
        nro nroVar;
        iu iuVar;
        nro nroVar2;
        Object next2;
        boolean zEquals;
        byte b = this.b;
        boolean z = true;
        iyg iygVar = null;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                int i = 0;
                jos josVar = (jos) obj;
                josVar.getClass();
                HashMap map = new HashMap();
                HashMap map2 = new HashMap();
                HashMap map3 = new HashMap();
                i550 i550Var = new i550((xh) obj2, map, map2);
                Class cls = josVar.a;
                cls.getClass();
                Method[] declaredMethods = cls.getDeclaredMethods();
                declaredMethods.getClass();
                int length = declaredMethods.length;
                int i2 = 0;
                while (true) {
                    String str = "(";
                    if (i2 >= length) {
                        Class cls2 = cls;
                        Constructor<?>[] declaredConstructors = cls2.getDeclaredConstructors();
                        declaredConstructors.getClass();
                        int length2 = declaredConstructors.length;
                        int i3 = 0;
                        while (i3 < length2) {
                            Constructor<?> constructor = declaredConstructors[i3];
                            ckl cklVar = vww.e;
                            constructor.getClass();
                            StringBuilder sb = new StringBuilder(str);
                            Class<?>[] parameterTypes = constructor.getParameterTypes();
                            parameterTypes.getClass();
                            for (Class<?> cls3 : parameterTypes) {
                                cls3.getClass();
                                sb.append(zms.b(cls3));
                            }
                            sb.append(")V");
                            n640 n640VarD = i550Var.D(cklVar, sb.toString());
                            Annotation[] declaredAnnotations = constructor.getDeclaredAnnotations();
                            declaredAnnotations.getClass();
                            for (Annotation annotation : declaredAnnotations) {
                                annotation.getClass();
                                ln1.u0(n640VarD, annotation);
                            }
                            Annotation[][] parameterAnnotations = constructor.getParameterAnnotations();
                            parameterAnnotations.getClass();
                            if (parameterAnnotations.length != 0) {
                                int length3 = constructor.getParameterTypes().length - parameterAnnotations.length;
                                int length4 = parameterAnnotations.length;
                                for (int i4 = 0; i4 < length4; i4++) {
                                    Annotation[] annotationArr = parameterAnnotations[i4];
                                    annotationArr.getClass();
                                    int length5 = annotationArr.length;
                                    int i5 = 0;
                                    while (i5 < length5) {
                                        Constructor<?>[] constructorArr = declaredConstructors;
                                        Annotation annotation2 = annotationArr[i5];
                                        int i6 = length2;
                                        Class clsE = vbh.E(vbh.A(annotation2));
                                        int i7 = i3;
                                        int i8 = length3;
                                        String str2 = str;
                                        ov9 ov9VarP = n640VarD.P(i4 + length3, zms.a(clsE), new xms(annotation2));
                                        if (ov9VarP != null) {
                                            ln1.v0(ov9VarP, annotation2, clsE);
                                        }
                                        i5++;
                                        declaredConstructors = constructorArr;
                                        i3 = i7;
                                        length2 = i6;
                                        length3 = i8;
                                        str = str2;
                                    }
                                }
                            }
                            Constructor<?>[] constructorArr2 = declaredConstructors;
                            int i9 = length2;
                            int i10 = i3;
                            String str3 = str;
                            n640VarD.l();
                            i3 = i10 + 1;
                            declaredConstructors = constructorArr2;
                            length2 = i9;
                            str = str3;
                        }
                        Field[] declaredFields = cls2.getDeclaredFields();
                        declaredFields.getClass();
                        int length6 = declaredFields.length;
                        int i11 = 0;
                        while (i11 < length6) {
                            Field field = declaredFields[i11];
                            ckl cklVarE = ckl.e(field.getName());
                            Class<?> type = field.getType();
                            type.getClass();
                            String strB = zms.b(type);
                            String strB2 = cklVarE.b();
                            strB2.getClass();
                            dvk dvkVar = new dvk(d6e.e('#', strB2, strB));
                            ArrayList arrayList = new ArrayList();
                            Annotation[] declaredAnnotations2 = field.getDeclaredAnnotations();
                            declaredAnnotations2.getClass();
                            int length7 = declaredAnnotations2.length;
                            int i12 = 0;
                            while (i12 < length7) {
                                Annotation annotation3 = declaredAnnotations2[i12];
                                annotation3.getClass();
                                Class clsE2 = vbh.E(vbh.A(annotation3));
                                Field[] fieldArr = declaredFields;
                                ov9 ov9VarC = ((xh) i550Var.c).C(zms.a(clsE2), new xms(annotation3), arrayList);
                                if (ov9VarC != null) {
                                    ln1.v0(ov9VarC, annotation3, clsE2);
                                }
                                i12++;
                                declaredFields = fieldArr;
                            }
                            Field[] fieldArr2 = declaredFields;
                            if (!arrayList.isEmpty()) {
                                ((HashMap) i550Var.d).put(dvkVar, arrayList);
                            }
                            i11++;
                            declaredFields = fieldArr2;
                        }
                        return new ah1(map, map2, map3);
                    }
                    Method method = declaredMethods[i2];
                    ckl cklVarE2 = ckl.e(method.getName());
                    StringBuilder sb2 = new StringBuilder("(");
                    Class<?>[] parameterTypes2 = method.getParameterTypes();
                    parameterTypes2.getClass();
                    int length8 = parameterTypes2.length;
                    for (int i13 = i; i13 < length8; i13++) {
                        Class<?> cls4 = parameterTypes2[i13];
                        cls4.getClass();
                        sb2.append(zms.b(cls4));
                    }
                    sb2.append(")");
                    Class<?> returnType = method.getReturnType();
                    returnType.getClass();
                    sb2.append(zms.b(returnType));
                    n640 n640VarD2 = i550Var.D(cklVarE2, sb2.toString());
                    Annotation[] declaredAnnotations3 = method.getDeclaredAnnotations();
                    declaredAnnotations3.getClass();
                    int length9 = declaredAnnotations3.length;
                    for (int i14 = i; i14 < length9; i14++) {
                        Annotation annotation4 = declaredAnnotations3[i14];
                        annotation4.getClass();
                        ln1.u0(n640VarD2, annotation4);
                    }
                    Annotation[][] parameterAnnotations2 = method.getParameterAnnotations();
                    parameterAnnotations2.getClass();
                    Annotation[][] annotationArr2 = parameterAnnotations2;
                    int length10 = annotationArr2.length;
                    int i15 = i;
                    while (i15 < length10) {
                        Annotation[] annotationArr3 = annotationArr2[i15];
                        annotationArr3.getClass();
                        int length11 = annotationArr3.length;
                        int i16 = i;
                        while (i16 < length11) {
                            Annotation annotation5 = annotationArr3[i16];
                            Class cls5 = cls;
                            Class clsE3 = vbh.E(vbh.A(annotation5));
                            Method[] methodArr = declaredMethods;
                            int i17 = length;
                            ov9 ov9VarP2 = n640VarD2.P(i15, zms.a(clsE3), new xms(annotation5));
                            if (ov9VarP2 != null) {
                                ln1.v0(ov9VarP2, annotation5, clsE3);
                            }
                            i16++;
                            cls = cls5;
                            declaredMethods = methodArr;
                            length = i17;
                        }
                        i15++;
                        i = 0;
                    }
                    n640VarD2.l();
                    i2++;
                    i = 0;
                }
                break;
            case 1:
                sbh sbhVar = (sbh) obj2;
                evd evdVar = (evd) obj;
                evdVar.getClass();
                yo3 yo3VarD = sbhVar.d(evdVar);
                if (yo3VarD == null) {
                    return null;
                }
                b79 b79Var = sbhVar.c;
                if (b79Var != null) {
                    yo3VarD.s0(b79Var);
                    return yo3VarD;
                }
                Intrinsics.l("components");
                throw null;
            case 2:
                b89 b89Var = (b89) obj2;
                od10 od10Var = (od10) obj;
                od10Var.getClass();
                if (!hzg.D(od10Var)) {
                    do4 do4VarC = od10Var.c0().C();
                    z = (do4VarC instanceof t310) && !Intrinsics.f(((t310) do4VarC).h(), b89Var);
                }
                return Boolean.valueOf(z);
            case 3:
                h6 h6Var = (h6) obj2;
                g6 g6Var = (g6) obj;
                g6Var.getClass();
                hct hctVarE = h6Var.e();
                List list = g6Var.a;
                hctVarE.getClass();
                list.getClass();
                if (list.isEmpty()) {
                    vmh vmhVarB = h6Var.b();
                    List listC = vmhVarB != null ? a.c(vmhVarB) : null;
                    if (listC == null) {
                        listC = y9a.b;
                    }
                    list = listC;
                }
                List listM0 = list instanceof List ? (List) list : null;
                if (listM0 == null) {
                    listM0 = CollectionsKt.M0(list);
                }
                List listH = h6Var.h(listM0);
                listH.getClass();
                g6Var.b = listH;
                return Unit.a;
            case 4:
                z9l z9lVar = (z9l) obj;
                z9lVar.getClass();
                return z9lVar.d().h(((zkh) obj2).v(), sc20.INVARIANT);
            case 5:
                ((fw3) obj).getClass();
                return Boolean.valueOf(tww.i.containsKey(rzi.G((gcw) obj2)));
            case 6:
                uns unsVar = (uns) obj;
                unsVar.getClass();
                if (!((Boolean) ((cn4) obj2).b.invoke(unsVar)).booleanValue()) {
                    z = false;
                } else if (unsVar.b().a.isInterface()) {
                    String strB3 = unsVar.d().b();
                    int iHashCode = strB3.hashCode();
                    if (iHashCode != -1776922004) {
                        if (iHashCode != -1295482945) {
                            if (iHashCode == 147696667 && strB3.equals("hashCode")) {
                                zIsEmpty = ((ArrayList) unsVar.l()).isEmpty();
                            }
                        } else if (strB3.equals("equals")) {
                            aos aosVar = (aos) CollectionsKt.z0(unsVar.l());
                            yns ynsVar = aosVar != null ? aosVar.a : null;
                            nns nnsVar = ynsVar instanceof nns ? (nns) ynsVar : null;
                            if (nnsVar != null) {
                                h5h h5hVar = nnsVar.b;
                                if ((h5hVar instanceof f5h) && (evdVarD = ((kns) ((f5h) h5hVar)).d()) != null && Intrinsics.f(evdVarD.a.a, "java.lang.Object")) {
                                    zIsEmpty = true;
                                }
                            }
                        }
                        zIsEmpty = false;
                    } else if (strB3.equals("toString")) {
                        zIsEmpty = ((ArrayList) unsVar.l()).isEmpty();
                    } else {
                        zIsEmpty = false;
                    }
                    if (zIsEmpty) {
                        z = false;
                    }
                }
                return Boolean.valueOf(z);
            case 7:
                hn4 hn4Var = (hn4) obj2;
                gn4 gn4Var = (gn4) obj;
                gn4Var.getClass();
                jn4 jn4Var = gn4Var.a;
                b79 b79Var2 = hn4Var.a;
                Iterator it = b79Var2.k.iterator();
                while (it.hasNext()) {
                    x9l x9lVarA = ((en4) it.next()).a(jn4Var);
                    if (x9lVarA != null) {
                        return x9lVarA;
                    }
                }
                if (hn4.c.contains(jn4Var)) {
                    return null;
                }
                an4 an4VarT = gn4Var.b;
                if (an4VarT == null && (an4VarT = b79Var2.d.t(jn4Var)) == null) {
                    return null;
                }
                dkl dklVar = an4VarT.a;
                flr flrVar = an4VarT.b;
                mb3 mb3Var = an4VarT.c;
                ysw yswVar = an4VarT.d;
                jn4 jn4VarE = jn4Var.e();
                if (jn4VarE != null) {
                    x9l x9lVarA2 = hn4Var.a(jn4VarE, null);
                    n79 n79Var = x9lVarA2 instanceof n79 ? (n79) x9lVarA2 : null;
                    if (n79Var == null) {
                        return null;
                    }
                    if (!n79Var.r0().m().contains(jn4Var.f())) {
                        return null;
                    }
                    iuVar = n79Var.m;
                } else {
                    Iterator it2 = cn1.Z(b79Var2.f, jn4Var.a).iterator();
                    do {
                        if (it2.hasNext()) {
                            next = it2.next();
                            nroVar2 = (nro) next;
                            if (nroVar2 instanceof yo3) {
                            }
                        } else {
                            next = null;
                        }
                        nroVar = (nro) next;
                        if (nroVar == null) {
                            return null;
                        }
                        vmr vmrVar = flrVar.B;
                        vmrVar.getClass();
                        p410 p410Var = new p410(vmrVar);
                        of20 of20Var = of20.b;
                        cnr cnrVar = flrVar.D;
                        cnrVar.getClass();
                        of20 of20VarA = bty.a(cnrVar);
                        dklVar.getClass();
                        mb3Var.getClass();
                        iuVar = new iu(b79Var2, dklVar, nroVar, p410Var, of20VarA, mb3Var, null, null, y9a.b);
                    } while (!((w79) ((yo3) nroVar2).w()).m().contains(jn4Var.f()));
                    nroVar = (nro) next;
                    if (nroVar == null) {
                        return null;
                    }
                    vmr vmrVar2 = flrVar.B;
                    vmrVar2.getClass();
                    p410 p410Var2 = new p410(vmrVar2);
                    of20 of20Var2 = of20.b;
                    cnr cnrVar2 = flrVar.D;
                    cnrVar2.getClass();
                    of20 of20VarA2 = bty.a(cnrVar2);
                    dklVar.getClass();
                    mb3Var.getClass();
                    iuVar = new iu(b79Var2, dklVar, nroVar, p410Var2, of20VarA2, mb3Var, null, null, y9a.b);
                }
                return new n79(iuVar, flrVar, dklVar, mb3Var, yswVar);
            case 8:
                z9l z9lVar2 = (z9l) obj;
                z9lVar2.getClass();
                return z9lVar2.d().r((l5r) obj2);
            case 9:
                zh7 zh7Var = (zh7) obj;
                zh7Var.getClass();
                ((lf7) obj2).M5(zh7Var);
                return Unit.a;
            case 10:
                fw3 fw3Var = (fw3) obj;
                if (fw3Var != null) {
                    ((u69) obj2).a.y(fw3Var);
                    return Unit.a;
                }
                k530.l("Argument for @NotNull parameter 'descriptor' of kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils$1$1.invoke must not be null");
                return null;
            case 11:
                String str4 = ((fzc) obj).a;
                str4.getClass();
                ((qtb) obj2).a.invoke(str4);
                return Unit.a;
            case 12:
                ComponentName componentName = (ComponentName) obj;
                int i18 = GuidesLandingPageActivity.s;
                nff nffVar = (nff) ((GuidesLandingPageActivity) obj2).r.getValue();
                String packageName = componentName != null ? componentName.getPackageName() : null;
                hz0 hz0Var = nffVar.f.a;
                if (packageName == null) {
                    packageName = "";
                }
                hz0Var.b(new lyv(packageName, null, null, null, ys0.GuideIndex, 479));
                return Unit.a;
            case 13:
                Object[] objArr = false;
                iyg iygVar2 = (iyg) obj2;
                bnh bnhVar = (bnh) obj;
                bnhVar.getClass();
                LinkedHashSet linkedHashSet = iygVar2.c;
                ArrayList arrayList2 = new ArrayList(jz4.q(10, linkedHashSet));
                Iterator it3 = linkedHashSet.iterator();
                while (it3.hasNext()) {
                    arrayList2.add(((vmh) it3.next()).f0(bnhVar));
                    objArr = true;
                }
                if (objArr != false) {
                    vmh vmhVar = iygVar2.b;
                    vmh vmhVarI0 = vmhVar != null ? vmhVar.f0(bnhVar) : null;
                    arrayList2.isEmpty();
                    LinkedHashSet linkedHashSet2 = new LinkedHashSet(arrayList2);
                    linkedHashSet2.hashCode();
                    iyg iygVar3 = new iyg(linkedHashSet2);
                    iygVar3.b = vmhVarI0;
                    iygVar = iygVar3;
                }
                if (iygVar != null) {
                    iygVar2 = iygVar;
                }
                return iygVar2.a();
            case 14:
                dnh dnhVar = (dnh) obj2;
                evd evdVar2 = (evd) obj;
                evdVar2.getClass();
                evd evdVar3 = o6h.a;
                ten.N0.getClass();
                fzq fzqVar = sen.b;
                fzqVar.getClass();
                z5t z5tVar = (z5t) ((ccj) fzqVar.d).invoke(evdVar2);
                if (z5tVar != null) {
                    return z5tVar;
                }
                fzq fzqVar2 = o6h.c;
                fzqVar2.getClass();
                p6h p6hVar = (p6h) ((ccj) fzqVar2.d).invoke(evdVar2);
                if (p6hVar == null) {
                    return z5t.IGNORE;
                }
                dnh dnhVar2 = p6hVar.b;
                return (dnhVar2 == null || dnhVar2.e - dnhVar.e > 0) ? p6hVar.a : p6hVar.c;
            case 15:
                Pair pair = (Pair) obj;
                pair.getClass();
                String str5 = (String) pair.b;
                String str6 = (String) pair.c;
                List listC2 = a.c(wg1.a(((qbh) obj2).b.d(), u.k("'", str5, "()' member of List is redundant in Kotlin and might be removed soon. Please use '", str6, "()' stdlib extension instead"), str6 + "()", "HIDDEN"));
                listC2.getClass();
                return listC2.isEmpty() ? ofj.d : new bh1(listC2, (byte) 0);
            case 16:
                rdt rdtVar = (rdt) obj;
                rdtVar.getClass();
                rdtVar.C(((xp9) obj2).e.g());
                return Unit.a;
            case 17:
                hxh hxhVar = (hxh) obj2;
                ans ansVar = (ans) obj;
                ansVar.getClass();
                ckl cklVar2 = b5h.a;
                return b5h.b(ansVar, hxhVar.b, hxhVar.d);
            case 18:
                kxh kxhVar = (kxh) obj2;
                ((bnh) obj).getClass();
                return new oxh(kxhVar.k, kxhVar, kxhVar.i, kxhVar.j != null, kxhVar.r);
            case 19:
                zez zezVar = (zez) obj2;
                zns znsVar = (zns) obj;
                znsVar.getClass();
                LinkedHashMap linkedHashMap = (LinkedHashMap) zezVar.g;
                eh8 eh8Var = (eh8) zezVar.f;
                Integer num = (Integer) linkedHashMap.get(znsVar);
                if (num == null) {
                    return null;
                }
                int iIntValue = num.intValue();
                opv opvVar = (opv) zezVar.e;
                opvVar.getClass();
                return new fyh(cn1.G(new opv((b00) opvVar.b, zezVar, (xvh) opvVar.d), eh8Var.getAnnotations()), znsVar, zezVar.c + iIntValue, eh8Var);
            case 20:
                ((lpi) obj2).cancel(false);
                return Unit.a;
            case 21:
                dvh dvhVar = (dvh) obj;
                dvhVar.getClass();
                dvhVar.a();
                px8 px8Var = (px8) obj2;
                yr9.o0(dvhVar, px8Var.m621getFillColor0d7_KjU(), 0L, 0L, 0.0f, null, null, 126);
                yr9.o0(dvhVar, px8Var.m622getStrokeColor0d7_KjU(), 0L, 0L, 0.0f, px8Var.getStrokeStyle(), null, 110);
                return Unit.a;
            case 22:
                aal aalVar = (aal) obj2;
                evd evdVar4 = (evd) obj;
                evdVar4.getClass();
                uro uroVar = aalVar.h;
                fcj fcjVar = aalVar.e;
                ((tro) uroVar).getClass();
                fcjVar.getClass();
                return new l1i(aalVar, evdVar4, fcjVar);
            case 23:
                ((h5n) obj).getClass();
                return Long.valueOf(((zks) obj2).b ? 0L : 300L);
            case 24:
                evd evdVar5 = (evd) obj;
                evdVar5.getClass();
                Map map4 = (Map) ((fzq) obj2).c;
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry entry : map4.entrySet()) {
                    evd evdVar6 = (evd) entry.getKey();
                    if (!evdVar5.equals(evdVar6)) {
                        evdVar6.getClass();
                        if (Intrinsics.f(evdVar5.a.c() ? null : evdVar5.b(), evdVar6)) {
                        }
                    }
                    linkedHashMap2.put(entry.getKey(), entry.getValue());
                }
                if (linkedHashMap2.isEmpty()) {
                    linkedHashMap2 = null;
                }
                if (linkedHashMap2 == null) {
                    return null;
                }
                Iterator it4 = linkedHashMap2.entrySet().iterator();
                if (it4.hasNext()) {
                    next2 = it4.next();
                    if (it4.hasNext()) {
                        int length12 = j740.W((evd) ((Map.Entry) next2).getKey(), evdVar5).a.a.length();
                        do {
                            Object next3 = it4.next();
                            int length13 = j740.W((evd) ((Map.Entry) next3).getKey(), evdVar5).a.a.length();
                            if (length12 > length13) {
                                next2 = next3;
                                length12 = length13;
                            }
                        } while (it4.hasNext());
                    }
                } else {
                    next2 = null;
                }
                Map.Entry entry2 = (Map.Entry) next2;
                if (entry2 != null) {
                    return entry2.getValue();
                }
                return null;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return Boolean.valueOf(((fw3) obj).h() == ((eh8) obj2));
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                obj.getClass();
                ((cnw) obj2).add(obj);
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ((bnh) obj).getClass();
                y69.f((x9l) obj2);
                return null;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                kns knsVar = (kns) obj2;
                Method method2 = (Method) obj;
                if (method2.isSynthetic()) {
                    z = false;
                } else if (knsVar.a.isEnum()) {
                    String name = method2.getName();
                    if (Intrinsics.f(name, "values")) {
                        Class<?>[] parameterTypes3 = method2.getParameterTypes();
                        parameterTypes3.getClass();
                        if (parameterTypes3.length == 0) {
                            zEquals = true;
                        } else {
                            zEquals = false;
                        }
                    } else if (Intrinsics.f(name, CoreConstants.VALUE_OF)) {
                        zEquals = Arrays.equals(method2.getParameterTypes(), new Class[]{String.class});
                    } else {
                        zEquals = false;
                    }
                    if (zEquals) {
                        z = false;
                    }
                }
                return Boolean.valueOf(z);
            default:
                rgv rgvVar = (rgv) obj2;
                if (yg8.a.f(((ihh) obj).a) == ehh.COPY) {
                    rgvVar.b();
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
        }
    }

    public /* synthetic */ c1(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }
}
