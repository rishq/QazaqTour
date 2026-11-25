package defpackage;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class e01 implements Function0 {
    public final /* synthetic */ byte b;
    public final int c;
    public final Object d;

    public /* synthetic */ e01(Object obj, int i, byte b) {
        this.b = b;
        this.d = obj;
        this.c = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        int i = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                sqw sqwVar = (sqw) obj;
                sqwVar.put(Integer.valueOf(i), Boolean.valueOf(!Intrinsics.f(sqwVar.get(Integer.valueOf(i)), Boolean.TRUE)));
                return Unit.a;
            case 1:
                p3 p3Var = (p3) ((Function0) obj).invoke();
                xvh xvhVarA = myh.a(f2i.PUBLICATION, new e6(p3Var, (byte) 11));
                mos mosVar = p3Var.b;
                Type type = mosVar != null ? (Type) mosVar.invoke() : null;
                if (type instanceof Class) {
                    Class cls = (Class) type;
                    Class<?> componentType = cls.isArray() ? cls.getComponentType() : Object.class;
                    componentType.getClass();
                    return componentType;
                }
                if (type instanceof GenericArrayType) {
                    if (i != 0) {
                        ktg.o(p3Var, "Array type has been queried for a non-0th argument: ");
                        return null;
                    }
                    Type genericComponentType = ((GenericArrayType) type).getGenericComponentType();
                    genericComponentType.getClass();
                    return genericComponentType;
                }
                if (!(type instanceof ParameterizedType)) {
                    ktg.o(p3Var, "Non-generic type has been queried for arguments: ");
                    return null;
                }
                Type type2 = (Type) ((List) xvhVarA.getValue()).get(i);
                if (!(type2 instanceof WildcardType)) {
                    return type2;
                }
                WildcardType wildcardType = (WildcardType) type2;
                Type[] lowerBounds = wildcardType.getLowerBounds();
                lowerBounds.getClass();
                Type type3 = (Type) w52.x(lowerBounds);
                if (type3 == null) {
                    Type[] upperBounds = wildcardType.getUpperBounds();
                    upperBounds.getClass();
                    type3 = (Type) w52.w(upperBounds);
                }
                Type type4 = type3;
                type4.getClass();
                return type4;
            case 2:
                return (u2p) ((List) obj).get(i);
            default:
                Object obj2 = ((fw3) obj).x().get(i);
                obj2.getClass();
                return (u2p) obj2;
        }
    }
}
