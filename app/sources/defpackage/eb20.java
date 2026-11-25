package defpackage;

import ch.qos.logback.classic.spi.CallerData;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class eb20 implements WildcardType {
    public final Type b;
    public final Type c;

    public eb20(Type[] typeArr, Type[] typeArr2) {
        if (typeArr2.length > 1) {
            qfu.e();
            throw null;
        }
        if (typeArr.length != 1) {
            qfu.e();
            throw null;
        }
        if (typeArr2.length != 1) {
            typeArr[0].getClass();
            vbh.m(typeArr[0]);
            this.c = null;
            this.b = typeArr[0];
            return;
        }
        typeArr2[0].getClass();
        vbh.m(typeArr2[0]);
        if (typeArr[0] != Object.class) {
            qfu.e();
            throw null;
        }
        this.c = typeArr2[0];
        this.b = Object.class;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof WildcardType) && vbh.s(this, (WildcardType) obj);
    }

    @Override // java.lang.reflect.WildcardType
    public final Type[] getLowerBounds() {
        Type type = this.c;
        return type != null ? new Type[]{type} : vbh.e;
    }

    @Override // java.lang.reflect.WildcardType
    public final Type[] getUpperBounds() {
        return new Type[]{this.b};
    }

    public final int hashCode() {
        Type type = this.c;
        return (this.b.hashCode() + 31) ^ (type != null ? type.hashCode() + 31 : 1);
    }

    public final String toString() {
        Type type = this.c;
        if (type != null) {
            return "? super " + vbh.i0(type);
        }
        Type type2 = this.b;
        if (type2 == Object.class) {
            return CallerData.NA;
        }
        return "? extends " + vbh.i0(type2);
    }
}
