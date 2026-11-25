package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public class p040 implements xx30, b140 {
    public final HashMap b = new HashMap();

    @Override // defpackage.b140
    public final Double c() {
        return Double.valueOf(Double.NaN);
    }

    @Override // defpackage.b140
    public final String d() {
        return "[object Object]";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof p040) {
            return this.b.equals(((p040) obj).b);
        }
        return false;
    }

    public b140 f(String str, gi40 gi40Var, ArrayList arrayList) {
        return "toString".equals(str) ? new j240(toString()) : s9j.V(this, new j240(str), gi40Var, arrayList);
    }

    @Override // defpackage.b140
    public final Iterator h() {
        return new fz30(this.b.keySet().iterator());
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override // defpackage.b140
    public final b140 i() {
        p040 p040Var = new p040();
        for (Map.Entry entry : this.b.entrySet()) {
            boolean z = entry.getValue() instanceof xx30;
            HashMap map = p040Var.b;
            if (z) {
                map.put((String) entry.getKey(), (b140) entry.getValue());
            } else {
                map.put((String) entry.getKey(), ((b140) entry.getValue()).i());
            }
        }
        return p040Var;
    }

    @Override // defpackage.b140
    public final Boolean k() {
        return Boolean.TRUE;
    }

    @Override // defpackage.xx30
    public final b140 l(String str) {
        HashMap map = this.b;
        return map.containsKey(str) ? (b140) map.get(str) : b140.p1;
    }

    @Override // defpackage.xx30
    public final boolean t(String str) {
        return this.b.containsKey(str);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{");
        HashMap map = this.b;
        if (!map.isEmpty()) {
            for (String str : map.keySet()) {
                sb.append(String.format("%s: %s,", str, map.get(str)));
            }
            sb.deleteCharAt(sb.lastIndexOf(","));
        }
        sb.append("}");
        return sb.toString();
    }

    @Override // defpackage.xx30
    public final void u(String str, b140 b140Var) {
        HashMap map = this.b;
        if (b140Var == null) {
            map.remove(str);
        } else {
            map.put(str, b140Var);
        }
    }
}
