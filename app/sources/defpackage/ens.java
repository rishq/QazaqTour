package defpackage;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class ens extends yns {
    public final Type a;
    public final yns b;
    public final y9a c;

    /* JADX WARN: Multi-variable type inference failed */
    public ens(Type type) {
        yns wnsVar;
        yns wnsVar2;
        this.a = type;
        if (!(type instanceof GenericArrayType)) {
            if (type instanceof Class) {
                Class cls = (Class) type;
                if (cls.isArray()) {
                    Class<?> componentType = cls.getComponentType();
                    componentType.getClass();
                    wnsVar = componentType.isPrimitive() ? new wns(componentType) : ((componentType instanceof GenericArrayType) || componentType.isArray()) ? new ens(componentType) : componentType instanceof WildcardType ? new bos((WildcardType) componentType) : new nns(componentType);
                }
            }
            i1f.k("Not an array type (", type.getClass(), "): ", type);
            throw null;
        }
        Type genericComponentType = ((GenericArrayType) type).getGenericComponentType();
        genericComponentType.getClass();
        boolean z = genericComponentType instanceof Class;
        if (z) {
            Class cls2 = (Class) genericComponentType;
            wnsVar2 = cls2.isPrimitive() ? new wns(cls2) : wnsVar2;
            this.b = wnsVar2;
            this.c = y9a.b;
        }
        wnsVar = ((genericComponentType instanceof GenericArrayType) || (z && ((Class) genericComponentType).isArray())) ? new ens(genericComponentType) : genericComponentType instanceof WildcardType ? new bos((WildcardType) genericComponentType) : new nns(genericComponentType);
        wnsVar2 = wnsVar;
        this.b = wnsVar2;
        this.c = y9a.b;
    }

    @Override // defpackage.yns
    public final Type b() {
        return this.a;
    }

    public final yns c() {
        return this.b;
    }

    @Override // defpackage.c5h
    public final Collection getAnnotations() {
        return this.c;
    }
}
