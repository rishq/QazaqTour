package defpackage;

import android.os.Bundle;
import com.alltrails.alltrails.ui.trail.TrailDetailsFragment;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class mw2 implements a4e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ o7l c;

    public /* synthetic */ mw2(o7l o7lVar, byte b) {
        this.b = b;
        this.c = o7lVar;
    }

    @Override // defpackage.a4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.b;
        o7l o7lVar = this.c;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj3;
                int iA = sh5.a((Integer) obj4, (f2s) obj, (j72) obj2);
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iA & 1, (iA & 129) != 128)) {
                    wq60.c(o7lVar, wceVar, 0);
                } else {
                    wceVar.w0();
                }
                break;
            case 1:
                f2s f2sVar = (f2s) obj;
                rk5 rk5Var2 = (rk5) obj3;
                int iIntValue = ((Integer) obj4).intValue();
                f2sVar.getClass();
                ((k72) obj2).getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ((wce) rk5Var2).h(f2sVar) ? 4 : 2;
                }
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue & 1, (iIntValue & 131) != 130)) {
                    aij.m(f2sVar, this.c, null, null, null, null, 0.0f, false, wceVar2, iIntValue & 14, 254);
                } else {
                    wceVar2.w0();
                }
                break;
            case 2:
                rk5 rk5Var3 = (rk5) obj3;
                int iD = cy3.d((Integer) obj4, (f2s) obj, (i72) obj2);
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iD & 1, (iD & 129) != 128)) {
                    nh60.a(o7lVar, wceVar3, 0);
                } else {
                    wceVar3.w0();
                }
                break;
            case 3:
                rk5 rk5Var4 = (rk5) obj3;
                int iA2 = sh5.a((Integer) obj4, (f2s) obj, (j72) obj2);
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(iA2 & 1, (iA2 & 129) != 128)) {
                    evg.m.x(o7lVar, wceVar4, 48);
                } else {
                    wceVar4.w0();
                }
                break;
            case 4:
                f2s f2sVar2 = (f2s) obj;
                rk5 rk5Var5 = (rk5) obj3;
                int iIntValue2 = ((Integer) obj4).intValue();
                f2sVar2.getClass();
                ((k72) obj2).getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= ((wce) rk5Var5).h(f2sVar2) ? 4 : 2;
                }
                wce wceVar5 = (wce) rk5Var5;
                if (wceVar5.t0(iIntValue2 & 1, (iIntValue2 & 131) != 130)) {
                    aij.m(f2sVar2, this.c, null, null, null, null, 0.0f, false, wceVar5, iIntValue2 & 14, 254);
                } else {
                    wceVar5.w0();
                }
                break;
            default:
                nml nmlVar = (nml) obj2;
                rk5 rk5Var6 = (rk5) obj3;
                sh5.v((Integer) obj4, (ic1) obj, nmlVar);
                Bundle bundleB = nmlVar.i.b();
                long j = bundleB != null ? bundleB.getLong("trailRemoteId") : 0L;
                wce wceVar6 = (wce) rk5Var6;
                wceVar6.A0(890228230, Long.valueOf(j));
                o7l o7lVarD = phw.d(o7lVar, 1.0f);
                TrailDetailsFragment.A2.getClass();
                Bundle bundleA = wtz.a(j, null, false, null);
                wceVar6.G0(1765406104);
                nie.a(TrailDetailsFragment.class, o7lVarD, oy2.V(wceVar6), bundleA, vxr.p, wceVar6, 0, 0);
                wceVar6.w(false);
                wceVar6.w(false);
                break;
        }
        return Unit.a;
    }
}
