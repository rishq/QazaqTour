package defpackage;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ot60 implements Callable {
    public final /* synthetic */ boolean b;
    public final /* synthetic */ String c;
    public final /* synthetic */ cs60 d;

    public /* synthetic */ ot60(boolean z, String str, cs60 cs60Var) {
        this.b = z;
        this.c = str;
        this.d = cs60Var;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ Object call() {
        return sx60.e(this.b, this.c, this.d);
    }
}
