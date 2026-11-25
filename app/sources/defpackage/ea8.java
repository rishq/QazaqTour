package defpackage;

import android.content.Context;
import io.netty.handler.codec.http.HttpConstants;
import java.util.List;
import kotlin.collections.a;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ea8 implements p0s {
    public final us5 b;
    public final Function1 c;
    public final to6 d;
    public final Object e = new Object();
    public volatile ca8 f;

    public ea8(us5 us5Var, Function1 function1, to6 to6Var) {
        this.b = us5Var;
        this.c = function1;
        this.d = to6Var;
    }

    @Override // defpackage.p0s
    public final Object getValue(Object obj, dgh dghVar) {
        ca8 ca8Var;
        Context context = (Context) obj;
        dghVar.getClass();
        ca8 ca8Var2 = this.f;
        if (ca8Var2 != null) {
            return ca8Var2;
        }
        synchronized (this.e) {
            try {
                if (this.f == null) {
                    Context applicationContext = context.getApplicationContext();
                    n3o n3oVar = new n3o(mxc.b, this.b, new da8(this, applicationContext));
                    Function1 function1 = this.c;
                    applicationContext.getClass();
                    List list = (List) function1.invoke(applicationContext);
                    to6 to6Var = this.d;
                    list.getClass();
                    this.f = new ca8(n3oVar, a.c(new oa0(list, null, HttpConstants.CR)), new ug5(), to6Var);
                }
                ca8Var = this.f;
                ca8Var.getClass();
            } catch (Throwable th) {
                throw th;
            }
        }
        return ca8Var;
    }
}
