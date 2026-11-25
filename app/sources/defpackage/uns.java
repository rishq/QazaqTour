package defpackage;

import java.lang.annotation.Annotation;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class uns extends tns implements b7h {
    public final Method a;

    public uns(Method method) {
        this.a = method;
    }

    @Override // defpackage.tns
    public final Member c() {
        return this.a;
    }

    @Override // defpackage.b7h
    public final ArrayList getTypeParameters() {
        TypeVariable<Method>[] typeParameters = this.a.getTypeParameters();
        typeParameters.getClass();
        ArrayList arrayList = new ArrayList(typeParameters.length);
        for (TypeVariable<Method> typeVariable : typeParameters) {
            arrayList.add(new zns(typeVariable));
        }
        return arrayList;
    }

    public final Method j() {
        return this.a;
    }

    public final yns k() {
        Type genericReturnType = this.a.getGenericReturnType();
        genericReturnType.getClass();
        boolean z = genericReturnType instanceof Class;
        if (z) {
            Class cls = (Class) genericReturnType;
            if (cls.isPrimitive()) {
                return new wns(cls);
            }
        }
        if ((genericReturnType instanceof GenericArrayType) || (z && ((Class) genericReturnType).isArray())) {
            return new ens(genericReturnType);
        }
        return genericReturnType instanceof WildcardType ? new bos((WildcardType) genericReturnType) : new nns(genericReturnType);
    }

    public final List l() {
        Method method = this.a;
        Type[] genericParameterTypes = method.getGenericParameterTypes();
        genericParameterTypes.getClass();
        Annotation[][] parameterAnnotations = method.getParameterAnnotations();
        parameterAnnotations.getClass();
        return e(genericParameterTypes, parameterAnnotations, method.isVarArgs());
    }

    public final boolean m() {
        return Modifier.isNative(this.a.getModifiers());
    }
}
