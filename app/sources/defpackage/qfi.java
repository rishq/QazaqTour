package defpackage;

import androidx.fragment.app.q;
import androidx.fragment.app.y;
import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.component.ConfirmationDialogFragment;
import com.alltrails.alltrails.ui.navigator.listdetails.ListDetailsFragment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class qfi implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ListDetailsFragment c;

    public /* synthetic */ qfi(ListDetailsFragment listDetailsFragment, byte b) {
        this.b = b;
        this.c = listDetailsFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        ListDetailsFragment listDetailsFragment = this.c;
        switch (b) {
            case 0:
                pw5 pw5Var = ListDetailsFragment.p;
                switch (((m5o) obj).a) {
                    case 0:
                        ConfirmationDialogFragment confirmationDialogFragment = new ConfirmationDialogFragment();
                        sh5.s(5, "KEY_CONFIRMATION_ACTION_CODE", Level.TRACE_INT, confirmationDialogFragment);
                        confirmationDialogFragment.g0(listDetailsFragment.getString(R.string.recorder_load_map_failure_title));
                        confirmationDialogFragment.c0(listDetailsFragment.getString(R.string.recorder_load_map_failure_text));
                        confirmationDialogFragment.f0(listDetailsFragment.getString(R.string.button_ok));
                        confirmationDialogFragment.b0(listDetailsFragment.getParentFragmentManager(), "ConfirmationDialogFragment");
                        break;
                    default:
                        y supportFragmentManager = listDetailsFragment.requireActivity().getSupportFragmentManager();
                        supportFragmentManager.getClass();
                        supportFragmentManager.x(new wwd(supportFragmentManager, "NavigatorComposeFragment", -1, 0), false);
                        break;
                }
                return Unit.a;
            case 1:
                rfi rfiVar = (rfi) obj;
                ene eneVar = listDetailsFragment.j;
                if (eneVar == null) {
                    Intrinsics.l("getCurrentNetworkConstraintTierUseCase");
                    throw null;
                }
                lxm lxmVarA = eneVar.a();
                List list = rfiVar.a;
                ArrayList<kg6> arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(j740.Y((ji6) it.next(), false, false));
                }
                ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
                for (kg6 kg6Var : arrayList) {
                    xe6 xe6Var = listDetailsFragment.i;
                    if (xe6Var == null) {
                        Intrinsics.l("contentListGroupFactory");
                        throw null;
                    }
                    arrayList2.add(xe6Var.a(kg6Var, lxmVarA, false));
                }
                ((w7f) listDetailsFragment.l.getValue(listDetailsFragment, ListDetailsFragment.q[0])).k(arrayList2, true);
                return Unit.a;
            default:
                if (((Boolean) obj).booleanValue()) {
                    q qVarRequireActivity = listDetailsFragment.requireActivity();
                    qVarRequireActivity.getClass();
                    gn.g(qVarRequireActivity, null, null, null, 124);
                }
                return Unit.a;
        }
    }
}
