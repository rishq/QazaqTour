package defpackage;

import android.os.Build;
import androidx.media3.common.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class sr8 implements oyq {
    public final /* synthetic */ ds8 b;
    public final /* synthetic */ yr8 c;

    public /* synthetic */ sr8(ds8 ds8Var, yr8 yr8Var) {
        this.b = ds8Var;
        this.c = yr8Var;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x006b A[FALL_THROUGH] */
    @Override // defpackage.oyq
    public final boolean apply(Object obj) {
        Boolean bool;
        fww fwwVar;
        fww fwwVar2;
        a aVar = (a) obj;
        ds8 ds8Var = this.b;
        ds8Var.getClass();
        if (this.c.B && ((bool = ds8Var.j) == null || !bool.booleanValue())) {
            int i = aVar.J;
            if (i != -1 && i > 2) {
                String str = aVar.p;
                if (str != null) {
                    switch (str) {
                        case "audio/eac3-joc":
                        case "audio/ac3":
                        case "audio/ac4":
                        case "audio/eac3":
                            if (Build.VERSION.SDK_INT >= 32 && (fwwVar2 = ds8Var.h) != null && fwwVar2.b) {
                            }
                        default:
                            if (Build.VERSION.SDK_INT >= 32) {
                                break;
                            }
                            return false;
                    }
                } else if (Build.VERSION.SDK_INT >= 32 || (fwwVar = ds8Var.h) == null || !fwwVar.b || !fwwVar.c() || !ds8Var.h.d() || !ds8Var.h.a(ds8Var.i, aVar)) {
                    return false;
                }
            }
        }
        return true;
    }
}
