package defpackage;

import android.content.Intent;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.q;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.recordingdetail.edit.RecordingEditFragment;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ifs implements cgs {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ ifs(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // defpackage.d610
    public final void a(Fragment fragment) {
        Toolbar toolbar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                RecordingEditFragment recordingEditFragment = (RecordingEditFragment) fragment;
                recordingEditFragment.getClass();
                ggz activity = ((b40) obj).getActivity();
                if (activity != null) {
                    g0r g0rVar = recordingEditFragment.g;
                    if (g0rVar == null) {
                        Intrinsics.l("preferencesManager");
                        throw null;
                    }
                    g0rVar.k("LAST_ACTIVITY_UID", activity.getUid());
                    pcz pczVar = recordingEditFragment.f;
                    if (pczVar == null) {
                        Intrinsics.l("trackRecorder");
                        throw null;
                    }
                    pczVar.F(activity);
                }
                Intent intent = new Intent();
                intent.putExtra("RECORDING_EDIT_RESULT_KEY", ags.b);
                recordingEditFragment.requireActivity().setResult(-1, intent);
                recordingEditFragment.requireActivity().finish();
                return;
            default:
                RecordingEditFragment recordingEditFragment2 = (RecordingEditFragment) fragment;
                recordingEditFragment2.getClass();
                q activity2 = recordingEditFragment2.getActivity();
                z13 z13Var = activity2 instanceof z13 ? (z13) activity2 : null;
                if (z13Var == null || (toolbar = z13Var.f) == null) {
                    return;
                }
                toolbar.setTitle(((String) obj).equals("track") ? z13Var.getString(R.string.activity_edit_toolbar_text) : z13Var.getString(R.string.map_edit_toolbar_text));
                return;
        }
    }
}
