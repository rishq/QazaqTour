package defpackage;

import com.alltrails.invalid.localmunity.connections.integrations.permission.ConnectPermissionPromptFragment;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class iw5 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ConnectPermissionPromptFragment c;

    public /* synthetic */ iw5(ConnectPermissionPromptFragment connectPermissionPromptFragment, byte b) {
        this.b = b;
        this.c = connectPermissionPromptFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        ConnectPermissionPromptFragment connectPermissionPromptFragment = this.c;
        switch (b) {
            case 0:
                ll20 viewModelStore = connectPermissionPromptFragment.getViewModelStore();
                viewModelStore.getClass();
                return viewModelStore;
            default:
                aqu aquVar = connectPermissionPromptFragment.d;
                if (aquVar != null) {
                    return new zpu(connectPermissionPromptFragment, connectPermissionPromptFragment.getArguments(), aquVar);
                }
                Intrinsics.l("savedStateViewModelFactory");
                throw null;
        }
    }
}
