package defpackage;

import android.content.Context;
import io.netty.handler.codec.http.HttpConstants;
import java.util.List;
import kotlin.collections.a;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class izq implements p0s {
    public final String b;
    public final vn2 c;
    public final Function1 d;
    public final to6 e;
    public final Object f;
    public volatile hzq g;

    public izq(String str, vn2 vn2Var, Function1 function1, to6 to6Var) {
        str.getClass();
        this.b = str;
        this.c = vn2Var;
        this.d = function1;
        this.e = to6Var;
        this.f = new Object();
    }

    @Override // defpackage.p0s
    public final Object getValue(Object obj, dgh dghVar) {
        hzq hzqVar;
        Context context = (Context) obj;
        context.getClass();
        dghVar.getClass();
        hzq hzqVar2 = this.g;
        if (hzqVar2 != null) {
            return hzqVar2;
        }
        synchronized (this.f) {
            try {
                if (this.g == null) {
                    Context applicationContext = context.getApplicationContext();
                    ap6 ug5Var = this.c;
                    Function1 function1 = this.d;
                    applicationContext.getClass();
                    List list = (List) function1.invoke(applicationContext);
                    to6 to6Var = this.e;
                    sb1 sb1Var = new sb1(applicationContext, this, (byte) 11);
                    list.getClass();
                    fxc fxcVar = new fxc(new de1(sb1Var, (byte) 16));
                    if (ug5Var == null) {
                        ug5Var = new ug5();
                    }
                    this.g = new hzq(new hzq(new ca8(fxcVar, a.c(new oa0(list, null, HttpConstants.CR)), ug5Var, to6Var)));
                }
                hzqVar = this.g;
                hzqVar.getClass();
            } catch (Throwable th) {
                throw th;
            }
        }
        return hzqVar;
    }
}
