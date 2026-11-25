package defpackage;

import com.qazaqtour.invalid.localmunity.feed.community.PagedCommunityFeedFragment;
import com.qazaqtour.qazaqtour.ui.contentlist.ContentListFragment;
import com.qazaqtour.qazaqtour.ui.recordingdetail.RecordingDetailFragment;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class gm implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ uhl c;

    public /* synthetic */ gm(uhl uhlVar, byte b) {
        this.b = b;
        this.c = uhlVar;
    }

    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        byte b = this.b;
        uhl uhlVar = this.c;
        switch (b) {
            case 0:
                uhlVar.setValue(Boolean.valueOf(!((Boolean) obj).booleanValue()));
                break;
            case 1:
                if (((Number) obj).intValue() == 0) {
                    ((Function0) uhlVar.getValue()).invoke();
                }
                break;
            case 2:
                tfg tfgVar = (tfg) obj;
                uhlVar.setValue(tfgVar != null ? (q0v) CollectionsKt.firstOrNull(tfgVar) : null);
                break;
            case 3:
                ContentListFragment contentListFragment = (ContentListFragment) uhlVar.getValue();
                if (contentListFragment != null) {
                    contentListFragment.M();
                }
                break;
            case 4:
                PagedCommunityFeedFragment pagedCommunityFeedFragment = (PagedCommunityFeedFragment) uhlVar.getValue();
                if (pagedCommunityFeedFragment != null) {
                    pagedCommunityFeedFragment.a0().t.m0(0);
                }
                break;
            case 5:
                uhlVar.setValue((tfg) obj);
                break;
            case 6:
                int iIntValue = ((Number) obj).intValue();
                Set set = zwk.a;
                cxk cxkVar = (cxk) uhlVar.getValue();
                cxkVar.getClass();
                uhlVar.setValue(cxk.a(cxkVar, iIntValue, null, 13));
                break;
            case 7:
                ipa ipaVar = omm.a;
                uhlVar.setValue((f7w) obj);
                break;
            case 8:
                cv5 cv5Var = RecordingDetailFragment.P;
                uhlVar.setValue(Boolean.TRUE);
                break;
            case 9:
                uhlVar.setValue((tfg) obj);
                break;
            case 10:
                ((Function1) uhlVar.getValue()).invoke((Set) obj);
                break;
            case 11:
                rwz rwzVar = (rwz) obj;
                if ((rwzVar instanceof owz) || (rwzVar instanceof kwz)) {
                    uhlVar.setValue(Boolean.TRUE);
                } else if (Intrinsics.f(rwzVar, dwz.a)) {
                    uhlVar.setValue(Boolean.FALSE);
                }
                break;
            default:
                uhlVar.setValue(Boolean.valueOf(((Number) obj).intValue() > 0));
                break;
        }
        return Unit.a;
    }
}
