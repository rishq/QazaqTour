package defpackage;

import androidx.fragment.app.a;
import androidx.fragment.app.y;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.community.connections.integrations.permission.ConnectPermissionPromptFragment;
import com.alltrails.alltrails.community.connections.integrations.permission.ConnectionIntegrationsFragmentConfig;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class j16 {
    public final y a;

    public j16(y yVar) {
        yVar.getClass();
        this.a = yVar;
    }

    public final void a(ConnectionIntegrationsFragmentConfig connectionIntegrationsFragmentConfig) {
        y yVar = this.a;
        if (yVar.F("ContactsPermissionPromptFragment") == null) {
            a aVar = new a(yVar);
            aVar.o(R.anim.slide_in_right, R.anim.slide_out_left, R.anim.slide_in_left, R.anim.slide_out_right);
            aVar.d("ContactsPermissionPromptFragment");
            ConnectPermissionPromptFragment.i.getClass();
            ConnectPermissionPromptFragment connectPermissionPromptFragment = new ConnectPermissionPromptFragment();
            connectPermissionPromptFragment.setArguments(ut3.X(new Pair("permission_config_key", connectionIntegrationsFragmentConfig)));
            aVar.n(R.id.full_screen_layout, connectPermissionPromptFragment, "ContactsPermissionPromptFragment");
            aVar.g();
        }
    }
}
