package defpackage;

import com.alltrails.alltrails.ui.settings.advanced.opensource.OpenSourceAttributionFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c64 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ OpenSourceAttributionFragment c;
    public final /* synthetic */ dol d;

    public /* synthetic */ c64(OpenSourceAttributionFragment openSourceAttributionFragment, dol dolVar, byte b) {
        this.b = b;
        this.c = openSourceAttributionFragment;
        this.d = dolVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        dol dolVar = this.d;
        OpenSourceAttributionFragment openSourceAttributionFragment = this.c;
        switch (b) {
            case 0:
                m0i m0iVar = (m0i) obj;
                m0iVar.getClass();
                m0i.e(m0iVar, null, null, new gh5(true, 1143229755, new uu1(openSourceAttributionFragment, (byte) 3)), 3);
                m0i.e(m0iVar, null, null, new gh5(true, 680430066, new vr(openSourceAttributionFragment, dolVar, (byte) 6)), 3);
                break;
            default:
                vnl vnlVar = (vnl) obj;
                vnlVar.getClass();
                uq50.t(vnlVar, "Disambiguation", null, null, null, null, null, new gh5(true, 2084420495, new fr(openSourceAttributionFragment, dolVar, (byte) 12)), 254);
                uq50.t(vnlVar, "ManuallyCollected", null, null, null, null, null, new gh5(true, -528052424, new ji5(openSourceAttributionFragment)), 254);
                break;
        }
        return Unit.a;
    }
}
