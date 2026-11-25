package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class d6f implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ q5f c;
    public final /* synthetic */ p5f d;

    public /* synthetic */ d6f(q5f q5fVar, p5f p5fVar, byte b) {
        this.b = b;
        this.c = q5fVar;
        this.d = p5fVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        p5f p5fVar = this.d;
        q5f q5fVar = this.c;
        switch (b) {
            case 0:
                q5fVar.a(p5fVar);
                break;
            default:
                q5fVar.getClass();
                r2k r2kVar = p5fVar.a;
                boolean z = r2kVar instanceof a7c;
                a2k a2kVar = q5fVar.a;
                if (z) {
                    a2kVar.getClass();
                } else {
                    ((g4k) a2kVar).M6(new cba(r2kVar));
                }
                break;
        }
        return Unit.a;
    }
}
