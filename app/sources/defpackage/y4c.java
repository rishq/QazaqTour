package defpackage;

import com.mapbox.bindgen.Value;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class y4c {
    public final String a;
    public final ArrayList b = new ArrayList();

    public y4c(String str) {
        this.a = str;
    }

    public final void a(b5c b5cVar) {
        b5cVar.getClass();
        this.b.add(b5cVar);
    }

    public final void b(Function1 function1) {
        y4c y4cVar = new y4c("boolean");
        function1.invoke(y4cVar);
        this.b.add(y4cVar.c());
    }

    public final b5c c() {
        if (!this.a.equals("match")) {
            return new b5c(this);
        }
        y4c y4cVar = new y4c("match");
        ArrayList arrayList = this.b;
        int size = arrayList.size() - 1;
        int i = 0;
        for (Object obj : arrayList) {
            int i2 = i + 1;
            if (i < 0) {
                iz4.p();
                throw null;
            }
            b5c b5cVar = (b5c) obj;
            if (i % 2 == 1 && i != size) {
                b5cVar.getClass();
                if (b5cVar.getContents() instanceof List) {
                    Object contents = b5cVar.getContents();
                    contents.getClass();
                    List list = (List) contents;
                    Object contents2 = ((Value) CollectionsKt.U(list)).getContents();
                    if ("literal".equals(contents2 instanceof String ? (String) contents2 : null)) {
                        Object contents3 = ((Value) CollectionsKt.d0(list)).getContents();
                        if (contents3 instanceof List) {
                            b5cVar = new b5c((List) contents3);
                        }
                    }
                }
            }
            y4cVar.a(b5cVar);
            i = i2;
        }
        return new b5c(y4cVar);
    }

    public final void d(Function1 function1) {
        y4c y4cVar = new y4c("==");
        function1.invoke(y4cVar);
        this.b.add(y4cVar.c());
    }

    public final void e(String str) {
        str.getClass();
        b5c[] b5cVarArr = {new b5c(str)};
        y4c y4cVar = new y4c("get");
        y4cVar.a(b5cVarArr[0]);
        this.b.add(y4cVar.c());
    }

    public final void f(double d) {
        this.b.add(new b5c(d));
    }

    public final void g(long j) {
        this.b.add(new b5c(j));
    }

    public final void h(String str) {
        str.getClass();
        this.b.add(new b5c(str));
    }

    public final void i(List list) {
        list.getClass();
        y4c y4cVar = new y4c("literal");
        y4cVar.b.add(new b5c(list));
        this.b.add(y4cVar.c());
    }

    public final void j(boolean z) {
        this.b.add(new b5c(z));
    }

    public final void k(Function1 function1) {
        y4c y4cVar = new y4c("<");
        function1.invoke(y4cVar);
        this.b.add(y4cVar.c());
    }

    public final void l(double d, double d2, double d3, double d4) {
        y4c y4cVar = new y4c("rgba");
        b5c b5cVar = new b5c(d);
        ArrayList arrayList = y4cVar.b;
        arrayList.add(b5cVar);
        arrayList.add(new b5c(d2));
        arrayList.add(new b5c(d3));
        arrayList.add(new b5c(d4));
        this.b.add(y4cVar.c());
    }

    public final void m(Function1 function1) {
        y4c y4cVar = new y4c("case");
        function1.invoke(y4cVar);
        this.b.add(y4cVar.c());
    }

    public final void n() {
        this.b.add(new y4c("zoom").c());
    }
}
