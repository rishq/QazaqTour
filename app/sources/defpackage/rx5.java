package defpackage;

import com.alltrails.alltrails.community.connections.integrations.suggestions.ConnectSuggestionsFragment;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class rx5 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ConnectSuggestionsFragment c;

    public /* synthetic */ rx5(ConnectSuggestionsFragment connectSuggestionsFragment, byte b) {
        this.b = b;
        this.c = connectSuggestionsFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        ConnectSuggestionsFragment connectSuggestionsFragment = this.c;
        switch (b) {
            case 0:
                ll20 viewModelStore = connectSuggestionsFragment.getViewModelStore();
                viewModelStore.getClass();
                return viewModelStore;
            default:
                aqu aquVar = connectSuggestionsFragment.e;
                if (aquVar != null) {
                    return new zpu(connectSuggestionsFragment, connectSuggestionsFragment.getArguments(), aquVar);
                }
                Intrinsics.l("savedStateViewModelFactory");
                throw null;
        }
    }
}
