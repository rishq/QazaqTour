package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class dnf implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ enf c;

    public /* synthetic */ dnf(enf enfVar, byte b) {
        this.b = b;
        this.c = enfVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        enf enfVar = this.c;
        switch (b) {
            case 0:
                m510 m510Var = enfVar.w;
                if (m510Var == null) {
                    throw d6e.x("Font resolution state is not set.");
                }
                m510Var.getValue();
                return Unit.a;
            default:
                m510 m510Var2 = enfVar.w;
                if (m510Var2 == null) {
                    throw d6e.x("Font resolution state is not set.");
                }
                m510Var2.getValue();
                return Unit.a;
        }
    }
}
