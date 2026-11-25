package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class vu00 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ uwl c;

    public /* synthetic */ vu00(uwl uwlVar, byte b) {
        this.b = b;
        this.c = uwlVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        uwl uwlVar = this.c;
        switch (b) {
            case 0:
                uwlVar.b();
                return Unit.a;
            case 1:
                uwlVar.c();
                return Unit.a;
            default:
                return uwlVar.a();
        }
    }
}
