package defpackage;

import java.lang.reflect.Field;
import java.net.URLStreamHandlerFactory;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class u5g extends e98 {
    public final qtg i;
    public final Function0 j;
    public final Function1 k;
    public final ufy l;
    public final u6a m;
    public final xef n;
    public boolean o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u5g(qtg qtgVar) {
        super(qtgVar, s2l.o, "huc_lite_data_source");
        q5g q5gVar = q5g.b;
        r5g r5gVar = r5g.b;
        this.i = qtgVar;
        this.j = q5gVar;
        this.k = r5gVar;
        xs5 xs5Var = qtgVar.a;
        this.l = qtgVar.b;
        zs5 zs5Var = (zs5) xs5Var;
        this.m = (u6a) zs5Var.q.e.getValue();
        this.n = new xef(1, zs5Var.q, lwm.class, "isUrlEnabled", "isUrlEnabled(Ljava/lang/String;)Z", 0, (byte) 9);
    }

    @Override // defpackage.e98
    public final void f() {
        if (this.o) {
            return;
        }
        try {
            qtg qtgVar = this.i;
            g(qtgVar.d, qtgVar.c);
        } finally {
            this.o = true;
        }
    }

    public final void g(cr4 cr4Var, xxg xxgVar) {
        Object fctVar;
        try {
            ect ectVar = gct.c;
            ijd ijdVar = new ijd(Class.forName("com.android.okhttp.HttpsHandler"), cr4Var, this, (byte) 7);
            Field field = (Field) this.j.invoke();
            URLStreamHandlerFactory bu8Var = null;
            if (field != null) {
                Object obj = field.get(null);
                if (obj instanceof URLStreamHandlerFactory) {
                    field.set(null, null);
                    bu8Var = new bu8((URLStreamHandlerFactory) obj, ijdVar, cr4Var, this);
                }
            }
            Function1 function1 = this.k;
            if (bu8Var == null) {
                bu8Var = (URLStreamHandlerFactory) ijdVar.invoke();
            }
            function1.invoke(bu8Var);
            fctVar = Unit.a;
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        Throwable thB = gct.b(fctVar);
        if (thB != null) {
            ((zxg) xxgVar).c(rxg.d, thB);
        }
    }
}
