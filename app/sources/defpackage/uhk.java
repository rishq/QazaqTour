package defpackage;

import com.mapbox.common.Cancelable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class uhk implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Cancelable c;

    public /* synthetic */ uhk(Cancelable cancelable, byte b) {
        this.b = b;
        this.c = cancelable;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        Cancelable cancelable = this.c;
        switch (b) {
            case 0:
                cancelable.cancel();
                break;
            case 1:
                cancelable.cancel();
                break;
            case 2:
                cancelable.cancel();
                break;
            case 3:
                cancelable.cancel();
                break;
            default:
                cancelable.cancel();
                break;
        }
        return Unit.a;
    }
}
