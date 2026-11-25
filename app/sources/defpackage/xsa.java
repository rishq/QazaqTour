package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class xsa {
    public final jbw a;
    public final String b;
    public final String c;
    public final List d;
    public final ArrayList e;
    public final List f;
    public final List g;
    public final boolean h;
    public final c0f i;

    public xsa(jbw jbwVar, String str, String str2, List list, ArrayList arrayList, List list2, List list3, boolean z, c0f c0fVar) {
        jbwVar.getClass();
        str.getClass();
        list.getClass();
        list2.getClass();
        list3.getClass();
        this.a = jbwVar;
        this.b = str;
        this.c = str2;
        this.d = list;
        this.e = arrayList;
        this.f = list2;
        this.g = list3;
        this.h = z;
        this.i = c0fVar;
        if (jbwVar != jbw.FIELD_IN_JAVA_CLASS || (arrayList.isEmpty() && list.isEmpty() && list2.isEmpty())) {
            if (list2.size() == list3.size()) {
                return;
            }
            StringBuilder sb = new StringBuilder("javaParameterTypesIfFunction.size (");
            sb.append(list2.size());
            sb.append(") and javaGenericParameterTypesIfFunction.size (");
            sb.append(list3.size());
            sb.append(") must be equal. For member: '");
            k530.d(u.o(sb, str, CoreConstants.SINGLE_QUOTE_CHAR));
            throw null;
        }
        StringBuilder sb2 = new StringBuilder("Inconsistent combination of EquatableCallableSignature values. kind: ");
        sb2.append(jbwVar);
        boolean zIsEmpty = arrayList.isEmpty();
        boolean zIsEmpty2 = list.isEmpty();
        boolean zIsEmpty3 = list2.isEmpty();
        sb2.append(", kotlinParameterTypes.isEmpty(): ");
        sb2.append(zIsEmpty);
        sb2.append(",typeParameters.isEmpty(): ");
        sb2.append(zIsEmpty2);
        sb2.append(", javaParameterTypesIfFunction.isEmpty(): ");
        sb2.append(zIsEmpty3);
        sb2.append(".For member: '");
        sb2.append(str);
        sb2.append(CoreConstants.SINGLE_QUOTE_CHAR);
        throw new IllegalStateException(sb2.toString().toString());
    }

    public final boolean equals(Object obj) {
        List list;
        pgh pghVarG;
        if (this == obj) {
            return true;
        }
        if (obj instanceof xsa) {
            xsa xsaVar = (xsa) obj;
            List list2 = xsaVar.d;
            List list3 = xsaVar.f;
            String str = xsaVar.b;
            ArrayList arrayList = xsaVar.e;
            c0f c0fVar = xsaVar.i;
            c0f c0fVar2 = this.i;
            boolean zEquals = c0fVar2.equals(c0fVar);
            String str2 = this.b;
            if (!zEquals) {
                k530.d(d6e.B("Equality modes must be the same for member '", str2, "'. Please recreate signatures on inheritance"));
                return false;
            }
            jbw jbwVar = xsaVar.a;
            jbw jbwVar2 = this.a;
            if (jbwVar2 == jbwVar && this.h == xsaVar.h) {
                ArrayList arrayList2 = this.e;
                if (arrayList2.size() == arrayList.size()) {
                    if (c0fVar2.equals(vsa.j) && jbwVar2 == jbw.FUNCTION) {
                        if (Intrinsics.f(this.c, xsaVar.c)) {
                            List list4 = this.f;
                            if (list4.size() == list3.size()) {
                                if (list4.size() != arrayList2.size()) {
                                    StringBuilder sb = new StringBuilder("javaParameterTypesIfFunction.size (");
                                    sb.append(list4.size());
                                    sb.append(") and kotlinParameterTypes.size (");
                                    sb.append(arrayList2.size());
                                    sb.append(") must be equal for member '");
                                    k530.d(u.o(sb, str2, CoreConstants.SINGLE_QUOTE_CHAR));
                                    return false;
                                }
                                int size = list4.size();
                                for (int i = 0; i < size; i++) {
                                    Type type = (Type) this.g.get(i);
                                    Class cls = (Class) list4.get(i);
                                    Type type2 = (Type) xsaVar.g.get(i);
                                    Class cls2 = (Class) list3.get(i);
                                    TypeVariable typeVariable = type instanceof TypeVariable ? (TypeVariable) type : null;
                                    boolean z = (typeVariable != null ? typeVariable.getGenericDeclaration() : null) instanceof Class;
                                    TypeVariable typeVariable2 = type2 instanceof TypeVariable ? (TypeVariable) type2 : null;
                                    boolean z2 = (typeVariable2 != null ? typeVariable2.getGenericDeclaration() : null) instanceof Class;
                                    if (z || z2) {
                                        if (cls.isPrimitive() == cls2.isPrimitive() && e250.F(r9c.a((fgh) arrayList2.get(i), str2), r9c.a((fgh) arrayList.get(i), str))) {
                                        }
                                    } else if (Intrinsics.f(cls, cls2)) {
                                    }
                                }
                                return true;
                            }
                        }
                    } else if (Intrinsics.f(str2, str) && (pghVarG = r9c.g((list = this.d), list2)) != null) {
                        int size2 = list.size();
                        for (int i2 = 0; i2 < size2; i2++) {
                            igh ighVar = (igh) list.get(i2);
                            igh ighVar2 = (igh) list2.get(i2);
                            if (ighVar.getUpperBounds().size() == ighVar2.getUpperBounds().size()) {
                                List upperBounds = ighVar.getUpperBounds();
                                ArrayList arrayList3 = new ArrayList(jz4.q(10, upperBounds));
                                Iterator it = upperBounds.iterator();
                                while (it.hasNext()) {
                                    arrayList3.add(pghVarG.c((fgh) it.next(), str2));
                                }
                                ArrayList<Pair> arrayListU0 = CollectionsKt.U0(CollectionsKt.B0(arrayList3, new ne6(str2, (byte) 3)), CollectionsKt.B0(ighVar2.getUpperBounds(), new ne6(str, (byte) 3)));
                                if (!arrayListU0.isEmpty()) {
                                    for (Pair pair : arrayListU0) {
                                        if (!e250.F((fgh) pair.b, (fgh) pair.c)) {
                                        }
                                    }
                                }
                            }
                        }
                        int size3 = arrayList2.size();
                        for (int i3 = 0; i3 < size3; i3++) {
                            if (e250.F(pghVarG.c((fgh) arrayList2.get(i3), str2), (fgh) arrayList.get(i3))) {
                            }
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        boolean zEquals = this.i.equals(vsa.j);
        jbw jbwVar = this.a;
        boolean z = zEquals && jbwVar == jbw.FUNCTION;
        boolean z2 = this.h;
        ArrayList arrayList = this.e;
        if (!z) {
            if (!z) {
                return Arrays.hashCode(new Object[]{jbwVar, Integer.valueOf(arrayList.size()), Boolean.valueOf(z2), this.b});
            }
            k530.a();
            return 0;
        }
        Integer numValueOf = Integer.valueOf(arrayList.size());
        Boolean boolValueOf = Boolean.valueOf(z2);
        String str = this.c;
        if (str == null) {
            str = "";
        }
        return Arrays.hashCode(new Object[]{jbwVar, numValueOf, boolValueOf, str});
    }

    public final String toString() {
        return "EquatableCallableSignature(kind=" + this.a + ", name=" + this.b + ", jvmNameIfFunction=" + this.c + ", typeParameters=" + this.d + ", kotlinParameterTypes=" + this.e + ", javaParameterTypesIfFunction=" + this.f + ", javaGenericParameterTypesIfFunction=" + this.g + ", isStatic=" + this.h + ", equalityMode=" + this.i + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
