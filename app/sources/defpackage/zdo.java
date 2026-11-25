package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class zdo implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ dol c;
    public final /* synthetic */ Function0 d;

    public /* synthetic */ zdo(dol dolVar, Function0 function0, byte b) {
        this.b = b;
        this.c = dolVar;
        this.d = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.b) {
            case 0:
                if (!this.c.b.C()) {
                    this.d.invoke();
                }
                break;
            default:
                if (!this.c.b.C()) {
                    this.d.invoke();
                }
                break;
        }
        return Unit.a;
    }
}
