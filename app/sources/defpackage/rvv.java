package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.fragment.app.q;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class rvv implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ lgi c;
    public final /* synthetic */ l8i d;
    public final /* synthetic */ uvv e;
    public final /* synthetic */ qzi f;
    public final /* synthetic */ q g;
    public final /* synthetic */ dki h;
    public final /* synthetic */ View i;

    public /* synthetic */ rvv(uvv uvvVar, lgi lgiVar, l8i l8iVar, qzi qziVar, q qVar, dki dkiVar, FrameLayout frameLayout) {
        this.b = (byte) 0;
        this.e = uvvVar;
        this.c = lgiVar;
        this.d = l8iVar;
        this.f = qziVar;
        this.g = qVar;
        this.h = dkiVar;
        this.i = frameLayout;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uvv uvvVar = this.e;
                    rwm.a(uvvVar.b.a(), szr.K(-712753900, wceVar, new rvv(this.c, this.d, uvvVar, this.f, this.g, this.h, this.i, (byte) 1)), wceVar, 48);
                } else {
                    wceVar.w0();
                }
                break;
            case 1:
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    b39.b(sao.z((Context) wceVar2.n(AndroidCompositionLocals_androidKt.b)), false, null, szr.K(1462022885, wceVar2, new rvv(this.c, this.d, this.e, this.f, this.g, this.h, this.i, (byte) 2)), wceVar2, 3072, 6);
                } else {
                    wceVar2.w0();
                }
                break;
            default:
                rk5 rk5Var3 = (rk5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(1 & iIntValue3, (iIntValue3 & 3) != 2)) {
                    wm9 wm9Var = (wm9) ut3.d0(this.c.d, wceVar3, 0).getValue();
                    l8i l8iVar = this.d;
                    boolean zJ = wceVar3.j(l8iVar);
                    uvv uvvVar2 = this.e;
                    boolean zJ2 = zJ | wceVar3.j(uvvVar2);
                    qzi qziVar = this.f;
                    boolean zJ3 = zJ2 | wceVar3.j(qziVar);
                    q qVar = this.g;
                    boolean zJ4 = zJ3 | wceVar3.j(qVar);
                    Object objO0 = wceVar3.o0();
                    pk5 pk5Var = qk5.a;
                    if (zJ4 || objO0 == pk5Var) {
                        objO0 = new sxs(l8iVar, uvvVar2, qziVar, qVar, (byte) 6);
                        wceVar3.R0(objO0);
                    }
                    Function0 function0 = (Function0) objO0;
                    boolean zJ5 = wceVar3.j(uvvVar2) | wceVar3.j(qVar);
                    dki dkiVar = this.h;
                    boolean zJ6 = zJ5 | wceVar3.j(dkiVar);
                    View view = this.i;
                    boolean zJ7 = zJ6 | wceVar3.j(view);
                    Object objO1 = wceVar3.o0();
                    if (zJ7 || objO1 == pk5Var) {
                        tvv tvvVar = new tvv(uvvVar2, qVar, dkiVar, view, (byte) 1);
                        wceVar3.R0(tvvVar);
                        objO1 = tvvVar;
                    }
                    nat.t(wm9Var, function0, (Function0) objO1, wceVar3, 0);
                } else {
                    wceVar3.w0();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ rvv(lgi lgiVar, l8i l8iVar, uvv uvvVar, qzi qziVar, q qVar, dki dkiVar, View view, byte b) {
        this.b = b;
        this.c = lgiVar;
        this.d = l8iVar;
        this.e = uvvVar;
        this.f = qziVar;
        this.g = qVar;
        this.h = dkiVar;
        this.i = view;
    }
}
