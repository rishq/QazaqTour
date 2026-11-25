package defpackage;

import android.os.Bundle;
import com.alltrails.alltrails.ui.list.createactivity.CreateListFragment;
import com.alltrails.cmty.collab.lists.ui.ListLeaveArguments;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class xs6 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ CreateListFragment c;

    public /* synthetic */ xs6(CreateListFragment createListFragment, byte b) {
        this.b = b;
        this.c = createListFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        CreateListFragment createListFragment = this.c;
        switch (b) {
            case 0:
                fv5 fv5Var = CreateListFragment.k;
                createListFragment.c0().E6();
                return Unit.a;
            case 1:
                el20 el20Var = createListFragment.f;
                if (el20Var != null) {
                    return el20Var;
                }
                Intrinsics.l("viewModelFactory");
                throw null;
            default:
                fv5 fv5Var2 = CreateListFragment.k;
                Bundle bundleRequireArguments = createListFragment.requireArguments();
                bundleRequireArguments.getClass();
                ListLeaveArguments listLeaveArguments = (ListLeaveArguments) w7.l(bundleRequireArguments, "CreateListActivity.Keys.ListLeaveArguments", ListLeaveArguments.class);
                return listLeaveArguments == null ? ListLeaveArguments.DeleteList.b : listLeaveArguments;
        }
    }
}
