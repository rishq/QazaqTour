package defpackage;

import com.qazaqtour.qazaqtour.ui.navigator.a;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class bdm implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ a c;
    public final /* synthetic */ double d;
    public final /* synthetic */ double e;

    public /* synthetic */ bdm(a aVar, double d, double d2, byte b) {
        this.b = b;
        this.c = aVar;
        this.d = d;
        this.e = d2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        double d = this.e;
        double d2 = this.d;
        a aVar = this.c;
        switch (b) {
            case 0:
                aVar.L6(new ysm(d2, d));
                break;
            default:
                aVar.L6(new ysm(d2, d));
                break;
        }
        return Unit.a;
    }
}
