package defpackage;

import com.qazaqtour.qazaqtour.ui.map.mapviewcontrols.bottomsheet.mapoptions.MapOptionsArgs;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class gmm extends v4e implements Function2 {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        ((ugm) this.receiver).L((MapOptionsArgs.InitialTab) obj, zBooleanValue);
        return Unit.a;
    }
}
