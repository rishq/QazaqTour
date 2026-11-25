package defpackage;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class bos extends yns {
    public final WildcardType a;
    public final y9a b = y9a.b;

    public bos(WildcardType wildcardType) {
        this.a = wildcardType;
    }

    @Override // defpackage.yns
    public final Type b() {
        return this.a;
    }

    public final yns c() {
        WildcardType wildcardType = this.a;
        Type[] upperBounds = wildcardType.getUpperBounds();
        Type[] lowerBounds = wildcardType.getLowerBounds();
        if (upperBounds.length > 1 || lowerBounds.length > 1) {
            qfu.k(wildcardType, "Wildcard types with many bounds are not yet supported: ");
            return null;
        }
        if (lowerBounds.length == 1) {
            Object objM = w52.M(lowerBounds);
            objM.getClass();
            Type type = (Type) objM;
            boolean z = type instanceof Class;
            if (z) {
                Class cls = (Class) type;
                if (cls.isPrimitive()) {
                    return new wns(cls);
                }
            }
            if ((type instanceof GenericArrayType) || (z && ((Class) type).isArray())) {
                return new ens(type);
            }
            return type instanceof WildcardType ? new bos((WildcardType) type) : new nns(type);
        }
        if (upperBounds.length == 1) {
            Type type2 = (Type) w52.M(upperBounds);
            if (!Intrinsics.f(type2, Object.class)) {
                type2.getClass();
                boolean z2 = type2 instanceof Class;
                if (z2) {
                    Class cls2 = (Class) type2;
                    if (cls2.isPrimitive()) {
                        return new wns(cls2);
                    }
                }
                if ((type2 instanceof GenericArrayType) || (z2 && ((Class) type2).isArray())) {
                    return new ens(type2);
                }
                return type2 instanceof WildcardType ? new bos((WildcardType) type2) : new nns(type2);
            }
        }
        return null;
    }

    public final boolean d() {
        Type[] upperBounds = this.a.getUpperBounds();
        upperBounds.getClass();
        return !Intrinsics.f(w52.x(upperBounds), Object.class);
    }

    @Override // defpackage.c5h
    public final Collection getAnnotations() {
        return this.b;
    }
}
