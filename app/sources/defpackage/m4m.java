package defpackage;

import android.media.AudioAttributes;
import androidx.compose.runtime.b;
import io.ktor.server.netty.NettyDispatcher;
import io.ktor.server.netty.http2.NettyHttp2Handler;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class m4m implements Function0 {
    public final /* synthetic */ byte b;

    public /* synthetic */ m4m(byte b) {
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object obj = null;
        byte b = 2;
        int i = 0;
        switch (this.b) {
            case 0:
                return new AudioAttributes.Builder().setUsage(12).setContentType(1).build();
            case 1:
                return Unit.a;
            case 2:
                return Unit.a;
            case 3:
                return Unit.a;
            case 4:
                return Unit.a;
            case 5:
                return new gv6(y9a.b, b);
            case 6:
                return new gv6(obj, b);
            case 7:
                return new gv6(obj, b);
            case 8:
                return new gv6(obj, b);
            case 9:
                return Unit.a;
            case 10:
                v2y v2yVar = ykm.h;
                ArrayList arrayList = new ArrayList(500);
                for (int i2 = 0; i2 < 500; i2++) {
                    arrayList.add(baj.a0((((double) i2) / 499.0d) * 0.95d, 0.0d));
                }
                long j = ykm.k;
                long j2 = ykm.j;
                cv9 cv9Var = (cv9) fd5.c(wu9.j(j), wu9.j(j2));
                int iP = (int) (wu9.p(j, cv9Var) / wu9.p(j2, cv9Var));
                int i3 = iP + 1;
                pb30 pb30Var = new pb30(25168, 0);
                ArrayList arrayList2 = new ArrayList(i3);
                for (int i4 = 0; i4 < i3; i4++) {
                    arrayList2.add(baj.a0((((double) i4) / ((double) iP)) * 0.8d, ((pb30Var.d() * 2.0d) - 1.0d) * 4.0E-5d));
                }
                ArrayList arrayList3 = new ArrayList(8);
                while (i < 8) {
                    i++;
                    arrayList3.add((vie) arrayList.get((i * 500) / 9));
                }
                vie vieVar = (vie) CollectionsKt.d0(arrayList2);
                return new ykm(isg.c0(arrayList), isg.c0(arrayList2), ykm.j, (vie) CollectionsKt.U(arrayList), (vie) CollectionsKt.d0(arrayList), isg.c0(arrayList3), new vie(vieVar.b + 4.0E-4d, vieVar.c + 4.0E-4d, (n3l) null));
            case 11:
                return Unit.a;
            case 12:
                return b.d(f7w.Collapsed, vlf.t);
            case 13:
                return Unit.a;
            case 14:
                return b.d(Boolean.FALSE, vlf.t);
            case 15:
                return new fp9(0.0f);
            case 16:
                return Unit.a;
            case 17:
                return new mgn("com.alltrails.debug.drawer.toolboxes.upsell.NestedScreen.BadgeShowcase", hvm.INSTANCE, new Annotation[0]);
            case 18:
                return new mgn("com.alltrails.debug.drawer.toolboxes.upsell.NestedScreen.PurchaseSandbox", jvm.INSTANCE, new Annotation[0]);
            case 19:
                return new mgn("com.alltrails.debug.drawer.toolboxes.upsell.NestedScreen.ReiMembershipMocking", kvm.INSTANCE, new Annotation[0]);
            case 20:
                return new mgn("com.alltrails.debug.drawer.toolboxes.upsell.NestedScreen.UpsellToolbox", lvm.INSTANCE, new Annotation[0]);
            case 21:
                return NettyDispatcher.INSTANCE;
            case 22:
                return NettyHttp2Handler.streamKeyField_delegate$lambda$6();
            case 23:
                return jxm.c;
            case 24:
                return new a52(sug.a, (byte) 1);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                gdx gdxVar = gdx.a;
                return new ydi(gdxVar, gdxVar);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                gdx gdxVar2 = gdx.a;
                return new ydi(gdxVar2, gdxVar2);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new ydi(gdx.a, sug.a);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return 100;
            default:
                return i3n.Companion.serializer();
        }
    }
}
