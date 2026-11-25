package defpackage;

import com.alltrails.invalid.localmunity.service.feed.models.a;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class n0g implements pks {
    public final List a;
    public final a b;
    public final af0 c;
    public final wic d;
    public final int e;
    public final w7i f;
    public final io6 g;
    public final AtomicInteger h;
    public final oil i;

    public n0g(List list, a aVar, af0 af0Var, wic wicVar, int i, w7i w7iVar, io6 io6Var) {
        list.getClass();
        af0Var.getClass();
        wicVar.getClass();
        io6Var.getClass();
        this.a = list;
        this.b = aVar;
        this.c = af0Var;
        this.d = wicVar;
        this.e = i;
        this.f = w7iVar;
        this.g = io6Var;
        this.h = new AtomicInteger(0);
        this.i = uq50.f();
    }

    @Override // defpackage.pks
    public final void a(int i) {
        ln1.f0(this.f, null, null, new m0g(this, i, null), 3);
    }

    public n0g(a aVar, af0 af0Var, wic wicVar, int i, w7i w7iVar, io6 io6Var) {
        this(y9a.b, aVar, af0Var, wicVar, i, w7iVar, io6Var);
    }
}
