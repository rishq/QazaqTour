package defpackage;

import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.settings.advanced.opensource.OpenSourceAttributionFragment;
import com.alltrails.infra.deeplink.navtypes.CameraEntryPoint;
import com.alltrails.infra.deeplink.navtypes.LogbookEntryPoint;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class tj2 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ dol c;

    public /* synthetic */ tj2(OpenSourceAttributionFragment openSourceAttributionFragment, dol dolVar) {
        this.b = (byte) 1;
        this.c = dolVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        dol dolVar = this.c;
        switch (b) {
            case 0:
                return dolVar;
            case 1:
                dolVar.getClass();
                Unit unit = Unit.a;
                dol.d(dolVar, "ManuallyCollected", new nol(false, false, -1, false, false, R.anim.slide_in_right, R.anim.slide_out_left, R.anim.slide_in_left, R.anim.slide_out_right), 4);
                return Unit.a;
            case 2:
                dolVar.e();
                return Unit.a;
            case 3:
                dol.c(dolVar, fjb.INSTANCE, uhj.C(new b7a((byte) 26)), 4);
                return Unit.a;
            case 4:
                dol.c(dolVar, ejb.INSTANCE, uhj.C(new b7a((byte) 25)), 4);
                return Unit.a;
            case 5:
                dolVar.b(new rwn(LogbookEntryPoint.Camera), x4h.D);
                return Unit.a;
            case 6:
                dolVar.e();
                dolVar.b.y(new rwn(LogbookEntryPoint.Result), mxn.d);
                return Unit.a;
            case 7:
                dolVar.b(new mwn(CameraEntryPoint.Result), mxn.e);
                return Unit.a;
            case 8:
                dolVar.e();
                dolVar.b.y(new mwn(CameraEntryPoint.Result), mxn.f);
                return Unit.a;
            case 9:
                dolVar.e();
                return Unit.a;
            case 10:
                dolVar.e();
                return Unit.a;
            case 11:
                dolVar.b(css.INSTANCE, new ais((byte) 8));
                return Unit.a;
            case 12:
                dol.c(dolVar, ass.INSTANCE, null, 6);
                return Unit.a;
            default:
                dol.c(dolVar, ous.INSTANCE, null, 6);
                return Unit.a;
        }
    }

    public /* synthetic */ tj2(dol dolVar, byte b) {
        this.b = b;
        this.c = dolVar;
    }
}
