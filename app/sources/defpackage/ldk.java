package defpackage;

import com.alltrails.alltrails.R;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ldk implements m7v {
    public static final ldk a = new ldk();
    public static final o2z b = o2z.INSTANCE;

    @Override // defpackage.m7v
    public final int b() {
        return R.drawable.ic_denali_map;
    }

    @Override // defpackage.m7v
    public final List c() {
        return iz4.j("Mapbox Debug Tools", "Other Map Tools", "Disconnect Mapbox from Network", "Clear Tile Cache", "Clear Offline Store", "Print Offline Stats", "Mapbox Debug Mode Enabled", "Draw Explore server bounding boxes on maps", "Show zoom level on maps", "Show Map Migration Dialog on Explore", "Offline Map Data", "Tile Regions", "Style Packs", "Refresh Offline Map Data", "Copy Offline Report", "Tile store load failures", "In Mapbox, no DB row", "In DB, no Mapbox region", "Map Styles and Tilesets", "Refresh Map Styles", "Copy Style Composition Report", "Print Map Styles to Log", "Expected Base Map Styles", "Style Files", "Tilesets", "Style id disagreements", "Tilesets with no maxzoom cap applied", "Duplicate style packs for one style", "Style packs with no matching style file", "Bundled assets served over localhost", "Downloaded tilesets no style references", "Expected but not cached");
    }

    @Override // defpackage.m7v
    public final g3z d() {
        return b;
    }

    public final void e(wdk wdkVar, rk5 rk5Var, int i) {
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-73436851);
        int i2 = (wceVar2.j(wdkVar) ? 4 : 2) | i;
        if (wceVar2.t0(i2 & 1, (i2 & 3) != 2)) {
            uhl uhlVarD0 = ut3.d0(wdkVar.j, wceVar2, 0);
            uhl uhlVarD1 = ut3.d0(wdkVar.l, wceVar2, 0);
            uhl uhlVarD2 = ut3.d0(wdkVar.n, wceVar2, 0);
            boolean zBooleanValue = ((Boolean) uhlVarD0.getValue()).booleanValue();
            a1o a1oVar = (a1o) uhlVarD1.getValue();
            mex mexVar = (mex) uhlVarD2.getValue();
            boolean z = (i2 & 14) == 4 || wceVar2.j(wdkVar);
            Object objO0 = wceVar2.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new aaj(1, wdkVar, wdk.class, "onAction", "onAction(Lcom/alltrails/debug/drawer/toolboxes/map/MapToolboxViewModel$Action;)V", 0, (byte) 27);
                wceVar2.R0(objO0);
            }
            Function1 function1 = (Function1) ((dfh) objO0);
            a1o a1oVar2 = a1o.c;
            mex mexVar2 = mex.c;
            wceVar = wceVar2;
            egj.b(zBooleanValue, a1oVar, mexVar, function1, wceVar, 0);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new voh(this, wdkVar, i, (byte) 17);
        }
    }

    @Override // defpackage.m7v
    public final String getTitle() {
        return "Map Toolbox";
    }
}
