package defpackage;

import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class fg1 implements yw3 {
    public final Class a;
    public final ArrayList b;
    public final dg1 c;
    public final List d;
    public final ArrayList e;
    public final ArrayList f;
    public final ArrayList g;

    public fg1(Class cls, ArrayList arrayList, dg1 dg1Var, eg1 eg1Var, List list) {
        cls.getClass();
        dg1Var.getClass();
        eg1Var.getClass();
        list.getClass();
        this.a = cls;
        this.b = arrayList;
        this.c = dg1Var;
        this.d = list;
        List list2 = list;
        ArrayList arrayList2 = new ArrayList(jz4.q(10, list2));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList2.add(((Method) it.next()).getGenericReturnType());
        }
        this.e = arrayList2;
        List list3 = this.d;
        ArrayList arrayList3 = new ArrayList(jz4.q(10, list3));
        Iterator it2 = list3.iterator();
        while (it2.hasNext()) {
            Class<?> returnType = ((Method) it2.next()).getReturnType();
            returnType.getClass();
            Class<?> clsE = zms.e(returnType);
            if (clsE != null) {
                returnType = clsE;
            }
            arrayList3.add(returnType);
        }
        this.f = arrayList3;
        List list4 = this.d;
        ArrayList arrayList4 = new ArrayList(jz4.q(10, list4));
        Iterator it3 = list4.iterator();
        while (it3.hasNext()) {
            arrayList4.add(((Method) it3.next()).getDefaultValue());
        }
        this.g = arrayList4;
        if (this.c == dg1.POSITIONAL_CALL && eg1Var == eg1.JAVA && !CollectionsKt.o0("value", this.b).isEmpty()) {
            k530.o("Positional call of a Java annotation constructor is allowed only if there are no parameters or one parameter named \"value\". This restriction exists because Java annotations (in contrast to Kotlin)do not impose any order on their arguments. Use KCallable#callBy instead.");
            throw null;
        }
    }

    @Override // defpackage.yw3
    public final List a() {
        return this.e;
    }

    @Override // defpackage.yw3
    public final Member b() {
        return null;
    }

    @Override // defpackage.yw3
    public final boolean c() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x008b  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:50:0x0114  */
    /* JADX WARN: Code duplicated, block: B:53:0x013c A[LOOP:0: B:5:0x001a->B:53:0x013c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:59:0x008f A[SYNTHETIC] */
    @Override // defpackage.yw3
    public final Object call(Object[] objArr) {
        Object obj;
        Class cls;
        uos uosVar;
        ceh cehVarB;
        uos uosVar2;
        ceh cehVarB2;
        String strT;
        objArr.getClass();
        int length = objArr.length;
        ArrayList arrayList = this.e;
        if (arrayList.size() != length) {
            r82.h(arrayList.size(), length);
            return null;
        }
        ArrayList arrayList2 = new ArrayList(objArr.length);
        int length2 = objArr.length;
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList3 = this.b;
            if (i >= length2) {
                return mwr.D(this.a, sjk.l(CollectionsKt.U0(arrayList3, arrayList2)), this.d);
            }
            Object array = objArr[i];
            int i3 = i2 + 1;
            ArrayList arrayList4 = this.f;
            if (array == null && this.c == dg1.CALL_BY_NAME) {
                array = this.g.get(i2);
            } else {
                Class cls2 = (Class) arrayList4.get(i2);
                if (!(array instanceof Class)) {
                    if (array instanceof ceh) {
                        array = vbh.E((ceh) array);
                    } else {
                        if (array instanceof Object[]) {
                            Object[] objArr2 = (Object[]) array;
                            if (!(objArr2 instanceof Class[])) {
                                if (objArr2 instanceof ceh[]) {
                                    ceh[] cehVarArr = (ceh[]) array;
                                    ArrayList arrayList5 = new ArrayList(cehVarArr.length);
                                    for (ceh cehVar : cehVarArr) {
                                        arrayList5.add(vbh.E(cehVar));
                                    }
                                    obj = null;
                                    array = arrayList5.toArray(new Class[0]);
                                } else {
                                    obj = null;
                                    array = objArr2;
                                }
                            }
                        }
                        if (!cls2.isInstance(array)) {
                            array = obj;
                        }
                        if (array == null) {
                            String str = (String) arrayList3.get(i2);
                            cls = (Class) arrayList4.get(i2);
                            if (!Intrinsics.f(cls, Class.class)) {
                                if (cls.isArray() || !Intrinsics.f(cls.getComponentType(), Class.class)) {
                                    uosVar = tos.a;
                                    cehVarB = uosVar.b(cls);
                                    uosVar2 = uosVar;
                                } else {
                                    uosVar2 = tos.a;
                                    cehVarB2 = uosVar2.b(ceh[].class);
                                }
                                if (Intrinsics.f(cehVarB.t(), uosVar2.b(Object[].class).t())) {
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(cehVarB.t());
                                    sb.append('<');
                                    Class<?> componentType = vbh.E(cehVarB).getComponentType();
                                    componentType.getClass();
                                    sb.append(uosVar.b(componentType).t());
                                    sb.append('>');
                                    strT = sb.toString();
                                } else {
                                    strT = cehVarB.t();
                                }
                                throw new IllegalArgumentException("Argument #" + i2 + ' ' + str + " is not of the required type " + strT);
                            }
                            uosVar2 = tos.a;
                            cehVarB2 = uosVar2.b(ceh.class);
                            cehVarB = cehVarB2;
                            uosVar = uosVar2;
                            if (Intrinsics.f(cehVarB.t(), uosVar2.b(Object[].class).t())) {
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(cehVarB.t());
                                sb2.append('<');
                                Class<?> componentType2 = vbh.E(cehVarB).getComponentType();
                                componentType2.getClass();
                                sb2.append(uosVar.b(componentType2).t());
                                sb2.append('>');
                                strT = sb2.toString();
                            } else {
                                strT = cehVarB.t();
                            }
                            throw new IllegalArgumentException("Argument #" + i2 + ' ' + str + " is not of the required type " + strT);
                        }
                        arrayList2.add(array);
                        i++;
                        i2 = i3;
                    }
                    obj = null;
                    if (!cls2.isInstance(array)) {
                        array = obj;
                    }
                    if (array == null) {
                        String str2 = (String) arrayList3.get(i2);
                        cls = (Class) arrayList4.get(i2);
                        if (!Intrinsics.f(cls, Class.class)) {
                            if (cls.isArray()) {
                            }
                            uosVar = tos.a;
                            cehVarB = uosVar.b(cls);
                            uosVar2 = uosVar;
                            if (Intrinsics.f(cehVarB.t(), uosVar2.b(Object[].class).t())) {
                                StringBuilder sb3 = new StringBuilder();
                                sb3.append(cehVarB.t());
                                sb3.append('<');
                                Class<?> componentType3 = vbh.E(cehVarB).getComponentType();
                                componentType3.getClass();
                                sb3.append(uosVar.b(componentType3).t());
                                sb3.append('>');
                                strT = sb3.toString();
                            } else {
                                strT = cehVarB.t();
                            }
                            throw new IllegalArgumentException("Argument #" + i2 + ' ' + str2 + " is not of the required type " + strT);
                        }
                        uosVar2 = tos.a;
                        cehVarB2 = uosVar2.b(ceh.class);
                        cehVarB = cehVarB2;
                        uosVar = uosVar2;
                        if (Intrinsics.f(cehVarB.t(), uosVar2.b(Object[].class).t())) {
                            StringBuilder sb4 = new StringBuilder();
                            sb4.append(cehVarB.t());
                            sb4.append('<');
                            Class<?> componentType4 = vbh.E(cehVarB).getComponentType();
                            componentType4.getClass();
                            sb4.append(uosVar.b(componentType4).t());
                            sb4.append('>');
                            strT = sb4.toString();
                        } else {
                            strT = cehVarB.t();
                        }
                        throw new IllegalArgumentException("Argument #" + i2 + ' ' + str2 + " is not of the required type " + strT);
                    }
                    arrayList2.add(array);
                    i++;
                    i2 = i3;
                }
                array = null;
            }
            if (array == null) {
                String str3 = (String) arrayList3.get(i2);
                cls = (Class) arrayList4.get(i2);
                if (!Intrinsics.f(cls, Class.class)) {
                    if (cls.isArray()) {
                    }
                    uosVar = tos.a;
                    cehVarB = uosVar.b(cls);
                    uosVar2 = uosVar;
                    if (Intrinsics.f(cehVarB.t(), uosVar2.b(Object[].class).t())) {
                        StringBuilder sb5 = new StringBuilder();
                        sb5.append(cehVarB.t());
                        sb5.append('<');
                        Class<?> componentType5 = vbh.E(cehVarB).getComponentType();
                        componentType5.getClass();
                        sb5.append(uosVar.b(componentType5).t());
                        sb5.append('>');
                        strT = sb5.toString();
                    } else {
                        strT = cehVarB.t();
                    }
                    throw new IllegalArgumentException("Argument #" + i2 + ' ' + str3 + " is not of the required type " + strT);
                }
                uosVar2 = tos.a;
                cehVarB2 = uosVar2.b(ceh.class);
                cehVarB = cehVarB2;
                uosVar = uosVar2;
                if (Intrinsics.f(cehVarB.t(), uosVar2.b(Object[].class).t())) {
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append(cehVarB.t());
                    sb6.append('<');
                    Class<?> componentType6 = vbh.E(cehVarB).getComponentType();
                    componentType6.getClass();
                    sb6.append(uosVar.b(componentType6).t());
                    sb6.append('>');
                    strT = sb6.toString();
                } else {
                    strT = cehVarB.t();
                }
                throw new IllegalArgumentException("Argument #" + i2 + ' ' + str3 + " is not of the required type " + strT);
            }
            arrayList2.add(array);
            i++;
            i2 = i3;
        }
    }

    @Override // defpackage.yw3
    public final Type getReturnType() {
        return this.a;
    }

    public /* synthetic */ fg1(Class cls, ArrayList arrayList, dg1 dg1Var, eg1 eg1Var) {
        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(cls.getDeclaredMethod((String) it.next(), null));
        }
        this(cls, arrayList, dg1Var, eg1Var, arrayList2);
    }
}
