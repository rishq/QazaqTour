package defpackage;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.CompletableFuture;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ke5 extends yv3 {
    public final /* synthetic */ byte a;

    public /* synthetic */ ke5(byte b) {
        this.a = b;
    }

    @Override // defpackage.yv3
    public final zv3 a(Type type, Annotation[] annotationArr) {
        Type typeL;
        boolean z;
        boolean z2;
        String str;
        switch (this.a) {
            case 0:
                if (vbh.N(type) != CompletableFuture.class) {
                    return null;
                }
                if (!(type instanceof ParameterizedType)) {
                    k530.f("CompletableFuture return type must be parameterized as CompletableFuture<Foo> or CompletableFuture<? extends Foo>");
                    return null;
                }
                Type typeL2 = vbh.L(0, (ParameterizedType) type);
                if (vbh.N(typeL2) != lbt.class) {
                    return new n030(typeL2);
                }
                if (typeL2 instanceof ParameterizedType) {
                    return new z340((Object) vbh.L(0, (ParameterizedType) typeL2), (byte) 12);
                }
                k530.f("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
                return null;
            default:
                Class clsN = vbh.N(type);
                if (clsN == xd5.class) {
                    return new zeu(Void.class, false, true, false, false, false, true);
                }
                boolean z3 = clsN == egd.class;
                boolean z4 = clsN == ddw.class;
                boolean z5 = clsN == qmk.class;
                if (clsN != qgn.class && !z3 && !z4 && !z5) {
                    return null;
                }
                if (!(type instanceof ParameterizedType)) {
                    if (z3) {
                        str = "Flowable";
                    } else if (z4) {
                        str = "Single";
                    } else {
                        str = z5 ? "Maybe" : "Observable";
                    }
                    ea20.l(rr4.w(str, " return type must be parameterized as ", str, "<Foo> or ", str), "<? extends Foo>");
                    return null;
                }
                Type typeL3 = vbh.L(0, (ParameterizedType) type);
                Class clsN2 = vbh.N(typeL3);
                if (clsN2 == lbt.class) {
                    if (!(typeL3 instanceof ParameterizedType)) {
                        k530.f("Response must be parameterized as Response<Foo> or Response<? extends Foo>");
                        return null;
                    }
                    typeL = vbh.L(0, (ParameterizedType) typeL3);
                    z = false;
                    z2 = false;
                } else if (clsN2 != hct.class) {
                    typeL = typeL3;
                    z = false;
                    z2 = true;
                } else {
                    if (!(typeL3 instanceof ParameterizedType)) {
                        k530.f("Result must be parameterized as Result<Foo> or Result<? extends Foo>");
                        return null;
                    }
                    typeL = vbh.L(0, (ParameterizedType) typeL3);
                    z2 = false;
                    z = true;
                }
                return new zeu(typeL, z, z2, z3, z4, z5, false);
        }
    }
}
