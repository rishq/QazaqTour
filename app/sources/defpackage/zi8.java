package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class zi8 implements aj8 {
    public final ArrayList a = new ArrayList();

    public final void b(xi8 xi8Var) {
        xi8Var.getClass();
        this.a.add(xi8Var);
    }

    public final void c(mj8... mj8VarArr) {
        ArrayList arrayList = this.a;
        List listX = w52.X(mj8VarArr);
        h18.v(arrayList, listX, listX);
    }

    public final void d(mj8... mj8VarArr) {
        List listX = w52.X(mj8VarArr);
        listX.getClass();
        this.a.add(new wi8(listX));
    }
}
