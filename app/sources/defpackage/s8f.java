package defpackage;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class s8f extends sl6 {
    public final Gson a;

    public s8f(Gson gson) {
        this.a = gson;
    }

    public static s8f c(Gson gson) {
        if (gson != null) {
            return new s8f(gson);
        }
        k530.j("gson == null");
        return null;
    }

    @Override // defpackage.sl6
    public final tl6 a(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, yct yctVar) {
        TypeToken<?> typeToken = TypeToken.get(type);
        Gson gson = this.a;
        return new u8f(gson, gson.getAdapter(typeToken));
    }

    @Override // defpackage.sl6
    public final tl6 b(Type type, Annotation[] annotationArr, yct yctVar) {
        TypeToken<?> typeToken = TypeToken.get(type);
        Gson gson = this.a;
        return new z930(gson, gson.getAdapter(typeToken), (byte) 10);
    }
}
