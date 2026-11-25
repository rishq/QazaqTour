package defpackage;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.y;
import com.alltrails.alltrails.ui.user.detail.UserDetailsFragment;
import com.alltrails.alltrails.ui.user.profile.ProfileActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class icr implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ProfileActivity c;

    public /* synthetic */ icr(ProfileActivity profileActivity, byte b) {
        this.b = b;
        this.c = profileActivity;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x005a  */
    /* JADX WARN: Code duplicated, block: B:33:0x0060  */
    /* JADX WARN: Code duplicated, block: B:35:0x0072  */
    /* JADX WARN: Code duplicated, block: B:36:0x0076  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        rcr rcrVarY;
        byte b = this.b;
        ProfileActivity profileActivity = this.c;
        switch (b) {
            case 0:
                azu azuVar = profileActivity.L;
                if (azuVar == null) {
                    Intrinsics.l("scrollToTopOfProfile");
                    throw null;
                }
                y yVar = azuVar.a;
                Fragment fragmentF = yVar.F("UserDetailsFragment");
                UserDetailsFragment userDetailsFragment = fragmentF instanceof UserDetailsFragment ? (UserDetailsFragment) fragmentF : null;
                if (userDetailsFragment == null) {
                    y.h("ScrollToTopOfProfile", "Expected to find user details fragment, but not found");
                } else {
                    int iK = yVar.K();
                    do {
                        if (!userDetailsFragment.isVisible()) {
                            yVar.Y();
                        }
                        iK--;
                        if (!userDetailsFragment.isVisible()) {
                        }
                        if (userDetailsFragment.isVisible()) {
                            y.h("ScrollToTopOfProfile", "User details fragment not found in back stack");
                        } else if (userDetailsFragment.d0()) {
                            userDetailsFragment.V().u.i.setExpanded(true);
                            rcrVarY = userDetailsFragment.Y();
                            if (rcrVarY != null) {
                                rcrVarY.M();
                            }
                        }
                    } while (iK > 0);
                    if (userDetailsFragment.isVisible()) {
                        y.h("ScrollToTopOfProfile", "User details fragment not found in back stack");
                    } else if (userDetailsFragment.d0()) {
                        userDetailsFragment.V().u.i.setExpanded(true);
                        rcrVarY = userDetailsFragment.Y();
                        if (rcrVarY != null) {
                            rcrVarY.M();
                        }
                    }
                }
                return Unit.a;
            case 1:
                int i = ProfileActivity.O;
                el20 el20Var = profileActivity.J;
                if (el20Var != null) {
                    return el20Var;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
            default:
                int i2 = ProfileActivity.O;
                el20 el20Var2 = profileActivity.J;
                if (el20Var2 != null) {
                    return el20Var2;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
        }
    }
}
