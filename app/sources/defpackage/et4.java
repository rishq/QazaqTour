package defpackage;

import com.qazaqtour.qazaqtour.ui.list.createactivity.CreateListFragment;
import com.qazaqtour.qazaqtour.ui.list.createactivity.collablists.actiondialog.CollabListActionModalDialogFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class et4 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ CreateListFragment c;

    public /* synthetic */ et4(CreateListFragment createListFragment, byte b) {
        this.b = b;
        this.c = createListFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.b) {
            case 0:
                CollabListActionModalDialogFragment collabListActionModalDialogFragment = (CollabListActionModalDialogFragment) obj;
                collabListActionModalDialogFragment.getClass();
                collabListActionModalDialogFragment.u = new jg2(0, this.c, CreateListFragment.class, "onLeaveListConfirmed", "onLeaveListConfirmed()V", 0, (byte) 8);
                break;
            default:
                d610 d610Var = (d610) obj;
                fv5 fv5Var = CreateListFragment.k;
                d610Var.getClass();
                d610Var.a(this.c);
                break;
        }
        return Unit.a;
    }
}
