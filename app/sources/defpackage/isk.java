package defpackage;

import com.alltrails.alltrails.R;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class isk implements m7v {
    public static final isk a = new isk();
    public static final p2z b = p2z.INSTANCE;

    @Override // defpackage.m7v
    public final int b() {
        return R.drawable.ic_denali_photo;
    }

    @Override // defpackage.m7v
    public final List c() {
        return iz4.j("Metadata Toolbox", "Pick media", "Video metadata", "Exif", "Photo metadata", "Capture location", "review-videos");
    }

    @Override // defpackage.m7v
    public final g3z d() {
        return b;
    }

    public final void e(tsk tskVar, rk5 rk5Var, int i) {
        tsk tskVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1688314035);
        int i2 = (wceVar.j(tskVar) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            lsk lskVar = (lsk) ut3.d0(tskVar.i, wceVar, 0).getValue();
            boolean z = (i2 & 14) == 4 || wceVar.j(tskVar);
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                tskVar2 = tskVar;
                hsk hskVar = new hsk(1, tskVar2, tsk.class, "dispatch", "dispatch(Lcom/alltrails/debug/drawer/toolboxes/media/MediaToolboxViewModel$Action;)V", 0, (byte) 0);
                wceVar.R0(hskVar);
                objO0 = hskVar;
            } else {
                tskVar2 = tskVar;
            }
            x9j.b(lskVar, (Function1) ((dfh) objO0), wceVar, 8);
        } else {
            tskVar2 = tskVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new voh(this, tskVar2, i, (byte) 21);
        }
    }

    @Override // defpackage.m7v
    public final String getTitle() {
        return "Metadata Toolbox";
    }
}
