package defpackage;

import android.content.Intent;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.settings.advanced.opensource.OpenSourceAttributionFragment;
import com.google.android.gms.oss.licenses.OssLicensesMenuActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d64 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ OpenSourceAttributionFragment c;

    public /* synthetic */ d64(OpenSourceAttributionFragment openSourceAttributionFragment, byte b) {
        this.b = b;
        this.c = openSourceAttributionFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        OpenSourceAttributionFragment openSourceAttributionFragment = this.c;
        switch (b) {
            case 0:
                OssLicensesMenuActivity.setActivityTitle(openSourceAttributionFragment.getString(R.string.open_source_attribution));
                openSourceAttributionFragment.startActivity(new Intent(openSourceAttributionFragment.getActivity(), (Class<?>) OssLicensesMenuActivity.class));
                break;
            default:
                openSourceAttributionFragment.requireActivity().onBackPressed();
                break;
        }
        return Unit.a;
    }
}
