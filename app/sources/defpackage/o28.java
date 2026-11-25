package defpackage;

import android.app.AlarmManager;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.hardware.SensorManager;
import android.net.ConnectivityManager;
import android.os.Build;
import android.preference.PreferenceManager;
import android.telephony.TelephonyManager;
import android.view.WindowManager;
import androidx.core.app.NotificationManagerCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.net.SyslogConstants;
import co.datadome.sdk.DataDomeConfiguration;
import co.datadome.sdk.DataDomeInterceptor;
import co.datadome.sdk.DataDomeSDK;
import com.alltrails.alltrails.apiclient.BandwidthRetryPingImpl;
import com.alltrails.alltrails.apiclient.BandwidthSamplingEventListener;
import com.alltrails.alltrails.apiclient.ConfigInformationServiceRequestInterceptor;
import com.alltrails.alltrails.apiclient.DeviceInformationServiceRequestInterceptor;
import com.alltrails.alltrails.apiclient.GlideResponseInterceptor;
import com.alltrails.alltrails.apiclient.HandleAuthTokenRefreshResultLogger;
import com.alltrails.alltrails.apiclient.HandleAuthTokenRefreshResultStrategyImpl;
import com.alltrails.alltrails.apiclient.HttpClientName;
import com.alltrails.alltrails.apiclient.IAllTrailsAuthenticationService;
import com.alltrails.alltrails.apiclient.IAllTrailsMapCreationService;
import com.alltrails.alltrails.apiclient.IAllTrailsService;
import com.alltrails.alltrails.apiclient.IsUnauthorizedAlltrailsRequestUseCase;
import com.alltrails.alltrails.apiclient.LogoutContractMonolith;
import com.alltrails.alltrails.apiclient.NetworkLoggingInterceptor;
import com.alltrails.alltrails.apiclient.NetworkUsageEventListener;
import com.alltrails.alltrails.apiclient.ReceivedCookiesInterceptor;
import com.alltrails.alltrails.apiclient.RetryBandwidthConnectionUseCaseImpl;
import com.alltrails.alltrails.apiclient.ServiceUsersV4;
import com.alltrails.alltrails.apiclient.SwitchApiEnvironmentInterceptor;
import com.alltrails.invalid.localmunity.notifications.api.NotificationSectionJsonAdapter;
import com.alltrails.invalid.localmunity.service.feed.AdditionTypeAdapter;
import com.alltrails.invalid.localmunity.service.feed.FeedSectionTypeAdapter;
import com.alltrails.invalid.localmunity.service.feed.models.FeedItemDataTypeAdapter;
import com.alltrails.invalid.localmunity.service.feed.models.RecommendedContentTypeAdapter;
import com.alltrails.invalid.localmunity.service.feed.models.a;
import com.alltrails.invalid.localmunity.service.privacy.PrivacyPreferenceLevelJsonDeserializer;
import com.alltrails.invalid.localmunity.service.privacy.PrivacyPreferenceLevelJsonSerializer;
import com.alltrails.alltrails.track.util.KalmanSmoother;
import com.alltrails.alltrails.track.util.MapVerifier;
import com.alltrails.alltrails.track.util.SimpleRecorderContentManager;
import com.alltrails.alltrails.track.util.SimpleRecorderContentUseCase;
import com.alltrails.alltrails.ui.authentication.AuthActivity;
import com.alltrails.alltrails.ui.map.mapviewcontrols.bottomsheet.mapoptions.m;
import com.alltrails.area.download.ui.alert.b;
import com.alltrails.growth.plus.upsell.ui.modular.ProUpgradeActivity;
import com.alltrails.infra.db.database.content.DatabaseContent;
import com.alltrails.infra.db.database.liveshare.LiveShareDatabase;
import com.alltrails.infra.db.database.logging.DatabaseLogging;
import com.alltrails.infra.db.database.user.UserDatabase;
import com.alltrails.infra.db.database.usercontent.DatabaseUserContent;
import com.alltrails.infra.map.data.offline.DatabaseDownloadStatus;
import com.alltrails.model.exclusion.CollectionSerializer;
import com.alltrails.model.rpc.ErrorCollection;
import com.alltrails.model.rpc.ErrorCollectionJsonDeserializer;
import com.alltrails.model.stats.MapStatsMapByYearDeserializer;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.mapbox.common.logger.LogPriority;
import com.mapbox.maps.MapView;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.http.HttpHeaders;
import java.io.File;
import java.lang.ref.WeakReference;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.h;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class o28 implements dor {
    public final p28 a;
    public final short b;

    /* JADX WARN: Multi-variable type inference failed */
    public o28(p28 p28Var, int i) {
        this.a = p28Var;
        this.b = i;
    }

    public final Object a() {
        byte b = 22;
        byte b2 = 0;
        Continuation continuation = null;
        p28 p28Var = this.a;
        short s = this.b;
        switch (s) {
            case 100:
                return new u7a();
            case 101:
                return kz0.d(p28Var.d, new un8(p28Var.c.b, HttpConstants.CR), (gb0) p28Var.H2.get(), (gb0) p28Var.I2.get(), p28Var.o(), p28Var.n2(), p28Var.Z1());
            case 102:
                jy9 jy9Var = p28Var.d;
                gb0 gb0Var = (gb0) p28Var.G2.get();
                kz0.c(jy9Var, gb0Var);
                return gb0Var;
            case 103:
                return new gb0((va0) p28Var.E2.get(), (jag) p28Var.F2.get(), il9.a(p28Var.A2));
            case SyslogConstants.LOG_AUDIT /* 104 */:
                return kz0.b(p28Var.d, e00.m(p28Var.c));
            case 105:
                return e00.q(p28Var.d);
            case 106:
                jy9 jy9Var2 = p28Var.d;
                gb0 gb0Var2 = (gb0) p28Var.G2.get();
                kz0.a(jy9Var2, gb0Var2);
                return gb0Var2;
            case 107:
                return e00.C(p28Var.f, e00.m(p28Var.c), (j4d) p28Var.N2.get(), (tfj) p28Var.D2.get());
            case 108:
                return gzs.c(p28Var.g, (ezs) p28Var.K2.get(), (to6) p28Var.L2.get(), (io6) p28Var.M2.get());
            case 109:
                return gzs.e(p28Var.g, (Resources) p28Var.J2.get());
            case 110:
                return kz0.k(p28Var.a, e00.m(p28Var.c));
            case 111:
                return kz0.e(p28Var.h);
            case SyslogConstants.LOG_ALERT /* 112 */:
                return kz0.i(p28Var.i);
            case 113:
                return gzs.j(p28Var.j, (jzw) p28Var.Q2.get(), (tfj) p28Var.D2.get());
            case 114:
                return kzw.j(p28Var.k, kf60.B(p28Var.c.b), (ki) p28Var.P2.get(), hki.B(p28Var.k), (tfj) p28Var.D2.get());
            case 115:
                return e00.a(p28Var.h, (tfj) p28Var.D2.get());
            case 116:
                return e00.b(p28Var.d, (to6) p28Var.L2.get(), (io6) p28Var.M2.get());
            case 117:
                return new s9(p28Var.k());
            case 118:
                return kz0.h(p28Var.l, (ConnectivityManager) p28Var.W2.get(), e00.m(p28Var.c));
            case 119:
                return kz0.f(p28Var.a, e00.m(p28Var.c));
            case SyslogConstants.LOG_CLOCK /* 120 */:
                return kz0.g(p28Var.l, e00.m(p28Var.c));
            case 121:
                return e00.p(p28Var.m, (DatabaseLogging) p28Var.Z2.get());
            case 122:
                return t58.d(e00.m(p28Var.c));
            case 123:
                jy9 jy9Var3 = p28Var.d;
                fvw fvwVar = fp1.c;
                cn3.D(fvwVar);
                return fvwVar;
            case 124:
                return t58.e(e00.m(p28Var.c));
            case 125:
                dwx dwxVar = p28Var.n;
                return p28Var.b0();
            case 126:
                return t58.t(p28Var.m, (UserDatabase) p28Var.d3.get());
            case ModuleDescriptor.MODULE_VERSION /* 127 */:
                return new gv8((fv8) p28Var.h3.get());
            case 128:
                return new wng((vng) p28Var.h3.get(), p28Var.S1(), (ofy) p28Var.c3.get());
            case 129:
                hm2 hm2Var = (hm2) p28Var.k3.get();
                wni wniVar = (wni) p28Var.f4.get();
                kqt kqtVar = (kqt) p28Var.p6.get();
                qnk qnkVar = (qnk) p28Var.s6.get();
                xnk xnkVar = (xnk) p28Var.t6.get();
                grf grfVarP2 = p28Var.p2();
                ock ockVar = (ock) p28Var.v6.get();
                g8k g8kVar = (g8k) p28Var.w6.get();
                j8k j8kVar = (j8k) p28Var.e4.get();
                je00 je00Var = (je00) p28Var.F6.get();
                wwi wwiVar = (wwi) p28Var.g7.get();
                fzx fzxVar = (fzx) p28Var.d4.get();
                g4y g4yVar = (g4y) p28Var.I3.get();
                ene eneVar = (ene) p28Var.u4.get();
                s0o s0oVar = (s0o) p28Var.N3.get();
                ofy ofyVar = (ofy) p28Var.c3.get();
                to6 to6Var = (to6) p28Var.L2.get();
                y1y y1yVarQ2 = p28Var.q2();
                kx50 kx50VarQ0 = p28Var.q0();
                m7i m7iVar = (m7i) p28Var.i7.get();
                io6 io6Var = (io6) p28Var.M2.get();
                ryx ryxVar = (ryx) p28Var.j7.get();
                qyx qyxVar = p28Var.o;
                bxr bxrVar = cxr.b;
                cn3.D(bxrVar);
                return new vyx(hm2Var, wniVar, kqtVar, qnkVar, xnkVar, grfVarP2, ockVar, g8kVar, j8kVar, je00Var, wwiVar, fzxVar, g4yVar, eneVar, s0oVar, ofyVar, to6Var, y1yVarQ2, kx50VarQ0, m7iVar, io6Var, ryxVar, bxrVar);
            case 130:
                jy9 jy9Var4 = p28Var.b;
                hm2 hm2Var2 = (hm2) p28Var.U2.get();
                hm2Var2.getClass();
                return hm2Var2;
            case 131:
                qyx qyxVar2 = p28Var.o;
                hm2 hm2Var3 = (hm2) p28Var.k3.get();
                lni lniVar = (lni) p28Var.c6.get();
                dck dckVar = (dck) p28Var.d6.get();
                v78 v78Var = (v78) p28Var.h3.get();
                hyx hyxVar = (hyx) p28Var.b4.get();
                xyx xyxVar = (xyx) p28Var.e6.get();
                gzx gzxVar = (gzx) p28Var.c4.get();
                oqh oqhVar = (oqh) p28Var.f6.get();
                ofy ofyVar2 = (ofy) p28Var.c3.get();
                fzx fzxVar2 = (fzx) p28Var.d4.get();
                hm2Var3.getClass();
                lniVar.getClass();
                dckVar.getClass();
                v78Var.getClass();
                hyxVar.getClass();
                xyxVar.getClass();
                gzxVar.getClass();
                oqhVar.getClass();
                ofyVar2.getClass();
                fzxVar2.getClass();
                return new wni(hm2Var3, hyxVar, lniVar, dckVar, v78Var, xyxVar, gzxVar, oqhVar, ofyVar2, fzxVar2);
            case 132:
                qyx qyxVar3 = p28Var.o;
                return new nni((jpi) p28Var.a6.get(), (v78) p28Var.h3.get(), (k8r) p28Var.b6.get());
            case 133:
                dwx dwxVar2 = p28Var.n;
                c66 c66Var = p28Var.B;
                v78 v78Var2 = (v78) p28Var.h3.get();
                IAllTrailsService iAllTrailsService = (IAllTrailsService) p28Var.T3.get();
                ti00 ti00Var = (ti00) p28Var.r5.get();
                sfk sfkVar = (sfk) p28Var.E5.get();
                hm2 hm2Var4 = (hm2) p28Var.U2.get();
                c66Var.getClass();
                q0b q0bVar = tvu.b;
                cn3.D(q0bVar);
                q0b q0bVar2 = tvu.c;
                cn3.D(q0bVar2);
                q0b q0bVarI = gzs.i(c66Var);
                io6 io6Var2 = (io6) p28Var.M2.get();
                tfj tfjVar = (tfj) p28Var.D2.get();
                s9 s9Var = (s9) p28Var.V2.get();
                IAllTrailsService iAllTrailsService2 = (IAllTrailsService) p28Var.T3.get();
                iAllTrailsService2.getClass();
                ServiceUsersV4 serviceUsersV4 = (ServiceUsersV4) p28Var.Z5.get();
                serviceUsersV4.getClass();
                vyi vyiVar = new vyi(iAllTrailsService2, serviceUsersV4, p28Var.D2(), p28Var.f1(), (byte) 0);
                v78Var2.getClass();
                iAllTrailsService.getClass();
                ti00Var.getClass();
                sfkVar.getClass();
                hm2Var4.getClass();
                io6Var2.getClass();
                tfjVar.getClass();
                s9Var.getClass();
                return new jpi(v78Var2, iAllTrailsService, ti00Var, sfkVar, hm2Var4, q0bVar, q0bVar2, q0bVarI, io6Var2, tfjVar, s9Var, vyiVar);
            case 134:
                c66 c66Var2 = p28Var.p;
                return (IAllTrailsService) rr4.e((yct) p28Var.P3.get(), IAllTrailsService.class);
            case 135:
                c56 c56Var = p28Var.q;
                Context contextM = e00.m(p28Var.c);
                OkHttpClient okHttpClient = (OkHttpClient) p28Var.w4.get();
                Gson gson = (Gson) p28Var.F3.get();
                okHttpClient.getClass();
                gson.getClass();
                return c56.c(okHttpClient, contextM, gson);
            case SyslogConstants.LOG_LOCAL1 /* 136 */:
                cgg cggVarB2 = p28Var.b2();
                b00 b00VarB = p28Var.b();
                cggVarB2.getClass();
                return b00VarB.a(cggVarB2, true, false, HttpClientName.AllTrailsApiClient);
            case 137:
                return new ir1((io6) p28Var.M2.get(), (i2h) p28Var.s3.get(), il9.a(p28Var.H3), (s9) p28Var.V2.get(), (g4y) p28Var.I3.get(), (s0o) p28Var.N3.get(), (ofy) p28Var.c3.get(), il9.a(p28Var.n4));
            case 138:
                return new i2h((j6b) p28Var.r3.get(), (ofy) p28Var.c3.get(), (hm2) p28Var.k3.get(), (io6) p28Var.M2.get(), (to6) p28Var.L2.get());
            case 139:
                c56 c56Var2 = p28Var.s;
                v9 v9VarH0 = p28Var.h0();
                to6 to6Var2 = (to6) p28Var.L2.get();
                io6 io6Var3 = (io6) p28Var.l3.get();
                bic bicVar = (bic) p28Var.n3.get();
                swy swyVar = (swy) p28Var.q3.get();
                to6Var2.getClass();
                io6Var3.getClass();
                bicVar.getClass();
                swyVar.getClass();
                return new j6b(to6Var2, v9VarH0, io6Var3, bicVar, swyVar);
            case 140:
                c56 c56Var3 = p28Var.i;
                jq8 jq8Var = pi9.b;
                cn3.D(jq8Var);
                return jq8Var;
            case 141:
                c56 c56Var4 = p28Var.s;
                j4d j4dVar = (j4d) p28Var.N2.get();
                ab0 ab0Var = (ab0) p28Var.m3.get();
                ofy ofyVar3 = (ofy) p28Var.c3.get();
                j4dVar.getClass();
                ab0Var.getClass();
                ofyVar3.getClass();
                return new bic(j4dVar, ab0Var, ofyVar3);
            case 142:
                Application applicationB = kf60.B(p28Var.c.b);
                ofy ofyVar4 = (ofy) p28Var.c3.get();
                wvh wvhVarA = il9.a(p28Var.E2);
                rt60 rt60VarD = p28Var.d();
                ofyVar4.getClass();
                wvhVarA.getClass();
                return new ab0(new opv(applicationB, new rt60(ofyVar4, rt60VarD, new y3b()), wvhVarA, ofyVar4), il9.a(p28Var.E2), (io6) p28Var.M2.get(), (ofy) p28Var.c3.get(), p28Var.d(), (to6) p28Var.L2.get(), new ofj(b));
            case 143:
                c66 c66Var3 = p28Var.t;
                thc thcVar = (thc) p28Var.p3.get();
                tfj tfjVar2 = (tfj) p28Var.D2.get();
                thcVar.getClass();
                tfjVar2.getClass();
                nn3.Companion.getClass();
                if (mn3.a() == nn3.Prod) {
                    tfj.i(tfjVar2, "FeatureToggleModule", "provideToggleOverrideProvider: NoOp", null, 12);
                    return new uwy();
                }
                tfj.i(tfjVar2, "FeatureToggleModule", "provideToggleOverrideProvider: ToggleOverrideProviderImpl", null, 12);
                return new twy(thcVar);
            case SyslogConstants.LOG_LOCAL2 /* 144 */:
                dwx dwxVar3 = p28Var.n;
                k98 k98Var = (k98) p28Var.o3.get();
                ofy ofyVar5 = (ofy) p28Var.c3.get();
                to6 to6Var3 = (to6) p28Var.L2.get();
                io6 io6Var4 = (io6) p28Var.M2.get();
                k98Var.getClass();
                ofyVar5.getClass();
                to6Var3.getClass();
                io6Var4.getClass();
                return new thc(io6Var4, to6Var3, k98Var, ofyVar5);
            case 145:
                c66 c66Var4 = p28Var.u;
                return ofj.x(new da8(p28Var.c.b, b2));
            case 146:
                return new x92(new xi2(p28Var.X1(), p28Var.t()), p28Var.x1(), (ofy) p28Var.c3.get());
            case 147:
                c56 c56Var5 = p28Var.q;
                Context context = p28Var.c.b;
                OkHttpClient okHttpClient2 = (OkHttpClient) p28Var.E3.get();
                Gson gson2 = (Gson) p28Var.F3.get();
                okHttpClient2.getClass();
                gson2.getClass();
                return c56.c(okHttpClient2, context, gson2);
            case 148:
                e3o e3oVar = new e3o((byte) 24);
                DeviceInformationServiceRequestInterceptor deviceInformationServiceRequestInterceptor = (DeviceInformationServiceRequestInterceptor) p28Var.x3.get();
                ConfigInformationServiceRequestInterceptor configInformationServiceRequestInterceptor = (ConfigInformationServiceRequestInterceptor) p28Var.z3.get();
                DataDomeInterceptor dataDomeInterceptor = (DataDomeInterceptor) p28Var.A3.get();
                SwitchApiEnvironmentInterceptor switchApiEnvironmentInterceptor = (SwitchApiEnvironmentInterceptor) p28Var.B3.get();
                NetworkLoggingInterceptor networkLoggingInterceptor = (NetworkLoggingInterceptor) p28Var.D3.get();
                ReceivedCookiesInterceptor receivedCookiesInterceptor = new ReceivedCookiesInterceptor(p28Var.K1());
                fg10 fg10Var = new fg10(p28Var.c.b, p28Var.K1());
                far farVarK1 = p28Var.K1();
                deviceInformationServiceRequestInterceptor.getClass();
                configInformationServiceRequestInterceptor.getClass();
                dataDomeInterceptor.getClass();
                switchApiEnvironmentInterceptor.getClass();
                networkLoggingInterceptor.getClass();
                t2o t2oVar = new t2o();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                t2oVar.d(20L, timeUnit);
                t2oVar.f(120L, timeUnit);
                t2oVar.h = true;
                t2oVar.j = vl6.l0;
                n30 n30Var = new n30(e3oVar, farVarK1);
                ArrayList arrayList = t2oVar.c;
                arrayList.add(n30Var);
                t2oVar.a(deviceInformationServiceRequestInterceptor);
                t2oVar.a(configInformationServiceRequestInterceptor);
                t2oVar.a(switchApiEnvironmentInterceptor);
                t2oVar.a(dataDomeInterceptor);
                t2oVar.a(networkLoggingInterceptor);
                arrayList.add(fg10Var);
                nn3.Companion.getClass();
                if (mn3.a() != nn3.Prod) {
                    arrayList.add(new t4g());
                    arrayList.add(receivedCookiesInterceptor);
                }
                return t2oVar.b();
            case 149:
                i7t i7tVar = p28Var.w;
                return new DeviceInformationServiceRequestInterceptor(p28Var.K1());
            case 150:
                ConnectivityManager connectivityManager = (ConnectivityManager) p28Var.W2.get();
                ofy ofyVar6 = (ofy) p28Var.c3.get();
                rmj rmjVar = (rmj) p28Var.t3.get();
                sz2 sz2Var = (sz2) p28Var.v3.get();
                rmjVar.getClass();
                sz2Var.getClass();
                ijc ijcVar = new ijc();
                ijcVar.b = rmjVar;
                ijcVar.c = sz2Var;
                return new d03(connectivityManager, ofyVar6, ijcVar);
            case 151:
                sxm sxmVar = p28Var.r;
                j6b j6bVar = (j6b) p28Var.r3.get();
                j6bVar.getClass();
                rmj rmjVar2 = (rmj) gn1.U(h.b, new k5b(j6bVar, continuation, (byte) 2));
                cn3.D(rmjVar2);
                return rmjVar2;
            case SyslogConstants.LOG_LOCAL3 /* 152 */:
                us5 us5Var = p28Var.x;
                final ozq ozqVar = (ozq) p28Var.u3.get();
                ozqVar.getClass();
                nn3.Companion.getClass();
                return mn3.a() == nn3.Prod ? new ef8() : new sz2() { // from class: ff8
                    @Override // defpackage.sz2
                    public final rz2 a(kqe kqeVar) {
                        return new wz2(ozqVar, kqeVar);
                    }
                };
            case 153:
                return new ozq((SharedPreferences) p28Var.z2.get(), (io6) p28Var.M2.get());
            case 154:
                i7t i7tVar2 = p28Var.w;
                Context context2 = p28Var.c.b;
                meu meuVar = (meu) p28Var.y3.get();
                far farVarK2 = p28Var.K1();
                meuVar.getClass();
                Resources resources = context2.getResources();
                resources.getClass();
                String str = meuVar.a;
                str.getClass();
                return new ConfigInformationServiceRequestInterceptor(resources, str, String.valueOf(Build.VERSION.SDK_INT), farVarK2);
            case 155:
                Context context3 = p28Var.c.b;
                meu meuVar2 = new meu();
                meuVar2.a = "";
                try {
                    String str2 = context3.getPackageManager().getPackageInfo(context3.getPackageName(), 128).versionName;
                    if (str2 == null) {
                        return meuVar2;
                    }
                    meuVar2.a = str2;
                    return meuVar2;
                } catch (Exception e) {
                    y.b("RuntimeLoader", "Error checking for version name", e);
                    return meuVar2;
                }
            case 156:
                i7t i7tVar3 = p28Var.w;
                Application applicationB2 = kf60.B(p28Var.c.b);
                h7t h7tVar = new h7t();
                String str3 = q7v.a;
                String str4 = q7v.a;
                nn3.Companion.getClass();
                return new DataDomeInterceptor(applicationB2, DataDomeSDK.with(applicationB2, str4, "26.11.30", new DataDomeConfiguration(new URL(mn3.a().getApiEnvironment().getWebsiteUrl()))).listener(h7tVar).backBehaviour(DataDomeSDK.BackBehaviour.GO_BACK));
            case 157:
                return new SwitchApiEnvironmentInterceptor(p28Var.K1());
            case 158:
                i7t i7tVar4 = p28Var.w;
                zdj zdjVar = (zdj) p28Var.C3.get();
                to6 to6Var4 = (to6) p28Var.L2.get();
                io6 io6Var5 = (io6) p28Var.M2.get();
                zdjVar.getClass();
                to6Var4.getClass();
                io6Var5.getClass();
                return new NetworkLoggingInterceptor(zdjVar, new t4g(new bwm((byte) 21)), to6Var4, io6Var5);
            case 159:
                c56 c56Var6 = p28Var.y;
                k98 k98Var2 = (k98) p28Var.o3.get();
                k98Var2.getClass();
                return new cej(k98Var2);
            case SyslogConstants.LOG_LOCAL4 /* 160 */:
                ug5 ug5Var = p28Var.z;
                Gson gsonCreate = new GsonBuilder().registerTypeAdapter(p720.class, new MapStatsMapByYearDeserializer()).registerTypeAdapter(blc.class, new RecommendedContentTypeAdapter()).registerTypeAdapter(blc.class, new FeedItemDataTypeAdapter()).registerTypeAdapter(pu.class, new AdditionTypeAdapter()).registerTypeAdapter(a.class, new FeedSectionTypeAdapter()).registerTypeAdapter(com.alltrails.invalid.localmunity.service.privacy.a.class, new PrivacyPreferenceLevelJsonDeserializer()).registerTypeAdapter(com.alltrails.invalid.localmunity.service.privacy.a.class, new PrivacyPreferenceLevelJsonSerializer()).registerTypeAdapter(f9n.class, new NotificationSectionJsonAdapter()).registerTypeAdapter(ErrorCollection.class, new ErrorCollectionJsonDeserializer()).addSerializationExclusionStrategy(new t8f()).addDeserializationExclusionStrategy(new t8f()).create();
                gsonCreate.getClass();
                return gsonCreate;
            case 161:
                s7x s7xVar = p28Var.A;
                return new duy();
            case 162:
                sxm sxmVar2 = p28Var.r;
                rz rzVar = (rz) p28Var.M3.get();
                nn3.Companion.getClass();
                b2 = mn3.a() == nn3.Prod ? (byte) 1 : (byte) 0;
                ozq ozqVar2 = (ozq) p28Var.u3.get();
                to6 to6Var5 = (to6) p28Var.L2.get();
                q0b q0bVar3 = tvu.a;
                cn3.D(q0bVar3);
                rzVar.getClass();
                ozqVar2.getClass();
                to6Var5.getClass();
                return b2 != 0 ? rzVar : new pg8(rzVar, ozqVar2, to6Var5, q0bVar3);
            case 163:
                to6 to6Var6 = (to6) p28Var.L2.get();
                q0b q0bVar4 = tvu.a;
                cn3.D(q0bVar4);
                return new rz(to6Var6, q0bVar4, (ConnectivityManager) p28Var.W2.get(), (d03) p28Var.w3.get(), (tfj) p28Var.D2.get(), ((Boolean) p28Var.J3.get()).booleanValue(), new mxt((hz0) p28Var.T2.get(), (ozq) p28Var.u3.get(), (TelephonyManager) p28Var.K3.get()), il9.a(p28Var.L3), (rmj) p28Var.t3.get());
            case 164:
                sxm sxmVar3 = p28Var.r;
                return Boolean.valueOf(sxm.a());
            case 165:
                c66 c66Var5 = p28Var.a;
                TelephonyManager telephonyManager = (TelephonyManager) p28Var.c.b.getSystemService("phone");
                cn3.D(telephonyManager);
                return telephonyManager;
            case 166:
                return new mdj((hz0) p28Var.T2.get());
            case 167:
                rp1 rp1Var = p28Var.c;
                rp1 rp1Var2 = p28Var.c;
                Context context4 = rp1Var.b;
                rf2 rf2Var = (rf2) p28Var.h4.get();
                hz0 hz0Var = (hz0) p28Var.T2.get();
                nj2 nj2Var = (nj2) p28Var.S3.get();
                HandleAuthTokenRefreshResultLogger.Impl impl = new HandleAuthTokenRefreshResultLogger.Impl((ofy) p28Var.c3.get());
                final z930 z930Var = new z930((hm2) p28Var.U2.get(), new un8(rp1Var2.b, HttpConstants.CR));
                LogoutContractMonolith logoutContractMonolith = new LogoutContractMonolith() { // from class: k4g
                    @Override // com.alltrails.alltrails.apiclient.LogoutContractMonolith
                    public final void logout(n6t n6tVar) {
                        n6tVar.getClass();
                        z930 z930Var2 = z930Var;
                        hm2 hm2Var5 = (hm2) z930Var2.c;
                        hm2Var5.getClass();
                        ln1.C0(new de5(new fm2(hm2Var5, (byte) 0), (byte) 2).k(hm2Var5.d), "Error force logging user out", new xfi(z930Var2, n6tVar, (byte) 8), 2);
                    }
                };
                Context context5 = rp1Var2.b;
                hm2 hm2Var5 = (hm2) p28Var.U2.get();
                hm2Var5.getClass();
                return new HandleAuthTokenRefreshResultStrategyImpl(context4, rf2Var, hz0Var, nj2Var, impl, logoutContractMonolith, new cvp(context5, hm2Var5, il9.a(p28Var.l4), (to6) p28Var.L2.get(), (io6) p28Var.M2.get()), (q9w) p28Var.m4.get());
            case SyslogConstants.LOG_LOCAL5 /* 168 */:
                gjk gjkVar = p28Var.C;
                return p28Var.j();
            case 169:
                gjk gjkVar2 = p28Var.C;
                return new wq30(p28Var.c.b, null, wq30.b, oh1.a0, j1f.c);
            case 170:
                c66 c66Var6 = p28Var.p;
                return (hpv) rr4.e((yct) p28Var.P3.get(), hpv.class);
            case 171:
                return new nj2((pj2) p28Var.R3.get(), (ofy) p28Var.c3.get());
            case 172:
                return new pj2((ozq) p28Var.u3.get());
            case 173:
                dwx dwxVar4 = p28Var.n;
                ba20 ba20Var = (ba20) p28Var.U3.get();
                hm2 hm2Var6 = (hm2) p28Var.U2.get();
                ba20Var.getClass();
                hm2Var6.getClass();
                return new ha30(ba20Var, hm2Var6);
            case 174:
                dwx dwxVar5 = p28Var.n;
                v78 v78Var3 = (v78) p28Var.h3.get();
                IAllTrailsService iAllTrailsService3 = (IAllTrailsService) p28Var.T3.get();
                hm2 hm2Var7 = (hm2) p28Var.U2.get();
                g0r g0rVar = (g0r) p28Var.A2.get();
                Gson gson3 = (Gson) p28Var.M0.get();
                yct yctVar = (yct) p28Var.P3.get();
                hz0 hz0Var2 = (hz0) p28Var.T2.get();
                vlf vlfVar = new vlf(b);
                vax vaxVar = new vax((ofy) p28Var.c3.get(), p28Var.W1());
                q0b q0bVar5 = tvu.a;
                cn3.D(q0bVar5);
                gif gifVar = tvu.e;
                cn3.D(gifVar);
                io6 io6Var6 = (io6) p28Var.M2.get();
                un8 un8VarA0 = p28Var.A0();
                s0o s0oVar2 = (s0o) p28Var.N3.get();
                v78Var3.getClass();
                iAllTrailsService3.getClass();
                hm2Var7.getClass();
                g0rVar.getClass();
                gson3.getClass();
                yctVar.getClass();
                hz0Var2.getClass();
                io6Var6.getClass();
                s0oVar2.getClass();
                return new ba20(v78Var3, iAllTrailsService3, hm2Var7, g0rVar, gson3, yctVar, hz0Var2, vlfVar, vaxVar, q0bVar5, gifVar, io6Var6, un8VarA0, s0oVar2);
            case 175:
                qyx qyxVar4 = p28Var.o;
                return p28Var.o2();
            case SyslogConstants.LOG_LOCAL6 /* 176 */:
                qyx qyxVar5 = p28Var.o;
                d8k d8kVar = (d8k) p28Var.a4.get();
                v78 v78Var4 = (v78) p28Var.h3.get();
                hyx hyxVar2 = (hyx) p28Var.b4.get();
                gzx gzxVar2 = (gzx) p28Var.c4.get();
                ofy ofyVar7 = (ofy) p28Var.c3.get();
                fzx fzxVar3 = (fzx) p28Var.d4.get();
                d8kVar.getClass();
                v78Var4.getClass();
                hyxVar2.getClass();
                gzxVar2.getClass();
                ofyVar7.getClass();
                fzxVar3.getClass();
                return new j8k(d8kVar, hyxVar2, v78Var4, gzxVar2, ofyVar7, fzxVar3);
            case 177:
                qyx qyxVar6 = p28Var.o;
                return new d8k((t8k) p28Var.Z3.get());
            case 178:
                dwx dwxVar6 = p28Var.n;
                v78 v78Var5 = (v78) p28Var.h3.get();
                IAllTrailsService iAllTrailsService4 = (IAllTrailsService) p28Var.T3.get();
                wxc wxcVar = (wxc) p28Var.X3.get();
                s5k s5kVar = (s5k) p28Var.Y3.get();
                ((j4d) p28Var.N2.get()).getClass();
                za30 za30Var = new za30(new vo5(new gjk((byte) 28)));
                zdk zdkVar = new zdk(p28Var.c.b, p28Var.O1(), p28Var.N1(), (ofy) p28Var.c3.get());
                v78Var5.getClass();
                iAllTrailsService4.getClass();
                wxcVar.getClass();
                s5kVar.getClass();
                return new t8k(v78Var5, iAllTrailsService4, wxcVar, s5kVar, za30Var, zdkVar);
            case 179:
                ug5 ug5Var2 = p28Var.D;
                return new wxc(p28Var.c.b);
            case 180:
                dwx dwxVar7 = p28Var.n;
                return new s5k();
            case 181:
                qyx qyxVar7 = p28Var.o;
                return new iyx((IAllTrailsService) p28Var.T3.get());
            case 182:
                qyx qyxVar8 = p28Var.o;
                return new gzx((yct) p28Var.P3.get());
            case 183:
                qyx qyxVar9 = p28Var.o;
                return new fzx((g4y) p28Var.I3.get());
            case SyslogConstants.LOG_LOCAL7 /* 184 */:
                jy9 jy9Var5 = p28Var.b;
                en2 en2Var = (en2) p28Var.k4.get();
                en2Var.getClass();
                return en2Var;
            case 185:
                dwx dwxVar8 = p28Var.n;
                IAllTrailsAuthenticationService iAllTrailsAuthenticationService = (IAllTrailsAuthenticationService) p28Var.i4.get();
                hm2 hm2Var8 = (hm2) p28Var.U2.get();
                ba20 ba20Var2 = (ba20) p28Var.U3.get();
                z420 z420Var = (z420) p28Var.j4.get();
                nj2 nj2Var2 = (nj2) p28Var.S3.get();
                Gson gson4 = (Gson) p28Var.F3.get();
                io6 io6Var7 = (io6) p28Var.M2.get();
                iAllTrailsAuthenticationService.getClass();
                hm2Var8.getClass();
                ba20Var2.getClass();
                z420Var.getClass();
                nj2Var2.getClass();
                gson4.getClass();
                io6Var7.getClass();
                return new en2(iAllTrailsAuthenticationService, hm2Var8, ba20Var2, z420Var, nj2Var2, gson4, io6Var7);
            case 186:
                c66 c66Var7 = p28Var.p;
                return (IAllTrailsAuthenticationService) rr4.e((yct) p28Var.P3.get(), IAllTrailsAuthenticationService.class);
            case 187:
                dwx dwxVar9 = p28Var.n;
                hm2 hm2Var9 = (hm2) p28Var.U2.get();
                s9 s9Var2 = (s9) p28Var.V2.get();
                ba20 ba20Var3 = (ba20) p28Var.U3.get();
                yct yctVar2 = (yct) p28Var.P3.get();
                IAllTrailsService iAllTrailsService5 = (IAllTrailsService) p28Var.T3.get();
                Gson gson5 = (Gson) p28Var.F3.get();
                v78 v78Var6 = (v78) p28Var.h3.get();
                wxc wxcVar2 = (wxc) p28Var.X3.get();
                g0r g0rVar2 = (g0r) p28Var.A2.get();
                wvh wvhVarA2 = il9.a(p28Var.W3);
                io6 io6Var8 = (io6) p28Var.M2.get();
                hm2Var9.getClass();
                ba20Var3.getClass();
                yctVar2.getClass();
                iAllTrailsService5.getClass();
                gson5.getClass();
                v78Var6.getClass();
                wxcVar2.getClass();
                g0rVar2.getClass();
                wvhVarA2.getClass();
                io6Var8.getClass();
                return new z420(hm2Var9, s9Var2, ba20Var3, yctVar2, iAllTrailsService5, gson5, v78Var6, wxcVar2, g0rVar2, wvhVarA2, io6Var8);
            case 188:
                fv5 fv5Var = p28Var.E;
                return AuthActivity.i;
            case 189:
                return new qf8((xf8) p28Var.q4.get(), (ofy) p28Var.c3.get());
            case 190:
                p28Var.getClass();
                return new xf8(new cg8((ozq) p28Var.u3.get(), (u8h) p28Var.p4.get()));
            case 191:
                cv5 cv5Var = p28Var.F;
                return al6.L(u8h.d, new cpg((byte) 9));
            case 192:
                return new vk2((h2r) p28Var.s4.get(), (to6) p28Var.L2.get(), (j6b) p28Var.r3.get(), (ofy) p28Var.c3.get());
            case 193:
                return new h2r((k98) p28Var.o3.get(), (ozq) p28Var.u3.get(), (g4y) p28Var.I3.get(), (ofy) p28Var.c3.get());
            case 194:
                return new ene((s0o) p28Var.N3.get(), new mxt((hz0) p28Var.T2.get(), (ozq) p28Var.u3.get(), (TelephonyManager) p28Var.K3.get()), (to6) p28Var.L2.get());
            case 195:
                return new NetworkUsageEventListener((ofy) p28Var.c3.get(), (to6) p28Var.L2.get(), (io6) p28Var.M2.get());
            case 196:
                ofy ofyVar8 = (ofy) p28Var.c3.get();
                spv spvVar = (spv) p28Var.x4.get();
                yza yzaVar = (yza) p28Var.y4.get();
                wpq wpqVar = (wpq) p28Var.Q4.get();
                c0u c0uVarU1 = p28Var.U1();
                io6 io6Var9 = (io6) p28Var.M2.get();
                n030 n030VarL = p28Var.L();
                f2w f2wVarX2 = p28Var.x2();
                s0o s0oVar3 = (s0o) p28Var.N3.get();
                spvVar.getClass();
                yzaVar.getClass();
                wpqVar.getClass();
                io6Var9.getClass();
                s0oVar3.getClass();
                m45 m45Var = new m45();
                m45Var.b = spvVar;
                m45Var.c = yzaVar;
                m45Var.d = wpqVar;
                m45Var.e = c0uVarU1;
                m45Var.f = io6Var9;
                m45Var.g = n030VarL;
                m45Var.h = f2wVarX2;
                m45Var.i = s0oVar3;
                return new ti00(ofyVar8, m45Var, new k3l((dc8) p28Var.D4.get(), (spv) p28Var.x4.get(), (yza) p28Var.y4.get(), p28Var.L(), p28Var.x2(), (io6) p28Var.M2.get()), new gw7((ofy) p28Var.c3.get(), (dc8) p28Var.D4.get(), new zt9((yza) p28Var.y4.get(), (spv) p28Var.x4.get(), p28Var.L(), p28Var.x2(), p28Var.o1())));
            case 197:
                c66 c66Var8 = p28Var.p;
                return (spv) rr4.e((yct) p28Var.P3.get(), spv.class);
            case 198:
                sxm sxmVar4 = p28Var.r;
                s0o s0oVar4 = (s0o) p28Var.N3.get();
                io6 io6Var10 = (io6) p28Var.M2.get();
                s0oVar4.getClass();
                io6Var10.getClass();
                return new yza(new de1(s0oVar4, (byte) 14), io6Var10);
            case 199:
                return new hmq((vfa) p28Var.z4.get(), (oea) p28Var.A4.get(), (ufa) p28Var.B4.get(), (yza) p28Var.y4.get(), (dc8) p28Var.D4.get(), (ygt) p28Var.E4.get(), (jft) p28Var.F4.get(), (sht) p28Var.G4.get(), (s0o) p28Var.N3.get(), new dl((dc8) p28Var.H4.get(), (dc8) p28Var.I4.get(), (dc8) p28Var.J4.get(), (dc8) p28Var.K4.get(), (dc8) p28Var.L4.get(), (dc8) p28Var.M4.get(), (dc8) p28Var.N4.get(), (xgt) p28Var.O4.get(), (xzs) p28Var.P4.get()), (io6) p28Var.M2.get());
            default:
                r82.g(s);
                return null;
        }
    }

    public final Object b() {
        ofy ofyVar;
        boolean z;
        DatabaseDownloadStatus databaseDownloadStatus;
        p28 p28Var = this.a;
        short s = this.b;
        byte b = 0;
        Continuation continuation = null;
        byte b2 = 2;
        byte b3 = 1;
        switch (s) {
            case 200:
                return hki.m(p28Var.G, (yct) p28Var.P3.get());
            case 201:
                return hki.k(p28Var.G, (yct) p28Var.P3.get());
            case 202:
                return hki.l(p28Var.G, (yct) p28Var.P3.get());
            case 203:
                return e00.o(p28Var.m, (DatabaseContent) p28Var.C4.get());
            case 204:
                return t58.c((ofy) p28Var.c3.get(), e00.m(p28Var.c));
            case 205:
                return t58.p(p28Var.m, (UserDatabase) p28Var.d3.get());
            case 206:
                return new jft();
            case 207:
                return new sht();
            case 208:
                return hki.w(p28Var.H, (DatabaseContent) p28Var.C4.get());
            case 209:
                return hki.x(p28Var.H, (DatabaseContent) p28Var.C4.get());
            case 210:
                return hki.y(p28Var.H, (DatabaseContent) p28Var.C4.get());
            case 211:
                return hki.z(p28Var.H, (DatabaseContent) p28Var.C4.get());
            case 212:
                return hki.A(p28Var.H, (DatabaseContent) p28Var.C4.get());
            case 213:
                return hki.C(p28Var.H, (DatabaseContent) p28Var.C4.get());
            case 214:
                hw5 hw5Var = p28Var.H;
                return sh5.b((DatabaseContent) p28Var.C4.get());
            case 215:
                return t58.o(p28Var.m, (UserDatabase) p28Var.d3.get());
            case 216:
                return new xzs();
            case 217:
                hw5 hw5Var2 = p28Var.I;
                return (cma) rr4.e((yct) p28Var.R4.get(), cma.class);
            case 218:
                return hki.s(p28Var.q, e00.m(p28Var.c), (OkHttpClient) p28Var.w4.get(), (u8h) p28Var.p4.get());
            case 219:
                pv5 pv5Var = p28Var.J;
                return sh5.b((DatabaseContent) p28Var.C4.get());
            case 220:
                fv5 fv5Var = p28Var.m;
                return sh5.b((DatabaseContent) p28Var.C4.get());
            case 221:
                fv5 fv5Var2 = p28Var.m;
                return sh5.b((DatabaseContent) p28Var.C4.get());
            case 222:
                fv5 fv5Var3 = p28Var.m;
                return sh5.b((DatabaseContent) p28Var.C4.get());
            case 223:
                ya30 ya30Var = (ya30) p28Var.Z4.get();
                mu6 mu6Var = (mu6) p28Var.e5.get();
                j1k j1kVar = (j1k) p28Var.f5.get();
                j1kVar.getClass();
                ya30 ya30Var2 = (ya30) p28Var.Z4.get();
                q0b q0bVar = tvu.a;
                cn3.D(q0bVar);
                return new v1k(ya30Var, mu6Var, new z930(new c9j(j1kVar, ya30Var2, q0bVar), (co9) p28Var.j5.get()), p28Var.j2(), p28Var.l1(), p28Var.I(), (ucj) p28Var.p5.get(), p28Var.R1(), new lqh((ozq) p28Var.u3.get(), (ofy) p28Var.c3.get()), p28Var.G(), gzs.i(p28Var.B), (io6) p28Var.M2.get(), (tfj) p28Var.D2.get());
            case 224:
                return kz0.l(p28Var.K, (cgn) p28Var.Y4.get());
            case 225:
                ug5 ug5Var = p28Var.D;
                g0r g0rVar = (g0r) p28Var.A2.get();
                wfn wfnVar = (wfn) p28Var.X4.get();
                wxc wxcVar = (wxc) p28Var.X3.get();
                g0rVar.getClass();
                wfnVar.getClass();
                wxcVar.getClass();
                return new cgn(g0rVar, wfnVar, wxcVar);
            case 226:
                ug5 ug5Var2 = p28Var.D;
                Context contextM = e00.m(p28Var.c);
                ofy ofyVar2 = (ofy) p28Var.c3.get();
                ofyVar2.getClass();
                return new wfn(ofyVar2, contextM);
            case 227:
                return new mu6((ya30) p28Var.Z4.get(), new mq50((vsy) p28Var.c5.get(), (hm2) p28Var.k3.get(), (ya30) p28Var.Z4.get()), new kx50((t43) p28Var.d5.get()));
            case 228:
                c66 c66Var = p28Var.a;
                vsy vsyVar = (vsy) p28Var.b5.get();
                cn3.D(vsyVar);
                return vsyVar;
            case 229:
                return new vsy((Resources) p28Var.J2.get(), (gb9) p28Var.a5.get(), il9.a(p28Var.A2));
            case 230:
                c66 c66Var2 = p28Var.a;
                return new gb9(p28Var.c.b);
            case 231:
                c56 c56Var = p28Var.s;
                j6b j6bVar = (j6b) p28Var.r3.get();
                to6 to6Var = (to6) p28Var.L2.get();
                io6 io6Var = (io6) p28Var.M2.get();
                j6bVar.getClass();
                to6Var.getClass();
                io6Var.getClass();
                x43 x43Var = (x43) gn1.U(h.b, new k5b(j6bVar, continuation, b3));
                ln1.f0(to6Var, io6Var, null, new k5b(j6bVar, continuation, b), 2);
                nn3.Companion.getClass();
                t43 t43Var = mn3.a() == nn3.QA ? x43Var.a : x43Var.b;
                cn3.D(t43Var);
                return t43Var;
            case 232:
                ug5 ug5Var3 = p28Var.D;
                return new j1k();
            case 233:
                ir5 ir5Var = p28Var.L;
                scn scnVar = (scn) p28Var.k5.get();
                scnVar.getClass();
                return new co9(scnVar);
            case 234:
                return new scn(new ou6(p28Var.c.b), new m930(p28Var.c.b, new un8((u8h) p28Var.p4.get()), new aue((Resources) p28Var.J2.get(), (byte) 1), (b9n) p28Var.h5.get()), (bdj) p28Var.i5.get(), p28Var.h1(), (b9n) p28Var.h5.get(), il9.a(p28Var.j5), p28Var.c.b);
            case 235:
                c56 c56Var2 = p28Var.M;
                Context context = p28Var.c.b;
                NotificationManagerCompat notificationManagerCompat = (NotificationManagerCompat) p28Var.g5.get();
                to6 to6Var2 = (to6) p28Var.L2.get();
                io6 io6Var2 = (io6) p28Var.l3.get();
                notificationManagerCompat.getClass();
                to6Var2.getClass();
                io6Var2.getClass();
                return new ym9(notificationManagerCompat, context, to6Var2, io6Var2);
            case 236:
                pv5 pv5Var2 = p28Var.N;
                NotificationManagerCompat notificationManagerCompatFrom = NotificationManagerCompat.from(p28Var.c.b);
                notificationManagerCompatFrom.getClass();
                return notificationManagerCompatFrom;
            case 237:
                return new bdj((hm2) p28Var.k3.get(), (hz0) p28Var.T2.get(), new ug5(), p28Var.q0(), (to6) p28Var.L2.get(), (g4y) p28Var.I3.get(), new ho4());
            case 238:
                sxm sxmVar = p28Var.r;
                Context context2 = p28Var.c.b;
                NetworkUsageEventListener networkUsageEventListener = (NetworkUsageEventListener) p28Var.v4.get();
                networkUsageEventListener.getClass();
                t2o t2oVar = new t2o();
                File cacheDir = context2.getCacheDir();
                cacheDir.getClass();
                t2oVar.k = new ys3(104857600L, cacheDir);
                t2oVar.c.add(new t4g());
                nn3.Companion.getClass();
                if (mn3.a() != nn3.Prod) {
                    networkUsageEventListener.setClientName(HttpClientName.MapboxVectorStylesService);
                    t2oVar.e = new o6s(networkUsageEventListener, (byte) 17);
                }
                OkHttpClient okHttpClientB = t2oVar.b();
                m930 m930Var = new m930((byte) 10);
                m930Var.d("https://api.mapbox.com/styles/v1/");
                m930Var.a(new ke5(b3));
                ((ArrayList) m930Var.d).add(new po3(b2));
                m930Var.b = okHttpClientB;
                Object objB = m930Var.e().b(a7g.class);
                objB.getClass();
                return (a7g) objB;
            case 239:
                c66 c66Var3 = p28Var.B;
                gif gifVar = tvu.e;
                cn3.D(gifVar);
                Context context3 = p28Var.c.b;
                to6 to6Var3 = (to6) p28Var.L2.get();
                io6 io6Var3 = (io6) p28Var.M2.get();
                y6x y6xVar = (y6x) p28Var.m5.get();
                scn scnVar2 = (scn) p28Var.k5.get();
                ofy ofyVar3 = (ofy) p28Var.c3.get();
                aty atyVar = (aty) p28Var.n5.get();
                nn3.Companion.getClass();
                if (mn3.a() == nn3.Prod) {
                    z = true;
                    ofyVar = ofyVar3;
                } else {
                    ofyVar = ofyVar3;
                    z = false;
                }
                return new rgk(gifVar, context3, to6Var3, io6Var3, y6xVar, scnVar2, ofyVar, atyVar, z);
            case 240:
                ug5 ug5Var4 = p28Var.K;
                return y6x.a;
            case 241:
                return new aty((g4y) p28Var.I3.get());
            case 242:
                return new ucj((hz0) p28Var.T2.get(), (g4y) p28Var.I3.get());
            case 243:
                return new nlw((bdj) p28Var.i5.get(), il9.a(p28Var.H5), il9.a(p28Var.j5), (tfj) p28Var.D2.get(), (to6) p28Var.L2.get(), (io6) p28Var.M2.get());
            case 244:
                return new cmw(p28Var.D(), (io6) p28Var.M2.get(), (tfj) p28Var.D2.get(), (ti00) p28Var.r5.get(), (hv8) p28Var.F5.get(), new xoe(p28Var.m1(), (ya30) p28Var.Z4.get(), (io6) p28Var.M2.get()), new qxe(p28Var.m1()), p28Var.h2(), (m0k) p28Var.Z4.get(), (hz0) p28Var.T2.get());
            case 245:
                Context context4 = p28Var.c.b;
                pw5 pw5Var = DatabaseDownloadStatus.l;
                DatabaseDownloadStatus databaseDownloadStatus2 = DatabaseDownloadStatus.m;
                if (databaseDownloadStatus2 != null) {
                    return databaseDownloadStatus2;
                }
                synchronized (pw5Var) {
                    databaseDownloadStatus = DatabaseDownloadStatus.m;
                    if (databaseDownloadStatus == null) {
                        Context applicationContext = context4.getApplicationContext();
                        applicationContext.getClass();
                        databaseDownloadStatus = (DatabaseDownloadStatus) bb20.B(applicationContext, DatabaseDownloadStatus.class, "database_download_progress.db").b();
                        DatabaseDownloadStatus.m = databaseDownloadStatus;
                    }
                    break;
                }
                return databaseDownloadStatus;
            case 246:
                return new hv8((v1k) p28Var.s5.get(), (ya30) p28Var.Z4.get(), (sfk) p28Var.E5.get(), (io6) p28Var.M2.get());
            case 247:
                dwx dwxVar = p28Var.n;
                b5i b5iVar = (b5i) p28Var.h3.get();
                IAllTrailsService iAllTrailsService = (IAllTrailsService) p28Var.T3.get();
                IAllTrailsMapCreationService iAllTrailsMapCreationService = (IAllTrailsMapCreationService) p28Var.v5.get();
                fkk fkkVar = (fkk) p28Var.y5.get();
                ti00 ti00Var = (ti00) p28Var.r5.get();
                meu meuVar = (meu) p28Var.y3.get();
                s5k s5kVar = (s5k) p28Var.Y3.get();
                qlf qlfVar = (qlf) p28Var.z5.get();
                pui puiVarE1 = p28Var.e1();
                to6 to6Var4 = (to6) p28Var.L2.get();
                io6 io6Var4 = (io6) p28Var.M2.get();
                p8b p8bVar = new p8b((hz0) p28Var.T2.get(), (byte) 2);
                tfj tfjVar = (tfj) p28Var.D2.get();
                yuf yufVar = new yuf((le10) p28Var.h3.get());
                mpd mpdVar = new mpd((tv8) p28Var.h3.get());
                wng wngVar = (wng) p28Var.j3.get();
                qf4 qf4VarO1 = p28Var.o1();
                lc10 lc10Var = (lc10) p28Var.C5.get();
                p2h p2hVar = (p2h) p28Var.D5.get();
                b5iVar.getClass();
                iAllTrailsService.getClass();
                iAllTrailsMapCreationService.getClass();
                fkkVar.getClass();
                ti00Var.getClass();
                meuVar.getClass();
                s5kVar.getClass();
                qlfVar.getClass();
                to6Var4.getClass();
                io6Var4.getClass();
                lc10Var.getClass();
                p2hVar.getClass();
                return new sfk(b5iVar, wngVar, iAllTrailsService, iAllTrailsMapCreationService, fkkVar, ti00Var, meuVar, s5kVar, qlfVar, puiVarE1, to6Var4, io6Var4, p8bVar, tfjVar, yufVar, mpdVar, qf4VarO1, lc10Var, p2hVar);
            case 248:
                c66 c66Var4 = p28Var.p;
                return (IAllTrailsMapCreationService) rr4.e((yct) p28Var.u5.get(), IAllTrailsMapCreationService.class);
            case 249:
                c56 c56Var3 = p28Var.q;
                Context context5 = p28Var.c.b;
                OkHttpClient okHttpClient = (OkHttpClient) p28Var.w4.get();
                Gson gson = (Gson) p28Var.t5.get();
                okHttpClient.getClass();
                gson.getClass();
                return c56.c(okHttpClient, context5, gson);
            case 250:
                ug5 ug5Var5 = p28Var.z;
                Gson gsonCreate = ug5.m().create();
                gsonCreate.getClass();
                return gsonCreate;
            case 251:
                c66 c66Var5 = p28Var.p;
                return (fkk) rr4.e((yct) p28Var.x5.get(), fkk.class);
            case 252:
                c56 c56Var4 = p28Var.q;
                Context context6 = p28Var.c.b;
                OkHttpClient okHttpClient2 = (OkHttpClient) p28Var.w4.get();
                Gson gson2 = (Gson) p28Var.w5.get();
                okHttpClient2.getClass();
                gson2.getClass();
                return c56.c(okHttpClient2, context6, gson2);
            case 253:
                ug5 ug5Var6 = p28Var.z;
                Gson gsonCreate2 = ug5.m().registerTypeHierarchyAdapter(Collection.class, new CollectionSerializer()).create();
                gsonCreate2.getClass();
                return gsonCreate2;
            case 254:
                return new qlf((tfj) p28Var.D2.get(), p28Var.c.b);
            case 255:
                return new pui((k98) p28Var.o3.get(), (ofy) p28Var.c3.get());
            case 256:
                return new lc10((rd8) p28Var.B5.get(), (ofy) p28Var.c3.get(), (io6) p28Var.M2.get());
            case 257:
                DatabaseUserContent databaseUserContent = (DatabaseUserContent) p28Var.e3.get();
                databaseUserContent.getClass();
                rd8 rd8VarZ = databaseUserContent.z();
                cn3.D(rd8VarZ);
                return rd8VarZ;
            case 258:
                return new p2h(p28Var.o1(), (dc8) p28Var.D4.get(), (dc8) p28Var.W4.get(), (io6) p28Var.M2.get());
            case 259:
                ug5 ug5Var7 = p28Var.D;
                cgn cgnVar = (cgn) p28Var.Y4.get();
                cgnVar.getClass();
                return new bgn(cgnVar, y9a.b);
            case 260:
                return new m7j((xgt) p28Var.O4.get(), (iht) p28Var.M5.get(), (qht) p28Var.N5.get(), (ynt) p28Var.O5.get(), (vnt) p28Var.P5.get(), (nht) p28Var.Q5.get(), (rnt) p28Var.R5.get(), (eot) p28Var.S5.get(), (ygt) p28Var.E4.get(), (zgt) p28Var.T5.get(), (wgt) p28Var.U5.get(), (gqt) p28Var.V5.get(), (gqt) p28Var.W5.get(), (ab5) p28Var.X5.get(), (UserDatabase) p28Var.d3.get());
            case 261:
                c66 c66Var6 = p28Var.P;
                iht ihtVar = (iht) p28Var.L5.get();
                ihtVar.getClass();
                return ihtVar;
            case 262:
                return new iht((trt) p28Var.K5.get());
            case 263:
                c66 c66Var7 = p28Var.P;
                v78 v78Var = (v78) p28Var.h3.get();
                v78Var.getClass();
                return v78Var;
            case 264:
                return new qht();
            case 265:
                fv5 fv5Var4 = p28Var.m;
                UserDatabase userDatabase = (UserDatabase) p28Var.d3.get();
                userDatabase.getClass();
                ynt yntVarI = userDatabase.I();
                cn3.D(yntVarI);
                return yntVarI;
            case 266:
                fv5 fv5Var5 = p28Var.m;
                UserDatabase userDatabase2 = (UserDatabase) p28Var.d3.get();
                userDatabase2.getClass();
                vnt vntVarH = userDatabase2.H();
                cn3.D(vntVarH);
                return vntVarH;
            case 267:
                fv5 fv5Var6 = p28Var.m;
                UserDatabase userDatabase3 = (UserDatabase) p28Var.d3.get();
                userDatabase3.getClass();
                nht nhtVarF = userDatabase3.F();
                cn3.D(nhtVarF);
                return nhtVarF;
            case 268:
                fv5 fv5Var7 = p28Var.m;
                UserDatabase userDatabase4 = (UserDatabase) p28Var.d3.get();
                userDatabase4.getClass();
                rnt rntVarG = userDatabase4.G();
                cn3.D(rntVarG);
                return rntVarG;
            case 269:
                fv5 fv5Var8 = p28Var.m;
                UserDatabase userDatabase5 = (UserDatabase) p28Var.d3.get();
                userDatabase5.getClass();
                eot eotVarJ = userDatabase5.J();
                cn3.D(eotVarJ);
                return eotVarJ;
            case 270:
                fv5 fv5Var9 = p28Var.m;
                UserDatabase userDatabase6 = (UserDatabase) p28Var.d3.get();
                userDatabase6.getClass();
                dht dhtVarE = userDatabase6.E();
                cn3.D(dhtVarE);
                return dhtVarE;
            case 271:
                fv5 fv5Var10 = p28Var.m;
                UserDatabase userDatabase7 = (UserDatabase) p28Var.d3.get();
                userDatabase7.getClass();
                dht dhtVarE2 = userDatabase7.E();
                cn3.D(dhtVarE2);
                return dhtVarE2;
            case 272:
                fv5 fv5Var11 = p28Var.m;
                UserDatabase userDatabase8 = (UserDatabase) p28Var.d3.get();
                userDatabase8.getClass();
                gqt gqtVarK = userDatabase8.K();
                cn3.D(gqtVarK);
                return gqtVarK;
            case 273:
                fv5 fv5Var12 = p28Var.m;
                UserDatabase userDatabase9 = (UserDatabase) p28Var.d3.get();
                userDatabase9.getClass();
                gqt gqtVarK2 = userDatabase9.K();
                cn3.D(gqtVarK2);
                return gqtVarK2;
            case 274:
                fv5 fv5Var13 = p28Var.m;
                UserDatabase userDatabase10 = (UserDatabase) p28Var.d3.get();
                userDatabase10.getClass();
                ab5 ab5VarB = userDatabase10.B();
                cn3.D(ab5VarB);
                return ab5VarB;
            case 275:
                c66 c66Var8 = p28Var.p;
                return (ServiceUsersV4) rr4.e((yct) p28Var.R4.get(), ServiceUsersV4.class);
            case 276:
                dwx dwxVar2 = p28Var.n;
                v78 v78Var2 = (v78) p28Var.h3.get();
                ba20 ba20Var = (ba20) p28Var.U3.get();
                sfk sfkVar = (sfk) p28Var.E5.get();
                jpi jpiVar = (jpi) p28Var.a6.get();
                z420 z420Var = (z420) p28Var.j4.get();
                to6 to6Var5 = (to6) p28Var.L2.get();
                io6 io6Var5 = (io6) p28Var.M2.get();
                s0o s0oVar = (s0o) p28Var.N3.get();
                s5k s5kVar2 = (s5k) p28Var.Y3.get();
                io6 io6Var6 = (io6) p28Var.l3.get();
                v78Var2.getClass();
                ba20Var.getClass();
                sfkVar.getClass();
                jpiVar.getClass();
                z420Var.getClass();
                to6Var5.getClass();
                io6Var5.getClass();
                s0oVar.getClass();
                s5kVar2.getClass();
                io6Var6.getClass();
                mt10 mt10VarR = v78Var2.d.R();
                mt10VarR.getClass();
                return new k8r(mt10VarR, ba20Var, sfkVar, jpiVar, z420Var, to6Var5, io6Var5, s0oVar, s5kVar2, io6Var6);
            case 277:
                qyx qyxVar = p28Var.o;
                return new dck((sfk) p28Var.E5.get());
            case 278:
                qyx qyxVar2 = p28Var.o;
                return new xyx((g0r) p28Var.A2.get());
            case 279:
                qyx qyxVar3 = p28Var.o;
                nqh nqhVar = (nqh) p28Var.h3.get();
                nqhVar.getClass();
                return new oqh(nqhVar);
            case 280:
                qyx qyxVar4 = p28Var.o;
                hm2 hm2Var = (hm2) p28Var.k3.get();
                iqt iqtVar = (iqt) p28Var.o6.get();
                v78 v78Var3 = (v78) p28Var.h3.get();
                hyx hyxVar = (hyx) p28Var.b4.get();
                gzx gzxVar = (gzx) p28Var.c4.get();
                ofy ofyVar4 = (ofy) p28Var.c3.get();
                fzx fzxVar = (fzx) p28Var.d4.get();
                iqtVar.getClass();
                v78Var3.getClass();
                hyxVar.getClass();
                gzxVar.getClass();
                ofyVar4.getClass();
                fzxVar.getClass();
                return new kqt(hm2Var, iqtVar, hyxVar, v78Var3, gzxVar, ofyVar4, fzxVar);
            case 281:
                qyx qyxVar5 = p28Var.o;
                return new iqt((ast) p28Var.n6.get());
            case 282:
                dwx dwxVar3 = p28Var.n;
                v78 v78Var4 = (v78) p28Var.h3.get();
                IAllTrailsService iAllTrailsService2 = (IAllTrailsService) p28Var.T3.get();
                hm2 hm2Var2 = (hm2) p28Var.U2.get();
                io6 io6Var7 = (io6) p28Var.M2.get();
                ynt yntVar = (ynt) p28Var.O5.get();
                vnt vntVar = (vnt) p28Var.P5.get();
                nht nhtVar = (nht) p28Var.Q5.get();
                b7j b7jVar = (b7j) p28Var.l6.get();
                m7j m7jVar = (m7j) p28Var.Y5.get();
                u5i u5iVar = (u5i) p28Var.m6.get();
                v78Var4.getClass();
                iAllTrailsService2.getClass();
                hm2Var2.getClass();
                io6Var7.getClass();
                yntVar.getClass();
                vntVar.getClass();
                nhtVar.getClass();
                b7jVar.getClass();
                m7jVar.getClass();
                u5iVar.getClass();
                return new ast(v78Var4, iAllTrailsService2, hm2Var2, io6Var7, yntVar, vntVar, nhtVar, b7jVar, m7jVar, u5iVar);
            case 283:
                return new b7j((ygt) p28Var.E4.get(), (ab5) p28Var.X5.get(), (iht) p28Var.M5.get(), (sht) p28Var.G4.get(), (i710) p28Var.k6.get(), (gqt) p28Var.V5.get());
            case 284:
                dwx dwxVar4 = p28Var.Q;
                to6 to6Var6 = (to6) p28Var.L2.get();
                m930 m930VarN = p28Var.n();
                yza yzaVar = (yza) p28Var.y4.get();
                hm2 hm2Var3 = (hm2) p28Var.k3.get();
                p56 p56Var = (p56) p28Var.h6.get();
                cdo cdoVar = (cdo) p28Var.j6.get();
                yzaVar.getClass();
                hm2Var3.getClass();
                p56Var.getClass();
                cdoVar.getClass();
                q3y q3yVar = new q3y();
                q3yVar.b = yzaVar;
                q3yVar.c = hm2Var3;
                q3yVar.d = p56Var;
                q3yVar.e = cdoVar;
                io6 io6Var8 = (io6) p28Var.M2.get();
                s0o s0oVar2 = (s0o) p28Var.N3.get();
                hm2 hm2Var4 = (hm2) p28Var.k3.get();
                k930 k930Var = new k930((io6) p28Var.M2.get(), (p56) p28Var.h6.get());
                io6Var8.getClass();
                s0oVar2.getClass();
                hm2Var4.getClass();
                opv opvVar = new opv();
                opvVar.b = io6Var8;
                opvVar.c = s0oVar2;
                opvVar.d = hm2Var4;
                opvVar.e = k930Var;
                ofy ofyVar5 = (ofy) p28Var.c3.get();
                UserDatabase userDatabase11 = (UserDatabase) p28Var.d3.get();
                io6 io6Var9 = (io6) p28Var.M2.get();
                ofy ofyVar6 = (ofy) p28Var.c3.get();
                userDatabase11.getClass();
                io6Var9.getClass();
                ofyVar6.getClass();
                rt60 rt60Var = new rt60();
                rt60Var.b = userDatabase11;
                rt60Var.c = io6Var9;
                rt60Var.d = ofyVar6;
                io6 io6Var10 = (io6) p28Var.M2.get();
                s9 s9Var = (s9) p28Var.V2.get();
                to6Var6.getClass();
                ofyVar5.getClass();
                io6Var10.getClass();
                return new i710(to6Var6, m930VarN, q3yVar, opvVar, rt60Var, ofyVar5, io6Var10, s9Var);
            case 285:
                c56 c56Var5 = p28Var.R;
                return (p56) rr4.e((yct) p28Var.g6.get(), p56.class);
            case 286:
                c56 c56Var6 = p28Var.R;
                Context context7 = p28Var.c.b;
                OkHttpClient okHttpClient3 = (OkHttpClient) p28Var.w4.get();
                Gson gson3 = (Gson) p28Var.F3.get();
                okHttpClient3.getClass();
                gson3.getClass();
                m930 m930Var2 = new m930((byte) 10);
                m930Var2.b = okHttpClient3;
                ri1.a.getClass();
                m930Var2.d(ri1.a(context7));
                ((ArrayList) m930Var2.d).add(s8f.c(gson3));
                m930Var2.a(new ke5(b3));
                return m930Var2.e();
            case 287:
                c56 c56Var7 = p28Var.R;
                p56 p56Var2 = (p56) p28Var.h6.get();
                yza yzaVar2 = (yza) p28Var.y4.get();
                hm2 hm2VarK = p28Var.k();
                xco xcoVar = (xco) p28Var.h3.get();
                x320 x320Var = (x320) p28Var.i6.get();
                q0b q0bVar2 = tvu.a;
                cn3.D(q0bVar2);
                io6 io6Var11 = (io6) p28Var.M2.get();
                to6 to6Var7 = (to6) p28Var.L2.get();
                k930 k930Var2 = new k930((p56) p28Var.h6.get(), (yza) p28Var.y4.get());
                p56Var2.getClass();
                yzaVar2.getClass();
                xcoVar.getClass();
                x320Var.getClass();
                io6Var11.getClass();
                to6Var7.getClass();
                return new cdo(p56Var2, yzaVar2, hm2VarK, xcoVar, x320Var, q0bVar2, io6Var11, to6Var7, k930Var2);
            case 288:
                c56 c56Var8 = p28Var.R;
                return new x320();
            case 289:
                return new u5i();
            case 290:
                qyx qyxVar6 = p28Var.o;
                hm2 hm2Var5 = (hm2) p28Var.k3.get();
                s9 s9Var2 = (s9) p28Var.V2.get();
                p920 p920Var = (p920) p28Var.q6.get();
                hyx hyxVar2 = (hyx) p28Var.b4.get();
                xyx xyxVar = (xyx) p28Var.e6.get();
                ksc kscVar = (ksc) p28Var.r6.get();
                gzx gzxVar2 = (gzx) p28Var.c4.get();
                ofy ofyVar7 = (ofy) p28Var.c3.get();
                fzx fzxVar2 = (fzx) p28Var.d4.get();
                p920Var.getClass();
                hyxVar2.getClass();
                xyxVar.getClass();
                kscVar.getClass();
                gzxVar2.getClass();
                ofyVar7.getClass();
                fzxVar2.getClass();
                return new qnk(hm2Var5, s9Var2, hyxVar2, p920Var, xyxVar, gzxVar2, ofyVar7, fzxVar2);
            case 291:
                qyx qyxVar7 = p28Var.o;
                return new p920((ba20) p28Var.U3.get(), (z420) p28Var.j4.get());
            case 292:
                return new ksc((tfj) p28Var.D2.get(), p28Var.c.b);
            case 293:
                qyx qyxVar8 = p28Var.o;
                s9 s9Var3 = (s9) p28Var.V2.get();
                p920 p920Var2 = (p920) p28Var.q6.get();
                hyx hyxVar3 = (hyx) p28Var.b4.get();
                xyx xyxVar2 = (xyx) p28Var.e6.get();
                ksc kscVar2 = (ksc) p28Var.r6.get();
                gzx gzxVar3 = (gzx) p28Var.c4.get();
                ofy ofyVar8 = (ofy) p28Var.c3.get();
                fzx fzxVar3 = (fzx) p28Var.d4.get();
                yza yzaVar3 = (yza) p28Var.y4.get();
                g4y g4yVar = (g4y) p28Var.I3.get();
                g4yVar.getClass();
                xp30 xp30Var = new xp30();
                xp30Var.b = g4yVar;
                p920Var2.getClass();
                hyxVar3.getClass();
                xyxVar2.getClass();
                kscVar2.getClass();
                gzxVar3.getClass();
                ofyVar8.getClass();
                fzxVar3.getClass();
                yzaVar3.getClass();
                return new xnk(s9Var3, hyxVar3, p920Var2, xyxVar2, gzxVar3, ofyVar8, fzxVar3, yzaVar3, xp30Var);
            case 294:
                qyx qyxVar9 = p28Var.o;
                hm2 hm2Var6 = (hm2) p28Var.k3.get();
                dck dckVar = (dck) p28Var.d6.get();
                v78 v78Var5 = (v78) p28Var.h3.get();
                hyx hyxVar4 = (hyx) p28Var.b4.get();
                xyx xyxVar3 = (xyx) p28Var.e6.get();
                v1k v1kVar = (v1k) p28Var.s5.get();
                kuj kujVar = (kuj) p28Var.u6.get();
                egk egkVar = new egk((dgk) p28Var.h3.get(), (IAllTrailsMapCreationService) p28Var.v5.get(), (tfj) p28Var.D2.get());
                gzx gzxVar4 = (gzx) p28Var.c4.get();
                ofy ofyVar9 = (ofy) p28Var.c3.get();
                fzx fzxVar4 = (fzx) p28Var.d4.get();
                dckVar.getClass();
                v78Var5.getClass();
                hyxVar4.getClass();
                xyxVar3.getClass();
                v1kVar.getClass();
                kujVar.getClass();
                gzxVar4.getClass();
                ofyVar9.getClass();
                fzxVar4.getClass();
                return new ock(hm2Var6, hyxVar4, v78Var5, dckVar, xyxVar3, v1kVar, kujVar, egkVar, gzxVar4, ofyVar9, fzxVar4);
            case 295:
                qyx qyxVar10 = p28Var.o;
                return new luj((IAllTrailsMapCreationService) p28Var.v5.get());
            case 296:
                qyx qyxVar11 = p28Var.o;
                d8k d8kVar = (d8k) p28Var.a4.get();
                hm2 hm2Var7 = (hm2) p28Var.k3.get();
                v78 v78Var6 = (v78) p28Var.h3.get();
                hyx hyxVar5 = (hyx) p28Var.b4.get();
                ofy ofyVar10 = (ofy) p28Var.c3.get();
                fzx fzxVar5 = (fzx) p28Var.d4.get();
                d8kVar.getClass();
                v78Var6.getClass();
                hyxVar5.getClass();
                ofyVar10.getClass();
                fzxVar5.getClass();
                return new g8k(d8kVar, hm2Var7, hyxVar5, v78Var6, ofyVar10, fzxVar5);
            case 297:
                qyx qyxVar12 = p28Var.o;
                hm2 hm2Var8 = (hm2) p28Var.k3.get();
                hyx hyxVar6 = (hyx) p28Var.b4.get();
                fe00 fe00Var = (fe00) p28Var.B6.get();
                ee00 ee00Var = (ee00) p28Var.C6.get();
                a2y a2yVar = (a2y) p28Var.E6.get();
                gzx gzxVar5 = (gzx) p28Var.c4.get();
                ofy ofyVar11 = (ofy) p28Var.c3.get();
                fzx fzxVar6 = (fzx) p28Var.d4.get();
                hyxVar6.getClass();
                fe00Var.getClass();
                ee00Var.getClass();
                a2yVar.getClass();
                gzxVar5.getClass();
                ofyVar11.getClass();
                fzxVar6.getClass();
                return new je00(hm2Var8, hyxVar6, fe00Var, ee00Var, a2yVar, gzxVar5, ofyVar11, fzxVar6);
            case 298:
                qyx qyxVar13 = p28Var.o;
                return new fe00((oe00) p28Var.A6.get());
            case 299:
                dwx dwxVar5 = p28Var.n;
                v78 v78Var7 = (v78) p28Var.h3.get();
                bf00 bf00Var = (bf00) p28Var.x6.get();
                yct yctVar = (yct) p28Var.P3.get();
                wxc wxcVar2 = (wxc) p28Var.X3.get();
                de00 de00Var = (de00) p28Var.z6.get();
                ((j4d) p28Var.N2.get()).getClass();
                za30 za30Var = new za30(new vo5(new gjk((byte) 28)));
                zdk zdkVar = new zdk(p28Var.c.b, p28Var.O1(), p28Var.N1(), (ofy) p28Var.c3.get());
                v78Var7.getClass();
                bf00Var.getClass();
                yctVar.getClass();
                wxcVar2.getClass();
                de00Var.getClass();
                return new oe00(v78Var7, bf00Var, yctVar, wxcVar2, de00Var, za30Var, zdkVar);
            default:
                r82.g(s);
                return null;
        }
    }

    public final Object c() {
        p28 p28Var = this.a;
        short s = this.b;
        int i = 3;
        byte b = 0;
        byte b2 = 1;
        switch (s) {
            case 300:
                return new bf00((IAllTrailsService) p28Var.T3.get());
            case 301:
                return new de00((sd00) p28Var.y6.get(), (be00) p28Var.h3.get(), (ba20) p28Var.U3.get(), (io6) p28Var.M2.get());
            case 302:
                return new sd00((rd00) p28Var.h3.get(), (UserDatabase) p28Var.d3.get(), (io6) p28Var.M2.get(), gzs.i(p28Var.B));
            case 303:
                qyx qyxVar = p28Var.o;
                return p28Var.w2();
            case 304:
                qyx qyxVar2 = p28Var.o;
                return p28Var.r2();
            case 305:
                dwx dwxVar = p28Var.n;
                v78 v78Var = (v78) p28Var.h3.get();
                v78Var.getClass();
                return new nyx(v78Var);
            case 306:
                return gzs.d(p28Var.o, e00.m(p28Var.c), (h8s) p28Var.e7.get(), (v78) p28Var.h3.get(), (uwi) p28Var.f7.get(), (ofy) p28Var.c3.get(), (fzx) p28Var.d4.get());
            case 307:
                qyx qyxVar3 = p28Var.o;
                return p28Var.Q1();
            case 308:
                return kz0.j(p28Var.S, (g0r) p28Var.A2.get(), (hm2) p28Var.k3.get(), (c7s) p28Var.h3.get(), (sfk) p28Var.E5.get(), (gvi) p28Var.a7.get(), (ti00) p28Var.r5.get(), (MapVerifier) p28Var.b7.get(), (k8r) p28Var.b6.get(), (io6) p28Var.M2.get(), (to6) p28Var.L2.get(), new ez6((hgc) p28Var.r3.get(), (byte) 6), new afz((ozq) p28Var.u3.get()), new vge((ti00) p28Var.r5.get(), (ofy) p28Var.c3.get()), (ofy) p28Var.c3.get(), (und) p28Var.c7.get());
            case 309:
                return new gvi((jti) p28Var.I6.get(), p28Var.W0(), (ywe) p28Var.X6.get(), (pri) p28Var.Z6.get(), (yza) p28Var.y4.get(), (ofy) p28Var.c3.get(), (io6) p28Var.M2.get());
            case 310:
                ug5 ug5Var = p28Var.O;
                return (jti) rr4.e((yct) p28Var.H6.get(), jti.class);
            case 311:
                c56 c56Var = p28Var.q;
                Context context = p28Var.c.b;
                OkHttpClient okHttpClient = (OkHttpClient) p28Var.w4.get();
                Gson gson = (Gson) p28Var.G6.get();
                okHttpClient.getClass();
                gson.getClass();
                return c56.c(okHttpClient, context, gson);
            case 312:
                ug5 ug5Var2 = p28Var.z;
                Gson gsonCreate = new GsonBuilder().addSerializationExclusionStrategy(new t8f()).serializeNulls().create();
                gsonCreate.getClass();
                return gsonCreate;
            case 313:
                ug5 ug5Var3 = p28Var.O;
                haj hajVar = (haj) p28Var.V6.get();
                oy20 oy20Var = (oy20) p28Var.W6.get();
                io6 io6Var = (io6) p28Var.M2.get();
                hajVar.getClass();
                oy20Var.getClass();
                io6Var.getClass();
                return new ywe(oy20Var, hajVar, new yy20(new zgx((byte) 7)), io6Var);
            case 314:
                return new haj((daj) p28Var.U6.get(), (ofy) p28Var.c3.get());
            case 315:
                pk5 pk5Var = p28Var.S;
                w9j w9jVar = (w9j) p28Var.J6.get();
                gbj gbjVar = (gbj) p28Var.L6.get();
                ofy ofyVar = (ofy) p28Var.c3.get();
                qvu qvuVar = (qvu) p28Var.O6.get();
                anc ancVarM0 = p28Var.m0();
                to6 to6Var = (to6) p28Var.L2.get();
                w9jVar.getClass();
                gbjVar.getClass();
                ofyVar.getClass();
                qvuVar.getClass();
                to6Var.getClass();
                return new daj(w9jVar.c(), gbjVar, ofyVar, qvuVar, ancVarM0, to6Var);
            case 316:
                pk5 pk5Var2 = p28Var.S;
                ofy ofyVar2 = (ofy) p28Var.c3.get();
                ofyVar2.getClass();
                return new w9j(ofyVar2);
            case 317:
                pk5 pk5Var3 = p28Var.S;
                bq1 bq1Var = (bq1) p28Var.K6.get();
                bq1Var.getClass();
                vge vgeVar = new vge(il9.a(p28Var.T6), (tfj) p28Var.D2.get());
                ofy ofyVar3 = (ofy) p28Var.c3.get();
                to6 to6Var2 = (to6) p28Var.L2.get();
                io6 io6Var2 = (io6) p28Var.l3.get();
                ofyVar3.getClass();
                to6Var2.getClass();
                io6Var2.getClass();
                return new gbj(bq1Var, vgeVar, ofyVar3, to6Var2, io6Var2);
            case 318:
                return new bq1();
            case 319:
                pk5 pk5Var4 = p28Var.S;
                w9j w9jVar2 = (w9j) p28Var.J6.get();
                gbj gbjVar2 = (gbj) p28Var.L6.get();
                g0r g0rVar = (g0r) p28Var.A2.get();
                tbj tbjVar = (tbj) p28Var.M6.get();
                y4d y4dVar = (y4d) p28Var.N6.get();
                qvu qvuVar2 = (qvu) p28Var.O6.get();
                Context context2 = p28Var.c.b;
                ofy ofyVar4 = (ofy) p28Var.c3.get();
                it9 it9Var = (it9) p28Var.Q6.get();
                tuc tucVar = new tuc((ofy) p28Var.c3.get(), (ozq) p28Var.u3.get(), (u8j) p28Var.R6.get());
                lj4 lj4Var = new lj4((ofy) p28Var.c3.get(), (byte) 2);
                io6 io6Var3 = (io6) p28Var.l3.get();
                zez zezVar = new zez((ofy) p28Var.c3.get(), (g4y) p28Var.I3.get());
                c3f c3fVar = (c3f) p28Var.S6.get();
                w9jVar2.getClass();
                gbjVar2.getClass();
                g0rVar.getClass();
                tbjVar.getClass();
                y4dVar.getClass();
                qvuVar2.getClass();
                ofyVar4.getClass();
                it9Var.getClass();
                io6Var3.getClass();
                c3fVar.getClass();
                return new qaj(w9jVar2, p45.G(c0s.a(gbjVar2.f), gbjVar2.e), g0rVar, tbjVar, y4dVar, qvuVar2, it9Var, context2, ofyVar4, tucVar, lj4Var, io6Var3, zezVar, c3fVar);
            case 320:
                pk5 pk5Var5 = p28Var.S;
                return new tbj();
            case 321:
                return new y4d((ofy) p28Var.c3.get());
            case 322:
                ofj ofjVar = p28Var.h;
                ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(3, new lkl("location"));
                qvu qvuVar3 = awu.a;
                return new q0b(executorServiceNewFixedThreadPool);
            case 323:
                return new it9(p28Var.c.b, new lj4((ofy) p28Var.c3.get(), (byte) 0), (hn) p28Var.P6.get(), (hz0) p28Var.T2.get());
            case 324:
                ofj ofjVar2 = p28Var.h;
                return new in();
            case 325:
                return new u8j((j6b) p28Var.r3.get(), (to6) p28Var.L2.get(), (ozq) p28Var.u3.get());
            case 326:
                return new c3f((j6b) p28Var.r3.get());
            case 327:
                c66 c66Var = p28Var.p;
                return (oy20) rr4.e((yct) p28Var.P3.get(), oy20.class);
            case 328:
                LiveShareDatabase liveShareDatabase = (LiveShareDatabase) p28Var.Y6.get();
                liveShareDatabase.getClass();
                pri priVarZ = liveShareDatabase.z();
                cn3.D(priVarZ);
                return priVarZ;
            case 329:
                Context context3 = p28Var.c.b;
                if (LiveShareDatabase.l == null) {
                    synchronized (tos.a.b(LiveShareDatabase.class)) {
                        try {
                            if (LiveShareDatabase.l == null) {
                                yut yutVarB = bb20.B(context3, LiveShareDatabase.class, "lifeline.db");
                                int i2 = 2;
                                yutVarB.a(new jb8(b2, i2, (byte) 26));
                                yutVarB.a(new jb8(i2, i, (byte) 27));
                                yutVarB.o = false;
                                yutVarB.p = true;
                                LiveShareDatabase.l = (LiveShareDatabase) yutVarB.b();
                            }
                            Unit unit = Unit.a;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                LiveShareDatabase liveShareDatabase2 = LiveShareDatabase.l;
                liveShareDatabase2.getClass();
                return liveShareDatabase2;
            case 330:
                pk5 pk5Var6 = p28Var.S;
                return new MapVerifier();
            case 331:
                return new und((ozq) p28Var.u3.get(), p28Var.C(), (to6) p28Var.L2.get());
            case 332:
                qyx qyxVar4 = p28Var.o;
                return new uwi((gvi) p28Var.a7.get());
            case 333:
                zgx zgxVar = p28Var.T;
                y830 y830VarD = y830.d(p28Var.c.b);
                y830VarD.getClass();
                return y830VarD;
            case 334:
                qyx qyxVar5 = p28Var.o;
                p8i p8iVar = var.j.g;
                cn3.D(p8iVar);
                return p8iVar;
            case 335:
                qyx qyxVar6 = p28Var.o;
                NetworkUsageEventListener networkUsageEventListener = (NetworkUsageEventListener) p28Var.v4.get();
                networkUsageEventListener.getClass();
                ryx syncNetworkByteCounter = networkUsageEventListener.getSyncNetworkByteCounter();
                cn3.D(syncNetworkByteCounter);
                return syncNetworkByteCounter;
            case 336:
                Context context4 = p28Var.c.b;
                q9w q9wVar = (q9w) p28Var.m4.get();
                tb60 tb60VarO0 = p28Var.o0();
                hm2 hm2Var = (hm2) p28Var.U2.get();
                hm2Var.getClass();
                en2 en2Var = (en2) p28Var.k4.get();
                en2Var.getClass();
                return new fa(context4, q9wVar, tb60VarO0, hm2Var, en2Var, (rf2) p28Var.h4.get());
            case 337:
                return new y4r((ozq) p28Var.u3.get());
            case 338:
                return new lo4((dsn) p28Var.q7.get(), (to6) p28Var.L2.get());
            case 339:
                return new jnn((kha) p28Var.m7.get(), (yza) p28Var.y4.get(), (dc8) p28Var.D4.get(), (io6) p28Var.M2.get(), (qon) p28Var.p7.get(), p28Var.s(), (ofy) p28Var.c3.get());
            case 340:
                ir5 ir5Var = p28Var.U;
                return (kha) rr4.e((yct) p28Var.R4.get(), kha.class);
            case 341:
                return new qon(p28Var.s(), p28Var.c.b, (lbg) p28Var.o7.get(), (io6) p28Var.M2.get());
            case 342:
                return new n28(this);
            case 343:
                return new lbg(p28Var.c.b, (io6) p28Var.M2.get());
            case 344:
                return new wo4((to6) p28Var.L2.get(), p28Var.s0(), new m920((u8h) p28Var.p4.get(), (g4y) p28Var.I3.get(), (k98) p28Var.o3.get()), (tfj) p28Var.D2.get());
            case 345:
                return new mo4(p28Var.F1(), (to6) p28Var.L2.get());
            case 346:
                return new pgc(new skd((ofy) p28Var.c3.get(), (bne) p28Var.u7.get(), (s9) p28Var.V2.get(), (bte) p28Var.v7.get()), (xif) p28Var.w7.get());
            case 347:
                mr5 mr5Var = p28Var.V;
                return new bne((s9) p28Var.V2.get());
            case 348:
                return new bte(new ez6((hgc) p28Var.r3.get(), (byte) 5));
            case 349:
                return new xif((s9) p28Var.V2.get(), (ofy) p28Var.c3.get());
            case 350:
                return new mgq((to6) p28Var.L2.get(), (io6) p28Var.M2.get(), (s9) p28Var.V2.get(), (ki) p28Var.P2.get(), p28Var.c.b, (ofy) p28Var.c3.get());
            case 351:
                return new td8((io6) p28Var.M2.get(), (to6) p28Var.L2.get(), (k98) p28Var.o3.get(), (ofy) p28Var.c3.get());
            case 352:
                vo5 vo5Var = p28Var.W;
                ybp ybpVar = (ybp) p28Var.D7.get();
                ybpVar.getClass();
                return ybpVar;
            case 353:
                wvh wvhVarA = il9.a(p28Var.h7);
                dc8 dc8Var = (dc8) p28Var.D4.get();
                icp icpVarD1 = p28Var.D1();
                ne20 ne20Var = new ne20(il9.a(p28Var.h7), (ofy) p28Var.c3.get());
                skd skdVar = new skd(p28Var.E1(), (dc8) p28Var.D4.get(), (io6) p28Var.M2.get(), (ofy) p28Var.c3.get());
                wvh wvhVarA2 = il9.a(p28Var.h7);
                io6 io6Var4 = (io6) p28Var.M2.get();
                dc8 dc8Var2 = (dc8) p28Var.D4.get();
                wvhVarA2.getClass();
                io6Var4.getClass();
                dc8Var2.getClass();
                xme xmeVar = new xme();
                xmeVar.b = wvhVarA2;
                xmeVar.c = io6Var4;
                xmeVar.d = dc8Var2;
                return new ybp(wvhVarA, dc8Var, icpVarD1, ne20Var, skdVar, xmeVar, (io6) p28Var.M2.get(), (ofy) p28Var.c3.get(), (ti00) p28Var.r5.get(), (kv8) p28Var.B7.get(), new mq50((ofy) p28Var.c3.get(), p28Var.D1(), (dc8) p28Var.C7.get()), (yif) p28Var.y7.get());
            case 354:
                return new kv8(p28Var.J(), p28Var.l1(), (ya30) p28Var.Z4.get(), new anc((ya30) p28Var.Z4.get(), (ofy) p28Var.c3.get()), (ofy) p28Var.c3.get(), (io6) p28Var.M2.get());
            case 355:
                fv5 fv5Var = p28Var.m;
                return sh5.b((DatabaseContent) p28Var.C4.get());
            case 356:
                return new yn10((k98) p28Var.o3.get(), (tfj) p28Var.D2.get());
            case 357:
                s7x s7xVar = p28Var.X;
                cgg cggVarY1 = p28Var.Y1();
                cggVarY1.getClass();
                return new w830(cggVarY1);
            case 358:
                pk5 pk5Var7 = p28Var.S;
                wvh wvhVarA3 = il9.a(p28Var.h7);
                Context context5 = p28Var.c.b;
                ofy ofyVar5 = (ofy) p28Var.c3.get();
                to6 to6Var3 = (to6) p28Var.L2.get();
                io6 io6Var5 = (io6) p28Var.l3.get();
                mze mzeVarY0 = p28Var.y0();
                zt9 zt9VarP1 = p28Var.P1();
                wvhVarA3.getClass();
                ofyVar5.getClass();
                to6Var3.getClass();
                io6Var5.getClass();
                return new m0(wvhVarA3, new WeakReference(context5), to6Var3, io6Var5, ofyVar5, mzeVarY0, zt9VarP1);
            case 359:
                pk5 pk5Var8 = p28Var.S;
                pcz pczVar = (pcz) p28Var.Q7.get();
                pczVar.getClass();
                e1s e1sVar = pczVar.Y;
                cn3.D(e1sVar);
                return e1sVar;
            case 360:
                pk5 pk5Var9 = p28Var.S;
                rp1 rp1Var = p28Var.c;
                Context context6 = rp1Var.b;
                xdz xdzVar = (xdz) p28Var.h3.get();
                g0r g0rVar2 = (g0r) p28Var.A2.get();
                mfm mfmVar = new mfm((ozq) p28Var.u3.get());
                eaj eajVar = (eaj) p28Var.G7.get();
                tez tezVar = (tez) p28Var.H7.get();
                MapVerifier mapVerifier = (MapVerifier) p28Var.b7.get();
                wvh wvhVarA4 = il9.a(p28Var.d7);
                wvh wvhVarA5 = il9.a(p28Var.I7);
                to6 to6Var4 = (to6) p28Var.L2.get();
                noe noeVar = (noe) p28Var.J7.get();
                Gson gson2 = (Gson) p28Var.M0.get();
                fre freVar = new fre((ofy) p28Var.c3.get(), rp1Var.b);
                swf swfVar = new swf((s7s) p28Var.d7.get());
                it9 it9Var2 = (it9) p28Var.Q6.get();
                g4y g4yVar = (g4y) p28Var.I3.get();
                io6 io6Var6 = (io6) p28Var.l3.get();
                tfj tfjVar = (tfj) p28Var.D2.get();
                KalmanSmoother kalmanSmoother = new KalmanSmoother((ofy) p28Var.c3.get());
                ofy ofyVar6 = (ofy) p28Var.c3.get();
                mpd mpdVar = new mpd((s0o) p28Var.N3.get());
                euw euwVar = new euw((to6) p28Var.L2.get(), (ofy) p28Var.c3.get());
                tcz tczVarT2 = p28Var.t2();
                io6 io6Var7 = (io6) p28Var.M2.get();
                unm unmVar = new unm((tfj) p28Var.D2.get(), rp1Var.b);
                s9 s9Var = (s9) p28Var.V2.get();
                ho3 ho3Var = new ho3(rp1Var.b, (byte) 2);
                ip2 ip2Var = (ip2) p28Var.T7.get();
                pxm pxmVar = new pxm((tfj) p28Var.D2.get());
                j6b j6bVar = (j6b) p28Var.r3.get();
                und undVar = (und) p28Var.c7.get();
                xdzVar.getClass();
                g0rVar2.getClass();
                eajVar.getClass();
                tezVar.getClass();
                mapVerifier.getClass();
                wvhVarA4.getClass();
                wvhVarA5.getClass();
                to6Var4.getClass();
                gson2.getClass();
                it9Var2.getClass();
                g4yVar.getClass();
                io6Var6.getClass();
                ofyVar6.getClass();
                io6Var7.getClass();
                ip2Var.getClass();
                j6bVar.getClass();
                undVar.getClass();
                return new pcz(context6, xdzVar, g0rVar2, mfmVar, eajVar, tezVar, kotlin.collections.a.c(mapVerifier), wvhVarA4, wvhVarA5, to6Var4, kalmanSmoother, noeVar, gson2, freVar, swfVar, it9Var2, g4yVar, io6Var6, tfjVar, ofyVar6, mpdVar, euwVar, tczVarT2, io6Var7, unmVar, s9Var, ho3Var, ip2Var, pxmVar, j6bVar, undVar);
            case 361:
                return new eaj((daj) p28Var.U6.get(), (ofy) p28Var.c3.get());
            case 362:
                pk5 pk5Var10 = p28Var.S;
                return new tez((sfk) p28Var.E5.get(), (ba20) p28Var.U3.get(), (k8r) p28Var.b6.get(), (vyx) p28Var.W3.get(), (tfj) p28Var.D2.get(), (io6) p28Var.M2.get());
            case 363:
                ofj ofjVar3 = p28Var.h;
                return new noe(p28Var.c.b, (s9) p28Var.V2.get(), (g0r) p28Var.A2.get(), (moe) p28Var.h3.get(), (s0o) p28Var.N3.get());
            case 364:
                return new sqe((ya30) p28Var.Z4.get(), (io6) p28Var.M2.get(), (g4y) p28Var.I3.get(), (slw) p28Var.K7.get(), p28Var.Y());
            case 365:
                return new dpe((ya30) p28Var.Z4.get());
            case 366:
                s2l s2lVar = p28Var.Y;
                Resources resources = (Resources) p28Var.J2.get();
                q810 q810Var = (q810) p28Var.M7.get();
                resources.getClass();
                q810Var.getClass();
                return new b(resources, q810Var);
            case 367:
                s7x s7xVar2 = p28Var.Z;
                ofy ofyVar7 = (ofy) p28Var.c3.get();
                ofyVar7.getClass();
                return new q810(ofyVar7);
            case 368:
                c66 c66Var2 = p28Var.p;
                yct yctVar = (yct) p28Var.P3.get();
                yctVar.getClass();
                uov uovVar = (uov) yctVar.b(uov.class);
                cn3.D(uovVar);
                return uovVar;
            case 369:
                return new ip2(il9.a(p28Var.R7), p28Var.s1(), p28Var.y2(), (a420) p28Var.S7.get(), p28Var.P1(), (to6) p28Var.L2.get(), (io6) p28Var.l3.get(), (ofy) p28Var.c3.get());
            case 370:
                pk5 pk5Var11 = p28Var.S;
                pcz pczVar2 = (pcz) p28Var.Q7.get();
                pczVar2.getClass();
                return pczVar2;
            case 371:
                return new a420(p28Var.c.b, (ofy) p28Var.c3.get(), (to6) p28Var.L2.get(), (io6) p28Var.l3.get());
            case 372:
                return new du3(p28Var.U(), p28Var.l2(), (io6) p28Var.M2.get(), (ofy) p28Var.c3.get());
            case 373:
                c66 c66Var3 = p28Var.p;
                return (mpv) rr4.e((yct) p28Var.P3.get(), mpv.class);
            case 374:
                return new l700((yza) p28Var.y4.get(), (wnv) p28Var.X7.get(), p28Var.L(), (ofy) p28Var.c3.get(), p28Var.x2(), new hqe((dc8) p28Var.D4.get(), (io6) p28Var.M2.get(), (byte) 1), p28Var.P(), p28Var.o1());
            case 375:
                c66 c66Var4 = p28Var.p;
                return (wnv) rr4.e((yct) p28Var.P3.get(), wnv.class);
            case 376:
                ofj ofjVar4 = p28Var.a0;
                Context context7 = p28Var.c.b;
                OkHttpClient okHttpClient2 = (OkHttpClient) p28Var.Y7.get();
                pdr pdrVar = new pdr(new zxm((hm2) p28Var.U2.get(), p28Var.W1()));
                okHttpClient2.getClass();
                dr5 dr5Var = new dr5(context7, (byte) 4);
                dr5Var.e = new hlg(okHttpClient2);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                arrayList5.add(new kh20());
                arrayList.add(pdrVar);
                dr5Var.g = new yg5(cn3.u0(arrayList), cn3.u0(arrayList2), cn3.u0(arrayList3), cn3.u0(arrayList4), cn3.u0(arrayList5));
                dr5Var.c = myh.b(new zs4(context7, b));
                zbg zbgVar = (zbg) dr5Var.h;
                dr5Var.h = new zbg(zbgVar.a, zbgVar.b, false, zbgVar.d, zbgVar.e);
                dr5Var.d = myh.b(new zs4(context7, b2));
                dr5Var.b(true);
                return dr5Var.a();
            case 377:
                ofj ofjVar5 = p28Var.a0;
                i550 i550VarC = p28Var.c();
                DeviceInformationServiceRequestInterceptor deviceInformationServiceRequestInterceptor = (DeviceInformationServiceRequestInterceptor) p28Var.x3.get();
                ConfigInformationServiceRequestInterceptor configInformationServiceRequestInterceptor = (ConfigInformationServiceRequestInterceptor) p28Var.z3.get();
                DataDomeInterceptor dataDomeInterceptor = (DataDomeInterceptor) p28Var.A3.get();
                NetworkLoggingInterceptor networkLoggingInterceptor = (NetworkLoggingInterceptor) p28Var.D3.get();
                NetworkUsageEventListener networkUsageEventListener2 = (NetworkUsageEventListener) p28Var.v4.get();
                deviceInformationServiceRequestInterceptor.getClass();
                configInformationServiceRequestInterceptor.getClass();
                dataDomeInterceptor.getClass();
                networkLoggingInterceptor.getClass();
                networkUsageEventListener2.getClass();
                return i550VarC.o(new ys4(deviceInformationServiceRequestInterceptor, dataDomeInterceptor, configInformationServiceRequestInterceptor, networkUsageEventListener2, networkLoggingInterceptor, (byte) 0));
            case 378:
                dwx dwxVar2 = p28Var.n;
                g9e g9eVar = (g9e) p28Var.a8.get();
                re00 re00Var = (re00) p28Var.c8.get();
                d9e d9eVar = (d9e) p28Var.d8.get();
                yza yzaVar = (yza) p28Var.y4.get();
                n900 n900Var = (n900) p28Var.e8.get();
                g9eVar.getClass();
                re00Var.getClass();
                d9eVar.getClass();
                yzaVar.getClass();
                n900Var.getClass();
                return new ze00(g9eVar, re00Var, d9eVar, yzaVar, n900Var);
            case 379:
                c66 c66Var5 = p28Var.p;
                return (g9e) rr4.e((yct) p28Var.P3.get(), g9e.class);
            case 380:
                return new re00((r9q) p28Var.b8.get());
            case 381:
                return new r9q();
            case 382:
                return new d9e();
            case 383:
                fv5 fv5Var2 = p28Var.m;
                UserDatabase userDatabase = (UserDatabase) p28Var.d3.get();
                userDatabase.getClass();
                n900 n900VarO = userDatabase.O();
                cn3.D(n900VarO);
                return n900VarO;
            case 384:
                return new n4x((yza) p28Var.y4.get(), (wnv) p28Var.X7.get(), p28Var.k2(), (ws00) p28Var.h8.get(), (ofy) p28Var.c3.get(), (io6) p28Var.M2.get(), new lqh((ozq) p28Var.u3.get(), (ofy) p28Var.c3.get()));
            case 385:
                ir5 ir5Var2 = p28Var.b0;
                Resources resources2 = (Resources) p28Var.J2.get();
                q810 q810Var2 = (q810) p28Var.M7.get();
                resources2.getClass();
                q810Var2.getClass();
                return new com.alltrails.parks.download.alert.b(resources2, q810Var2);
            case 386:
                return new k64(p28Var.l1(), new anc((ya30) p28Var.Z4.get(), (ofy) p28Var.c3.get()), (io6) p28Var.M2.get());
            case 387:
                return new mv8((DatabaseContent) p28Var.C4.get(), (dc8) p28Var.D4.get(), (ofy) p28Var.c3.get(), (io6) p28Var.M2.get());
            case 388:
                return new bmg(il9.a(p28Var.h7));
            case 389:
                vo5 vo5Var2 = p28Var.W;
                return new p9p((hz0) p28Var.T2.get(), p28Var.q0(), (ybp) p28Var.E7.get(), new ho4());
            case 390:
                return new pgm((i7m) p28Var.o8.get(), p28Var.U1(), (dc8) p28Var.D4.get(), (tfj) p28Var.D2.get(), (io6) p28Var.M2.get());
            case 391:
                return new i7m((gpv) p28Var.n8.get(), (yza) p28Var.y4.get(), sh5.b((DatabaseContent) p28Var.C4.get()), (ofy) p28Var.c3.get(), (io6) p28Var.M2.get());
            case 392:
                fv5 fv5Var3 = p28Var.c0;
                return (gpv) rr4.e((yct) p28Var.R4.get(), gpv.class);
            case 393:
                c56 c56Var2 = p28Var.M;
                Context context8 = p28Var.c.b;
                NotificationManagerCompat notificationManagerCompat = (NotificationManagerCompat) p28Var.g5.get();
                to6 to6Var5 = (to6) p28Var.L2.get();
                io6 io6Var8 = (io6) p28Var.l3.get();
                notificationManagerCompat.getClass();
                to6Var5.getClass();
                io6Var8.getClass();
                nn3.Companion.getClass();
                return mn3.a().hasDebugDrawer() ? new dg8(notificationManagerCompat, context8, to6Var5, io6Var8) : new eg8();
            case 394:
                dc8 dc8Var3 = (dc8) p28Var.r8.get();
                vs5 vs5Var = new vs5(new qyx((byte) 2));
                ov3 ov3Var = new ov3();
                io6 io6Var9 = (io6) p28Var.M2.get();
                dc8Var3.getClass();
                io6Var9.getClass();
                return new dw1(dc8Var3, vs5Var, ov3Var, io6Var9);
            case 395:
                hw5 hw5Var = p28Var.H;
                return sh5.b((DatabaseContent) p28Var.C4.get());
            case 396:
                return new i27((eaj) p28Var.G7.get(), (io6) p28Var.M2.get());
            case 397:
                return new ai10((h92) p28Var.v8.get(), (xil) p28Var.y8.get(), (vm6) p28Var.z8.get(), (ofy) p28Var.c3.get());
            case 398:
                return new h92((tpv) p28Var.u8.get(), (yza) p28Var.y4.get());
            case 399:
                c66 c66Var6 = p28Var.p;
                return (tpv) rr4.e((yct) p28Var.R4.get(), tpv.class);
            default:
                r82.g(s);
                return null;
        }
    }

    public final Object d() {
        rz2 rz2Var;
        byte b = 10;
        p28 p28Var = this.a;
        short s = this.b;
        switch (s) {
            case 400:
                return new xil((uil) p28Var.w8.get(), (io6) p28Var.x8.get());
            case IsUnauthorizedAlltrailsRequestUseCase.UnauthorizedResponseCode /* 401 */:
                return new uil();
            case 402:
                c56 c56Var = p28Var.i;
                pi9 pi9Var = pi9.a;
                zhf zhfVar = boj.a;
                cn3.D(zhfVar);
                return zhfVar;
            case 403:
                return new vm6(kf60.B(p28Var.c.b), (io6) p28Var.M2.get());
            case 404:
                return new g89((tpv) p28Var.u8.get(), (yza) p28Var.y4.get());
            case 405:
                return new uv6((tpv) p28Var.u8.get(), (yza) p28Var.y4.get());
            case 406:
                return new j3x((ofy) p28Var.c3.get(), p28Var.k2());
            case 407:
                return new o1y();
            case 408:
                return new e6i((f6i) p28Var.h3.get(), new i6i((DatabaseContent) p28Var.C4.get(), (ofy) p28Var.c3.get()), new q700((ozq) p28Var.u3.get()));
            case 409:
                return new ui8(new zk60((ofy) p28Var.c3.get(), p28Var.a2()), (s9) p28Var.V2.get());
            case 410:
                return new pop();
            case 411:
                return new ote((ofy) p28Var.c3.get(), (xmx) p28Var.J8.get(), p28Var.B(), (s9) p28Var.V2.get(), p28Var.h0(), (h9t) p28Var.M8.get());
            case 412:
                return new xmx((to6) p28Var.L2.get(), (mgq) p28Var.z7.get(), (ofy) p28Var.c3.get(), (io6) p28Var.M2.get(), (k98) p28Var.o3.get(), new skd((aga) p28Var.I8.get(), (yza) p28Var.y4.get(), p28Var.s0(), (tfj) p28Var.D2.get()));
            case 413:
                yct yctVar = (yct) p28Var.R4.get();
                u8h u8hVar = (u8h) p28Var.p4.get();
                yctVar.getClass();
                u8hVar.getClass();
                t9h t9hVarL = al6.L(u8hVar, new b7a((byte) 4));
                m930 m930Var = new m930((byte) 10);
                m930Var.b = yctVar.b;
                m930Var.b(yctVar.c);
                Pattern pattern = usk.e;
                ((ArrayList) m930Var.d).add(v5g.F(t9hVarL, eo1.s(HttpHeaders.Values.APPLICATION_JSON)));
                Object objB = m930Var.e().b(aga.class);
                objB.getClass();
                return (aga) objB;
            case 414:
                return (ppv) rr4.e((yct) p28Var.R4.get(), ppv.class);
            case 415:
                return new h9t((ioe) p28Var.L8.get());
            case 416:
                return new ioe((j4d) p28Var.N2.get());
            case 417:
                return new o0j((IAllTrailsService) p28Var.T3.get(), (ti00) p28Var.r5.get(), (ofy) p28Var.c3.get(), (io6) p28Var.M2.get());
            case 418:
                p28Var.getClass();
                return new gjr(new kjr((ozq) p28Var.u3.get()), (j4d) p28Var.N2.get(), (ofy) p28Var.c3.get(), (s9) p28Var.V2.get());
            case 419:
                c66 c66Var = p28Var.p;
                return (pgf) rr4.e((yct) p28Var.P3.get(), pgf.class);
            case 420:
                return new nj8((tfj) p28Var.D2.get(), (sol) p28Var.T8.get(), (s9) p28Var.V2.get(), (fi8) p28Var.U8.get());
            case 421:
                return new sol(p28Var.c.b, new pul((u8h) p28Var.p4.get(), p28Var.c.b, (q9w) p28Var.m4.get(), (baw) p28Var.S8.get()));
            case 422:
                return ProUpgradeActivity.i;
            case 423:
                return new fi8((hz0) p28Var.T2.get());
            case 424:
                s9 s9Var = (s9) p28Var.V2.get();
                kvf kvfVarR0 = p28Var.r0();
                jag jagVar = (jag) p28Var.F2.get();
                wvh wvhVarA = il9.a(p28Var.A2);
                va0 va0Var = (va0) p28Var.E2.get();
                Configuration configuration = p28Var.c.b.getResources().getConfiguration();
                configuration.getClass();
                return new hal(s9Var, kvfVarR0, jagVar, wvhVarA, va0Var, configuration, new ur1((ozq) p28Var.u3.get()), (gb0) p28Var.G2.get(), p28Var.h0(), (to6) p28Var.L2.get(), (io6) p28Var.M2.get(), (ofy) p28Var.c3.get());
            case 425:
                String str = t7v.a;
                cn3.D(str);
                return new fu3(str, (gjr) p28Var.P8.get(), (ofy) p28Var.c3.get());
            case 426:
                s9 s9Var2 = (s9) p28Var.V2.get();
                va0 va0Var2 = (va0) p28Var.E2.get();
                jk1 jk1Var = (jk1) p28Var.Y8.get();
                ozq ozqVar = (ozq) p28Var.u3.get();
                nv5 nv5Var = new nv5();
                swf swfVar = new swf((xiv) p28Var.Z8.get());
                Context context = p28Var.c.b;
                io6 io6Var = (io6) p28Var.M2.get();
                io6Var.getClass();
                return new ze8(s9Var2, va0Var2, jk1Var, ozqVar, nv5Var, swfVar, new mpd((Object) new s39(context, io6Var, b), (byte) 23), (fa) p28Var.k7.get(), new ftg((sg8) p28Var.a9.get(), (uy0) p28Var.S2.get(), (d03) p28Var.w3.get(), (wz2) p28Var.b9.get(), (rmj) p28Var.t3.get(), new zz2((ofy) p28Var.c3.get())), (to6) p28Var.L2.get());
            case 427:
                return new jk1();
            case 428:
                return new xiv(p28Var.c.b, (noe) p28Var.J7.get(), (to6) p28Var.L2.get(), (io6) p28Var.M2.get(), (io6) p28Var.x8.get());
            case 429:
                return new sg8();
            case 430:
                us5 us5Var = p28Var.x;
                ozq ozqVar2 = (ozq) p28Var.u3.get();
                rmj rmjVar = (rmj) p28Var.t3.get();
                ozqVar2.getClass();
                rmjVar.getClass();
                if (rmjVar instanceof qmj) {
                    rz2Var = ((qmj) rmjVar).a;
                } else {
                    rz2.a.getClass();
                    rz2Var = qz2.b;
                }
                return new wz2(ozqVar2, rz2Var);
            case 431:
                return new o3i(il9.a(p28Var.J5), p28Var.c.b, (to6) p28Var.L2.get(), (io6) p28Var.M2.get());
            case 432:
                return new guv(p28Var.c.b, (hz0) p28Var.T2.get(), (to6) p28Var.L2.get(), (io6) p28Var.M2.get());
            case 433:
                c66 c66Var2 = p28Var.a;
                return new lf20((g0r) p28Var.A2.get(), p28Var.c.b);
            case 434:
                c66 c66Var3 = p28Var.a;
                return new d30(p28Var.c.b, (g0r) p28Var.A2.get(), p28Var.g1(), (bgn) p28Var.J5.get(), (v78) p28Var.h3.get());
            case 435:
                return new ztv((egd) p28Var.h9.get(), (q2h) p28Var.i9.get(), (hz0) p28Var.T2.get(), (to6) p28Var.L2.get(), (io6) p28Var.l3.get());
            case 436:
                pk5 pk5Var = p28Var.S;
                w9j w9jVar = (w9j) p28Var.J6.get();
                w9jVar.getClass();
                return w9jVar.g;
            case 437:
                pk5 pk5Var2 = p28Var.S;
                return new q2h(new WeakReference(p28Var.c.b), "android.permission.ACCESS_FINE_LOCATION");
            case 438:
                jy9 jy9Var = p28Var.d;
                ene eneVar = (ene) p28Var.u4.get();
                ofy ofyVar = (ofy) p28Var.c3.get();
                to6 to6Var = (to6) p28Var.L2.get();
                Context context2 = p28Var.c.b;
                va0 va0Var3 = (va0) p28Var.E2.get();
                wk3 wk3Var = (wk3) p28Var.O2.get();
                eneVar.getClass();
                ofyVar.getClass();
                to6Var.getClass();
                va0Var3.getClass();
                wk3Var.getClass();
                return new lz0(eneVar, ofyVar, to6Var, context2, va0Var3, wk3Var);
            case 439:
                i550 i550VarC = p28Var.c();
                DeviceInformationServiceRequestInterceptor deviceInformationServiceRequestInterceptor = (DeviceInformationServiceRequestInterceptor) p28Var.x3.get();
                ConfigInformationServiceRequestInterceptor configInformationServiceRequestInterceptor = (ConfigInformationServiceRequestInterceptor) p28Var.z3.get();
                NetworkLoggingInterceptor networkLoggingInterceptor = (NetworkLoggingInterceptor) p28Var.D3.get();
                GlideResponseInterceptor glideResponseInterceptor = (GlideResponseInterceptor) p28Var.l9.get();
                cgg cggVarB2 = p28Var.b2();
                SwitchApiEnvironmentInterceptor switchApiEnvironmentInterceptor = (SwitchApiEnvironmentInterceptor) p28Var.B3.get();
                NetworkUsageEventListener networkUsageEventListener = (NetworkUsageEventListener) p28Var.v4.get();
                BandwidthSamplingEventListener bandwidthSamplingEventListener = new BandwidthSamplingEventListener((d03) p28Var.w3.get());
                rmj rmjVar2 = (rmj) p28Var.t3.get();
                deviceInformationServiceRequestInterceptor.getClass();
                configInformationServiceRequestInterceptor.getClass();
                networkLoggingInterceptor.getClass();
                glideResponseInterceptor.getClass();
                cggVarB2.getClass();
                switchApiEnvironmentInterceptor.getClass();
                networkUsageEventListener.getClass();
                rmjVar2.getClass();
                return i550VarC.o(new l4g(deviceInformationServiceRequestInterceptor, configInformationServiceRequestInterceptor, glideResponseInterceptor, cggVarB2, switchApiEnvironmentInterceptor, networkLoggingInterceptor, rmjVar2, bandwidthSamplingEventListener, networkUsageEventListener, (byte) 0));
            case 440:
                i7t i7tVar = p28Var.w;
                return new GlideResponseInterceptor();
            case 441:
                return new fac((xac) p28Var.n9.get());
            case 442:
                return new xac();
            case 443:
                return new qac((sac) p28Var.q9.get());
            case 444:
                return new sac((wov) p28Var.p9.get(), (yza) p28Var.y4.get(), (ofy) p28Var.c3.get(), p28Var.q1());
            case 445:
                sx5 sx5Var = p28Var.e0;
                return (wov) rr4.e((yct) p28Var.R4.get(), wov.class);
            case 446:
                return new omf((gmf) p28Var.s9.get());
            case 447:
                sx5 sx5Var2 = p28Var.e0;
                return new hmf();
            case 448:
                wpv wpvVar = (wpv) p28Var.u9.get();
                yza yzaVar = (yza) p28Var.y4.get();
                wpvVar.getClass();
                yzaVar.getClass();
                return new p330(new m330(wpvVar, yzaVar, (byte) 0), (io6) p28Var.M2.get());
            case 449:
                sx5 sx5Var3 = p28Var.e0;
                return (wpv) rr4.e((yct) p28Var.R4.get(), wpv.class);
            case 450:
                dwx dwxVar = p28Var.n;
                v78 v78Var = (v78) p28Var.h3.get();
                v78Var.getClass();
                return new ta2(v78Var);
            case 451:
                xpu xpuVar = p28Var.f0;
                return (qpv) rr4.e((yct) p28Var.P3.get(), qpv.class);
            case 452:
                return new leu((kfa) p28Var.y9.get(), (s0o) p28Var.N3.get(), (ene) p28Var.u4.get(), p28Var.E2(), (s9) p28Var.V2.get(), (io6) p28Var.M2.get(), (u9t) p28Var.z9.get(), (ofy) p28Var.c3.get());
            case 453:
                egc egcVar = p28Var.v;
                return (kfa) rr4.e((yct) p28Var.P3.get(), kfa.class);
            case 454:
                return new u9t((ofy) p28Var.c3.get(), p28Var.e0());
            case 455:
                return new zrr((tps) p28Var.B9.get(), (tf10) p28Var.D9.get(), (mgq) p28Var.z7.get(), (gjr) p28Var.P8.get(), new g3i((ofy) p28Var.c3.get(), (byte) 1), (to6) p28Var.L2.get(), (io6) p28Var.M2.get());
            case 456:
                return new wps((ips) rr4.e((yct) p28Var.P3.get(), ips.class), p28Var.f(), (tfj) p28Var.D2.get());
            case 457:
                return new tf10((ba20) p28Var.U3.get(), (hm2) p28Var.U2.get(), (s9) p28Var.V2.get(), (wo4) p28Var.s7.get(), (ofy) p28Var.c3.get());
            case 458:
                return new mar((oj10) p28Var.G9.get(), (yn10) p28Var.F7.get(), (tfj) p28Var.D2.get());
            case 459:
                return new oj10((g4y) p28Var.I3.get(), (k98) p28Var.o3.get(), (k98) p28Var.F9.get(), (tfj) p28Var.D2.get());
            case 460:
                fv5 fv5Var = p28Var.E;
                return (k98) l98.c.getValue(p28Var.c.b, l98.a[1]);
            case 461:
                jy9 jy9Var2 = p28Var.d;
                g0r g0rVar = (g0r) p28Var.A2.get();
                hz0 hz0Var = (hz0) p28Var.T2.get();
                io6 io6Var2 = (io6) p28Var.M2.get();
                to6 to6Var2 = (to6) p28Var.L2.get();
                q2h q2hVar = (q2h) p28Var.i9.get();
                q2h q2hVar2 = (q2h) p28Var.I9.get();
                g0rVar.getClass();
                hz0Var.getClass();
                io6Var2.getClass();
                to6Var2.getClass();
                q2hVar.getClass();
                q2hVar2.getClass();
                return new xo1(g0rVar, hz0Var, io6Var2, to6Var2, q2hVar, q2hVar2);
            case 462:
                c66 c66Var4 = p28Var.h0;
                return new q2h(new WeakReference(p28Var.c.b), "android.permission.POST_NOTIFICATIONS");
            case 463:
                dwx dwxVar2 = p28Var.n;
                g0r g0rVar2 = (g0r) p28Var.A2.get();
                hm2 hm2Var = (hm2) p28Var.k3.get();
                g0rVar2.getClass();
                return new fc5(g0rVar2, hm2Var);
            case 464:
                return new i3h((oj10) p28Var.G9.get());
            case 465:
                dwx dwxVar3 = p28Var.n;
                IAllTrailsService iAllTrailsService = (IAllTrailsService) p28Var.T3.get();
                OkHttpClient okHttpClient = (OkHttpClient) p28Var.N9.get();
                Context context3 = p28Var.c.b;
                hz0 hz0Var2 = (hz0) p28Var.T2.get();
                iAllTrailsService.getClass();
                okHttpClient.getClass();
                hz0Var2.getClass();
                ri1.a.getClass();
                return new p5w(iAllTrailsService, okHttpClient, ri1.a(context3), hz0Var2);
            case 466:
                i550 i550VarC2 = p28Var.c();
                DeviceInformationServiceRequestInterceptor deviceInformationServiceRequestInterceptor2 = (DeviceInformationServiceRequestInterceptor) p28Var.x3.get();
                ConfigInformationServiceRequestInterceptor configInformationServiceRequestInterceptor2 = (ConfigInformationServiceRequestInterceptor) p28Var.z3.get();
                ys3 ys3Var = (ys3) p28Var.M9.get();
                cgg cggVarB3 = p28Var.b2();
                SwitchApiEnvironmentInterceptor switchApiEnvironmentInterceptor2 = (SwitchApiEnvironmentInterceptor) p28Var.B3.get();
                NetworkUsageEventListener networkUsageEventListener2 = (NetworkUsageEventListener) p28Var.v4.get();
                deviceInformationServiceRequestInterceptor2.getClass();
                configInformationServiceRequestInterceptor2.getClass();
                cggVarB3.getClass();
                switchApiEnvironmentInterceptor2.getClass();
                networkUsageEventListener2.getClass();
                return i550VarC2.o(new nw1(ys3Var, deviceInformationServiceRequestInterceptor2, configInformationServiceRequestInterceptor2, cggVarB3, switchApiEnvironmentInterceptor2, networkUsageEventListener2, (byte) 6));
            case 467:
                sxm sxmVar = p28Var.r;
                return new ys3(20000000L, new File(p28Var.c.b.getNoBackupFilesDir(), "shareImageCache"));
            case 468:
                dwx dwxVar4 = p28Var.n;
                Context context4 = p28Var.c.b;
                hm2 hm2Var2 = (hm2) p28Var.U2.get();
                g0r g0rVar3 = (g0r) p28Var.A2.get();
                lf20 lf20Var = (lf20) p28Var.f9.get();
                bgn bgnVar = (bgn) p28Var.J5.get();
                v78 v78Var2 = (v78) p28Var.h3.get();
                com.alltrails.alltrails.db.a aVar = (com.alltrails.alltrails.db.a) p28Var.Q9.get();
                xmx xmxVar = (xmx) p28Var.J8.get();
                ConnectivityManager connectivityManager = (ConnectivityManager) p28Var.W2.get();
                Resources resources = (Resources) p28Var.J2.get();
                vyx vyxVar = (vyx) p28Var.W3.get();
                to6 to6Var3 = (to6) p28Var.L2.get();
                io6 io6Var3 = (io6) p28Var.l3.get();
                dsn dsnVar = (dsn) p28Var.q7.get();
                hm2Var2.getClass();
                g0rVar3.getClass();
                lf20Var.getClass();
                bgnVar.getClass();
                v78Var2.getClass();
                aVar.getClass();
                xmxVar.getClass();
                connectivityManager.getClass();
                resources.getClass();
                vyxVar.getClass();
                to6Var3.getClass();
                io6Var3.getClass();
                dsnVar.getClass();
                return new ag10(context4, connectivityManager, resources, hm2Var2, g0rVar3, lf20Var, bgnVar, v78Var2, aVar, xmxVar, vyxVar, to6Var3, io6Var3, dsnVar);
            case 469:
                e1r e1rVar = (e1r) p28Var.P9.get();
                Gson gson = (Gson) p28Var.M0.get();
                v78 v78Var3 = (v78) p28Var.h3.get();
                e1rVar.getClass();
                gson.getClass();
                v78Var3.getClass();
                return new com.alltrails.alltrails.db.a(e1rVar, gson, v78Var3);
            case 470:
                wxc wxcVar = (wxc) p28Var.X3.get();
                Context context5 = p28Var.c.b;
                io6 io6Var4 = (io6) p28Var.M2.get();
                wxcVar.getClass();
                io6Var4.getClass();
                return new e1r(context5, wxcVar, io6Var4);
            case 471:
                return new c9w((dte) p28Var.U9.get());
            case 472:
                return new dte(p28Var.h0(), (s9) p28Var.V2.get(), (gjr) p28Var.P8.get(), (vwe) p28Var.S9.get(), (uye) p28Var.T9.get(), (ioe) p28Var.L8.get());
            case 473:
                return vwe.a;
            case 474:
                return new uye(p28Var.T0());
            case 475:
                c66 c66Var5 = p28Var.a;
                g0r g0rVar4 = (g0r) p28Var.A2.get();
                cn3.D(g0rVar4);
                return g0rVar4;
            case 476:
                c66 c66Var6 = p28Var.i0;
                return (lda) rr4.e((yct) p28Var.Y9.get(), lda.class);
            case 477:
                c56 c56Var2 = p28Var.q;
                Context context6 = p28Var.c.b;
                OkHttpClient okHttpClient2 = (OkHttpClient) p28Var.X9.get();
                Gson gson2 = (Gson) p28Var.F3.get();
                okHttpClient2.getClass();
                gson2.getClass();
                return c56.c(okHttpClient2, context6, gson2);
            case 478:
                cgg cggVarB4 = p28Var.b2();
                b00 b00VarB = p28Var.b();
                cggVarB4.getClass();
                return b00VarB.a(cggVarB4, true, true, HttpClientName.OkHttpClientCallTimeout);
            case 479:
                dwx dwxVar5 = p28Var.n;
                haj hajVar = (haj) p28Var.V6.get();
                ofy ofyVar2 = (ofy) p28Var.c3.get();
                ofyVar2.getClass();
                ov3 ov3Var = new ov3();
                new qyx((byte) 2);
                new ofj((byte) 28);
                k930 k930Var = new k930((byte) 3);
                tfj tfjVarA = ofyVar2.a();
                tfjVarA.getClass();
                rt60 rt60Var = new rt60();
                rt60Var.b = ov3Var;
                rt60Var.c = k930Var;
                rt60Var.d = tfjVarA;
                hajVar.getClass();
                return new dab(hajVar, rt60Var);
            case 480:
                c56 c56Var3 = p28Var.j0;
                jpi jpiVar = (jpi) p28Var.a6.get();
                o120 o120Var = (o120) p28Var.ba.get();
                io6 io6Var5 = (io6) p28Var.M2.get();
                py10 py10Var = (py10) p28Var.ca.get();
                IAllTrailsService iAllTrailsService2 = (IAllTrailsService) p28Var.T3.get();
                o0j o0jVar = (o0j) p28Var.O8.get();
                oqh oqhVar = (oqh) p28Var.f6.get();
                ofy ofyVar3 = (ofy) p28Var.c3.get();
                s9 s9Var3 = (s9) p28Var.V2.get();
                k8r k8rVar = (k8r) p28Var.b6.get();
                pyx pyxVar = (pyx) p28Var.g4.get();
                jpiVar.getClass();
                o120Var.getClass();
                io6Var5.getClass();
                py10Var.getClass();
                iAllTrailsService2.getClass();
                oqhVar.getClass();
                ofyVar3.getClass();
                k8rVar.getClass();
                pyxVar.getClass();
                return new p320(jpiVar, o120Var, io6Var5, py10Var, iAllTrailsService2, o0jVar, oqhVar, ofyVar3, s9Var3, k8rVar, pyxVar);
            case 481:
                c56 c56Var4 = p28Var.j0;
                cpi cpiVar = (cpi) p28Var.h3.get();
                ofy ofyVar4 = (ofy) p28Var.c3.get();
                io6 io6Var6 = (io6) p28Var.M2.get();
                cpiVar.getClass();
                ofyVar4.getClass();
                io6Var6.getClass();
                return new o120(((v78) cpiVar).d.U(), ofyVar4, io6Var6);
            case 482:
                fv5 fv5Var2 = p28Var.m;
                UserDatabase userDatabase = (UserDatabase) p28Var.d3.get();
                userDatabase.getClass();
                py10 py10VarT = userDatabase.T();
                cn3.D(py10VarT);
                return py10VarT;
            case 483:
                return new xyb((hm2) p28Var.U2.get(), (sfk) p28Var.E5.get(), (v1k) p28Var.s5.get(), (cgn) p28Var.Y4.get(), (j1k) p28Var.f5.get(), p28Var.f0(), (mlw) p28Var.H5.get());
            case 484:
                return new ao6((yza) p28Var.y4.get(), (rca) p28Var.fa.get(), p28Var.z(), (tfj) p28Var.D2.get(), (io6) p28Var.M2.get(), (w4u) p28Var.ga.get());
            case 485:
                mr5 mr5Var = p28Var.m0;
                return (rca) rr4.e((yct) p28Var.R4.get(), rca.class);
            case 486:
                return new w4u((g4y) p28Var.I3.get(), (k98) p28Var.o3.get(), (tfj) p28Var.D2.get());
            case 487:
                return new h64((s0o) p28Var.N3.get(), (ymx) p28Var.ia.get(), (xmx) p28Var.J8.get());
            case 488:
                return new hnx((xmx) p28Var.J8.get(), (dte) p28Var.U9.get(), (bte) p28Var.v7.get(), (tfj) p28Var.D2.get(), new j9t((ote) p28Var.N8.get()), new hys((dte) p28Var.U9.get(), (ote) p28Var.N8.get(), (s9) p28Var.V2.get()));
            case 489:
                c56 c56Var5 = p28Var.j0;
                io6 io6Var7 = (io6) p28Var.l3.get();
                io6Var7.getClass();
                return new ky10(io6Var7);
            case 490:
                c56 c56Var6 = p28Var.n0;
                return new xak();
            case 491:
                pk5 pk5Var3 = p28Var.S;
                Object systemService = p28Var.c.b.getSystemService("sensor");
                systemService.getClass();
                return (SensorManager) systemService;
            case 492:
                pk5 pk5Var4 = p28Var.S;
                Object systemService2 = p28Var.c.b.getSystemService("window");
                systemService2.getClass();
                return (WindowManager) systemService2;
            case 493:
                return new faj((daj) p28Var.U6.get(), p28Var.m0(), (ofy) p28Var.c3.get());
            case 494:
                return new lhg();
            case 495:
                return new m();
            case 496:
                ss4 ss4Var = p28Var.q0;
                return (n6g) rr4.e((yct) p28Var.P3.get(), n6g.class);
            case 497:
                return new yti((gvi) p28Var.a7.get(), p28Var.e1(), (j4d) p28Var.N2.get(), p28Var.P1(), (NotificationManagerCompat) p28Var.g5.get(), (kti) p28Var.sa.get(), (AlarmManager) p28Var.ta.get(), (hz0) p28Var.T2.get(), (to6) p28Var.L2.get(), p28Var.c.b, (ofy) p28Var.c3.get());
            case 498:
                return new kti(p28Var.c.b);
            case 499:
                c56 c56Var7 = p28Var.M;
                Object systemService3 = p28Var.c.b.getSystemService("alarm");
                AlarmManager alarmManager = systemService3 instanceof AlarmManager ? (AlarmManager) systemService3 : null;
                if (alarmManager != null) {
                    return alarmManager;
                }
                k530.f("Critical error: Alarm Manager not found");
                return null;
            default:
                r82.g(s);
                return null;
        }
    }

    public final Object e() {
        byte b = 1;
        p28 p28Var = this.a;
        short s = this.b;
        switch (s) {
            case 500:
                qyx qyxVar = p28Var.r0;
                return new a8e();
            case 501:
                return new gaj((daj) p28Var.U6.get(), (ofy) p28Var.c3.get());
            case 502:
                c66 c66Var = p28Var.i0;
                return (mda) rr4.e((yct) p28Var.R4.get(), mda.class);
            case 503:
                dwx dwxVar = p28Var.n;
                return new h3v((c3v) p28Var.ya.get(), (tfj) p28Var.D2.get());
            case 504:
                v78 v78Var = (v78) p28Var.h3.get();
                v78Var.getClass();
                c3v c3vVarM = v78Var.d.M();
                c3vVarM.getClass();
                return c3vVarM;
            case 505:
                hct hctVar = p28Var.s0;
                return (coc) rr4.e((yct) p28Var.Aa.get(), coc.class);
            case 506:
                hct hctVar2 = p28Var.s0;
                Context context = p28Var.c.b;
                OkHttpClient okHttpClient = (OkHttpClient) p28Var.w4.get();
                Gson gson = (Gson) p28Var.F3.get();
                okHttpClient.getClass();
                gson.getClass();
                m930 m930Var = new m930((byte) 10);
                m930Var.b = okHttpClient;
                ri1.a.getClass();
                m930Var.d(ri1.a(context));
                ((ArrayList) m930Var.d).add(s8f.c(gson));
                m930Var.a(new ke5(b));
                return m930Var.e();
            case 507:
                hct hctVar3 = p28Var.s0;
                a5j a5jVar = new a5j();
                a5jVar.a = vlc.c.INSTANCE;
                return a5jVar;
            case 508:
                c56 c56Var = p28Var.R;
                p56 p56Var = (p56) p28Var.h6.get();
                hm2 hm2VarK = p28Var.k();
                q0b q0bVar = tvu.a;
                cn3.D(q0bVar);
                gif gifVar = tvu.e;
                cn3.D(gifVar);
                io6 io6Var = (io6) p28Var.M2.get();
                p56Var.getClass();
                io6Var.getClass();
                return new o16(p56Var, hm2VarK, q0bVar, gifVar, io6Var);
            case 509:
                w2l w2lVar = p28Var.t0;
                to6 to6Var = (to6) p28Var.L2.get();
                io6 io6Var2 = (io6) p28Var.l3.get();
                g4y g4yVar = (g4y) p28Var.I3.get();
                to6Var.getClass();
                io6Var2.getClass();
                g4yVar.getClass();
                return new b01(to6Var, io6Var2, g4yVar);
            case 510:
                dwx dwxVar2 = p28Var.n;
                s0o s0oVar = (s0o) p28Var.N3.get();
                cdo cdoVar = (cdo) p28Var.j6.get();
                to6 to6Var2 = (to6) p28Var.L2.get();
                s0oVar.getClass();
                cdoVar.getClass();
                to6Var2.getClass();
                return new tr10(s0oVar, cdoVar, to6Var2);
            case 511:
                return new ldj((wic) p28Var.Ia.get(), (ofy) p28Var.c3.get());
            case 512:
                return new wic((hz0) p28Var.T2.get(), (b01) p28Var.Ea.get(), (rz0) p28Var.Ha.get(), (Gson) p28Var.M0.get(), p28Var.k(), (a5j) p28Var.Ca.get());
            case 513:
                rz0 rz0Var = new rz0();
                rz0Var.a = (jnc) p28Var.Ga.get();
                return rz0Var;
            case SyslogConstants.SYSLOG_PORT /* 514 */:
                return new jnc();
            case 515:
                return new ydk((to6) p28Var.L2.get());
            case 516:
                c56 c56Var2 = p28Var.u0;
                zzr zzrVar = (zzr) p28Var.Ma.get();
                zzrVar.getClass();
                return new b0s(zzrVar);
            case 517:
                c56 c56Var3 = p28Var.u0;
                return (zzr) rr4.e((yct) p28Var.La.get(), zzr.class);
            case 518:
                c56 c56Var4 = p28Var.u0;
                Context context2 = p28Var.c.b;
                OkHttpClient okHttpClient2 = (OkHttpClient) p28Var.w4.get();
                Gson gson2 = (Gson) p28Var.F3.get();
                okHttpClient2.getClass();
                gson2.getClass();
                m930 m930Var2 = new m930((byte) 10);
                m930Var2.b = okHttpClient2;
                ri1.a.getClass();
                m930Var2.d(ri1.a(context2));
                ((ArrayList) m930Var2.d).add(s8f.c(gson2));
                m930Var2.a(new ke5(b));
                return m930Var2.e();
            case 519:
                c66 c66Var2 = p28Var.p;
                return (nq00) rr4.e((yct) p28Var.P3.get(), nq00.class);
            case 520:
                c56 c56Var5 = p28Var.R;
                p56 p56Var2 = (p56) p28Var.h6.get();
                hm2 hm2VarK2 = p28Var.k();
                qhg qhgVar = (qhg) p28Var.h3.get();
                q0b q0bVar2 = tvu.a;
                cn3.D(q0bVar2);
                io6 io6Var3 = (io6) p28Var.M2.get();
                to6 to6Var3 = (to6) p28Var.L2.get();
                zk60 zk60VarW = p28Var.w();
                p56Var2.getClass();
                qhgVar.getClass();
                io6Var3.getClass();
                to6Var3.getClass();
                return new uhg(p56Var2, hm2VarK2, qhgVar, q0bVar2, io6Var3, to6Var3, zk60VarW);
            case 521:
                dwx dwxVar3 = p28Var.n;
                ydn ydnVar = (ydn) p28Var.Qa.get();
                io6 io6Var4 = (io6) p28Var.M2.get();
                q0b q0bVar3 = tvu.a;
                cn3.D(q0bVar3);
                hm2 hm2Var = (hm2) p28Var.U2.get();
                s0o s0oVar2 = (s0o) p28Var.N3.get();
                ene eneVar = (ene) p28Var.u4.get();
                ydnVar.getClass();
                io6Var4.getClass();
                hm2Var.getClass();
                s0oVar2.getClass();
                eneVar.getClass();
                return new aen(ydnVar, io6Var4, q0bVar3, hm2Var, s0oVar2, eneVar);
            case 522:
                c66 c66Var3 = p28Var.p;
                return (ydn) rr4.e((yct) p28Var.P3.get(), ydn.class);
            case 523:
                p28Var.getClass();
                return new RetryBandwidthConnectionUseCaseImpl(new BandwidthRetryPingImpl((ofy) p28Var.c3.get(), (io6) p28Var.M2.get()), (d03) p28Var.w3.get(), (rmj) p28Var.t3.get(), (ene) p28Var.u4.get(), (hz0) p28Var.T2.get());
            case 524:
                jy9 jy9Var = p28Var.d;
                hz0 hz0Var = (hz0) p28Var.T2.get();
                hz0Var.getClass();
                return new t5z(hz0Var);
            case 525:
                return new kxe(p28Var.s2(), (tfj) p28Var.D2.get());
            case 526:
                return new wde((io6) p28Var.M2.get(), (yza) p28Var.y4.get(), (s9) p28Var.V2.get(), p28Var.A0(), (ofy) p28Var.c3.get(), (yov) p28Var.Ua.get(), (zov) p28Var.Va.get(), (w4u) p28Var.ga.get(), (Gson) p28Var.F3.get());
            case 527:
                return t58.q(p28Var.l0, (yct) p28Var.P3.get());
            case 528:
                return t58.r(p28Var.l0, (yct) p28Var.R4.get());
            case 529:
                fv5 fv5Var = p28Var.m;
                UserDatabase userDatabase = (UserDatabase) p28Var.d3.get();
                userDatabase.getClass();
                zk zkVarZ = userDatabase.z();
                cn3.D(zkVarZ);
                return zkVarZ;
            case 530:
                s7x s7xVar = p28Var.v0;
                k98 k98Var = (k98) p28Var.o3.get();
                hm2 hm2Var2 = (hm2) p28Var.k3.get();
                Gson gson3 = (Gson) p28Var.M0.get();
                k98Var.getClass();
                gson3.getClass();
                return new l720(k98Var, hm2Var2, gson3);
            case 531:
                c66 c66Var4 = p28Var.p;
                return (v720) rr4.e((yct) p28Var.P3.get(), v720.class);
            case 532:
                return new fd30((xpv) p28Var.bb.get(), (ic30) p28Var.cb.get(), (fe30) p28Var.db.get(), (yza) p28Var.y4.get(), (ofy) p28Var.c3.get());
            case 533:
                return (xpv) rr4.e((yct) p28Var.R4.get(), xpv.class);
            case 534:
                return new ic30();
            case 535:
                return new fe30();
            case 536:
                c66 c66Var5 = p28Var.h0;
                ydn ydnVar2 = (ydn) p28Var.Qa.get();
                yza yzaVar = (yza) p28Var.y4.get();
                ydnVar2.getClass();
                yzaVar.getClass();
                return new jkk(ydnVar2, yzaVar);
            case 537:
                return new ru4();
            case 538:
                c66 c66Var6 = p28Var.p;
                return (gy10) rr4.e((yct) p28Var.P3.get(), gy10.class);
            case 539:
                c66 c66Var7 = p28Var.p;
                return (b0h) rr4.e((yct) p28Var.P3.get(), b0h.class);
            case 540:
                c66 c66Var8 = p28Var.p;
                return (ow4) rr4.e((yct) p28Var.P3.get(), ow4.class);
            case 541:
                ug5 ug5Var = p28Var.D;
                cgn cgnVar = (cgn) p28Var.Y4.get();
                cgnVar.getClass();
                return cgnVar;
            case 542:
                return new igi(p28Var.n0(), new tuc(p28Var.c.b, (b9n) p28Var.h5.get(), (u8h) p28Var.p4.get()), (hz0) p28Var.T2.get(), p28Var.q0(), new ho4());
            case 543:
                sju sjuVar = p28Var.w0;
                return (mna) rr4.e((yct) p28Var.R4.get(), mna.class);
            case 544:
                c66 c66Var9 = p28Var.P;
                gtt gttVar = (gtt) p28Var.sb.get();
                gttVar.getClass();
                return gttVar;
            case 545:
                return new gtt((ost) p28Var.nb.get(), (wsc) p28Var.ob.get(), (ssc) p28Var.pb.get(), (m7j) p28Var.Y5.get(), (b7j) p28Var.l6.get(), (pyx) p28Var.g4.get(), (tgt) p28Var.rb.get(), (jft) p28Var.F4.get(), (io6) p28Var.M2.get());
            case 546:
                c66 c66Var10 = p28Var.p;
                return (ost) rr4.e((yct) p28Var.P3.get(), ost.class);
            case 547:
                return new wsc((ost) p28Var.nb.get(), (jft) p28Var.F4.get(), (i710) p28Var.k6.get(), new mr5(), (b7j) p28Var.l6.get());
            case 548:
                return new ssc((ost) p28Var.nb.get(), (jft) p28Var.F4.get());
            case 549:
                dwx dwxVar4 = p28Var.n;
                tgt tgtVar = (tgt) p28Var.qb.get();
                tgtVar.getClass();
                return tgtVar;
            case 550:
                dwx dwxVar5 = p28Var.n;
                p56 p56Var3 = (p56) p28Var.h6.get();
                tr10 tr10Var = (tr10) p28Var.Fa.get();
                hm2 hm2Var3 = (hm2) p28Var.U2.get();
                cdo cdoVar2 = (cdo) p28Var.j6.get();
                to6 to6Var4 = (to6) p28Var.L2.get();
                io6 io6Var5 = (io6) p28Var.M2.get();
                p56Var3.getClass();
                tr10Var.getClass();
                hm2Var3.getClass();
                cdoVar2.getClass();
                to6Var4.getClass();
                io6Var5.getClass();
                return new tgt(p56Var3, tr10Var, hm2Var3, cdoVar2, to6Var4, io6Var5);
            case 551:
                return new dti((gvi) p28Var.a7.get(), (Resources) p28Var.J2.get(), (ofy) p28Var.c3.get(), (to6) p28Var.L2.get());
            case 552:
                c66 c66Var11 = p28Var.i0;
                return (h1h) rr4.e((yct) p28Var.P3.get(), h1h.class);
            case 553:
                jy9 jy9Var2 = p28Var.d;
                ofy ofyVar = (ofy) p28Var.c3.get();
                hz0 hz0Var2 = (hz0) p28Var.T2.get();
                s0o s0oVar3 = (s0o) p28Var.N3.get();
                ofyVar.getClass();
                hz0Var2.getClass();
                s0oVar3.getClass();
                return new v7b(ofyVar, hz0Var2, s0oVar3);
            case 554:
                return new ncj((ofy) p28Var.c3.get(), (io6) p28Var.M2.get());
            case 555:
                c66 c66Var12 = p28Var.i0;
                return (tia) rr4.e((yct) p28Var.R4.get(), tia.class);
            case 556:
                c66 c66Var13 = p28Var.i0;
                return (yma) rr4.e((yct) p28Var.R4.get(), yma.class);
            case 557:
                l3s l3sVar = new l3s();
                nn3.Companion.getClass();
                return n3s.a[mn3.a().ordinal()] == 1 ? new m3s() : l3sVar;
            case 558:
                return new ptb();
            case 559:
                return new xry((zry) p28Var.Cb.get(), (ofy) p28Var.c3.get());
            case 560:
                return new zry((ozq) p28Var.u3.get());
            case 561:
                sx5 sx5Var = p28Var.e0;
                return (vpv) rr4.e((yct) p28Var.R4.get(), vpv.class);
            case 562:
                return new k1d((wbb) p28Var.Fb.get());
            case 563:
                g0r g0rVar = (g0r) p28Var.A2.get();
                g0rVar.getClass();
                return new wbb(g0rVar);
            case 564:
                sx5 sx5Var2 = p28Var.e0;
                npv npvVar = (npv) p28Var.Hb.get();
                yza yzaVar2 = (yza) p28Var.y4.get();
                ofy ofyVar2 = (ofy) p28Var.c3.get();
                String strQ1 = p28Var.q1();
                sor sorVar = (sor) p28Var.Ib.get();
                npvVar.getClass();
                yzaVar2.getClass();
                ofyVar2.getClass();
                sorVar.getClass();
                return new dpr(npvVar, yzaVar2, ofyVar2, strQ1, sorVar);
            case 565:
                sx5 sx5Var3 = p28Var.e0;
                return (npv) rr4.e((yct) p28Var.R4.get(), npv.class);
            case 566:
                return new sor((tfj) p28Var.D2.get(), p28Var.c.b);
            case 567:
                c66 c66Var14 = p28Var.o0;
                return new l6k();
            case 568:
                pk5 pk5Var = p28Var.S;
                Context context3 = p28Var.c.b;
                to6 to6Var5 = (to6) p28Var.L2.get();
                to6Var5.getClass();
                return new gke(context3, to6Var5);
            case 569:
                return new ctx();
            case 570:
                c66 c66Var15 = p28Var.i0;
                return (sia) rr4.e((yct) p28Var.R4.get(), sia.class);
            case 571:
                c66 c66Var16 = p28Var.i0;
                return (aja) rr4.e((yct) p28Var.R4.get(), aja.class);
            case 572:
                return new w5s();
            case 573:
                return new kdp(p28Var.Y0(), p28Var.U(), p28Var.l2(), (g4y) p28Var.I3.get(), (ofy) p28Var.c3.get(), (io6) p28Var.M2.get());
            case 574:
                sx5 sx5Var4 = p28Var.e0;
                return new fko();
            case 575:
                nv5 nv5Var = p28Var.x0;
                return (bov) rr4.e((yct) p28Var.R4.get(), bov.class);
            case 576:
                nv5 nv5Var2 = p28Var.x0;
                return (gma) rr4.e((yct) p28Var.Ub.get(), gma.class);
            case 577:
                c56 c56Var6 = p28Var.q;
                Context context4 = p28Var.c.b;
                OkHttpClient okHttpClient3 = (OkHttpClient) p28Var.Tb.get();
                u8h u8hVar = (u8h) p28Var.p4.get();
                okHttpClient3.getClass();
                u8hVar.getClass();
                m930 m930Var3 = new m930((byte) 10);
                m930Var3.b = okHttpClient3;
                ri1.a.getClass();
                m930Var3.d(ri1.a(context4));
                Pattern pattern = usk.e;
                ((ArrayList) m930Var3.d).add(v5g.F(u8hVar, eo1.s(HttpHeaders.Values.APPLICATION_JSON)));
                return m930Var3.e();
            case 578:
                cgg cggVarB2 = p28Var.b2();
                b00 b00VarB = p28Var.b();
                cggVarB2.getClass();
                return b00VarB.a(cggVarB2, false, false, HttpClientName.OkHttpClientNoRedirect);
            case 579:
                pk5 pk5Var2 = p28Var.S;
                Context context5 = p28Var.c.b;
                lri lriVar = (lri) p28Var.Wb.get();
                zt9 zt9VarP1 = p28Var.P1();
                sfk sfkVar = (sfk) p28Var.E5.get();
                gvi gviVar = (gvi) p28Var.a7.get();
                pui puiVarE1 = p28Var.e1();
                yti ytiVar = (yti) p28Var.ua.get();
                pcz pczVar = (pcz) p28Var.Q7.get();
                ivi iviVar = (ivi) p28Var.Xb.get();
                to6 to6Var6 = (to6) p28Var.L2.get();
                io6 io6Var6 = (io6) p28Var.M2.get();
                tfj tfjVar = (tfj) p28Var.D2.get();
                lriVar.getClass();
                sfkVar.getClass();
                gviVar.getClass();
                ytiVar.getClass();
                pczVar.getClass();
                iviVar.getClass();
                to6Var6.getClass();
                io6Var6.getClass();
                return new kxi(context5, lriVar, zt9VarP1, sfkVar, gviVar, puiVarE1, ytiVar, pczVar, iviVar, to6Var6, io6Var6, tfjVar);
            case 580:
                return new lri((j4d) p28Var.N2.get());
            case 581:
                return new ivi(il9.a(p28Var.h7), (ofy) p28Var.c3.get());
            case 582:
                return new yre(p28Var.t0(), (mme) p28Var.Zb.get(), (ure) p28Var.ac.get());
            case 583:
                return new mme(p28Var.R());
            case 584:
                return new ure();
            case 585:
                ir5 ir5Var = p28Var.p0;
                return new g0d();
            case 586:
                return new ng4((u8h) p28Var.p4.get());
            case 587:
                fv5 fv5Var2 = p28Var.y0;
                return (sga) rr4.e((yct) p28Var.R4.get(), sga.class);
            case 588:
                hw5 hw5Var = p28Var.z0;
                return (kpv) rr4.e((yct) p28Var.R4.get(), kpv.class);
            case 589:
                return new bzt((hz0) p28Var.T2.get(), new un8((pcz) p28Var.Q7.get()));
            case 590:
                pk5 pk5Var3 = p28Var.S;
                pcz pczVar2 = (pcz) p28Var.Q7.get();
                pczVar2.getClass();
                return pczVar2;
            case 591:
                x7s x7sVar = (x7s) p28Var.hc.get();
                h210 h210Var = (h210) p28Var.jc.get();
                to6 to6Var7 = (to6) p28Var.L2.get();
                io6 io6Var7 = (io6) p28Var.l3.get();
                yif yifVar = (yif) p28Var.y7.get();
                kvf kvfVarU1 = p28Var.u1();
                yif yifVar2 = (yif) p28Var.y7.get();
                w110 w110VarZ2 = p28Var.z2();
                dwe dweVar = new dwe((j6b) p28Var.r3.get(), (byte) 1);
                yifVar2.getClass();
                mxt mxtVar = new mxt();
                mxtVar.b = yifVar2;
                mxtVar.c = w110VarZ2;
                mxtVar.d = dweVar;
                return new r110(x7sVar, h210Var, to6Var7, io6Var7, yifVar, kvfVarU1, mxtVar, new dwe((j6b) p28Var.r3.get(), (byte) 1), (kpe) p28Var.kc.get());
            case 592:
                return new h210((fgr) p28Var.ic.get());
            case 593:
                return new fgr(p28Var.L());
            case 594:
                return new kpe((yif) p28Var.y7.get(), (bte) p28Var.v7.get());
            case 595:
                pk5 pk5Var4 = p28Var.A0;
                j4d j4dVar = (j4d) p28Var.N2.get();
                j4dVar.getClass();
                return new ede(j4dVar);
            case 596:
                return new odz(p28Var.c.b, (to6) p28Var.L2.get(), (io6) p28Var.M2.get(), p28Var.P1(), (hm2) p28Var.k3.get(), new SimpleRecorderContentUseCase((SimpleRecorderContentManager) p28Var.nc.get()), (sb10) p28Var.oc.get(), p28Var.l(), p28Var.p0(), (Resources) p28Var.J2.get(), (s9) p28Var.V2.get(), new j3h((byte) 24), new unm(p28Var.c.b, (r110) p28Var.lc.get(), new ez6((hgc) p28Var.r3.get(), (byte) 9)), (xzn) p28Var.pc.get());
            case 597:
                pk5 pk5Var5 = p28Var.S;
                r7s r7sVar = (r7s) p28Var.d7.get();
                r7sVar.getClass();
                return r7sVar;
            case 598:
                dwx dwxVar6 = p28Var.n;
                ba20 ba20Var = (ba20) p28Var.U3.get();
                ba20Var.getClass();
                return ba20Var;
            case 599:
                return new xzn();
            default:
                r82.g(s);
                return null;
        }
    }

    @Override // defpackage.eor
    public final Object get() {
        short s = this.b;
        int i = s / 100;
        byte b = 28;
        byte b2 = 20;
        byte b3 = 1;
        byte b4 = 10;
        byte b5 = 0;
        p28 p28Var = this.a;
        switch (i) {
            case 0:
                byte b6 = 5;
                byte b7 = 15;
                byte b8 = 17;
                byte b9 = 14;
                byte b10 = 4;
                byte b11 = 23;
                byte b12 = 2;
                byte b13 = 22;
                byte b14 = 3;
                byte b15 = HttpConstants.CR;
                switch (s) {
                    case 0:
                        c66 c66Var = p28Var.a;
                        Gson gsonCreate = new GsonBuilder().serializeSpecialFloatingPointValues().create();
                        cn3.D(gsonCreate);
                        return gsonCreate;
                    case 1:
                        return new yz7(p28Var, b15);
                    case 2:
                        return new yz7(p28Var, (byte) 24);
                    case 3:
                        return new mx7(p28Var, (byte) 8);
                    case 4:
                        return new mx7(p28Var, (byte) 9);
                    case 5:
                        return new mx7(p28Var, (byte) 11);
                    case 6:
                        return new mx7(p28Var, b11);
                    case 7:
                        return new y18(p28Var, (byte) 7);
                    case 8:
                        return new y18(p28Var, b15);
                    case 9:
                        return new y18(p28Var, b8);
                    case 10:
                        return new y18(p28Var, (byte) 18);
                    case 11:
                        return new y18(p28Var, b2);
                    case 12:
                        return new o18(b5);
                    case 13:
                        return new mx7(p28Var, (byte) 26);
                    case 14:
                        return new y18(p28Var, (byte) 25);
                    case 15:
                        return new mx7(p28Var, b10);
                    case 16:
                        return new mx7(p28Var, (byte) 6);
                    case 17:
                        return new mx7(p28Var, (byte) 7);
                    case 18:
                        return new yz7(p28Var, (byte) 6);
                    case 19:
                        return new mx7(p28Var, b9);
                    case 20:
                        return new mx7(p28Var, (byte) 16);
                    case 21:
                        return new mx7(p28Var, (byte) 21);
                    case 22:
                        return new yz7(p28Var, (byte) 7);
                    case 23:
                        return new mx7(p28Var, b6);
                    case 24:
                        return new mx7(p28Var, b4);
                    case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                        return new mx7(p28Var, (byte) 12);
                    case ct10.CITYID_FIELD_NUMBER /* 26 */:
                        return new mx7(p28Var, b15);
                    case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                        return new mx7(p28Var, b7);
                    case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                        return new mx7(p28Var, (byte) 24);
                    case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                        return new mx7(p28Var, (byte) 25);
                    case 30:
                        return new yz7(p28Var, b10);
                    case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                        return new yz7(p28Var, (byte) 11);
                    case 32:
                        return new yz7(p28Var, (byte) 12);
                    case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                        return new yz7(p28Var, (byte) 26);
                    case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                        return new y18(p28Var, b12);
                    case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                        return new y18(p28Var, (byte) 11);
                    case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                        return new y18(p28Var, (byte) 19);
                    case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                        return new y18(p28Var, (byte) 21);
                    case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                        return new y18(p28Var, b13);
                    case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                        return new yz7(p28Var, (byte) 27);
                    case 40:
                        return new y18(p28Var, (byte) 24);
                    case 41:
                        return new mx7(p28Var, (byte) 27);
                    case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                        return new mx7(p28Var, (byte) 28);
                    case ct10.UUID_FIELD_NUMBER /* 43 */:
                        return new mx7(p28Var, (byte) 29);
                    case 44:
                        return new yz7(p28Var, b3);
                    case 45:
                        return new yz7(p28Var, b5);
                    case 46:
                        return new yz7(p28Var, b14);
                    case 47:
                        return new yz7(p28Var, (byte) 8);
                    case 48:
                        return new yz7(p28Var, b9);
                    case 49:
                        return new yz7(p28Var, (byte) 16);
                    case 50:
                        return new yz7(p28Var, (byte) 18);
                    case 51:
                        return new yz7(p28Var, (byte) 19);
                    case 52:
                        return new yz7(p28Var, b2);
                    case 53:
                        return new yz7(p28Var, b13);
                    case 54:
                        return new yz7(p28Var, (byte) 21);
                    case 55:
                        return new f48(p28Var);
                    case SyslogConstants.LOG_NEWS /* 56 */:
                        return new yz7(p28Var, b11);
                    case 57:
                        return new yz7(p28Var, (byte) 25);
                    case 58:
                        return new yz7(p28Var, (byte) 28);
                    case 59:
                        return new yz7(p28Var, (byte) 29);
                    case MapView.DEFAULT_FPS /* 60 */:
                        return new y18(p28Var, b5);
                    case 61:
                        return new y18(p28Var, b3);
                    case 62:
                        return new y18(p28Var, b14);
                    case 63:
                        return new y18(p28Var, (byte) 6);
                    case 64:
                        return new y18(p28Var, (byte) 16);
                    case 65:
                        return new yz7(p28Var, (byte) 9);
                    case 66:
                        return new mx7(p28Var, b14);
                    case 67:
                        return new mx7(p28Var, b3);
                    case 68:
                        return new y18(p28Var, (byte) 8);
                    case 69:
                        return new mx7(p28Var, b12);
                    case CoreConstants.OOS_RESET_FREQUENCY /* 70 */:
                        return new y18(p28Var, (byte) 9);
                    case 71:
                        return new y18(p28Var, (byte) 12);
                    case SyslogConstants.LOG_CRON /* 72 */:
                        return new y18(p28Var, (byte) 26);
                    case 73:
                        return new y18(p28Var, (byte) 27);
                    case 74:
                        return new y18(p28Var, (byte) 28);
                    case 75:
                        return new y18(p28Var, b6);
                    case 76:
                        return new yz7(p28Var, b4);
                    case 77:
                        return new y18(p28Var, b7);
                    case 78:
                        return new mx7(p28Var, (byte) 18);
                    case 79:
                        return new mx7(p28Var, (byte) 19);
                    case SyslogConstants.LOG_AUTHPRIV /* 80 */:
                        return new mx7(p28Var, b2);
                    case 81:
                        return new yz7(p28Var, b6);
                    case 82:
                        return new yz7(p28Var, b7);
                    case 83:
                        return new yz7(p28Var, b8);
                    case 84:
                        return new mx7(p28Var, b8);
                    case 85:
                        return new y18(p28Var, b9);
                    case 86:
                        return new y18(p28Var, b10);
                    case 87:
                        return new y18(p28Var, b11);
                    case SyslogConstants.LOG_FTP /* 88 */:
                        return new mx7(p28Var, b5);
                    case 89:
                        return new yz7(p28Var, b12);
                    case 90:
                        return new y18(p28Var, b4);
                    case 91:
                        return new zif(p28Var.h0(), (pgc) p28Var.x7.get());
                    case 92:
                        g0r g0rVar = (g0r) p28Var.A2.get();
                        x1f x1fVar = (x1f) p28Var.B2.get();
                        wvh wvhVarA = il9.a(p28Var.h3);
                        wvh wvhVarA2 = il9.a(p28Var.W3);
                        s39 s39Var = new s39((byte) 3);
                        q0b q0bVar = tvu.a;
                        cn3.D(q0bVar);
                        return new hm2(g0rVar, x1fVar, wvhVarA, wvhVarA2, s39Var, q0bVar, new s39(il9.a(p28Var.R2), (to6) p28Var.L2.get()), new zp4(p28Var.c.b), il9.a(p28Var.k7), il9.a(p28Var.l7), il9.a(p28Var.r7), (tfj) p28Var.D2.get(), il9.a(p28Var.s7), il9.a(p28Var.t7));
                    case 93:
                        c66 c66Var2 = p28Var.a;
                        return new g0r((SharedPreferences) p28Var.z2.get(), p28Var.c.b.getResources());
                    case 94:
                        c66 c66Var3 = p28Var.a;
                        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(p28Var.c.b);
                        cn3.D(defaultSharedPreferences);
                        return defaultSharedPreferences;
                    case 95:
                        return new x1f(p28Var.c.b);
                    case SyslogConstants.LOG_NTP /* 96 */:
                        c66 c66Var4 = p28Var.a;
                        UserDatabase userDatabase = (UserDatabase) p28Var.d3.get();
                        Gson gson = (Gson) p28Var.M0.get();
                        vlf vlfVar = new vlf(b13);
                        DatabaseUserContent databaseUserContent = (DatabaseUserContent) p28Var.e3.get();
                        l3t l3tVar = new l3t();
                        return new v78(p28Var.c.b, userDatabase, gson, vlfVar, databaseUserContent.z(), l3tVar, p28Var.i3, p28Var.j3);
                    case 97:
                        c66 c66Var5 = p28Var.a;
                        UserDatabase userDatabaseH = d3j.H(p28Var.c.b, (g0r) p28Var.A2.get(), (ofy) p28Var.c3.get());
                        cn3.D(userDatabaseH);
                        return userDatabaseH;
                    case 98:
                        jy9 jy9Var = p28Var.d;
                        tfj tfjVar = (tfj) p28Var.D2.get();
                        hz0 hz0Var = (hz0) p28Var.T2.get();
                        xi50 xi50Var = new xi50((s9) p28Var.V2.get());
                        zpe zpeVar = (zpe) p28Var.X2.get();
                        ype ypeVar = (ype) p28Var.Y2.get();
                        s9 s9Var = (s9) p28Var.V2.get();
                        id8 id8Var = (id8) p28Var.a3.get();
                        m45 m45Var = new m45(p28Var.c.b, HttpConstants.CR);
                        v9 v9VarH0 = p28Var.h0();
                        fvw fvwVar = (fvw) p28Var.b3.get();
                        to6 to6Var = (to6) p28Var.L2.get();
                        io6 io6Var = (io6) p28Var.M2.get();
                        hz0Var.getClass();
                        zpeVar.getClass();
                        ypeVar.getClass();
                        id8Var.getClass();
                        fvwVar.getClass();
                        to6Var.getClass();
                        io6Var.getClass();
                        sl5 sl5Var = new sl5(tfjVar, hz0Var);
                        sl5Var.b(new f8a(xi50Var, zpeVar, ypeVar, tfjVar));
                        f8a f8aVar = new f8a(tfjVar, zpeVar, ypeVar, s9Var, fvwVar);
                        sl5Var.b(f8aVar);
                        sl5Var.b(new i7a(f8aVar));
                        sl5Var.b(new vfj(tfjVar));
                        sl5Var.b(new vz0(tfjVar, hz0Var));
                        sl5Var.b(new i7a());
                        nn3.Companion.getClass();
                        if (mn3.a().hasDebugDrawer()) {
                            sl5Var.b(new ed8(id8Var, m45Var, to6Var, io6Var, s9Var, v9VarH0));
                            qfj qfjVar = qfj.INFO;
                            sl5Var.b(new lgj(new anc(tfjVar, qfjVar), (byte) 0));
                            sl5Var.b(new lgj(new anc(tfjVar, qfjVar), (byte) 1));
                        }
                        return sl5Var;
                    case LogPriority.NONE /* 99 */:
                        pk5 pk5Var = p28Var.e;
                        u7a u7aVar = (u7a) p28Var.C2.get();
                        u7aVar.getClass();
                        return new z(rjk.b(new Pair(pfj.a, u7aVar)));
                    default:
                        r82.g(s);
                        return null;
                }
            case 1:
                return a();
            case 2:
                return b();
            case 3:
                return c();
            case 4:
                return d();
            case 5:
                return e();
            case 6:
                switch (s) {
                    case 600:
                        return new qim();
                    case 601:
                        return new nd10((ofy) p28Var.c3.get());
                    case 602:
                        dwx dwxVar = p28Var.n;
                        tr10 tr10Var = (tr10) p28Var.Fa.get();
                        p56 p56Var = (p56) p28Var.h6.get();
                        s9 s9Var2 = (s9) p28Var.V2.get();
                        to6 to6Var2 = (to6) p28Var.L2.get();
                        io6 io6Var2 = (io6) p28Var.M2.get();
                        ofy ofyVar = (ofy) p28Var.c3.get();
                        tr10Var.getClass();
                        p56Var.getClass();
                        to6Var2.getClass();
                        io6Var2.getClass();
                        ofyVar.getClass();
                        return new wr10(tr10Var, p56Var, s9Var2, to6Var2, io6Var2, ofyVar);
                    case 603:
                        cv5 cv5Var = p28Var.B0;
                        Context context = p28Var.c.b;
                        io6 io6Var3 = (io6) p28Var.M2.get();
                        to6 to6Var3 = (to6) p28Var.L2.get();
                        io6Var3.getClass();
                        to6Var3.getClass();
                        return new g8o(context, io6Var3, to6Var3);
                    case 604:
                        dwx dwxVar2 = p28Var.n;
                        rp1 rp1Var = p28Var.c;
                        v78 v78Var = (v78) p28Var.h3.get();
                        hm2 hm2Var = (hm2) p28Var.U2.get();
                        Context context2 = rp1Var.b;
                        t8k t8kVar = (t8k) p28Var.Z3.get();
                        gjk gjkVar = new gjk(b);
                        tuc tucVar = new tuc(rp1Var.b, p28Var.M1(), (ofy) p28Var.c3.get());
                        xme xmeVarM1 = p28Var.M1();
                        ofy ofyVar2 = (ofy) p28Var.c3.get();
                        v78Var.getClass();
                        hm2Var.getClass();
                        t8kVar.getClass();
                        ofyVar2.getClass();
                        return new ehs(v78Var, hm2Var, context2, t8kVar, gjkVar, tucVar, xmeVarM1, ofyVar2);
                    case 605:
                        c66 c66Var6 = p28Var.p;
                        return (p5t) rr4.e((yct) p28Var.P3.get(), p5t.class);
                    case 606:
                        iyu iyuVar = p28Var.C0;
                        OkHttpClient okHttpClient = (OkHttpClient) p28Var.xc.get();
                        okHttpClient.getClass();
                        return new y2o(okHttpClient);
                    case 607:
                        iyu iyuVar2 = p28Var.C0;
                        i550 i550VarC = p28Var.c();
                        DeviceInformationServiceRequestInterceptor deviceInformationServiceRequestInterceptor = (DeviceInformationServiceRequestInterceptor) p28Var.x3.get();
                        ConfigInformationServiceRequestInterceptor configInformationServiceRequestInterceptor = (ConfigInformationServiceRequestInterceptor) p28Var.z3.get();
                        DataDomeInterceptor dataDomeInterceptor = (DataDomeInterceptor) p28Var.A3.get();
                        NetworkLoggingInterceptor networkLoggingInterceptor = (NetworkLoggingInterceptor) p28Var.D3.get();
                        NetworkUsageEventListener networkUsageEventListener = (NetworkUsageEventListener) p28Var.v4.get();
                        deviceInformationServiceRequestInterceptor.getClass();
                        configInformationServiceRequestInterceptor.getClass();
                        dataDomeInterceptor.getClass();
                        networkLoggingInterceptor.getClass();
                        networkUsageEventListener.getClass();
                        return i550VarC.o(new ys4(deviceInformationServiceRequestInterceptor, dataDomeInterceptor, configInformationServiceRequestInterceptor, networkUsageEventListener, networkLoggingInterceptor, (byte) 1));
                    case 608:
                        dwx dwxVar3 = p28Var.n;
                        v78 v78Var2 = (v78) p28Var.h3.get();
                        IAllTrailsService iAllTrailsService = (IAllTrailsService) p28Var.T3.get();
                        hm2 hm2Var2 = (hm2) p28Var.U2.get();
                        s5k s5kVar = (s5k) p28Var.Y3.get();
                        i710 i710Var = (i710) p28Var.k6.get();
                        wng wngVar = (wng) p28Var.j3.get();
                        v78Var2.getClass();
                        iAllTrailsService.getClass();
                        hm2Var2.getClass();
                        s5kVar.getClass();
                        i710Var.getClass();
                        return new ll00(v78Var2, iAllTrailsService, hm2Var2, s5kVar, i710Var, wngVar);
                    case 609:
                        qyx qyxVar = p28Var.r0;
                        return new x710();
                    case 610:
                        kmu kmuVar = p28Var.D0;
                        return (wfa) rr4.e((yct) p28Var.R4.get(), wfa.class);
                    case 611:
                        fv5 fv5Var = p28Var.m;
                        UserDatabase userDatabase2 = (UserDatabase) p28Var.d3.get();
                        userDatabase2.getClass();
                        wou wouVarL = userDatabase2.L();
                        cn3.D(wouVarL);
                        return wouVarL;
                    case 612:
                        gjk gjkVar2 = p28Var.E0;
                        return new ed3();
                    case 613:
                        gjk gjkVar3 = p28Var.E0;
                        return new ub20(kf60.B(p28Var.c.b));
                    case 614:
                        c66 c66Var7 = p28Var.p;
                        return (jpv) rr4.e((yct) p28Var.P3.get(), jpv.class);
                    case 615:
                        return hki.e((yct) p28Var.R4.get());
                    case 616:
                        return hki.h((yct) p28Var.R4.get());
                    case 617:
                        return hki.i((yct) p28Var.R4.get());
                    case 618:
                        c66 c66Var8 = p28Var.p;
                        return (p3a) rr4.e((yct) p28Var.Jc.get(), p3a.class);
                    case 619:
                        c56 c56Var = p28Var.q;
                        Context context3 = p28Var.c.b;
                        OkHttpClient okHttpClient2 = (OkHttpClient) p28Var.Tb.get();
                        Gson gson2 = (Gson) p28Var.F3.get();
                        okHttpClient2.getClass();
                        gson2.getClass();
                        return c56.c(okHttpClient2, context3, gson2);
                    case 620:
                        qyx qyxVar2 = p28Var.o;
                        fzx fzxVar = (fzx) p28Var.d4.get();
                        fzxVar.getClass();
                        return fzxVar;
                    case 621:
                        return (fp) rr4.e((yct) p28Var.R4.get(), fp.class);
                    case 622:
                        return (bp) rr4.e((yct) p28Var.P3.get(), bp.class);
                    case 623:
                        dwx dwxVar4 = p28Var.F0;
                        hm2 hm2Var3 = (hm2) p28Var.k3.get();
                        Context context4 = p28Var.c.b;
                        OkHttpClient okHttpClient3 = (OkHttpClient) p28Var.w4.get();
                        Gson gson3 = (Gson) p28Var.F3.get();
                        okHttpClient3.getClass();
                        gson3.getClass();
                        m930 m930Var = new m930((byte) 10);
                        m930Var.b = okHttpClient3;
                        ri1.a.getClass();
                        m930Var.d(ri1.a(context4));
                        ((ArrayList) m930Var.d).add(s8f.c(gson3));
                        m930Var.a(new ke5(b3));
                        Object objB = m930Var.e().b(ean.class);
                        objB.getClass();
                        phm phmVar = new phm((ean) objB, (yza) p28Var.y4.get());
                        to6 to6Var4 = (to6) p28Var.L2.get();
                        io6 io6Var4 = (io6) p28Var.l3.get();
                        to6Var4.getClass();
                        io6Var4.getClass();
                        return new kf10(hm2Var3, phmVar, to6Var4, io6Var4);
                    case 624:
                        kmu kmuVar2 = p28Var.D0;
                        return (xea) rr4.e((yct) p28Var.R4.get(), xea.class);
                    case 625:
                        return new x1k();
                    case 626:
                        return new mhg();
                    case 627:
                        zt9 zt9VarP1 = p28Var.P1();
                        pcz pczVar = (pcz) p28Var.Q7.get();
                        pczVar.getClass();
                        return new fzr(zt9VarP1, pczVar, (to6) p28Var.L2.get(), (io6) p28Var.l3.get(), (io6) p28Var.M2.get(), (io6) p28Var.x8.get(), p28Var.c.b, (ofy) p28Var.c3.get());
                    case 628:
                        ir5 ir5Var = p28Var.G0;
                        return (nda) rr4.e((yct) p28Var.R4.get(), nda.class);
                    case 629:
                        us5 us5Var = p28Var.x;
                        Context context5 = p28Var.c.b;
                        nn3.Companion.getClass();
                        return mn3.a() == nn3.Prod ? new f4n() : new etp(context5);
                    case 630:
                        us5 us5Var2 = p28Var.H0;
                        return (aov) rr4.e((yct) p28Var.R4.get(), aov.class);
                    case 631:
                        return new va7(p28Var.c.b, (ofy) p28Var.c3.get(), (io6) p28Var.M2.get());
                    case 632:
                        nv5 nv5Var = p28Var.x0;
                        return (jha) rr4.e((yct) p28Var.R4.get(), jha.class);
                    case 633:
                        return new ctc(p28Var.S(), new rwb((Gson) p28Var.M0.get()), new w17((hgc) p28Var.r3.get(), (byte) 0));
                    case 634:
                        return new atc(p28Var.R(), new m3v((mpv) p28Var.V7.get(), (ofy) p28Var.c3.get(), (io6) p28Var.M2.get()));
                    case 635:
                        c66 c66Var9 = p28Var.p;
                        return (rpv) rr4.e((yct) p28Var.R4.get(), rpv.class);
                    case 636:
                        c66 c66Var10 = p28Var.p;
                        return (kda) rr4.e((yct) p28Var.P3.get(), kda.class);
                    case 637:
                        hw5 hw5Var = p28Var.H;
                        return sh5.b((DatabaseContent) p28Var.C4.get());
                    case 638:
                        hw5 hw5Var2 = p28Var.H;
                        return sh5.b((DatabaseContent) p28Var.C4.get());
                    case 639:
                        return new ux6((io6) p28Var.M2.get(), (by6) p28Var.h3.get(), (tca) p28Var.ed.get(), (yza) p28Var.y4.get(), (ofy) p28Var.c3.get(), (ydk) p28Var.Ka.get(), new p9b((yme) p28Var.E5.get(), (ofy) p28Var.c3.get()));
                    case 640:
                        return (tca) rr4.e((yct) p28Var.P3.get(), tca.class);
                    case 641:
                        return (qca) rr4.e((yct) p28Var.R4.get(), qca.class);
                    case 642:
                        return (yca) rr4.e((yct) p28Var.R4.get(), yca.class);
                    case 643:
                        return (hja) rr4.e((yct) p28Var.R4.get(), hja.class);
                    case 644:
                        c66 c66Var11 = p28Var.p;
                        return (lpv) rr4.e((yct) p28Var.ld.get(), lpv.class);
                    case 645:
                        c56 c56Var2 = p28Var.q;
                        Context context6 = p28Var.c.b;
                        OkHttpClient okHttpClient4 = (OkHttpClient) p28Var.w4.get();
                        u8h u8hVar = (u8h) p28Var.kd.get();
                        okHttpClient4.getClass();
                        u8hVar.getClass();
                        m930 m930Var2 = new m930((byte) 10);
                        m930Var2.b = okHttpClient4;
                        ri1.a.getClass();
                        m930Var2.d(ri1.a(context6));
                        Pattern pattern = usk.e;
                        ((ArrayList) m930Var2.d).add(v5g.F(u8hVar, eo1.s(HttpHeaders.Values.APPLICATION_JSON)));
                        return m930Var2.e();
                    case 646:
                        mr5 mr5Var = p28Var.I0;
                        return al6.L(u8h.d, new ixn(b2));
                    case 647:
                        c66 c66Var12 = p28Var.p;
                        return (eha) rr4.e((yct) p28Var.R4.get(), eha.class);
                    case 648:
                        return new akz();
                    case 649:
                        sx5 sx5Var = p28Var.J0;
                        return (rha) rr4.e((yct) p28Var.R4.get(), rha.class);
                    case 650:
                        return new tvt((dc8) p28Var.qd.get(), (s9) p28Var.V2.get(), (io6) p28Var.M2.get());
                    case 651:
                        pw5 pw5Var = p28Var.K0;
                        return sh5.b((DatabaseContent) p28Var.C4.get());
                    case 652:
                        c66 c66Var13 = p28Var.p;
                        return (xov) rr4.e((yct) p28Var.ld.get(), xov.class);
                    case 653:
                        c66 c66Var14 = p28Var.p;
                        return (ipv) rr4.e((yct) p28Var.ld.get(), ipv.class);
                    case 654:
                        c66 c66Var15 = p28Var.P;
                        return new bkt((to6) p28Var.L2.get());
                    case 655:
                        return new tye(p28Var.R());
                    default:
                        r82.g(s);
                        return null;
                }
            default:
                r82.g(s);
                return null;
        }
    }
}
