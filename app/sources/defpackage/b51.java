package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class b51 {
    public boolean a = true;
    public boolean b;
    public Object c;
    public Serializable d;

    public s26 a() {
        return new s26(this.a, this.b, (String[]) this.c, (String[]) this.d);
    }

    public void b(zl4... zl4VarArr) {
        if (!this.a) {
            k530.l("no cipher suites for cleartext connections");
            return;
        }
        ArrayList arrayList = new ArrayList(zl4VarArr.length);
        for (zl4 zl4Var : zl4VarArr) {
            arrayList.add(zl4Var.a);
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        c((String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public void c(String... strArr) {
        if (!this.a) {
            k530.l("no cipher suites for cleartext connections");
        } else if (strArr.length != 0) {
            this.c = (String[]) strArr.clone();
        } else {
            k530.l("At least one cipher suite is required");
        }
    }

    public a51 d() {
        return (a51) ((v2y) this.d).getValue();
    }

    public void e(zvy... zvyVarArr) {
        if (!this.a) {
            k530.l("no TLS versions for cleartext connections");
            return;
        }
        ArrayList arrayList = new ArrayList(zvyVarArr.length);
        for (zvy zvyVar : zvyVarArr) {
            arrayList.add(zvyVar.javaName());
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        f((String[]) Arrays.copyOf(strArr, strArr.length));
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.Serializable, java.lang.String[]] */
    public void f(String... strArr) {
        if (!this.a) {
            k530.l("no TLS versions for cleartext connections");
        } else if (strArr.length != 0) {
            this.d = (String[]) strArr.clone();
        } else {
            k530.l("At least one TLS version is required");
        }
    }
}
