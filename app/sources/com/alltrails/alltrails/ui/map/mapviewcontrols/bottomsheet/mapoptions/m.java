package com.alltrails.alltrails.ui.map.mapviewcontrols.bottomsheet.mapoptions;

import android.R;
import androidx.fragment.app.y;
import com.alltrails.alltrails.ui.map.MapPageContext;
import defpackage.b40;
import defpackage.dio;
import defpackage.f9j;
import defpackage.j0k;
import defpackage.y9a;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class m implements l {
    public final void a(y yVar, long j, dio dioVar, b40 b40Var, String str, boolean z, boolean z2, MapPageContext mapPageContext, boolean z3, MapOptionsArgs.InitialTab initialTab, boolean z4) {
        List listR3;
        yVar.getClass();
        str.getClass();
        mapPageContext.getClass();
        if (yVar.F("MapLayerMenuSheetFragment") != null) {
            return;
        }
        boolean z5 = j > 0;
        if (dioVar == null || (listR3 = dioVar.R3()) == null) {
            listR3 = y9a.b;
        }
        MapOptionsArgs mapOptionsArgs = new MapOptionsArgs(false, z3, new MapOptionsArgs.MapDetailArgs(listR3, z5, false), new MapOptionsArgs.MapTypeArgs((b40Var == null || b40Var.equals(b40.NONE)) ? null : j0k.toMapIdentifier(b40Var), str), z, z2, false, mapPageContext, initialTab, z4);
        androidx.fragment.app.a aVar = new androidx.fragment.app.a(yVar);
        aVar.j(R.id.content, f9j.x(mapOptionsArgs), "MapLayerMenuSheetFragment", 1);
        aVar.d("MapLayerMenuSheetFragment");
        aVar.h(true, true);
    }
}
