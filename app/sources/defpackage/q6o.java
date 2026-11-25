package defpackage;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.a;
import androidx.fragment.app.y;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.navigator.listselection.ListSelectionFragment;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class q6o implements jg4 {
    public final z8v a;
    public final ng4 b;

    public q6o(z8v z8vVar, ng4 ng4Var) {
        ng4Var.getClass();
        this.a = z8vVar;
        this.b = ng4Var;
    }

    @Override // defpackage.jg4
    public final void a(Fragment fragment) {
        fragment.getClass();
        ng4 ng4Var = this.b;
        ng4Var.getClass();
        u8h u8hVar = ng4Var.a;
        int i = mg4.a[this.a.ordinal()];
        if (i == 1) {
            String string = fragment.getResources().getString(R.string.downloads);
            string.getClass();
            hvo.F(u8hVar, fragment, string, pzi.INSTANCE, false);
            return;
        }
        if (i == 2) {
            String string2 = fragment.getResources().getString(R.string.nearby_trails);
            string2.getClass();
            hvo.F(u8hVar, fragment, string2, ozi.INSTANCE, false);
        } else {
            if (i != 3) {
                if (i == 4) {
                    return;
                }
                k530.a();
                return;
            }
            y supportFragmentManager = fragment.requireActivity().getSupportFragmentManager();
            supportFragmentManager.getClass();
            a aVar = new a(supportFragmentManager);
            ListSelectionFragment listSelectionFragment = new ListSelectionFragment();
            listSelectionFragment.setArguments(ut3.X(new Pair("arg:log_activation_analytics", Boolean.FALSE)));
            aVar.n(R.id.content_root, listSelectionFragment, "ListSelectionFragment");
            aVar.d("ListSelectionFragment");
            aVar.g();
        }
    }
}
