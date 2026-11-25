package defpackage;

import com.alltrails.alltrails.ui.homepage.HomepageFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wxf implements Function2 {
    public final /* synthetic */ boolean b;
    public final /* synthetic */ HomepageFragment c;

    public wxf(boolean z, HomepageFragment homepageFragment) {
        this.b = z;
        this.c = homepageFragment;
    }

    public static final void a(HomepageFragment homepageFragment) {
        jp8 jp8Var = homepageFragment.m;
        if (jp8Var != null) {
            jp8Var.d.setValue(jp8Var, jp8.e[1], Boolean.FALSE);
        } else {
            Intrinsics.l("defaultMapTypePreference");
            throw null;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        rk5 rk5Var = (rk5) obj;
        int iIntValue = ((Number) obj2).intValue();
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
            HomepageFragment homepageFragment = this.c;
            boolean zJ = wceVar.j(homepageFragment);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zJ || objO0 == pk5Var) {
                objO0 = new uxf(homepageFragment);
                wceVar.R0(objO0);
            }
            Function0 function0 = (Function0) ((dfh) objO0);
            boolean zJ2 = wceVar.j(homepageFragment);
            Object objO1 = wceVar.o0();
            if (zJ2 || objO1 == pk5Var) {
                objO1 = new vxf(homepageFragment, (byte) 0);
                wceVar.R0(objO1);
            }
            szr.e(0, wceVar, function0, (Function0) objO1, this.b);
        } else {
            wceVar.w0();
        }
        return Unit.a;
    }
}
