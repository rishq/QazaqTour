package defpackage;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.net.URL;
import java.net.URLStreamHandlerFactory;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class q5g extends v4e implements Function0 {
    public static final q5g b = new q5g(0, v5g.class, "defaultFactoryFieldProvider", "defaultFactoryFieldProvider()Ljava/lang/reflect/Field;", 1);

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Field[] declaredFields = URL.class.getDeclaredFields();
        declaredFields.getClass();
        for (Field field : declaredFields) {
            if (Modifier.isStatic(field.getModifiers()) && Intrinsics.f(field.getType(), URLStreamHandlerFactory.class)) {
                field.setAccessible(true);
                return field;
            }
        }
        return null;
    }
}
