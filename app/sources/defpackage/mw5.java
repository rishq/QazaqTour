package defpackage;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.a;
import androidx.fragment.app.y;
import com.alltrails.alltrails.R;
import com.alltrails.invalid.localmunity.connections.integrations.permission.ConnectPermissionPromptFragment;
import com.alltrails.invalid.localmunity.connections.integrations.permission.ConnectionIntegrationsFragmentConfig;
import com.alltrails.invalid.localmunity.connections.integrations.suggestions.ConnectSuggestionsFragment;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class mw5 implements d610 {
    public final ConnectionIntegrationsFragmentConfig a;

    public mw5(ConnectionIntegrationsFragmentConfig connectionIntegrationsFragmentConfig) {
        this.a = connectionIntegrationsFragmentConfig;
    }

    @Override // defpackage.d610
    public final void a(Fragment fragment) {
        ConnectPermissionPromptFragment connectPermissionPromptFragment = (ConnectPermissionPromptFragment) fragment;
        connectPermissionPromptFragment.getClass();
        j16 j16Var = connectPermissionPromptFragment.b;
        if (j16Var == null) {
            Intrinsics.l("connectionsNavigation");
            throw null;
        }
        y yVar = j16Var.a;
        yVar.X();
        if (yVar.F("ConnectSuggestionsFragment") == null) {
            a aVar = new a(yVar);
            aVar.o(R.anim.fragment_fade_in, R.anim.fragment_fade_out, R.anim.fragment_fade_in, R.anim.fragment_fade_out);
            aVar.d("ConnectSuggestionsFragment");
            ConnectSuggestionsFragment connectSuggestionsFragment = new ConnectSuggestionsFragment();
            connectSuggestionsFragment.setArguments(ut3.X(new Pair("suggestions_config_key", this.a)));
            aVar.n(R.id.full_screen_layout, connectSuggestionsFragment, "ConnectSuggestionsFragment");
            aVar.g();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof mw5) && this.a.equals(((mw5) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "NavigateToSuggestionsEvent(config=" + this.a + ")";
    }
}
