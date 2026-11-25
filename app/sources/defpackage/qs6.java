package defpackage;

import android.content.Intent;
import android.os.Build;
import androidx.activity.result.ActivityResult;
import com.qazaqtour.qazaqtour.ui.content.ListId;
import com.qazaqtour.qazaqtour.ui.list.bottomsheet.SaveToListBottomSheetFragment;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class qs6 implements ho8 {
    public final SaveToListBottomSheetFragment b;
    public ek c;

    public qs6(SaveToListBottomSheetFragment saveToListBottomSheetFragment) {
        this.b = saveToListBottomSheetFragment;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0019  */
    public static final void a(qs6 qs6Var, ActivityResult activityResult) {
        ListId listId;
        activityResult.getClass();
        int i = Build.VERSION.SDK_INT;
        Intent intent = activityResult.c;
        if (i >= 33) {
            if (intent != null) {
                listId = (ListId) intent.getParcelableExtra("created list id key", ListId.class);
            } else {
                listId = null;
            }
        } else if (intent != null) {
            listId = (ListId) intent.getParcelableExtra("created list id key");
        } else {
            listId = null;
        }
        if (listId != null) {
            SaveToListBottomSheetFragment saveToListBottomSheetFragment = qs6Var.b;
            tfj tfjVar = saveToListBottomSheetFragment.w;
            if (tfjVar == null) {
                Intrinsics.l("logWriter");
                throw null;
            }
            tfj.i(tfjVar, "SaveToListBottomSheetFragment", "list updated: " + listId, null, 12);
            bju bjuVar = (bju) saveToListBottomSheetFragment.t.getValue();
            ln1.f0(a930.G(bjuVar), null, null, new wiu(bjuVar, listId.b, listId.c, null), 3);
        }
    }

    @Override // defpackage.ho8
    public final void h6(l8i l8iVar) {
        l8iVar.getClass();
        this.c = this.b.requireActivity().getActivityResultRegistry().d("CreateListActivityLauncher", l8iVar, new xj((byte) 1), new hk(this, (byte) 3));
    }
}
