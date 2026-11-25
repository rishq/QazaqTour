package defpackage;

import androidx.fragment.app.Fragment;
import com.qazaqtour.qazaqtour.ui.homepage.HomepageActivity;
import com.qazaqtour.qazaqtour.ui.homepage.HomepageFragment;
import com.qazaqtour.qazaqtour.ui.homepage.HomepageState;
import com.qazaqtour.qazaqtour.ui.homepage.c;
import com.qazaqtour.explore.header.ui.ExploreHeaderViewState;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qwf implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ HomepageActivity c;

    public /* synthetic */ qwf(HomepageActivity homepageActivity, byte b) {
        this.b = b;
        this.c = homepageActivity;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00f8  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object value;
        ExploreHeaderViewState exploreHeaderViewStateU4;
        Object value2;
        ExploreHeaderViewState exploreHeaderViewStateU5;
        Object value3;
        ExploreHeaderViewState exploreHeaderViewStateU6;
        byte b = this.b;
        HomepageActivity homepageActivity = this.c;
        switch (b) {
            case 0:
                homepageActivity.F1.g(Boolean.TRUE);
                break;
            default:
                c4o c4oVar = (c4o) obj;
                int i = HomepageActivity.O1;
                c4oVar.getClass();
                Fragment fragmentF = homepageActivity.getSupportFragmentManager().F("HomepageFragment");
                if (fragmentF == null) {
                    q6c.a(c4oVar, homepageActivity.getOnBackPressedDispatcher());
                } else {
                    HomepageFragment homepageFragment = fragmentF instanceof HomepageFragment ? (HomepageFragment) fragmentF : null;
                    if (homepageFragment != null) {
                        g7 g7Var = homepageFragment.A;
                        HomepageState homepageState = (HomepageState) homepageFragment.b0().I6().b.getValue();
                        int iZ = phd.z(homepageState);
                        if (iZ == 0) {
                            ((hvb) g7Var.getValue()).F6();
                            c cVarD0 = homepageFragment.d0();
                            b6x b6xVar = cVarD0.d;
                            b6xVar.getClass();
                            e6x e6xVar = b6xVar.c;
                            do {
                                value = e6xVar.getValue();
                                ((ExploreHeaderViewState) b6xVar.U4()).getClass();
                                ga6 ga6Var = cVarD0.f;
                                exploreHeaderViewStateU4 = cVarD0.U4();
                                ga6Var.getClass();
                            } while (!e6xVar.k(value, ga6.h(exploreHeaderViewStateU4, false)));
                            HomepageState.InputMode inputMode = (HomepageState.InputMode) homepageState;
                            c cVarD1 = homepageFragment.d0();
                            b6x b6xVar2 = cVarD1.d;
                            b6xVar2.getClass();
                            e6x e6xVar2 = b6xVar2.c;
                            do {
                                value2 = e6xVar2.getValue();
                                ((ExploreHeaderViewState) b6xVar2.U4()).getClass();
                                ga6 ga6Var2 = cVarD1.f;
                                exploreHeaderViewStateU5 = cVarD1.U4();
                                ga6Var2.getClass();
                            } while (!e6xVar2.k(value2, ga6.h(exploreHeaderViewStateU5, false)));
                            q3c q3cVarB0 = homepageFragment.b0();
                            HomepageState homepageState2 = inputMode.c;
                            if (homepageState2 == null) {
                                homepageState2 = HomepageState.Default.c;
                            }
                            q3cVarB0.i7(homepageState2);
                        } else if (iZ != 1) {
                            c cVarD2 = homepageFragment.d0();
                            b6x b6xVar3 = cVarD2.d;
                            b6xVar3.getClass();
                            e6x e6xVar3 = b6xVar3.c;
                            do {
                                value3 = e6xVar3.getValue();
                                ((ExploreHeaderViewState) b6xVar3.U4()).getClass();
                                ga6 ga6Var3 = cVarD2.f;
                                exploreHeaderViewStateU6 = cVarD2.U4();
                                ga6Var3.getClass();
                            } while (!e6xVar3.k(value3, ga6.h(exploreHeaderViewStateU6, false)));
                            homepageFragment.b0().i7(HomepageState.Default.c);
                            ((hvb) g7Var.getValue()).F6();
                        } else {
                            q6c.a(c4oVar, homepageActivity.getOnBackPressedDispatcher());
                        }
                    } else {
                        q6c.a(c4oVar, homepageActivity.getOnBackPressedDispatcher());
                    }
                }
                break;
        }
        return Unit.a;
    }
}
