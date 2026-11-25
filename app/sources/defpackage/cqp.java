package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class cqp implements xyr, hvq {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cqp(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // defpackage.hvq
    public final Object b(String str, Function1 function1, yk6 yk6Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((hqp) obj).b(str, function1, yk6Var);
            default:
                return ((pvq) obj).b(str, function1, yk6Var);
        }
    }

    @Override // defpackage.xyr
    public final ofu d() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((hqp) obj).b;
            default:
                return ((pvq) obj).b;
        }
    }
}
