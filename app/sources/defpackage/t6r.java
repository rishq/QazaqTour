package defpackage;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.alltrails.alltrails.ui.settings.privacy.chooser.PrivacyPreferenceChooserBottomSheetFragment;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class t6r extends w6r {
    public final r6r a;
    public final hz0 b;
    public final k8r c;
    public final to6 d;
    public final Long e;

    public t6r(r6r r6rVar, hz0 hz0Var, k8r k8rVar, to6 to6Var, Long l) {
        hz0Var.getClass();
        k8rVar.getClass();
        to6Var.getClass();
        this.a = r6rVar;
        this.b = hz0Var;
        this.c = k8rVar;
        this.d = to6Var;
        this.e = l;
    }

    @Override // defpackage.d610
    public final void a(Fragment fragment) {
        PrivacyPreferenceChooserBottomSheetFragment privacyPreferenceChooserBottomSheetFragment = (PrivacyPreferenceChooserBottomSheetFragment) fragment;
        privacyPreferenceChooserBottomSheetFragment.getClass();
        StringBuilder sb = new StringBuilder("Setting Fragment Result: ");
        r6r r6rVar = this.a;
        sb.append(r6rVar);
        y.a("OnChooserDismissEvent", sb.toString());
        ln1.f0(this.d, null, null, new bio(this, (Continuation) null, HttpConstants.CR), 3);
        Bundle bundle = new Bundle();
        bundle.putSerializable("privacy_preference_result", new r6r(r6rVar.b, r6rVar.c, r6rVar.d));
        j62.S(bundle, privacyPreferenceChooserBottomSheetFragment, "privacy_preference_request");
        privacyPreferenceChooserBottomSheetFragment.T();
    }
}
