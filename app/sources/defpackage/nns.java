package defpackage;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class nns extends yns {
    public final Type a;
    public final h5h b;

    public nns(Type type) {
        h5h knsVar;
        type.getClass();
        this.a = type;
        if (type instanceof Class) {
            knsVar = new kns((Class) type);
        } else if (type instanceof TypeVariable) {
            knsVar = new zns((TypeVariable) type);
        } else {
            if (!(type instanceof ParameterizedType)) {
                bwm.u("Not a classifier type (", type.getClass(), "): ", type);
                throw null;
            }
            Type rawType = ((ParameterizedType) type).getRawType();
            rawType.getClass();
            knsVar = new kns((Class) rawType);
        }
        this.b = knsVar;
    }

    @Override // defpackage.yns, defpackage.c5h
    public final ans a(evd evdVar) {
        evdVar.getClass();
        return null;
    }

    @Override // defpackage.yns
    public final Type b() {
        return this.a;
    }

    public final h5h c() {
        return this.b;
    }

    public final void d() {
        throw new UnsupportedOperationException("Type not found: " + this.a);
    }

    public final String e() {
        return this.a.toString();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0039  */
    /* JADX WARN: Code duplicated, block: B:21:0x005c  */
    public final ArrayList f() {
        n5h ensVar;
        n5h wnsVar;
        List<Type> listC = zms.c(this.a);
        ArrayList arrayList = new ArrayList(jz4.q(10, listC));
        for (Type type : listC) {
            type.getClass();
            boolean z = type instanceof Class;
            if (z) {
                Class cls = (Class) type;
                if (cls.isPrimitive()) {
                    wnsVar = new wns(cls);
                } else {
                    if (!(type instanceof GenericArrayType) || (z && ((Class) type).isArray())) {
                        ensVar = new ens(type);
                    } else {
                        ensVar = type instanceof WildcardType ? new bos((WildcardType) type) : new nns(type);
                    }
                    wnsVar = ensVar;
                }
            } else {
                if (type instanceof GenericArrayType) {
                    ensVar = new ens(type);
                } else {
                    ensVar = new ens(type);
                }
                wnsVar = ensVar;
            }
            arrayList.add(wnsVar);
        }
        return arrayList;
    }

    public final boolean g() {
        Type type = this.a;
        if (type instanceof Class) {
            TypeVariable[] typeParameters = ((Class) type).getTypeParameters();
            typeParameters.getClass();
            if (!(typeParameters.length == 0)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.c5h
    public final Collection getAnnotations() {
        return y9a.b;
    }
}
