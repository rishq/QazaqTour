package defpackage;

import com.qazaqtour.invalid.localmunity.service.privacy.a;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class bfk implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ sfk c;

    public /* synthetic */ bfk(sfk sfkVar, byte b) {
        this.b = b;
        this.c = sfkVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        sfk sfkVar = this.c;
        b40 b40Var = (b40) obj;
        switch (b) {
            case 0:
                b40Var.getClass();
                return new ie5(new d43(sfkVar, b40Var, (byte) 3), (byte) 1);
            default:
                b40Var.getClass();
                tfj tfjVar = sfkVar.F;
                a privacyLevel = b40Var.getPrivacyLevel();
                tfj.b(tfjVar, "MapWorker", rr4.l("getMapPrivacyLevelByLocalId: ", privacyLevel != null ? l7r.a(privacyLevel) : null), null, 12);
                a privacyLevel2 = b40Var.getPrivacyLevel();
                return privacyLevel2 == null ? a.d.INSTANCE : privacyLevel2;
        }
    }
}
