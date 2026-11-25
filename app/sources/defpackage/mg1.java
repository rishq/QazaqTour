package defpackage;

import com.mapbox.maps.ClickInteraction;
import com.mapbox.maps.DragInteraction;
import com.mapbox.maps.LongClickInteraction;
import java.util.Map;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class mg1 extends unh implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ og1 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mg1(og1 og1Var, byte b) {
        super(2);
        this.h = b;
        this.i = og1Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.h;
        byte b2 = 0;
        og1 og1Var = this.i;
        switch (b) {
            case 0:
                String str = (String) obj;
                Map map = (Map) obj2;
                str.getClass();
                map.getClass();
                return ClickInteraction.Companion.layer$default(ClickInteraction.INSTANCE, str, null, null, new lg1(og1Var, map, b2), 6, null);
            case 1:
                String str2 = (String) obj;
                Map map2 = (Map) obj2;
                str2.getClass();
                map2.getClass();
                byte b3 = 1;
                return DragInteraction.Companion.layer$default(DragInteraction.INSTANCE, str2, null, new lg1(og1Var, map2, b3), new ng1(og1Var, b2), new ng1(og1Var, b3), 2, null);
            default:
                String str3 = (String) obj;
                Map map3 = (Map) obj2;
                str3.getClass();
                map3.getClass();
                return LongClickInteraction.Companion.layer$default(LongClickInteraction.INSTANCE, str3, null, null, new lg1(og1Var, map3, (byte) 2), 6, null);
        }
    }
}
