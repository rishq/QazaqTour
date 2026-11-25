package defpackage;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.q;
import com.qazaqtour.invalid.localmunity.connections.integrations.suggestions.ConnectSuggestionsFragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class xx5 implements d610 {
    public final /* synthetic */ byte a;
    public final long b;

    public /* synthetic */ xx5(long j, byte b) {
        this.a = b;
        this.b = j;
    }

    @Override // defpackage.d610
    public final void a(Fragment fragment) {
        byte b = this.a;
        long j = this.b;
        switch (b) {
            case 0:
                ConnectSuggestionsFragment connectSuggestionsFragment = (ConnectSuggestionsFragment) fragment;
                connectSuggestionsFragment.getClass();
                q activity = connectSuggestionsFragment.getActivity();
                z13 z13Var = activity instanceof z13 ? (z13) activity : null;
                if (z13Var != null) {
                    z13Var.D(j, null);
                }
                break;
            case 1:
                fragment.getClass();
                q qVarRequireActivity = fragment.requireActivity();
                qVarRequireActivity.getClass();
                gn.i(qVarRequireActivity, j);
                break;
            default:
                fragment.getClass();
                q qVarRequireActivity2 = fragment.requireActivity();
                qVarRequireActivity2.getClass();
                gn.n(qVarRequireActivity2, j);
                break;
        }
    }
}
