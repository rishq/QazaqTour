package defpackage;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import io.ktor.http.ContentType;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class k2x {
    public static final ckl a;
    public static final ckl b;
    public static final ckl c;
    public static final ckl d;
    public static final ckl e;
    public static final evd f;
    public static final evd g;
    public static final evd h;
    public static final evd i;
    public static final ckl j;
    public static final evd k;
    public static final evd l;
    public static final evd m;
    public static final evd n;
    public static final evd o;
    public static final evd p;
    public static final Set q;

    static {
        ckl.e("field");
        ckl.e("value");
        a = ckl.e("values");
        b = ckl.e("entries");
        c = ckl.e(CoreConstants.VALUE_OF);
        ckl.e("copy");
        ckl.e("hashCode");
        ckl.e("toString");
        ckl.e("equals");
        ckl.e("code");
        d = ckl.e("name");
        ckl.e("main");
        ckl.e("nextChar");
        ckl.e("it");
        e = ckl.e("count");
        ckl.e("DefaultImpls");
        new evd("<dynamic>");
        evd evdVar = new evd("kotlin.coroutines");
        f = evdVar;
        new evd("kotlin.coroutines.jvm.internal");
        new evd("kotlin.coroutines.intrinsics");
        ckl.e("COROUTINE_SUSPENDED");
        g = evdVar.a(ckl.e("Continuation"));
        h = new evd("kotlin.Result");
        evd evdVar2 = new evd("kotlin.reflect");
        i = evdVar2;
        iz4.j("KProperty", "KMutableProperty", "KFunction", "KSuspendFunction");
        ckl cklVarE = ckl.e("kotlin");
        j = cklVarE;
        ckl.e(Action.KEY_ATTRIBUTE);
        evd evdVarY = ta20.Y(cklVarE);
        k = evdVarY;
        evd evdVarA = evdVarY.a(ckl.e("annotation"));
        l = evdVarA;
        evd evdVarA2 = evdVarY.a(ckl.e("collections"));
        m = evdVarA2;
        evdVarY.a(ckl.e("sequences"));
        evd evdVarA3 = evdVarY.a(ckl.e("ranges"));
        n = evdVarA3;
        evdVarY.a(ckl.e(ContentType.Text.TYPE));
        evd evdVarA4 = evdVarY.a(ckl.e("internal"));
        o = evdVarA4;
        evd evdVarA5 = evdVarY.a(ckl.e("concurrent")).a(ckl.e("atomics"));
        p = evdVarA5;
        new evd("error.NonExistentClass");
        q = w52.a0(new evd[]{evdVarY, evdVarA2, evdVarA3, evdVarA, evdVar2, evdVarA4, evdVar, evdVarA5});
    }
}
