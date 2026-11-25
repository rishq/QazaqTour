package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class bbh {
    public static final evd a;
    public static final ckl b;
    public static final evd c;
    public static final evd d;
    public static final evd e;
    public static final evd f;
    public static final evd g;
    public static final evd h;
    public static final evd i;
    public static final evd j;
    public static final evd k;
    public static final evd l;
    public static final evd m;
    public static final evd n;
    public static final evd o;
    public static final evd p;
    public static final evd q;
    public static final evd r;

    static {
        evd evdVar = new evd("kotlin.Metadata");
        a = evdVar;
        if (evdVar.a.a.replace(CoreConstants.DOT, '/') == null) {
            wbh.a(7);
            throw null;
        }
        b = ckl.e("value");
        c = new evd(Target.class.getName());
        new evd(ElementType.class.getName());
        d = new evd(Retention.class.getName());
        new evd(RetentionPolicy.class.getName());
        e = new evd(Deprecated.class.getName());
        f = new evd(Documented.class.getName());
        g = new evd("java.lang.annotation.Repeatable");
        new evd("java.lang.annotation.Inherited");
        new evd(Override.class.getName());
        h = new evd("org.jetbrains.annotations.NotNull");
        i = new evd("org.jetbrains.annotations.Nullable");
        j = new evd("org.jetbrains.annotations.Mutable");
        k = new evd("org.jetbrains.annotations.ReadOnly");
        l = new evd("org.jetbrains.annotations.Unmodifiable");
        m = new evd("org.jetbrains.annotations.UnmodifiableView");
        n = new evd("kotlin.annotations.jvm.ReadOnly");
        o = new evd("kotlin.annotations.jvm.Mutable");
        p = new evd("kotlin.jvm.PurelyImplements");
        new evd("kotlin.jvm.internal");
        q = new evd("kotlin.jvm.internal.EnhancedNullability");
        r = new evd("kotlin.jvm.internal.EnhancedMutability");
    }
}
