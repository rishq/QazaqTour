package defpackage;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ul8 extends yv3 {
    public final Executor a;

    public ul8(Executor executor) {
        this.a = executor;
    }

    @Override // defpackage.yv3
    public final zv3 a(Type type, Annotation[] annotationArr) {
        if (vbh.N(type) != wv3.class) {
            return null;
        }
        if (type instanceof ParameterizedType) {
            return new s39(vbh.L(0, (ParameterizedType) type), vbh.Q(annotationArr, diw.class) ? null : this.a, (byte) 6);
        }
        k530.l("Call return type must be parameterized as Call<Foo> or Call<? extends Foo>");
        return null;
    }
}
