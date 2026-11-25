package defpackage;

import android.app.Activity;
import androidx.fragment.app.y;
import com.alltrails.alltrails.ui.map.mapviewcontrols.bottomsheet.mapoptions.n;
import com.alltrails.infra.plus.upsell.domain.UpsellTrigger;
import com.alltrails.model.MapIdentifier;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class da2 {
    public static final /* synthetic */ int g = 0;
    public final ige a;
    public final n b;
    public final ftg c;
    public final yif d;
    public final gw7 e;
    public final qhf f;

    static {
        int i = ige.e;
    }

    public da2(ige igeVar, n nVar, ftg ftgVar, yif yifVar, gw7 gw7Var, qhf qhfVar) {
        yifVar.getClass();
        this.a = igeVar;
        this.b = nVar;
        this.c = ftgVar;
        this.d = yifVar;
        this.e = gw7Var;
        this.f = qhfVar;
    }

    public final void a(MapIdentifier mapIdentifier, Activity activity, y yVar, l8i l8iVar, cm9 cm9Var, UpsellTrigger upsellTrigger, Function0 function0, Function1 function1) {
        mapIdentifier.getClass();
        activity.getClass();
        yVar.getClass();
        l8iVar.getClass();
        upsellTrigger.getClass();
        function1.getClass();
        uq50.O(new ced(j740.v(((zif) this.d).a(afe.b)), new ca2(this, cm9Var, activity, upsellTrigger, mapIdentifier, l8iVar, yVar, function1, function0, null), (byte) 2), vbh.B(l8iVar.getLifecycle()));
    }

    public final void c(String str, MapIdentifier mapIdentifier, Activity activity, y yVar, l8i l8iVar, UpsellTrigger upsellTrigger, v0k v0kVar, Function0 function0, Function1 function1) {
        mapIdentifier.getClass();
        activity.getClass();
        yVar.getClass();
        l8iVar.getClass();
        upsellTrigger.getClass();
        v0kVar.getClass();
        function1.getClass();
        a(mapIdentifier, activity, yVar, l8iVar, new zk60(str, v0kVar), upsellTrigger, function0, function1);
    }
}
