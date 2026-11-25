package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class myq {
    public final f310 a;
    public final List b;
    public final String c;
    public final myq d;

    public myq(f310 f310Var, List list, String str) {
        list.getClass();
        this.a = f310Var;
        this.b = list;
        this.c = str;
        myq myqVar = null;
        if (str != null) {
            f310 f310VarA = f310Var != null ? f310Var.a() : null;
            List<f310> list2 = list;
            ArrayList arrayList = new ArrayList(jz4.q(10, list2));
            for (f310 f310Var2 : list2) {
                arrayList.add(f310Var2 != null ? f310Var2.a() : null);
            }
            myqVar = new myq(f310VarA, arrayList, null);
        }
        this.d = myqVar;
    }

    public final String a() {
        return this.c;
    }

    public final List b() {
        return this.b;
    }

    public final f310 c() {
        return this.a;
    }

    public final myq d() {
        return this.d;
    }
}
