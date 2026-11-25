package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class srh implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Function0 d;
    public final /* synthetic */ Function0 e;

    public /* synthetic */ srh(boolean z, Function0 function0, Function0 function1, byte b) {
        this.b = b;
        this.c = z;
        this.d = function0;
        this.e = function1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.b) {
            case 0:
                if (this.c) {
                    this.d.invoke();
                } else {
                    this.e.invoke();
                }
                break;
            default:
                if (this.c) {
                    this.d.invoke();
                } else {
                    this.e.invoke();
                }
                break;
        }
        return Unit.a;
    }
}
