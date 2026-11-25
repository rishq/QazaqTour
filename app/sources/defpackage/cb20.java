package defpackage;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class cb20 implements GenericArrayType {
    public final Type b;

    public cb20(Type type) {
        this.b = type;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof GenericArrayType) && vbh.s(this, (GenericArrayType) obj);
    }

    @Override // java.lang.reflect.GenericArrayType
    public final Type getGenericComponentType() {
        return this.b;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return vbh.i0(this.b) + "[]";
    }
}
