package defpackage;

import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class x76 {
    public final qs3 a;
    public n030 b;
    public int c;
    public final ArrayList d;

    public x76() {
        new ArrayList();
        this.a = new qs3(new char[0]);
        this.c = 0;
        this.d = new ArrayList();
    }

    public static o7l a(o7l o7lVar, g76 g76Var, Function1 function1) {
        return o7lVar.d(new w76(g76Var, function1));
    }

    public final g76 b() {
        int i = this.c;
        this.c = i + 1;
        ArrayList arrayList = this.d;
        g76 g76Var = (g76) CollectionsKt.W(i, arrayList);
        if (g76Var != null) {
            return g76Var;
        }
        g76 g76Var2 = new g76(Integer.valueOf(this.c));
        arrayList.add(g76Var2);
        return g76Var2;
    }

    public final void c() {
        this.a.f.clear();
        this.c = 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x76)) {
            return false;
        }
        return this.a.equals(((x76) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
