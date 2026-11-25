package defpackage;

import io.netty.handler.codec.http.HttpHeaders;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.net.URI;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class g5g {
    public final e7t a;
    public final OkHttpClient b;
    public final tl6 c;

    public g5g(e7t e7tVar, OkHttpClient okHttpClient, tl6 tl6Var) {
        this.a = e7tVar;
        this.b = okHttpClient;
        this.c = tl6Var;
    }

    /* JADX WARN: Code duplicated, block: B:386:0x08e2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:387:0x08e4  */
    /* JADX WARN: Code duplicated, block: B:589:0x08fb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:596:0x08e6 A[SYNTHETIC] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static g5g b(yct yctVar, Class cls, Method method) {
        Type genericReturnType;
        boolean z;
        boolean z2;
        boolean z3;
        ut3 ut3Var;
        int i;
        ut3[] ut3VarArr;
        int i2;
        int i3;
        ut3 v2pVar;
        ut3 a3pVar;
        v2p v2pVar2;
        d7t d7tVar = new d7t(yctVar, cls, method);
        Annotation[] annotationArr = d7tVar.d;
        int length = annotationArr.length;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            String str = "HEAD";
            boolean z4 = true;
            ut3 ut3Var2 = null;
            if (i5 >= length) {
                if (d7tVar.o == null) {
                    throw vbh.V(method, null, "HTTP method annotation is required (e.g., @GET, @POST, etc.).", new Object[0]);
                }
                if (!d7tVar.p) {
                    if (d7tVar.r) {
                        throw vbh.V(method, null, "Multipart can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                    }
                    if (d7tVar.q) {
                        throw vbh.V(method, null, "FormUrlEncoded can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                    }
                }
                Annotation[][] annotationArr2 = d7tVar.e;
                int length2 = annotationArr2.length;
                d7tVar.w = new ut3[length2];
                int i6 = length2 - 1;
                int i7 = 0;
                while (i7 < length2) {
                    ut3[] ut3VarArr2 = d7tVar.w;
                    Type type = d7tVar.f[i7];
                    Annotation[] annotationArr3 = annotationArr2[i7];
                    int i8 = i7 == i6 ? 1 : i4;
                    if (annotationArr3 != null) {
                        int length3 = annotationArr3.length;
                        ut3Var = ut3Var2;
                        int i9 = i4;
                        while (i9 < length3) {
                            Annotation annotation = annotationArr3[i9];
                            Annotation[][] annotationArr4 = annotationArr2;
                            ut3 g3pVar = e3p.c;
                            int i10 = length2;
                            int i11 = i6;
                            if (annotation instanceof zp10) {
                                d7tVar.c(i7, type);
                                if (d7tVar.n) {
                                    throw vbh.Z(method, i7, "Multiple @Url method annotations found.", new Object[0]);
                                }
                                if (d7tVar.j) {
                                    throw vbh.Z(method, i7, "@Path parameters may not be used with @Url.", new Object[0]);
                                }
                                if (d7tVar.k) {
                                    throw vbh.Z(method, i7, "A @Url parameter must not come after a @Query.", new Object[0]);
                                }
                                if (d7tVar.l) {
                                    throw vbh.Z(method, i7, "A @Url parameter must not come after a @QueryName.", new Object[0]);
                                }
                                if (d7tVar.m) {
                                    throw vbh.Z(method, i7, "A @Url parameter must not come after a @QueryMap.", new Object[0]);
                                }
                                if (d7tVar.s != null) {
                                    throw vbh.Z(method, i7, "@Url cannot be used with @%s URL", d7tVar.o);
                                }
                                d7tVar.n = true;
                                if (type != n5g.class && type != String.class && type != URI.class && (!(type instanceof Class) || !"android.net.Uri".equals(((Class) type).getName()))) {
                                    throw vbh.Z(method, i7, "@Url must be okhttp3.HttpUrl, String, java.net.URI, or android.net.Uri type.", new Object[0]);
                                }
                                v2pVar = new f3p(method, i7);
                                i = i9;
                            } else {
                                i = i9;
                                boolean z5 = annotation instanceof pqp;
                                yct yctVar2 = d7tVar.a;
                                if (z5) {
                                    d7tVar.c(i7, type);
                                    if (d7tVar.k) {
                                        throw vbh.Z(method, i7, "A @Path parameter must not come after a @Query.", new Object[0]);
                                    }
                                    if (d7tVar.l) {
                                        throw vbh.Z(method, i7, "A @Path parameter must not come after a @QueryName.", new Object[0]);
                                    }
                                    if (d7tVar.m) {
                                        throw vbh.Z(method, i7, "A @Path parameter must not come after a @QueryMap.", new Object[0]);
                                    }
                                    if (d7tVar.n) {
                                        throw vbh.Z(method, i7, "@Path parameters may not be used with @Url.", new Object[0]);
                                    }
                                    if (d7tVar.s == null) {
                                        throw vbh.Z(method, i7, "@Path can only be used with relative url on @%s", d7tVar.o);
                                    }
                                    d7tVar.j = true;
                                    pqp pqpVar = (pqp) annotation;
                                    String strValue = pqpVar.value();
                                    if (!d7t.z.matcher(strValue).matches()) {
                                        throw vbh.Z(method, i7, "@Path parameter name must match %s. Found: %s", d7t.y.pattern(), strValue);
                                    }
                                    if (!d7tVar.v.contains(strValue)) {
                                        throw vbh.Z(method, i7, "URL \"%s\" does not contain \"{%s}\".", d7tVar.s, strValue);
                                    }
                                    yctVar2.e(type, annotationArr3);
                                    v2pVar = new b3p(d7tVar.c, i7, strValue, pqpVar.encoded());
                                } else {
                                    ut3VarArr = ut3VarArr2;
                                    i2 = i8;
                                    if (annotation instanceof itr) {
                                        d7tVar.c(i7, type);
                                        itr itrVar = (itr) annotation;
                                        String strValue2 = itrVar.value();
                                        boolean zEncoded = itrVar.encoded();
                                        Class clsN = vbh.N(type);
                                        i3 = length3;
                                        d7tVar.k = true;
                                        if (!Iterable.class.isAssignableFrom(clsN)) {
                                            if (clsN.isArray()) {
                                                yctVar2.e(d7t.a(clsN.getComponentType()), annotationArr3);
                                                v2pVar2 = new v2p(new c3p(strValue2, zEncoded), (byte) 1);
                                            } else {
                                                yctVar2.e(type, annotationArr3);
                                                v2pVar = new c3p(strValue2, zEncoded);
                                            }
                                            str = str;
                                        } else {
                                            if (!(type instanceof ParameterizedType)) {
                                                throw vbh.Z(method, i7, clsN.getSimpleName() + " must include generic type (e.g., " + clsN.getSimpleName() + "<String>)", new Object[0]);
                                            }
                                            yctVar2.e(vbh.L(0, (ParameterizedType) type), annotationArr3);
                                            v2pVar2 = new v2p(new c3p(strValue2, zEncoded), (byte) 0);
                                        }
                                        v2pVar = v2pVar2;
                                        str = str;
                                    } else {
                                        i3 = length3;
                                        if (annotation instanceof mtr) {
                                            d7tVar.c(i7, type);
                                            boolean zEncoded2 = ((mtr) annotation).encoded();
                                            Class clsN2 = vbh.N(type);
                                            d7tVar.l = true;
                                            if (!Iterable.class.isAssignableFrom(clsN2)) {
                                                if (clsN2.isArray()) {
                                                    yctVar2.e(d7t.a(clsN2.getComponentType()), annotationArr3);
                                                    v2pVar2 = new v2p(new d3p(zEncoded2), (byte) 1);
                                                } else {
                                                    yctVar2.e(type, annotationArr3);
                                                    v2pVar = new d3p(zEncoded2);
                                                }
                                                str = str;
                                            } else {
                                                if (!(type instanceof ParameterizedType)) {
                                                    throw vbh.Z(method, i7, clsN2.getSimpleName() + " must include generic type (e.g., " + clsN2.getSimpleName() + "<String>)", new Object[0]);
                                                }
                                                yctVar2.e(vbh.L(0, (ParameterizedType) type), annotationArr3);
                                                v2pVar2 = new v2p(new d3p(zEncoded2), (byte) 0);
                                            }
                                            v2pVar = v2pVar2;
                                            str = str;
                                        } else {
                                            str = str;
                                            if (annotation instanceof ltr) {
                                                d7tVar.c(i7, type);
                                                Class clsN3 = vbh.N(type);
                                                d7tVar.m = true;
                                                if (!Map.class.isAssignableFrom(clsN3)) {
                                                    throw vbh.Z(method, i7, "@QueryMap parameter type must be Map.", new Object[0]);
                                                }
                                                Type typeO = vbh.O(type, clsN3);
                                                if (!(typeO instanceof ParameterizedType)) {
                                                    throw vbh.Z(method, i7, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                                                }
                                                ParameterizedType parameterizedType = (ParameterizedType) typeO;
                                                Type typeL = vbh.L(0, parameterizedType);
                                                if (String.class != typeL) {
                                                    throw vbh.Z(method, i7, "@QueryMap keys must be of type String: " + typeL, new Object[0]);
                                                }
                                                yctVar2.e(vbh.L(1, parameterizedType), annotationArr3);
                                                g3pVar = new y2p((byte) 2, i7, method, ((ltr) annotation).encoded());
                                            } else if (annotation instanceof sjf) {
                                                d7tVar.c(i7, type);
                                                sjf sjfVar = (sjf) annotation;
                                                String strValue3 = sjfVar.value();
                                                Class clsN4 = vbh.N(type);
                                                if (Iterable.class.isAssignableFrom(clsN4)) {
                                                    if (!(type instanceof ParameterizedType)) {
                                                        throw vbh.Z(method, i7, clsN4.getSimpleName() + " must include generic type (e.g., " + clsN4.getSimpleName() + "<String>)", new Object[0]);
                                                    }
                                                    yctVar2.e(vbh.L(0, (ParameterizedType) type), annotationArr3);
                                                    v2pVar = new v2p(new x2p((byte) 1, strValue3, sjfVar.allowUnsafeNonAsciiValues()), (byte) 0);
                                                } else if (clsN4.isArray()) {
                                                    yctVar2.e(d7t.a(clsN4.getComponentType()), annotationArr3);
                                                    v2pVar = new v2p(new x2p((byte) 1, strValue3, sjfVar.allowUnsafeNonAsciiValues()), (byte) 1);
                                                } else {
                                                    yctVar2.e(type, annotationArr3);
                                                    g3pVar = new x2p((byte) 1, strValue3, sjfVar.allowUnsafeNonAsciiValues());
                                                }
                                            } else if (annotation instanceof akf) {
                                                if (type == vkf.class) {
                                                    v2pVar = new z2p(method, i7);
                                                } else {
                                                    d7tVar.c(i7, type);
                                                    Class clsN5 = vbh.N(type);
                                                    if (!Map.class.isAssignableFrom(clsN5)) {
                                                        throw vbh.Z(method, i7, "@HeaderMap parameter type must be Map or Headers.", new Object[0]);
                                                    }
                                                    Type typeO2 = vbh.O(type, clsN5);
                                                    if (!(typeO2 instanceof ParameterizedType)) {
                                                        throw vbh.Z(method, i7, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                                                    }
                                                    ParameterizedType parameterizedType2 = (ParameterizedType) typeO2;
                                                    Type typeL2 = vbh.L(0, parameterizedType2);
                                                    if (String.class != typeL2) {
                                                        throw vbh.Z(method, i7, "@HeaderMap keys must be of type String: " + typeL2, new Object[0]);
                                                    }
                                                    yctVar2.e(vbh.L(1, parameterizedType2), annotationArr3);
                                                    v2pVar = new y2p((byte) 1, i7, method, ((akf) annotation).allowUnsafeNonAsciiValues());
                                                }
                                            } else if (annotation instanceof dvc) {
                                                d7tVar.c(i7, type);
                                                if (!d7tVar.q) {
                                                    throw vbh.Z(method, i7, "@Field parameters can only be used with form encoding.", new Object[0]);
                                                }
                                                dvc dvcVar = (dvc) annotation;
                                                String strValue4 = dvcVar.value();
                                                boolean zEncoded3 = dvcVar.encoded();
                                                d7tVar.g = true;
                                                Class clsN6 = vbh.N(type);
                                                if (Iterable.class.isAssignableFrom(clsN6)) {
                                                    if (!(type instanceof ParameterizedType)) {
                                                        throw vbh.Z(method, i7, clsN6.getSimpleName() + " must include generic type (e.g., " + clsN6.getSimpleName() + "<String>)", new Object[0]);
                                                    }
                                                    yctVar2.e(vbh.L(0, (ParameterizedType) type), annotationArr3);
                                                    v2pVar = new v2p(new x2p((byte) 0, strValue4, zEncoded3), (byte) 0);
                                                } else if (clsN6.isArray()) {
                                                    yctVar2.e(d7t.a(clsN6.getComponentType()), annotationArr3);
                                                    v2pVar = new v2p(new x2p((byte) 0, strValue4, zEncoded3), (byte) 1);
                                                } else {
                                                    yctVar2.e(type, annotationArr3);
                                                    a3pVar = new x2p((byte) 0, strValue4, zEncoded3);
                                                    v2pVar = a3pVar;
                                                }
                                            } else if (annotation instanceof gvc) {
                                                d7tVar.c(i7, type);
                                                if (!d7tVar.q) {
                                                    throw vbh.Z(method, i7, "@FieldMap parameters can only be used with form encoding.", new Object[0]);
                                                }
                                                Class clsN7 = vbh.N(type);
                                                if (!Map.class.isAssignableFrom(clsN7)) {
                                                    throw vbh.Z(method, i7, "@FieldMap parameter type must be Map.", new Object[0]);
                                                }
                                                Type typeO3 = vbh.O(type, clsN7);
                                                if (!(typeO3 instanceof ParameterizedType)) {
                                                    throw vbh.Z(method, i7, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                                                }
                                                ParameterizedType parameterizedType3 = (ParameterizedType) typeO3;
                                                byte b = 0;
                                                Type typeL3 = vbh.L(0, parameterizedType3);
                                                if (String.class != typeL3) {
                                                    throw vbh.Z(method, i7, "@FieldMap keys must be of type String: " + typeL3, new Object[0]);
                                                }
                                                yctVar2.e(vbh.L(1, parameterizedType3), annotationArr3);
                                                d7tVar.g = true;
                                                v2pVar = new y2p(b, i7, method, ((gvc) annotation).encoded());
                                            } else if (annotation instanceof ipp) {
                                                d7tVar.c(i7, type);
                                                if (!d7tVar.r) {
                                                    throw vbh.Z(method, i7, "@Part parameters can only be used with multipart encoding.", new Object[0]);
                                                }
                                                ipp ippVar = (ipp) annotation;
                                                d7tVar.h = true;
                                                String strValue5 = ippVar.value();
                                                Class clsN8 = vbh.N(type);
                                                if (!strValue5.isEmpty()) {
                                                    vkf vkfVarY = vbh.Y("Content-Disposition", d6e.B("form-data; name=\"", strValue5, "\""), HttpHeaders.Names.CONTENT_TRANSFER_ENCODING, ippVar.encoding());
                                                    if (Iterable.class.isAssignableFrom(clsN8)) {
                                                        if (!(type instanceof ParameterizedType)) {
                                                            throw vbh.Z(method, i7, clsN8.getSimpleName() + " must include generic type (e.g., " + clsN8.getSimpleName() + "<String>)", new Object[0]);
                                                        }
                                                        byte b2 = 0;
                                                        Type typeL4 = vbh.L(0, (ParameterizedType) type);
                                                        if (yfl.class.isAssignableFrom(vbh.N(typeL4))) {
                                                            throw vbh.Z(method, i7, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                                                        }
                                                        v2pVar = new v2p(new a3p(method, i7, vkfVarY, yctVar2.c(typeL4, annotationArr3, annotationArr)), b2);
                                                    } else if (clsN8.isArray()) {
                                                        Class clsA = d7t.a(clsN8.getComponentType());
                                                        if (yfl.class.isAssignableFrom(clsA)) {
                                                            throw vbh.Z(method, i7, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                                                        }
                                                        v2pVar = new v2p(new a3p(method, i7, vkfVarY, yctVar2.c(clsA, annotationArr3, annotationArr)), (byte) 1);
                                                    } else {
                                                        if (yfl.class.isAssignableFrom(clsN8)) {
                                                            throw vbh.Z(method, i7, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                                                        }
                                                        a3pVar = new a3p(method, i7, vkfVarY, yctVar2.c(type, annotationArr3, annotationArr));
                                                        v2pVar = a3pVar;
                                                    }
                                                } else if (Iterable.class.isAssignableFrom(clsN8)) {
                                                    if (!(type instanceof ParameterizedType)) {
                                                        throw vbh.Z(method, i7, clsN8.getSimpleName() + " must include generic type (e.g., " + clsN8.getSimpleName() + "<String>)", new Object[0]);
                                                    }
                                                    byte b3 = 0;
                                                    if (!yfl.class.isAssignableFrom(vbh.N(vbh.L(0, (ParameterizedType) type)))) {
                                                        throw vbh.Z(method, i7, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                                                    }
                                                    v2pVar = new v2p(g3pVar, b3);
                                                } else if (clsN8.isArray()) {
                                                    if (!yfl.class.isAssignableFrom(clsN8.getComponentType())) {
                                                        throw vbh.Z(method, i7, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                                                    }
                                                    v2pVar = new v2p(g3pVar, (byte) 1);
                                                } else if (!yfl.class.isAssignableFrom(clsN8)) {
                                                    throw vbh.Z(method, i7, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                                                }
                                            } else if (annotation instanceof kpp) {
                                                d7tVar.c(i7, type);
                                                if (!d7tVar.r) {
                                                    throw vbh.Z(method, i7, "@PartMap parameters can only be used with multipart encoding.", new Object[0]);
                                                }
                                                d7tVar.h = true;
                                                Class clsN9 = vbh.N(type);
                                                if (!Map.class.isAssignableFrom(clsN9)) {
                                                    throw vbh.Z(method, i7, "@PartMap parameter type must be Map.", new Object[0]);
                                                }
                                                Type typeO4 = vbh.O(type, clsN9);
                                                if (!(typeO4 instanceof ParameterizedType)) {
                                                    throw vbh.Z(method, i7, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                                                }
                                                ParameterizedType parameterizedType4 = (ParameterizedType) typeO4;
                                                Type typeL5 = vbh.L(0, parameterizedType4);
                                                if (String.class != typeL5) {
                                                    throw vbh.Z(method, i7, "@PartMap keys must be of type String: " + typeL5, new Object[0]);
                                                }
                                                Type typeL6 = vbh.L(1, parameterizedType4);
                                                if (yfl.class.isAssignableFrom(vbh.N(typeL6))) {
                                                    throw vbh.Z(method, i7, "@PartMap values cannot be MultipartBody.Part. Use @Part List<Part> or a different value type instead.", new Object[0]);
                                                }
                                                g3pVar = new a3p(method, i7, yctVar2.c(typeL6, annotationArr3, annotationArr), ((kpp) annotation).encoding());
                                            } else if (annotation instanceof sf3) {
                                                d7tVar.c(i7, type);
                                                if (d7tVar.q || d7tVar.r) {
                                                    throw vbh.Z(method, i7, "@Body parameters cannot be used with form or multi-part encoding.", new Object[0]);
                                                }
                                                if (d7tVar.i) {
                                                    throw vbh.Z(method, i7, "Multiple @Body method annotations found.", new Object[0]);
                                                }
                                                try {
                                                    tl6 tl6VarC = yctVar2.c(type, annotationArr3, annotationArr);
                                                    d7tVar.i = true;
                                                    g3pVar = new w2p(method, i7, tl6VarC);
                                                } catch (RuntimeException e) {
                                                    throw vbh.a0(method, e, i7, "Unable to create @Body converter for %s", type);
                                                }
                                            } else if (annotation instanceof d6y) {
                                                d7tVar.c(i7, type);
                                                Class clsA2 = d7t.a(vbh.N(type));
                                                for (int i12 = i7 - 1; i12 >= 0; i12--) {
                                                    ut3 ut3Var3 = d7tVar.w[i12];
                                                    if ((ut3Var3 instanceof g3p) && ((g3p) ut3Var3).c.equals(clsA2)) {
                                                        throw vbh.Z(method, i7, "@Tag type " + clsA2.getName() + " is duplicate of " + zeq.b.c(method, i12) + " and would always overwrite its value.", new Object[0]);
                                                    }
                                                }
                                                g3pVar = new g3p(clsA2);
                                            } else {
                                                v2pVar = null;
                                            }
                                            v2pVar = g3pVar;
                                        }
                                    }
                                }
                                if (v2pVar != null) {
                                    if (ut3Var == null) {
                                        throw vbh.Z(method, i7, "Multiple Retrofit annotations found, only one allowed.", new Object[0]);
                                    }
                                    ut3Var = v2pVar;
                                }
                                i9 = i + 1;
                                annotationArr2 = annotationArr4;
                                length2 = i10;
                                i6 = i11;
                                length3 = i3;
                                ut3VarArr2 = ut3VarArr;
                                i8 = i2;
                                str = str;
                            }
                            ut3VarArr = ut3VarArr2;
                            i2 = i8;
                            i3 = length3;
                            if (v2pVar != null) {
                                if (ut3Var == null) {
                                    throw vbh.Z(method, i7, "Multiple Retrofit annotations found, only one allowed.", new Object[0]);
                                }
                                ut3Var = v2pVar;
                            }
                            i9 = i + 1;
                            annotationArr2 = annotationArr4;
                            length2 = i10;
                            i6 = i11;
                            length3 = i3;
                            ut3VarArr2 = ut3VarArr;
                            i8 = i2;
                            str = str;
                        }
                    } else {
                        ut3Var = null;
                    }
                    Annotation[][] annotationArr5 = annotationArr2;
                    int i13 = length2;
                    String str2 = str;
                    int i14 = i6;
                    ut3[] ut3VarArr3 = ut3VarArr2;
                    int i15 = i8;
                    if (ut3Var == null) {
                        if (i15 != 0) {
                            try {
                                if (vbh.N(type) == Continuation.class) {
                                    d7tVar.x = true;
                                    ut3Var = null;
                                }
                            } catch (NoClassDefFoundError unused) {
                            }
                        }
                        throw vbh.Z(method, i7, "No Retrofit annotation found.", new Object[0]);
                    }
                    ut3VarArr3[i7] = ut3Var;
                    i7++;
                    annotationArr2 = annotationArr5;
                    length2 = i13;
                    i6 = i14;
                    str = str2;
                    i4 = 0;
                    ut3Var2 = null;
                }
                String str3 = str;
                if (d7tVar.s == null && !d7tVar.n) {
                    throw vbh.V(method, null, "Missing either @%s URL or @Url parameter.", d7tVar.o);
                }
                boolean z6 = d7tVar.q;
                if (!z6 && !d7tVar.r && !d7tVar.p && d7tVar.i) {
                    throw vbh.V(method, null, "Non-body HTTP method cannot contain @Body.", new Object[0]);
                }
                if (z6 && !d7tVar.g) {
                    throw vbh.V(method, null, "Form-encoded method must contain at least one @Field.", new Object[0]);
                }
                if (d7tVar.r && !d7tVar.h) {
                    throw vbh.V(method, null, "Multipart method must contain at least one @Part.", new Object[0]);
                }
                e7t e7tVar = new e7t(d7tVar);
                Type genericReturnType2 = method.getGenericReturnType();
                if (vbh.P(genericReturnType2)) {
                    throw vbh.V(method, null, "Method return type must not include a type variable or wildcard: %s", genericReturnType2);
                }
                if (genericReturnType2 == Void.TYPE) {
                    throw vbh.V(method, null, "Service methods cannot return void.", new Object[0]);
                }
                Annotation[] annotations = method.getAnnotations();
                boolean z7 = e7tVar.l;
                if (z7) {
                    Type[] genericParameterTypes = method.getGenericParameterTypes();
                    Type typeL7 = ((ParameterizedType) genericParameterTypes[genericParameterTypes.length - 1]).getActualTypeArguments()[0];
                    if (typeL7 instanceof WildcardType) {
                        typeL7 = ((WildcardType) typeL7).getLowerBounds()[0];
                    }
                    if (vbh.N(typeL7) == lbt.class && (typeL7 instanceof ParameterizedType)) {
                        typeL7 = vbh.L(0, (ParameterizedType) typeL7);
                        z2 = true;
                        z3 = false;
                    } else {
                        if (vbh.N(typeL7) == wv3.class) {
                            throw vbh.V(method, null, "Suspend functions should not return Call, as they already execute asynchronously.\nChange its return type to %s", vbh.L(0, (ParameterizedType) typeL7));
                        }
                        z3 = vbh.f && typeL7 == Unit.class;
                        z2 = false;
                    }
                    genericReturnType = new db20(null, wv3.class, typeL7);
                    if (!vbh.Q(annotations, diw.class)) {
                        Annotation[] annotationArr6 = new Annotation[annotations.length + 1];
                        annotationArr6[0] = eiw.a;
                        System.arraycopy(annotations, 0, annotationArr6, 1, annotations.length);
                        annotations = annotationArr6;
                    }
                    z = z3;
                } else {
                    genericReturnType = method.getGenericReturnType();
                    z = false;
                    z2 = false;
                }
                try {
                    zv3 zv3VarA = yctVar.a(genericReturnType, annotations);
                    Type typeJ = zv3VarA.j();
                    if (typeJ == kbt.class) {
                        throw vbh.V(method, null, "'" + vbh.N(typeJ).getName() + "' is not a valid response body type. Did you mean ResponseBody?", new Object[0]);
                    }
                    if (typeJ == lbt.class) {
                        throw vbh.V(method, null, "Response must include generic type (e.g., Response<String>)", new Object[0]);
                    }
                    if (e7tVar.d.equals(str3) && !Void.class.equals(typeJ) && (!vbh.f || typeJ != Unit.class)) {
                        throw vbh.V(method, null, "HEAD method must use Void or Unit as response type.", new Object[0]);
                    }
                    try {
                        tl6 tl6VarD = yctVar.d(typeJ, method.getAnnotations());
                        OkHttpClient okHttpClient = yctVar.b;
                        if (z7) {
                            return z2 ? new e5g(e7tVar, okHttpClient, tl6VarD, zv3VarA, (byte) 1) : new f5g(e7tVar, okHttpClient, tl6VarD, zv3VarA, z);
                        }
                        return new e5g(e7tVar, okHttpClient, tl6VarD, zv3VarA, (byte) 0);
                    } catch (RuntimeException e2) {
                        throw vbh.V(method, e2, "Unable to create converter for %s", typeJ);
                    }
                } catch (RuntimeException e3) {
                    throw vbh.V(method, e3, "Unable to create call adapter for %s", genericReturnType);
                }
            }
            Annotation annotation2 = annotationArr[i5];
            if (annotation2 instanceof cx7) {
                d7tVar.b("DELETE", ((cx7) annotation2).value(), false);
            } else if (annotation2 instanceof c6e) {
                d7tVar.b("GET", ((c6e) annotation2).value(), false);
            } else if (annotation2 instanceof chf) {
                d7tVar.b("HEAD", ((chf) annotation2).value(), false);
            } else if (annotation2 instanceof ero) {
                d7tVar.b("PATCH", ((ero) annotation2).value(), true);
            } else if (annotation2 instanceof lro) {
                d7tVar.b("POST", ((lro) annotation2).value(), true);
            } else if (annotation2 instanceof mro) {
                d7tVar.b("PUT", ((mro) annotation2).value(), true);
            } else if (annotation2 instanceof sfn) {
                d7tVar.b("OPTIONS", ((sfn) annotation2).value(), false);
            } else if (annotation2 instanceof dhf) {
                dhf dhfVar = (dhf) annotation2;
                d7tVar.b(dhfVar.method(), dhfVar.path(), dhfVar.hasBody());
            } else if (annotation2 instanceof wkf) {
                wkf wkfVar = (wkf) annotation2;
                String[] strArrValue = wkfVar.value();
                if (strArrValue.length == 0) {
                    throw vbh.V(method, null, "@Headers annotation is empty.", new Object[0]);
                }
                boolean zAllowUnsafeNonAsciiValues = wkfVar.allowUnsafeNonAsciiValues();
                lb1 lb1Var = new lb1((byte) 4);
                int length4 = strArrValue.length;
                int i16 = 0;
                while (i16 < length4) {
                    String str4 = strArrValue[i16];
                    int iIndexOf = str4.indexOf(58);
                    boolean z8 = z4;
                    if (iIndexOf == -1 || iIndexOf == 0 || iIndexOf == str4.length() - 1) {
                        throw vbh.V(method, null, "@Headers value must be in the form \"Name: Value\". Found: \"%s\"", str4);
                    }
                    String strSubstring = str4.substring(0, iIndexOf);
                    String strTrim = str4.substring(iIndexOf + 1).trim();
                    if ("Content-Type".equalsIgnoreCase(strSubstring)) {
                        try {
                            Pattern pattern = usk.e;
                            d7tVar.u = eo1.s(strTrim);
                        } catch (IllegalArgumentException e4) {
                            throw vbh.V(method, e4, "Malformed content type: %s", strTrim);
                        }
                    } else if (zAllowUnsafeNonAsciiValues) {
                        lb1Var.h(strSubstring, strTrim);
                    } else {
                        lb1Var.d(strSubstring, strTrim);
                    }
                    i16++;
                    z4 = z8;
                }
                d7tVar.t = lb1Var.k();
            } else if (annotation2 instanceof xfl) {
                if (d7tVar.q) {
                    throw vbh.V(method, null, "Only one encoding annotation is allowed.", new Object[0]);
                }
                d7tVar.r = true;
            } else if (!(annotation2 instanceof mud)) {
                continue;
            } else {
                if (d7tVar.r) {
                    throw vbh.V(method, null, "Only one encoding annotation is allowed.", new Object[0]);
                }
                d7tVar.q = true;
            }
            i5++;
        }
    }

    public abstract Object a(s2o s2oVar, Object[] objArr);
}
