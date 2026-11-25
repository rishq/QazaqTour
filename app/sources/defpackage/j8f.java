package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class j8f implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ k8f c;

    public /* synthetic */ j8f(k8f k8fVar, byte b) {
        this.b = b;
        this.c = k8fVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        k8f k8fVar = this.c;
        switch (b) {
            case 0:
                ((Function0) k8fVar.g.g).invoke();
                break;
            case 1:
                ((Function0) k8fVar.g.i).invoke();
                break;
            case 2:
                ((Function0) k8fVar.g.b).invoke();
                break;
            case 3:
                ((Function0) k8fVar.g.c).invoke();
                break;
            default:
                ((Function0) k8fVar.g.f).invoke();
                break;
        }
        return Unit.a;
    }
}
