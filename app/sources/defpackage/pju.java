package defpackage;

import androidx.fragment.app.y;
import com.alltrails.alltrails.ui.saved.SavedActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class pju implements Function2 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ vsu c;
    public final /* synthetic */ SavedActivity d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ w5x f;
    public final /* synthetic */ w5x g;
    public final /* synthetic */ w5x h;

    public /* synthetic */ pju(vsu vsuVar, SavedActivity savedActivity, boolean z, w5x w5xVar, w5x w5xVar2, w5x w5xVar3) {
        this.c = vsuVar;
        this.d = savedActivity;
        this.e = z;
        this.f = w5xVar;
        this.g = w5xVar2;
        this.h = w5xVar3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        pk5 pk5Var;
        switch (this.b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                int i = SavedActivity.y1;
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    SavedActivity savedActivity = this.d;
                    q5z q5zVar = (q5z) savedActivity.Z.getValue();
                    gh5 gh5VarK = szr.K(1918237184, wceVar, new pju(this.c, savedActivity, this.e, this.f, this.g, this.h));
                    int i2 = q5z.q;
                    c4z.b(q5zVar, null, 0.0f, 0.0f, null, gh5VarK, wceVar, 196616, 30);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            default:
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                int i3 = SavedActivity.y1;
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    vsu vsuVar = this.c;
                    tfg tfgVar = vsuVar.a;
                    boolean z = vsuVar.b;
                    nqu nquVar = (nqu) this.f.getValue();
                    SavedActivity savedActivity2 = this.d;
                    imi imiVar = (imi) savedActivity2.V.getValue();
                    osu osuVar = (osu) savedActivity2.X.getValue();
                    lse lseVar = savedActivity2.R;
                    if (lseVar == null) {
                        Intrinsics.l("getParkHighlightPhotosUseCase");
                        throw null;
                    }
                    hmu hmuVarW = savedActivity2.W();
                    boolean zJ = wceVar2.j(hmuVarW);
                    Object objO0 = wceVar2.o0();
                    pk5 pk5Var2 = qk5.a;
                    if (zJ || objO0 == pk5Var2) {
                        objO0 = new vau(0, hmuVarW, hmu.class, "navigateToCreateList", "navigateToCreateList()V", 0, (byte) 4);
                        wceVar2.R0(objO0);
                    }
                    dfh dfhVar = (dfh) objO0;
                    ncr ncrVar = (ncr) this.g.getValue();
                    usf usfVar = (usf) savedActivity2.W.getValue();
                    boolean zJ2 = wceVar2.j(savedActivity2);
                    Object objO1 = wceVar2.o0();
                    if (zJ2 || objO1 == pk5Var2) {
                        pk5Var = pk5Var2;
                        sfs sfsVar = new sfs(1, savedActivity2, SavedActivity.class, "setBottomNavVisibility", "setBottomNavVisibility(Z)V", 0, (byte) 26);
                        wceVar2.R0(sfsVar);
                        objO1 = sfsVar;
                    } else {
                        pk5Var = pk5Var2;
                    }
                    dfh dfhVar2 = (dfh) objO1;
                    y supportFragmentManager = savedActivity2.getSupportFragmentManager();
                    supportFragmentManager.getClass();
                    boolean zJ3 = wceVar2.j(supportFragmentManager);
                    Object objO2 = wceVar2.o0();
                    if (zJ3 || objO2 == pk5Var) {
                        objO2 = new vau(0, supportFragmentManager, y.class, "popBackStack", "popBackStack()V", 0, (byte) 5);
                        wceVar2.R0(objO2);
                    }
                    dfh dfhVar3 = (dfh) objO2;
                    j4y j4yVar = savedActivity2.S;
                    if (j4yVar == null) {
                        Intrinsics.l("tabHeaderScrollState");
                        throw null;
                    }
                    jpu jpuVar = (jpu) this.h.getValue();
                    epu epuVar = (epu) savedActivity2.Q.getValue();
                    boolean zJ4 = wceVar2.j(savedActivity2);
                    Object objO3 = wceVar2.o0();
                    if (zJ4 || objO3 == pk5Var) {
                        objO3 = new nju(savedActivity2, (byte) 1);
                        wceVar2.R0(objO3);
                    }
                    Function1 function1 = (Function1) objO3;
                    Function0 function0 = (Function0) dfhVar;
                    boolean zJ5 = wceVar2.j(savedActivity2);
                    Object objO4 = wceVar2.o0();
                    if (zJ5 || objO4 == pk5Var) {
                        objO4 = new qju(savedActivity2, (byte) 0);
                        wceVar2.R0(objO4);
                    }
                    hou.a(tfgVar, z, function1, nquVar, imiVar, osuVar, lseVar, function0, (Function0) objO4, ncrVar, usfVar, j4yVar, jpuVar, epuVar, null, null, (Function1) dfhVar2, this.e, (Function0) dfhVar3, wceVar2, 294912);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
        }
    }

    public /* synthetic */ pju(SavedActivity savedActivity, vsu vsuVar, boolean z, uhl uhlVar, uhl uhlVar2, uhl uhlVar3) {
        this.d = savedActivity;
        this.c = vsuVar;
        this.e = z;
        this.f = uhlVar;
        this.g = uhlVar2;
        this.h = uhlVar3;
    }
}
