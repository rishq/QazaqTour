package defpackage;

import com.alltrails.alltrails.ui.user.contentlist.UserContentListActivity;
import io.ktor.client.plugins.UserAgentConfig;
import io.ktor.client.plugins.UserAgentKt;
import io.ktor.client.plugins.api.ClientPluginBuilder;
import io.ktor.sse.ServerSentEventKt;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class m710 implements Function1 {
    public final /* synthetic */ byte b;

    public /* synthetic */ m710(byte b) {
        this.b = b;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x004a  */
    /* JADX WARN: Code duplicated, block: B:48:0x0098  */
    /* JADX WARN: Code duplicated, block: B:76:0x0100  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String firstName;
        wpd wpdVar;
        int iC;
        Integer numValueOf;
        int i = -1;
        boolean z = true;
        switch (this.b) {
            case 0:
                Pair pair = (Pair) obj;
                n710.a("requesting pagination: " + pair.b + ServerSentEventKt.SPACE + pair.c);
                return Unit.a;
            case 1:
                Pair pair2 = (Pair) obj;
                pair2.getClass();
                return Boolean.valueOf(((Number) pair2.b).intValue() != 1);
            case 2:
                String localizedMessage = ((Throwable) obj).getLocalizedMessage();
                localizedMessage.getClass();
                n710.a(localizedMessage);
                return Unit.a;
            case 3:
                n710.a("locally fetched " + ((List) obj).size() + " trails from pagination load");
                return Unit.a;
            case 4:
                n710.a("sort type changed " + ((v710) obj));
                return Unit.a;
            case 5:
                return Unit.a;
            case 6:
                return Unit.a;
            case 7:
                return Unit.a;
            case 8:
                return Unit.a;
            case 9:
                return Unit.a;
            case 10:
                return Unit.a;
            case 11:
                ((qc1) obj).getClass();
                return new ei6(bpa.o(uq50.o0(300, 0, null, 6), new m710((byte) 12)), bpa.s(uq50.o0(300, 0, null, 6), new m710(HttpConstants.CR)).a(bpa.g(uq50.o0(300, 0, null, 6), 2)));
            case 12:
                return Integer.valueOf(-((Integer) obj).intValue());
            case 13:
                return Integer.valueOf(-((Integer) obj).intValue());
            case 14:
                zi8 zi8Var = (zi8) obj;
                zi8Var.d(jg3.c(zi8Var, "explore"), new cj8("recording"), new ej8("recordingSlug"));
                zi8Var.d(gj8.a, new cj8("explore"), new cj8("recording"), new ej8("recordingSlug"));
                return Unit.a;
            case 15:
                z8h z8hVar = (z8h) obj;
                z8hVar.getClass();
                z8hVar.l = true;
                return Unit.a;
            case 16:
                ((o6b) obj).getClass();
                return Unit.a;
            case 17:
                return UserAgentKt.CurlUserAgent$lambda$3((UserAgentConfig) obj);
            case 18:
                return UserAgentKt.UserAgent$lambda$1((ClientPluginBuilder) obj);
            case 19:
                return UserAgentKt.BrowserUserAgent$lambda$2((UserAgentConfig) obj);
            case 20:
                zs00 zs00Var = (zs00) obj;
                int i2 = UserContentListActivity.Q;
                zs00Var.getClass();
                v810 v810Var = zs00Var.a;
                if (v810Var != null) {
                    if (v810Var instanceof yu4) {
                        i = 0;
                    } else if (v810Var instanceof xu4) {
                        i = 1;
                    } else if (v810Var instanceof ucp) {
                        i = 2;
                    } else {
                        i = v810Var instanceof x02 ? 3 : -2;
                    }
                }
                if (i != 0 && i != 1 && i != 2 && i != 3) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 21:
                kx10 kx10Var = (kx10) obj;
                kx10Var.getClass();
                boolean z2 = kx10Var.p;
                return new bu10(doy.c(z2), doy.c(z2), doy.c(kx10Var.o.equals(pt10.b) && !z2));
            case 22:
                kx10 kx10Var2 = (kx10) obj;
                kx10Var2.getClass();
                return Integer.valueOf(doy.c(!kx10Var2.b));
            case 23:
                kx10 kx10Var3 = (kx10) obj;
                kx10Var3.getClass();
                if (!kx10Var3.b) {
                    ev10 ev10Var = kx10Var3.v;
                    z = (ev10Var != null ? ev10Var.a : -1) > 0;
                }
                return Integer.valueOf(doy.c(z));
            case 24:
                kx10 kx10Var4 = (kx10) obj;
                kx10Var4.getClass();
                ev10 ev10Var2 = kx10Var4.v;
                wpd wpdVar2 = wpd.d;
                if (ev10Var2 == null) {
                    return wpdVar2;
                }
                ArrayList arrayList = ev10Var2.b;
                String str = ev10Var2.c;
                wq10 wq10Var = (wq10) CollectionsKt.firstOrNull(arrayList);
                if (wq10Var == null || (firstName = wq10Var.getFirstName()) == null) {
                    firstName = "";
                }
                if (arrayList.isEmpty() || !StringsKt.L(str, firstName, false)) {
                    wpdVar = wpdVar2;
                } else {
                    int iR = StringsKt.R(str, firstName, 0, false, 6);
                    wpdVar = new wpd(StringsKt.h0(str, ixr.l(0, iR)), firstName, str.substring(firstName.length() + iR));
                }
                return wpdVar == null ? wpdVar2 : wpdVar;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                kx10 kx10Var5 = (kx10) obj;
                kx10Var5.getClass();
                qqy qqyVar = kx10Var5.w;
                Integer numValueOf2 = qqyVar != null ? Integer.valueOf(qqyVar.a) : null;
                if (numValueOf2 == null || numValueOf2.intValue() <= 0) {
                    if (kx10Var5.p) {
                        z = false;
                    } else {
                        Integer numValueOf3 = qqyVar != null ? Integer.valueOf(qqyVar.b) : null;
                        if (numValueOf3 == null || numValueOf3.intValue() <= 0) {
                            numValueOf = qqyVar != null ? Integer.valueOf(qqyVar.c) : null;
                            if (numValueOf == null || numValueOf.intValue() <= 0) {
                                z = false;
                            }
                        }
                    }
                    iC = doy.c(z);
                } else {
                    iC = 8;
                }
                return Integer.valueOf(iC);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                kx10 kx10Var6 = (kx10) obj;
                kx10Var6.getClass();
                if (!kx10Var6.p) {
                    qqy qqyVar2 = kx10Var6.w;
                    numValueOf = qqyVar2 != null ? Integer.valueOf(qqyVar2.a) : null;
                    z = numValueOf != null && numValueOf.intValue() > 0;
                }
                return Integer.valueOf(doy.c(z));
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                kx10 kx10Var7 = (kx10) obj;
                kx10Var7.getClass();
                return kx10Var7.w;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                kx10 kx10Var8 = (kx10) obj;
                kx10Var8.getClass();
                return Boolean.valueOf(kx10Var8.b);
            default:
                return ((Boolean) obj).booleanValue() ? qu10.SELF : qu10.THIRD_PARTY;
        }
    }

    public /* synthetic */ m710(Object obj, byte b) {
        this.b = b;
    }
}
