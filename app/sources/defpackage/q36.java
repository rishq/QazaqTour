package defpackage;

import android.os.Bundle;
import com.alltrails.alltrails.community.connections.connectpage.ConnectionsFragment;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class q36 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ConnectionsFragment c;

    public /* synthetic */ q36(ConnectionsFragment connectionsFragment, byte b) {
        this.b = b;
        this.c = connectionsFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        ConnectionsFragment connectionsFragment = this.c;
        switch (b) {
            case 0:
                vs5 vs5Var = ConnectionsFragment.r;
                el20 el20Var = connectionsFragment.f;
                if (el20Var != null) {
                    return el20Var;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
            case 1:
                vs5 vs5Var2 = ConnectionsFragment.r;
                el20 el20Var2 = connectionsFragment.f;
                if (el20Var2 != null) {
                    return el20Var2;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
            case 2:
                vs5 vs5Var3 = ConnectionsFragment.r;
                el20 el20Var3 = connectionsFragment.f;
                if (el20Var3 != null) {
                    return el20Var3;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
            case 3:
                vs5 vs5Var4 = ConnectionsFragment.r;
                Bundle arguments = connectionsFragment.getArguments();
                Serializable serializable = arguments != null ? arguments.getSerializable("connections_config") : null;
                serializable.getClass();
                return (v36) serializable;
            default:
                vs5 vs5Var5 = ConnectionsFragment.r;
                wuk wukVar = (wuk) connectionsFragment.m.getValue();
                wukVar.e.h("HAS_DIMISSED_MEMBER_SEARCH_PROMPT", true);
                e6x e6xVar = wukVar.h;
                Boolean bool = Boolean.TRUE;
                e6xVar.getClass();
                e6xVar.m(null, bool);
                return Unit.a;
        }
    }
}
