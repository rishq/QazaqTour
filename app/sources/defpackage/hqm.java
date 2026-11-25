package defpackage;

import com.alltrails.alltrails.R;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hqm implements m7v {
    public static final hqm a = new hqm();
    public static final r2z b = r2z.INSTANCE;

    @Override // defpackage.m7v
    public final int b() {
        return R.drawable.ic_denali_location;
    }

    @Override // defpackage.m7v
    public final List c() {
        return iz4.j("Navigator Toolbox", "Show Navigator POI debug tools", "Live Share", "Clear Live Share Push Notification Popup", "Set live share link expired to 10 days in the past", "Clear live share link expired", "Clear Live Share Ending Soon Notification", "Simulate kill", "Auto-Pause", "Emit STILL Enter", "Emit STILL Exit", "cue direction locations", "highlight current segment", "raw gps line", "record gps file", "session overlay", "Blue dot", "Polling interval", "Location Requests", "Location batching", "HighAccuracyDeferred", "Override batching window", "Batching window", "Clear cached batching window XP value", "Data Management", "Clear directions cache", "Reset tbt free preview", "Clear airplane mode battery modal shown state");
    }

    @Override // defpackage.m7v
    public final g3z d() {
        return b;
    }

    public final void e(drm drmVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-380790003);
        int i2 = (wceVar.j(drmVar) ? 4 : 2) | i;
        boolean z = true;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            uhl uhlVarD0 = ut3.d0(drmVar.k, wceVar, 0);
            if ((i2 & 14) != 4 && !wceVar.j(drmVar)) {
                z = false;
            }
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new ijm(1, drmVar, drm.class, "onAction", "onAction(Lcom/alltrails/debug/drawer/toolboxes/navigator/NavigatorToolboxViewModel$Action;)V", 0, (byte) 15);
                wceVar.R0(objO0);
            }
            kqm.a((Function1) ((dfh) objO0), (crm) uhlVarD0.getValue(), wceVar, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new k4m(this, drmVar, i, (byte) 11);
        }
    }

    @Override // defpackage.m7v
    public final String getTitle() {
        return "Navigator Toolbox";
    }
}
