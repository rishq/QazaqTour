package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class z3a implements wtw, vb2, yuw {
    public final s7a a;
    public final y8o b;

    public z3a(s7a s7aVar, xp30 xp30Var, y8o y8oVar) {
        xp30Var.getClass();
        y8oVar.getClass();
        this.a = s7aVar;
        this.b = y8oVar;
    }

    @Override // defpackage.wtw
    public final void A(String str, Long l, y7a y7aVar) {
        str.getClass();
        ld5 ld5Var = new ld5((byte) 1);
        y7aVar.invoke(ld5Var);
        Map map = (Map) ld5Var.b;
        LinkedHashMap linkedHashMap = new LinkedHashMap(rjk.a(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            linkedHashMap.put(entry.getKey(), entry.getValue().toString());
        }
        this.a.o(str, l, linkedHashMap);
    }

    @Override // defpackage.vb2
    public final void B(String str, List list) {
        str.getClass();
        list.getClass();
        s(str, list.toString());
    }

    @Override // defpackage.vb2
    public final void D(String str, List list) {
        str.getClass();
        list.getClass();
        s(str, list.toString());
    }

    @Override // defpackage.vb2
    public final void F(String str, List list) {
        str.getClass();
        list.getClass();
        s(str, list.toString());
    }

    @Override // defpackage.wtw
    public final auw a() {
        auw auwVarA = this.a.a();
        return auwVarA == null ? this.b.a().a() : auwVarA;
    }

    @Override // defpackage.wtw
    public final boolean c() {
        return this.a.c();
    }

    @Override // defpackage.wtw
    public final void e(k92 k92Var) {
        k92Var.getClass();
        s7a s7aVar = this.a;
        if (s7aVar.c()) {
            s7aVar.e(k92Var);
        }
    }

    @Override // defpackage.vb2
    public final void k(double d, String str) {
        str.getClass();
        s(str, String.valueOf(d));
    }

    @Override // defpackage.vb2
    public final void l(String str, ArrayList arrayList) {
        str.getClass();
        s(str, arrayList.toString());
    }

    @Override // defpackage.vb2
    public final void p(String str, boolean z) {
        str.getClass();
        s(str, String.valueOf(z));
    }

    @Override // defpackage.wtw
    public final void r(long j) {
        s7a s7aVar = this.a;
        if (s7aVar.c()) {
            j740.V(s7aVar, null, Long.valueOf(j / 1000000), 1);
        }
    }

    @Override // defpackage.vb2
    public final void s(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.a.q(str, str2);
    }

    @Override // defpackage.wtw
    public final void setName(String str) {
        str.getClass();
        this.a.d(str);
    }

    @Override // defpackage.vb2
    public final void u(long j, String str) {
        str.getClass();
        s(str, String.valueOf(j));
    }

    @Override // defpackage.yuw
    public final void v(auw auwVar, y7a y7aVar) {
        ld5 ld5Var = new ld5((byte) 1);
        y7aVar.invoke(ld5Var);
        Map map = (Map) ld5Var.b;
        LinkedHashMap linkedHashMap = new LinkedHashMap(rjk.a(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            linkedHashMap.put(entry.getKey(), entry.getValue().toString());
        }
        this.a.n(auwVar, linkedHashMap);
    }

    @Override // defpackage.vb2
    public final void x(String str, byte[] bArr) {
        str.getClass();
        String string = Arrays.toString(bArr);
        string.getClass();
        s(str, string);
    }

    @Override // defpackage.vb2
    public final void z(String str, kh1 kh1Var) {
        str.getClass();
        s(str, kh1Var.toString());
    }
}
