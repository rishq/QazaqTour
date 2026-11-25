package bo.p000app;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.braze.managers.BrazeGeofenceManager;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00058&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u001c\u0010\u000e\u001a\u00020\t8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u0014\u001a\u00020\u000f8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00158&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\u00198&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010 \u001a\u00020\u001d8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010$\u001a\u00020!8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u0014\u0010(\u001a\u00020%8&X¦\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'R\u0014\u0010,\u001a\u00020)8&X¦\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+R\u0014\u00100\u001a\u00020-8&X¦\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/R\u0014\u00104\u001a\u0002018&X¦\u0004¢\u0006\u0006\u001a\u0004\b2\u00103R\u0014\u00108\u001a\u0002058&X¦\u0004¢\u0006\u0006\u001a\u0004\b6\u00107R\u0014\u0010<\u001a\u0002098&X¦\u0004¢\u0006\u0006\u001a\u0004\b:\u0010;R\u0014\u0010@\u001a\u00020=8&X¦\u0004¢\u0006\u0006\u001a\u0004\b>\u0010?R\u0014\u0010D\u001a\u00020A8&X¦\u0004¢\u0006\u0006\u001a\u0004\bB\u0010CR\u0014\u0010H\u001a\u00020E8&X¦\u0004¢\u0006\u0006\u001a\u0004\bF\u0010Gø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006IÀ\u0006\u0001"}, d2 = {"Lbo/app/y2;", "", "", "a", "()V", "Lbo/app/a5;", "e", "()Lbo/app/a5;", "serverConfigStorageProvider", "Lbo/app/m6;", "b", "()Lbo/app/m6;", "setUserCache", "(Lbo/app/m6;)V", "userCache", "Lbo/app/l0;", "c", "()Lbo/app/l0;", "setDeviceCache", "(Lbo/app/l0;)V", "deviceCache", "Lbo/app/a1;", "k", "()Lbo/app/a1;", "eventManager", "Lbo/app/f;", "n", "()Lbo/app/f;", "automaticDispatchManager", "Lbo/app/z0;", "q", "()Lbo/app/z0;", "eventListenerFactory", "Lbo/app/i0;", DateTokenConverter.CONVERTER_KEY, "()Lbo/app/i0;", "dataRefreshPolicyProvider", "Lbo/app/c1;", "f", "()Lbo/app/c1;", "eventStorageManager", "Lbo/app/u4;", "o", "()Lbo/app/u4;", "sdkAuthenticationCache", "Lbo/app/y1;", "m", "()Lbo/app/y1;", "brazeManager", "Lbo/app/d6;", "l", "()Lbo/app/d6;", "triggerManager", "Lcom/braze/managers/BrazeGeofenceManager;", IntegerTokenConverter.CONVERTER_KEY, "()Lcom/braze/managers/BrazeGeofenceManager;", "geofenceManager", "Lbo/app/o;", "h", "()Lbo/app/o;", "brazeLocationManager", "Lbo/app/f1;", "p", "()Lbo/app/f1;", "featureFlagsManager", "Lbo/app/l1;", "g", "()Lbo/app/l1;", "feedStorageProvider", "Lbo/app/b0;", "j", "()Lbo/app/b0;", "contentCardsStorageProvider", "android-sdk-base_release"}, k = 1, mv = {1, 6, 0})
public interface y2 {
    void a();

    m6 b();

    l0 c();

    /* JADX INFO: renamed from: d */
    i0 getL();

    /* JADX INFO: renamed from: e */
    a5 getD();

    /* JADX INFO: renamed from: f */
    c1 getP();

    /* JADX INFO: renamed from: g */
    l1 getZ();

    /* JADX INFO: renamed from: h */
    o getX();

    /* JADX INFO: renamed from: i */
    BrazeGeofenceManager getW();

    /* JADX INFO: renamed from: j */
    b0 getA();

    /* JADX INFO: renamed from: k */
    a1 getG();

    /* JADX INFO: renamed from: l */
    d6 getV();

    /* JADX INFO: renamed from: m */
    y1 getU();

    /* JADX INFO: renamed from: n */
    f getH();

    /* JADX INFO: renamed from: o */
    u4 getR();

    /* JADX INFO: renamed from: p */
    f1 getY();

    /* JADX INFO: renamed from: q */
    z0 getK();
}
