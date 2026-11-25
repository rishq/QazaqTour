package defpackage;

import com.mapbox.maps.Style;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ny4 implements Style.OnStyleLoaded {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ArrayList c;

    public /* synthetic */ ny4(ArrayList arrayList, byte b) {
        this.b = b;
        this.c = arrayList;
    }

    @Override // com.mapbox.maps.Style.OnStyleLoaded
    public final void onStyleLoaded(Style style) {
        byte b = this.b;
        ArrayList<uex> arrayList = this.c;
        switch (b) {
            case 0:
                for (uex uexVar : arrayList) {
                    style.addImage(uexVar.a, uexVar.b);
                }
                break;
            default:
                for (uex uexVar2 : arrayList) {
                    style.addImage(uexVar2.a, uexVar2.b);
                }
                break;
        }
    }
}
