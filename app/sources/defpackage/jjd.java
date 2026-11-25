package defpackage;

import com.alltrails.alltrails.ui.flyover.FlyoverAnimationView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class jjd implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ FlyoverAnimationView c;

    public /* synthetic */ jjd(FlyoverAnimationView flyoverAnimationView, byte b) {
        this.b = b;
        this.c = flyoverAnimationView;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        FlyoverAnimationView flyoverAnimationView = this.c;
        switch (b) {
            case 0:
                pjd pjdVar = flyoverAnimationView.k;
                if (pjdVar != null) {
                    pjdVar.G3();
                }
                return Unit.a;
            case 1:
                pjd pjdVar2 = flyoverAnimationView.k;
                if (pjdVar2 != null) {
                    pjdVar2.f3();
                }
                return Unit.a;
            default:
                return FlyoverAnimationView.d(flyoverAnimationView);
        }
    }
}
