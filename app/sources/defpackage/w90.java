package defpackage;

import com.mapbox.maps.Style;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class w90 implements Style.OnStyleLoaded, i4e {
    public final /* synthetic */ String b;
    public final /* synthetic */ uhl c;

    public w90(String str, uhl uhlVar) {
        this.b = str;
        this.c = uhlVar;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof Style.OnStyleLoaded) && (obj instanceof i4e)) {
            return Intrinsics.f(getFunctionDelegate(), ((i4e) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // defpackage.i4e
    public final b4e getFunctionDelegate() {
        return new v4e(1, hzg.class, "apply", "invoke$lambda$2$0$apply(Ljava/lang/String;Landroidx/compose/runtime/State;Lcom/mapbox/maps/Style;)V", 0);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }

    @Override // com.mapbox.maps.Style.OnStyleLoaded
    public final void onStyleLoaded(Style style) {
        style.getClass();
        boolean zStyleLayerExists = style.styleLayerExists("POI-points-search");
        ((Function1) this.c.getValue()).invoke(Boolean.valueOf(zStyleLayerExists));
        if (zStyleLayerExists) {
            z90.a(style, this.b);
        }
    }
}
