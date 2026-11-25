package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ybv implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ trw c;
    public final /* synthetic */ Function0 d;

    public /* synthetic */ ybv(trw trwVar, Function0 function0, byte b) {
        this.b = b;
        this.c = trwVar;
        this.d = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        Function0 function0 = this.d;
        trw trwVar = this.c;
        switch (b) {
            case 0:
                if (trwVar != null) {
                    ((ou8) trwVar).a();
                }
                function0.invoke();
                break;
            case 1:
                if (trwVar != null) {
                    ((ou8) trwVar).a();
                }
                function0.invoke();
                break;
            default:
                if (trwVar != null) {
                    ((ou8) trwVar).a();
                }
                function0.invoke();
                break;
        }
        return Unit.a;
    }
}
