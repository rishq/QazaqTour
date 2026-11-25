package defpackage;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.q;
import androidx.fragment.app.y;
import com.alltrails.invalid.localmunity.service.privacy.PrivacyPreferenceType;
import com.alltrails.invalid.localmunity.service.privacy.a;
import com.alltrails.alltrails.ui.recordingdetail.edit.RecordingEditFragment;
import com.alltrails.alltrails.ui.settings.privacy.chooser.PrivacyPreferenceChooserBottomSheetFragment;
import com.alltrails.shared.privacy.level.domain.android.PrivacyPreferenceChooserConfiguration;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hfs implements cgs {
    public final long a;
    public final Long b;
    public final a c;
    public final boolean d;

    public hfs(long j, Long l, a aVar, boolean z) {
        aVar.getClass();
        this.a = j;
        this.b = l;
        this.c = aVar;
        this.d = z;
    }

    @Override // defpackage.d610
    public final void a(Fragment fragment) {
        RecordingEditFragment recordingEditFragment = (RecordingEditFragment) fragment;
        recordingEditFragment.getClass();
        boolean z = this.d;
        long jLongValue = this.a;
        PrivacyPreferenceType recording = z ? new PrivacyPreferenceType.Recording(jLongValue) : new PrivacyPreferenceType.Map(jLongValue);
        q qVarRequireActivity = recordingEditFragment.requireActivity();
        qVarRequireActivity.getClass();
        y parentFragmentManager = recordingEditFragment.getParentFragmentManager();
        parentFragmentManager.getClass();
        if (qVarRequireActivity.isFinishing() || qVarRequireActivity.isDestroyed() || parentFragmentManager.F("PrivacyPreferenceChooserBottomSheetFragment") != null) {
            return;
        }
        androidx.fragment.app.a aVar = new androidx.fragment.app.a(parentFragmentManager);
        us5 us5Var = PrivacyPreferenceChooserBottomSheetFragment.w;
        Long l = this.b;
        if (l != null) {
            jLongValue = l.longValue();
        }
        PrivacyPreferenceChooserConfiguration.Default r5 = new PrivacyPreferenceChooserConfiguration.Default(recording, this.c, Long.valueOf(jLongValue));
        us5Var.getClass();
        aVar.j(0, us5.i(r5), "PrivacyPreferenceChooserBottomSheetFragment", 1);
        aVar.h(true, true);
    }
}
