package defpackage;

import com.qazaqtour.qazaqtour.ui.flyover.FlyoverAnimationView;
import com.mapbox.maps.Style;
import com.mapbox.maps.StyleObjectInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class njd implements Style.OnStyleLoaded {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ njd(Object obj, Object obj2, Object obj3, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }

    @Override // com.mapbox.maps.Style.OnStyleLoaded
    public final void onStyleLoaded(Style style) {
        byte b = this.b;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                FlyoverAnimationView.c((FlyoverAnimationView) obj3, (hjd) obj2, (jjd) obj, style);
                break;
            default:
                Function1 function1 = (Function1) obj3;
                uhl uhlVar = (uhl) obj2;
                uhl uhlVar2 = (uhl) obj;
                List<StyleObjectInfo> styleLayers = style.getStyleLayers();
                ArrayList arrayList = new ArrayList(jz4.q(10, styleLayers));
                Iterator<T> it = styleLayers.iterator();
                while (it.hasNext()) {
                    arrayList.add(((StyleObjectInfo) it.next()).getId());
                }
                uhlVar.setValue(arrayList);
                Set setQ0 = CollectionsKt.Q0(style.getStyleSlots());
                uhlVar2.setValue(setQ0);
                function1.invoke(setQ0);
                break;
        }
    }
}
