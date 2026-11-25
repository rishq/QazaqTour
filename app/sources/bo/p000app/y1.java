package bo.p000app;

import android.app.Activity;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.braze.models.IBrazeLocation;
import defpackage.ggz;
import defpackage.k530;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0002H&¢\u0006\u0004\b\n\u0010\u0004J\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H&¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H&¢\u0006\u0004\b\u000e\u0010\u0013J\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b\u000e\u0010\u0016J\u000f\u0010\u0012\u001a\u00020\u0002H&¢\u0006\u0004\b\u0012\u0010\u0004J\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0017H&¢\u0006\u0004\b\u000e\u0010\u0019J\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u001aH&¢\u0006\u0004\b\u000e\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0002H&¢\u0006\u0004\b\u001d\u0010\u0004J\u001f\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H&¢\u0006\u0004\b\u000e\u0010\"J\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010!\u001a\u00020 H&¢\u0006\u0004\b\u000e\u0010#J)\u0010\u000e\u001a\u00020\u00022\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020$2\b\b\u0002\u0010(\u001a\u00020'H&¢\u0006\u0004\b\u000e\u0010)R\u001c\u0010*\u001a\u00020\r8&@&X¦\u000e¢\u0006\f\u001a\u0004\b*\u0010+\"\u0004\b\u0012\u0010,R\u001c\u0010.\u001a\u00020\r8&@&X¦\u000e¢\u0006\f\u001a\u0004\b-\u0010+\"\u0004\b\u000e\u0010,R\u0016\u00101\u001a\u0004\u0018\u00010/8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u00100ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u00062À\u0006\u0001"}, d2 = {"Lbo/app/y1;", "", "", DateTokenConverter.CONVERTER_KEY, "()V", "Landroid/app/Activity;", ggz.ACTIVITY, "openSession", "(Landroid/app/Activity;)V", "closeSession", "e", "Lbo/app/w1;", "event", "", "a", "(Lbo/app/w1;)Z", "", "throwable", "b", "(Ljava/lang/Throwable;)V", "Lbo/app/w3$a;", "respondWithBuilder", "(Lbo/app/w3$a;)V", "Lbo/app/z1;", "request", "(Lbo/app/z1;)V", "Lcom/braze/models/IBrazeLocation;", "location", "(Lcom/braze/models/IBrazeLocation;)V", "refreshFeatureFlags", "Lbo/app/s5;", "templatedTriggeredAction", "Lbo/app/s2;", "triggerEvent", "(Lbo/app/s5;Lbo/app/s2;)V", "(Lbo/app/s2;)V", "", "lastCardUpdatedAt", "lastFullSyncAt", "", "retryCount", "(JJI)V", "isOutboundNetworkRequestsOffline", "()Z", "(Z)V", "c", "shouldRequestTriggersInNextRequest", "", "()Ljava/lang/String;", "userId", "android-sdk-base_release"}, k = 1, mv = {1, 6, 0})
public interface y1 {
    static /* synthetic */ void a(y1 y1Var, long j, long j2, int i, int i2, Object obj) {
        if (obj != null) {
            k530.o("Super calls with default arguments not supported in this target, function: requestContentCardsSync");
            return;
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        y1Var.a(j, j2, i);
    }

    String a();

    void a(long lastCardUpdatedAt, long lastFullSyncAt, int retryCount);

    void a(s2 triggerEvent);

    void a(s5 templatedTriggeredAction, s2 triggerEvent);

    void a(w3.a respondWithBuilder);

    void a(z1 request);

    void a(IBrazeLocation location);

    void a(Throwable throwable);

    void a(boolean z);

    boolean a(w1 event);

    void b();

    void b(Throwable throwable);

    void b(boolean z);

    boolean c();

    void closeSession(Activity activity);

    void d();

    void e();

    void openSession(Activity activity);

    void refreshFeatureFlags();
}
