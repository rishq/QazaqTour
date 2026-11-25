package defpackage;

import android.content.Context;
import com.google.android.datatransport.cct.CctBackendFactory;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class m2l {
    public final fzq a;
    public final rt60 b;
    public final HashMap c;

    public m2l(Context context, rt60 rt60Var) {
        fzq fzqVar = new fzq((Object) context, (byte) 14);
        this.c = new HashMap();
        this.a = fzqVar;
        this.b = rt60Var;
    }

    public final synchronized rq00 a(String str) {
        if (this.c.containsKey(str)) {
            return (rq00) this.c.get(str);
        }
        CctBackendFactory cctBackendFactoryC = this.a.C(str);
        if (cctBackendFactoryC == null) {
            return null;
        }
        rt60 rt60Var = this.b;
        rq00 rq00VarCreate = cctBackendFactoryC.create(new ss2((Context) rt60Var.b, (qyx) rt60Var.c, (qyx) rt60Var.d, str));
        this.c.put(str, rq00VarCreate);
        return rq00VarCreate;
    }
}
