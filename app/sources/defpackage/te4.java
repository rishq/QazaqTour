package defpackage;

import io.ktor.client.request.ClientUpgradeContent;
import java.lang.annotation.Annotation;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class te4 implements Function0 {
    public final /* synthetic */ byte b;

    public /* synthetic */ te4(byte b) {
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.b) {
            case 0:
                return xe4.Companion.serializer();
            case 1:
                return nie.v("com.qazaqtour.shared.challenges.data.responses.ChallengeMetadataApiResponse.UserProgress.ParticipantStatus", xe4.values(), new String[]{"not_joined", "joined", "completed", "left"}, new Annotation[][]{null, null, null, null});
            case 2:
                return new a52(o9h.a, (byte) 0);
            case 3:
                return up4._init_$_anonymous_();
            case 4:
                return Unit.a;
            case 5:
                return Unit.a;
            case 6:
                return Unit.a;
            case 7:
                return ClientUpgradeContent.content_delegate$lambda$0();
            case 8:
                return Unit.a;
            case 9:
                return Unit.a;
            case 10:
                return Unit.a;
            case 11:
                uos uosVar = tos.a;
                return new v1v("com.qazaqtour.infra.deeplink.navtypes.CommunityTab", uosVar.b(tb5.class), new ceh[]{uosVar.b(nb5.class), uosVar.b(qb5.class), uosVar.b(rb5.class), uosVar.b(sb5.class)}, new egh[]{new mgn("com.qazaqtour.infra.deeplink.navtypes.CommunityTab.FollowingFeed", nb5.INSTANCE, new Annotation[0]), ob5.a, new mgn("com.qazaqtour.infra.deeplink.navtypes.CommunityTab.MyPosts", rb5.INSTANCE, new Annotation[0]), new mgn("com.qazaqtour.infra.deeplink.navtypes.CommunityTab.You", sb5.INSTANCE, new Annotation[0])}, new Annotation[0]);
            case 12:
                return new mgn("com.qazaqtour.infra.deeplink.navtypes.CommunityTab.FollowingFeed", nb5.INSTANCE, new Annotation[0]);
            case 13:
                return new mgn("com.qazaqtour.infra.deeplink.navtypes.CommunityTab.MyPosts", rb5.INSTANCE, new Annotation[0]);
            case 14:
                return new mgn("com.qazaqtour.infra.deeplink.navtypes.CommunityTab.You", sb5.INSTANCE, new Annotation[0]);
            case 15:
                return Unit.a;
            case 16:
                mt2 mt2Var = mt2.g;
                mt2Var.getClass();
                String str = mt2Var.a;
                str.getClass();
                byte[] bArrQ = ta20.Q(str);
                String str2 = mt2Var.b;
                str2.getClass();
                byte[] bArrQ2 = ta20.Q(str2);
                fgg fggVar = mt2Var.c;
                fggVar.getClass();
                y9z y9zVar = new y9z(fggVar);
                boolean z = mt2Var.f;
                boolean z2 = mt2Var.e;
                tq2 tq2Var = mt2Var.d;
                tq2Var.getClass();
                return new guw(bArrQ, bArrQ2, y9zVar, z, z2, new naz(tq2Var));
            case 17:
                fgg fggVar2 = fgg.d;
                fggVar2.getClass();
                return new y9z(fggVar2);
            case 18:
                tq2 tq2Var2 = s42.c;
                tq2Var2.getClass();
                return new naz(tq2Var2);
            case 19:
                return Unit.a;
            case 20:
                return Unit.a;
            case 21:
                return Unit.a;
            case 22:
                return Unit.a;
            case 23:
                return Unit.a;
            case 24:
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                cf8 cf8Var = cf8.b;
                uhl uhlVar = cf8.f;
                ((nqw) uhlVar).setValue(new ys9(((bt9) ((nqw) uhlVar).getValue()).a()));
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return Unit.a;
            default:
                return Unit.a;
        }
    }
}
