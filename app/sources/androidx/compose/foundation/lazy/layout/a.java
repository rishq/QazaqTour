package androidx.compose.foundation.lazy.layout;

import defpackage.pl1;
import defpackage.wyg;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public final Object a(int i) {
        wyg wygVarE = b().e(i);
        return wygVarE.c.getType().invoke(Integer.valueOf(i - wygVarE.a));
    }

    public abstract pl1 b();

    public final Object c(int i) {
        Object objInvoke;
        wyg wygVarE = b().e(i);
        int i2 = i - wygVarE.a;
        Function1 key = wygVarE.c.getKey();
        return (key == null || (objInvoke = key.invoke(Integer.valueOf(i2))) == null) ? new DefaultLazyKey(i) : objInvoke;
    }
}
