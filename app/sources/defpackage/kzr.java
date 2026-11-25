package defpackage;

import androidx.compose.runtime.b;
import com.qazaqtour.qazaqtour.ui.recordingdetail.RecordingDetailFragment;
import java.lang.annotation.Annotation;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class kzr implements Function0 {
    public final /* synthetic */ byte b;

    public /* synthetic */ kzr(byte b) {
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.b) {
            case 0:
                return Float.valueOf(1.0f);
            case 1:
                return new a52(vi00.a.INSTANCE, (byte) 0);
            case 2:
                return new a52(j94.a.INSTANCE, (byte) 0);
            case 3:
                cv5 cv5Var = RecordingDetailFragment.P;
                return Unit.a;
            case 4:
                uos uosVar = tos.a;
                return new v1v("com.qazaqtour.infra.deeplink.navtypes.RecordingDetailIdentifier", uosVar.b(tcs.class), new ceh[]{uosVar.b(mcs.class), uosVar.b(pcs.class), uosVar.b(scs.class)}, new egh[]{kcs.a, ncs.a, qcs.a}, new Annotation[0]);
            case 5:
                return b.d("", vlf.t);
            case 6:
                return b.d("", vlf.t);
            case 7:
                return b.d("", vlf.t);
            case 8:
                return nnx.Companion.serializer();
            case 9:
                return nnx.Companion.serializer();
            case 10:
                return nnx.Companion.serializer();
            case 11:
                return new mgn("com.qazaqtour.infra.deeplink.navtypes.ReiManagementRoute.ConnectAccountForm", ass.INSTANCE, new Annotation[0]);
            case 12:
                return new mgn("com.qazaqtour.infra.deeplink.navtypes.ReiManagementRoute.ConnectAccountStartup", bss.INSTANCE, new Annotation[0]);
            case 13:
                return new mgn("com.qazaqtour.infra.deeplink.navtypes.ReiManagementRoute.MembershipStatus", css.INSTANCE, new Annotation[0]);
            case 14:
                return hts.INSTANCE;
            case 15:
                return new a52(wrs.Companion.serializer(), (byte) 0);
            case 16:
                return new mgn("com.qazaqtour.infra.purchases.domain.rei.ReiMembershipState.NotConnected", hts.INSTANCE, new Annotation[0]);
            case 17:
                return wrs.Companion.serializer();
            case 18:
                return wrs.Companion.serializer();
            case 19:
                return wrs.Companion.serializer();
            case 20:
                return wrs.Companion.serializer();
            case 21:
                return wrs.Companion.serializer();
            case 22:
                return wrs.Companion.serializer();
            case 23:
                return new a52(wrs.Companion.serializer(), (byte) 0);
            case 24:
                return wrs.Companion.serializer();
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return wrs.Companion.serializer();
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new mgn("com.qazaqtour.feature.subscription.mgmt.ui.reimanagement.ReiMembershipStatusScreenRoot.Destination.Base", nus.INSTANCE, new Annotation[0]);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new mgn("com.qazaqtour.feature.subscription.mgmt.ui.reimanagement.ReiMembershipStatusScreenRoot.Destination.WebCheckout", ous.INSTANCE, new Annotation[0]);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return dus.Companion.serializer();
            default:
                return new mgn("com.qazaqtour.infra.purchases.domain.rei.ReiStateDataSource.RealData", vvs.INSTANCE, new Annotation[0]);
        }
    }
}
