package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class fi8 {
    public final hz0 a;

    public fi8(hz0 hz0Var) {
        hz0Var.getClass();
        this.a = hz0Var;
    }

    public final void a(xj8 xj8Var) {
        xj8Var.getClass();
        boolean z = xj8Var instanceof rj8;
        hz0 hz0Var = this.a;
        if (z) {
            hk8 hk8VarA = ((rj8) xj8Var).a();
            String strA = hk8VarA.a();
            String strA2 = gi8.a(hk8VarA);
            String path = hk8VarA.getPath();
            String scheme = hk8VarA.getScheme();
            hz0Var.b(new li8(gi8.b(strA), strA2, path, scheme));
            hz0Var.b(new qj8(false, gi8.b(strA), strA2, path, scheme));
            return;
        }
        if (xj8Var instanceof wj8) {
            hk8 hk8VarA2 = ((wj8) xj8Var).a();
            String strA3 = hk8VarA2.a();
            String strA4 = gi8.a(hk8VarA2);
            String path2 = hk8VarA2.getPath();
            String scheme2 = hk8VarA2.getScheme();
            hz0Var.b(new li8(gi8.b(strA3), strA4, path2, scheme2));
            hz0Var.b(new qj8(false, gi8.b(strA3), strA4, path2, scheme2));
        }
    }

    public final void b(String str) {
        str.getClass();
        li8 li8Var = new li8(gi8.b(str), "", "", "");
        hz0 hz0Var = this.a;
        hz0Var.b(li8Var);
        hz0Var.b(new qj8(false, gi8.b(str), "", "", ""));
    }

    public final void c(hk8 hk8Var) {
        Map params = hk8Var.getParams();
        this.a.c(new lb20((String) params.get("utm_source"), (String) params.get("utm_medium"), (String) params.get("utm_campaign"), (String) params.get("utm_term"), (String) params.get("utm_content")));
    }
}
