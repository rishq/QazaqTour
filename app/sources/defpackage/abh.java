package defpackage;

import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class abh {
    public static final evd a;
    public static final jn4 b;

    static {
        evd evdVar = new evd("kotlin.jvm.JvmField");
        a = evdVar;
        oie.L(evdVar);
        oie.L(new evd("kotlin.reflect.jvm.internal.ReflectionFactoryImpl"));
        b = oie.x("kotlin/jvm/internal/RepeatableContainer", false);
    }

    public static final String a(String str) {
        str.getClass();
        if (c(str)) {
            return str;
        }
        return "get" + c5q.t(str);
    }

    public static final String b(String str) {
        str.getClass();
        StringBuilder sb = new StringBuilder("set");
        sb.append(c(str) ? str.substring(2) : c5q.t(str));
        return sb.toString();
    }

    public static final boolean c(String str) {
        char cCharAt;
        str.getClass();
        return c.t(str, "is", false) && str.length() != 2 && ('a' > (cCharAt = str.charAt(2)) || cCharAt > 'z');
    }
}
