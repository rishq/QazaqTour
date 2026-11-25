package defpackage;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class j3p implements ParameterizedType, Type {
    public final Class b;
    public final Type c;
    public final Type[] d;

    public j3p(Class cls, Type type, ArrayList arrayList) {
        this.b = cls;
        this.c = type;
        this.d = (Type[]) arrayList.toArray(new Type[0]);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ParameterizedType)) {
            return false;
        }
        ParameterizedType parameterizedType = (ParameterizedType) obj;
        return this.b.equals(parameterizedType.getRawType()) && Intrinsics.f(this.c, parameterizedType.getOwnerType()) && Arrays.equals(this.d, parameterizedType.getActualTypeArguments());
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type[] getActualTypeArguments() {
        return this.d;
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getOwnerType() {
        return this.c;
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getRawType() {
        return this.b;
    }

    @Override // java.lang.reflect.Type
    public final String getTypeName() {
        StringBuilder sb = new StringBuilder();
        Class cls = this.b;
        Type type = this.c;
        if (type != null) {
            sb.append(p510.c0(type));
            sb.append("$");
            sb.append(cls.getSimpleName());
        } else {
            sb.append(p510.c0(cls));
        }
        Type[] typeArr = this.d;
        if (typeArr.length != 0) {
            w52.E(typeArr, sb, ", ", "<", ">", "...", i3p.b);
        }
        return sb.toString();
    }

    public final int hashCode() {
        int iHashCode = this.b.hashCode();
        Type type = this.c;
        return Arrays.hashCode(this.d) ^ (iHashCode ^ (type != null ? type.hashCode() : 0));
    }

    public final String toString() {
        return getTypeName();
    }
}
