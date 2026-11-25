package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class sy30 implements xx30, b140 {
    public final String b;
    public final HashMap c = new HashMap();

    public sy30(String str) {
        this.b = str;
    }

    public abstract b140 a(gi40 gi40Var, List list);

    @Override // defpackage.b140
    public final Double c() {
        return Double.valueOf(Double.NaN);
    }

    @Override // defpackage.b140
    public final String d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sy30)) {
            return false;
        }
        sy30 sy30Var = (sy30) obj;
        String str = this.b;
        if (str != null) {
            return str.equals(sy30Var.b);
        }
        return false;
    }

    @Override // defpackage.b140
    public final b140 f(String str, gi40 gi40Var, ArrayList arrayList) {
        return "toString".equals(str) ? new j240(this.b) : s9j.V(this, new j240(str), gi40Var, arrayList);
    }

    @Override // defpackage.b140
    public final Iterator h() {
        return new fz30(this.c.keySet().iterator());
    }

    public final int hashCode() {
        String str = this.b;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    @Override // defpackage.b140
    public final Boolean k() {
        return Boolean.TRUE;
    }

    @Override // defpackage.xx30
    public final b140 l(String str) {
        HashMap map = this.c;
        return map.containsKey(str) ? (b140) map.get(str) : b140.p1;
    }

    @Override // defpackage.xx30
    public final boolean t(String str) {
        return this.c.containsKey(str);
    }

    @Override // defpackage.xx30
    public final void u(String str, b140 b140Var) {
        HashMap map = this.c;
        if (b140Var == null) {
            map.remove(str);
        } else {
            map.put(str, b140Var);
        }
    }

    @Override // defpackage.b140
    public b140 i() {
        return this;
    }
}
