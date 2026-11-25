package defpackage;

import java.lang.ref.SoftReference;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class mos implements Function0 {
    public static final pk5 d = new pk5(25);
    public final Function0 b;
    public volatile SoftReference c;

    public mos(Object obj, Function0 function0) {
        if (function0 == null) {
            k530.l("Argument for @NotNull parameter 'initializer' of kotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal.<init> must not be null");
            throw null;
        }
        this.c = null;
        this.b = function0;
        if (obj != null) {
            this.c = new SoftReference(obj);
        }
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object obj;
        Object obj2 = d;
        SoftReference softReference = this.c;
        if (softReference != null && (obj = softReference.get()) != null) {
            if (obj == obj2) {
                return null;
            }
            return obj;
        }
        Object objInvoke = this.b.invoke();
        if (objInvoke != null) {
            obj2 = objInvoke;
        }
        this.c = new SoftReference(obj2);
        return objInvoke;
    }
}
