package defpackage;

import com.alltrails.alltrails.ui.map.mapviewcontrols.bottomsheet.mapoptions.MapOptionsArgs;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public interface tgm {
    static /* synthetic */ void f(tgm tgmVar, MapOptionsArgs.InitialTab initialTab, int i) {
        if ((i & 1) != 0) {
            initialTab = null;
        }
        tgmVar.L(initialTab, false);
    }

    void L(MapOptionsArgs.InitialTab initialTab, boolean z);

    void R();

    void W(List list);

    void X();

    c6x d();

    g1s h();

    void i(String str, boolean z);

    List j();

    void r(MapOptionsArgs.InitialTab initialTab);
}
