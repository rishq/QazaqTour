package defpackage;

import android.os.Bundle;
import com.alltrails.invalid.localmunity.connections.integrations.permission.ConnectPermissionPromptFragment;
import com.alltrails.invalid.localmunity.connections.integrations.permission.ConnectionIntegrationsFragmentConfig;
import com.alltrails.invalid.localmunity.connections.integrations.permission.a;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gw5 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ConnectPermissionPromptFragment c;

    public /* synthetic */ gw5(ConnectPermissionPromptFragment connectPermissionPromptFragment, byte b) {
        this.b = b;
        this.c = connectPermissionPromptFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        ConnectPermissionPromptFragment connectPermissionPromptFragment = this.c;
        switch (b) {
            case 0:
                hw5 hw5Var = ConnectPermissionPromptFragment.i;
                Bundle arguments = connectPermissionPromptFragment.getArguments();
                ConnectionIntegrationsFragmentConfig connectionIntegrationsFragmentConfig = arguments != null ? (ConnectionIntegrationsFragmentConfig) arguments.getParcelable("permission_config_key") : null;
                if (connectionIntegrationsFragmentConfig != null) {
                    return connectionIntegrationsFragmentConfig;
                }
                k530.l("permission_config_key must not be null!");
                return null;
            default:
                c9c c9cVar = connectPermissionPromptFragment.c;
                if (c9cVar == null) {
                    Intrinsics.l("facebookTokenFetcher");
                    throw null;
                }
                yd5 yd5VarB0 = ln1.B0(c9cVar.a(connectPermissionPromptFragment), "ContactsPermissionPromptFragment", null, new ft4(1, (a) connectPermissionPromptFragment.e.getValue(), a.class, "onFacebookTokenFetched", "onFacebookTokenFetched(Ljava/lang/String;)V", 0, (byte) 7), 2);
                l8i viewLifecycleOwner = connectPermissionPromptFragment.getViewLifecycleOwner();
                viewLifecycleOwner.getClass();
                ut3.l0(yd5VarB0, viewLifecycleOwner);
                return Unit.a;
        }
    }
}
