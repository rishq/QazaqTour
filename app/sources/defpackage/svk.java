package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class svk {
    public static final void a(ncr ncrVar, Function0 function0, boolean z, boolean z2, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        boolean z3;
        o7l o7lVar2;
        ncrVar.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1312534508);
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
            i2 |= wceVar.i(z2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar.h(o7lVar) ? 16384 : 8192;
        }
        if (wceVar.t0(i2 & 1, (i2 & 9363) != 9362)) {
            bpy bpyVar = new bpy(R.string.membership);
            mx8 mx8Var = zfx.a;
            z3 = z;
            tb20.d(bpyVar, z3, o7lVar, z2 ? f29.d : l29.d, szr.K(-311056312, wceVar, new sbe(ncrVar, function0, (byte) 19)), wceVar, ((i2 >> 3) & SyslogConstants.LOG_ALERT) | 24576 | ((i2 >> 6) & 896), 0);
            o7lVar2 = o7lVar;
        } else {
            z3 = z;
            o7lVar2 = o7lVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ja4(ncrVar, function0, z3, z2, o7lVar2, i);
        }
    }

    public static final void b(o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1821001713);
        int i2 = (wceVar.h(o7lVar) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            vlf vlfVar = vlf.u;
            bpy bpyVar = new bpy(R.string.membership_page_subtitle);
            tiy tiyVar = tiy.Size200;
            mx8 mx8Var = zfx.a;
            vlfVar.C(bpyVar, tiyVar, ut3.J0(ut3.H0(o7lVar, y29.G, 0.0f, 2), 0.0f, y29.A, 0.0f, 0.0f, 13), null, null, f29.d, 0, 0, null, wceVar, 48, 0, 984);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zrd(o7lVar, i, (byte) 22);
        }
    }
}
