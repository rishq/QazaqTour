package defpackage;

import android.os.Looper;
import androidx.compose.runtime.b;
import java.lang.annotation.Annotation;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ekx implements Function0 {
    public final /* synthetic */ byte b;

    public /* synthetic */ ekx(byte b) {
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.b) {
            case 0:
                return a20.Companion.serializer();
            case 1:
                return new mgn("com.alltrails.infra.purchases.domain.subscription.SubscriptionInfo.SubscriptionStatus.Expired", mkx.INSTANCE, new Annotation[0]);
            case 2:
                return new mgn("com.alltrails.infra.purchases.domain.subscription.SubscriptionInfo.SubscriptionStatus.Pending", nkx.INSTANCE, new Annotation[0]);
            case 3:
                return new mgn("com.alltrails.infra.purchases.domain.subscription.SubscriptionInfo.SubscriptionStatus.Renewing", okx.INSTANCE, new Annotation[0]);
            case 4:
                return new mgn("com.alltrails.infra.purchases.domain.subscription.SubscriptionInfo.SubscriptionStatus.Trial", pkx.INSTANCE, new Annotation[0]);
            case 5:
                return dss.Companion.serializer();
            case 6:
                return nie.v("com.alltrails.infra.purchases.domain.subscription.SubscriptionPlatform", smx.values(), new String[]{cix.PROVIDER_GOOGLE, cix.PROVIDER_APPLE, cix.PROVIDER_RECURLY}, new Annotation[][]{null, null, null});
            case 7:
                return new mgn("com.alltrails.infra.premium.subscription.domain.SubscriptionTier.Free", jnx.INSTANCE, new Annotation[0]);
            case 8:
                return new mgn("com.alltrails.infra.premium.subscription.domain.SubscriptionTier.Premium.Peak", lnx.INSTANCE, new Annotation[0]);
            case 9:
                return new mgn("com.alltrails.infra.premium.subscription.domain.SubscriptionTier.Premium.Plus", mnx.INSTANCE, new Annotation[0]);
            case 10:
                return Unit.a;
            case 11:
                return Unit.a;
            case 12:
                return Unit.a;
            case 13:
                return Unit.a;
            case 14:
                return Unit.a;
            case 15:
                return new a52(hvx.a, (byte) 0);
            case 16:
                return new a52(dvx.a, (byte) 0);
            case 17:
                return iz4.j(izx.d, kzx.d, qzx.d, tzx.d, uzx.d, vzx.d, wzx.d, xzx.d, yzx.d, zzx.d, a0y.d, b0y.d, c0y.d, d0y.d, e0y.d, f0y.d, g0y.d, m0y.d, n0y.d, p0y.d, i0y.d, o0y.d, nzx.d, pzx.d, rzx.d, h0y.d, r0y.d, jzx.d, lzx.d, mzx.d, ozx.d, szx.d, k0y.d, l0y.d);
            case 18:
                List list = (List) s0y.a.getValue();
                int iA = rjk.a(jz4.q(10, list));
                LinkedHashMap linkedHashMap = new LinkedHashMap(iA >= 16 ? iA : 16);
                for (Object obj : list) {
                    linkedHashMap.put(((j0y) obj).c, obj);
                }
                return linkedHashMap;
            case 19:
                return Unit.a;
            case 20:
                return Unit.a;
            case 21:
                return new a52(bgo.a, (byte) 0);
            case 22:
            case 23:
                return null;
            case 24:
                return b.d(Boolean.FALSE, vlf.t);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new mug(0L);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new mug(0L);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return 100;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return Looper.getMainLooper();
            default:
                Thread.State[] stateArrValues = Thread.State.values();
                stateArrValues.getClass();
                return new esa("java.lang.Thread.State", stateArrValues);
        }
    }
}
