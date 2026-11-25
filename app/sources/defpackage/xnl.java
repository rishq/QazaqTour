package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lxnl;", "Lvwl;", "Lunl;", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@twl("navigation")
public class xnl extends vwl {
    public final pjm c;

    public xnl(pjm pjmVar) {
        pjmVar.getClass();
        this.c = pjmVar;
    }

    @Override // defpackage.vwl
    public final void d(List list, nol nolVar) {
        list.getClass();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            nml nmlVar = (nml) it.next();
            enl enlVar = nmlVar.c;
            enlVar.getClass();
            unl unlVar = (unl) enlVar;
            els elsVar = new els();
            elsVar.b = nmlVar.i.b();
            zez zezVar = unlVar.h;
            int iU = zezVar.u();
            String strV = zezVar.v();
            if (iU == 0 && strV == null) {
                m050 m050Var = unlVar.c;
                String strG = m050Var.g();
                if (strG == null) {
                    strG = String.valueOf(m050Var.f());
                }
                k530.d("no start destination defined via app:startDestination for ".concat(zezVar.p(strG)));
                return;
            }
            enl enlVarL = strV != null ? zezVar.l(strV, false) : (enl) ut3.h0(zezVar.q(), iU);
            if (enlVarL == null) {
                k530.l(d6e.B("navigation destination ", zezVar.r(), " is not a direct child of this NavGraph"));
                return;
            }
            m050 m050Var2 = enlVarL.c;
            if (strV != null) {
                if (!strV.equals(m050Var2.h())) {
                    cnl cnlVarJ = m050Var2.j(strV);
                    Bundle bundle = cnlVarJ != null ? cnlVarJ.c : null;
                    if (bundle != null && !x9j.S(bundle)) {
                        aaa.b.getClass();
                        Bundle bundleX = ut3.X((Pair[]) Arrays.copyOf(new Pair[0], 0));
                        waj.a0(bundleX, bundle);
                        Bundle bundle2 = (Bundle) elsVar.b;
                        if (bundle2 != null) {
                            waj.a0(bundleX, bundle2);
                        }
                        elsVar.b = bundleX;
                    }
                }
                if (enlVarL.f().isEmpty()) {
                    continue;
                } else {
                    ArrayList arrayListK0 = bb20.k0(enlVarL.f(), new vz(elsVar, (byte) 19));
                    if (!arrayListK0.isEmpty()) {
                        i1f.l("Cannot navigate to startDestination ", enlVarL, ". Missing required arguments [", arrayListK0, 93);
                        return;
                    }
                }
            }
            this.c.b(enlVarL.b).d(a.c(b().h.b.b(enlVarL, m050Var2.c((Bundle) elsVar.b))), nolVar);
        }
    }

    @Override // defpackage.vwl
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public unl a() {
        return new unl(this);
    }
}
