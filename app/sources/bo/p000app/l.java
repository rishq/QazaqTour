package bo.p000app;

import android.app.PendingIntent;
import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import com.braze.models.BrazeGeofence;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ+\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\u0012R\u0011\u0010\u0015\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\f\u0010\u0014¨\u0006\u0016"}, d2 = {"Lbo/app/l;", "", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/app/PendingIntent;", "b", "(Landroid/content/Context;)Landroid/app/PendingIntent;", "applicationContext", "intent", "", "a", "(Landroid/content/Context;Landroid/app/PendingIntent;)V", "", "Lcom/braze/models/BrazeGeofence;", "geofenceList", "geofenceRequestIntent", "(Landroid/content/Context;Ljava/util/List;Landroid/app/PendingIntent;)V", "", "()Z", "isAvailable", "android-sdk-base_release"}, k = 1, mv = {1, 6, 0})
public final class l {
    public l() {
        try {
            if (Class.forName("com.braze.location.BrazeInternalGeofenceApi").newInstance() == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.braze.location.IBrazeGeofenceApi");
            }
            throw new ClassCastException();
        } catch (Exception unused) {
        }
    }

    public final void a(Context context, List<BrazeGeofence> geofenceList, PendingIntent geofenceRequestIntent) {
        context.getClass();
        geofenceList.getClass();
        geofenceRequestIntent.getClass();
    }

    public final PendingIntent b(Context context) {
        context.getClass();
        return null;
    }

    public final void a(Context applicationContext, PendingIntent intent) {
        applicationContext.getClass();
        intent.getClass();
    }

    public final boolean a() {
        return false;
    }
}
