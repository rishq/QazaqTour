package defpackage;

import androidx.compose.runtime.b;
import com.alltrails.invalid.localmunity.connections.connectpage.ConnectionsFragment;
import com.alltrails.alltrails.ui.connections.ConnectionsListFragment;
import com.alltrails.custom.route.details.ui.CustomRouteDetailsActivity;
import com.alltrails.landmarklens.pngtoglb.CreateDemGlbNativeUseCase;
import io.ktor.http.Cookie;
import io.ktor.http.CookieDateParser;
import java.lang.annotation.Annotation;
import kotlin.KotlinNothingValueException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class nj5 implements Function0 {
    public final /* synthetic */ byte b;

    public /* synthetic */ nj5(byte b) {
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.b) {
            case 0:
                return Unit.a;
            case 1:
                return null;
            case 2:
                wk5.b("Unexpected call to default provider");
                throw new KotlinNothingValueException();
            case 3:
                return b.d(Boolean.FALSE, vlf.t);
            case 4:
                return Unit.a;
            case 5:
                return Unit.a;
            case 6:
                vs5 vs5Var = ConnectionsFragment.r;
                return Unit.a;
            case 7:
                fv5 fv5Var = ConnectionsListFragment.o;
                return Unit.a;
            case 8:
                return new a52(o9h.a, (byte) 0);
            case 9:
                return new a52(ojj.a, (byte) 0);
            case 10:
                return Cookie._childSerializers$_anonymous_();
            case 11:
                return Cookie._childSerializers$_anonymous_$0();
            case 12:
                return CookieDateParser.parse$lambda$5();
            case 13:
                return CookieDateParser.parse$lambda$6();
            case 14:
                return CookieDateParser.parse$lambda$7();
            case 15:
                return CookieDateParser.parse$lambda$8();
            case 16:
                return CookieDateParser.parse$lambda$9();
            case 17:
                return new CreateDemGlbNativeUseCase();
            case 18:
                return Unit.a;
            case 19:
                return Unit.a;
            case 20:
                return Unit.a;
            case 21:
                return new mug(0L);
            case 22:
                return new a52(zz6.a, (byte) 0);
            case 23:
                return new a52(zz6.a, (byte) 0);
            case 24:
                return smx.Companion.serializer();
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return t27.Companion.serializer();
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return nie.v("com.alltrails.infra.purchases.data.subscription.CurrentSubscriptionResponseApiModel.PeriodLengthUnit", t27.values(), new String[]{"year", "month", "lifetime"}, new Annotation[][]{null, null, null});
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return t27.Companion.serializer();
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                int i = CustomRouteDetailsActivity.z;
                return Unit.a;
            default:
                return b.d(Boolean.FALSE, vlf.t);
        }
    }
}
