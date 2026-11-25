package defpackage;

import java.util.Map;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class nj9 implements iju {
    public final /* synthetic */ jju b;
    public final y04 c;

    public nj9(jju jjuVar, y04 y04Var) {
        this.b = jjuVar;
        this.c = y04Var;
    }

    @Override // defpackage.iju
    public final hju a(String str, Function0 function0) {
        return this.b.a(str, function0);
    }

    @Override // defpackage.iju
    public final boolean d(Object obj) {
        return this.b.d(obj);
    }

    @Override // defpackage.iju
    public final Map e() {
        return this.b.e();
    }

    @Override // defpackage.iju
    public final Object f(String str) {
        return this.b.f(str);
    }
}
