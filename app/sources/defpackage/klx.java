package defpackage;

import android.app.Activity;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class klx implements a4e {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ dol c;
    public final /* synthetic */ ftg d;

    public /* synthetic */ klx(ftg ftgVar, dol dolVar) {
        this.d = ftgVar;
        this.c = dolVar;
    }

    @Override // defpackage.a4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.b;
        pk5 pk5Var = qk5.a;
        switch (b) {
            case 0:
                nml nmlVar = (nml) obj2;
                rk5 rk5Var = (rk5) obj3;
                int iIntValue = ((Integer) obj4).intValue();
                ((ic1) obj).getClass();
                nmlVar.getClass();
                uos uosVar = tos.a;
                igx igxVar = (igx) gfj.j0(nmlVar, uosVar.b(igx.class));
                ftg ftgVar = this.d;
                el20 el20Var = (el20) ftgVar.c;
                ol20 ol20VarA = r7j.a(rk5Var);
                if (ol20VarA == null) {
                    k530.f("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return null;
                }
                nmx nmxVar = (nmx) s9j.A(ol20VarA, uosVar.b(nmx.class), null, el20Var, ol20VarA instanceof ijf ? ((ijf) ol20VarA).getDefaultViewModelCreationExtras() : fw6.b);
                egh eghVarSerializer = ddc.Companion.serializer();
                wce wceVar = (wce) rk5Var;
                boolean zJ = wceVar.j(nmxVar);
                Object objO0 = wceVar.o0();
                if (zJ || objO0 == pk5Var) {
                    objO0 = new mlx(nmxVar, (byte) 0);
                    wceVar.R0(objO0);
                }
                zfj.P(nmlVar, eghVarSerializer, null, (Function1) objO0, wceVar, ((iIntValue >> 3) & 14) | 48);
                dol dolVar = this.c;
                boolean zJ2 = wceVar.j(dolVar);
                Object objO1 = wceVar.o0();
                if (zJ2 || objO1 == pk5Var) {
                    objO1 = new ux4(1, dolVar, dol.class, "navigate", "navigate(Ljava/lang/Object;Landroidx/navigation/NavOptions;Landroidx/navigation/Navigator$Extras;)V", 0, (byte) 17);
                    wceVar.R0(objO1);
                }
                zlx.a.b(ftgVar, (Function1) objO1, nmxVar, igxVar.a, wceVar, 25088);
                return Unit.a;
            default:
                nml nmlVar2 = (nml) obj2;
                sh5.v((Integer) obj4, (ic1) obj, nmlVar2);
                uos uosVar2 = tos.a;
                mgx mgxVar = (mgx) gfj.j0(nmlVar2, uosVar2.b(mgx.class));
                ll20 ll20VarH = nmlVar2.i.h();
                swf swfVar = new swf((byte) 1);
                swfVar.w(uosVar2.b(mfc.class), new gmu(this.d, mgxVar, (byte) 4));
                kk kkVarX = swfVar.x();
                fw6 fw6Var = fw6.b;
                fw6Var.getClass();
                mfc mfcVar = (mfc) euw.m(new euw(ll20VarH, kkVarX, fw6Var), uosVar2.b(mfc.class));
                wce wceVar2 = (wce) ((rk5) obj3);
                Activity activity = (Activity) wceVar2.n(s3j.a);
                chg chgVar = chg.i;
                dol dolVar2 = this.c;
                boolean zJ3 = wceVar2.j(dolVar2) | wceVar2.j(activity);
                Object objO2 = wceVar2.o0();
                if (zJ3 || objO2 == pk5Var) {
                    objO2 = new mdw((Object) dolVar2, (Object) activity, (byte) 11);
                    wceVar2.R0(objO2);
                }
                chgVar.B(mfcVar, (Function1) objO2, wceVar2, 392);
                return Unit.a;
        }
    }

    public /* synthetic */ klx(dol dolVar, ftg ftgVar) {
        this.c = dolVar;
        this.d = ftgVar;
    }
}
