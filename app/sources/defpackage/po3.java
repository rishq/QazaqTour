package defpackage;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Optional;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class po3 extends sl6 {
    public final /* synthetic */ byte a;

    public /* synthetic */ po3(byte b) {
        this.a = b;
    }

    @Override // defpackage.sl6
    public tl6 a(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, yct yctVar) {
        switch (this.a) {
            case 0:
                if (t6t.class.isAssignableFrom(vbh.N(type))) {
                    return a0t.d;
                }
                return null;
            case 1:
            default:
                return super.a(type, annotationArr, annotationArr2, yctVar);
            case 2:
                if (type == String.class || type == Boolean.TYPE || type == Boolean.class || type == Byte.TYPE || type == Byte.class || type == Character.TYPE || type == Character.class || type == Double.TYPE || type == Double.class || type == Float.TYPE || type == Float.class || type == Integer.TYPE || type == Integer.class || type == Long.TYPE || type == Long.class || type == Short.TYPE || type == Short.class) {
                    return vtu.b;
                }
                return null;
        }
    }

    @Override // defpackage.sl6
    public final tl6 b(Type type, Annotation[] annotationArr, yct yctVar) {
        switch (this.a) {
            case 0:
                if (type == pbt.class) {
                    return vbh.Q(annotationArr, mcx.class) ? e0t.e : w2l.e;
                }
                if (type == Void.class) {
                    return gsv.f;
                }
                if (vbh.f && type == Unit.class) {
                    return elv.d;
                }
                return null;
            case 1:
                if (vbh.N(type) != Optional.class) {
                    return null;
                }
                return new kvf(yctVar.d(vbh.L(0, (ParameterizedType) type), annotationArr));
            default:
                if (type == String.class) {
                    return vlf.s;
                }
                if (type == Boolean.class || type == Boolean.TYPE) {
                    return gsv.r;
                }
                if (type == Byte.class || type == Byte.TYPE) {
                    return fb20.o;
                }
                if (type == Character.class || type == Character.TYPE) {
                    return gjk.p;
                }
                if (type == Double.class || type == Double.TYPE) {
                    return e3o.n;
                }
                if (type == Float.class || type == Float.TYPE) {
                    return ss4.t;
                }
                if (type == Integer.class || type == Integer.TYPE) {
                    return egc.v;
                }
                if (type == Long.class || type == Long.TYPE) {
                    return chg.u;
                }
                if (type == Short.class || type == Short.TYPE) {
                    return evg.r;
                }
                return null;
        }
    }
}
