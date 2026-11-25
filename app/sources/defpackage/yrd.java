package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class yrd {
    public static final void a(ncr ncrVar, Function0 function0, boolean z, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-873292376);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? wceVar.h(ncrVar) : wceVar.j(ncrVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.i(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.h(o7lVar) ? 2048 : 1024;
        }
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            int i3 = i2 >> 3;
            tb20.d(new bpy(R.string.for_you), z, o7lVar, null, szr.K(-604021756, wceVar, new gi3(ncrVar, function0, ((Boolean) wceVar.n(jog.a)).booleanValue())), wceVar, (i3 & SyslogConstants.LOG_ALERT) | 24576 | (i3 & 896), 8);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ae1((Object) ncrVar, (Object) function0, z, (Object) o7lVar, i, (byte) 7);
        }
    }
}
