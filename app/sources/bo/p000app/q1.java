package bo.p000app;

import ch.qos.logback.core.CoreConstants;
import com.braze.models.BrazeGeofence;
import defpackage.phd;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003J\t\u0010\u0006\u001a\u00020\u0005HÖ\u0001J\t\u0010\b\u001a\u00020\u0007HÖ\u0001J\u0013\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0001HÖ\u0003¨\u0006\u000f"}, d2 = {"Lbo/app/q1;", "", "", "Lcom/braze/models/BrazeGeofence;", "a", "", "toString", "", "hashCode", "other", "", "equals", "geofencesList", "<init>", "(Ljava/util/List;)V", "android-sdk-base_release"}, k = 1, mv = {1, 6, 0})
public final /* data */ class q1 {
    private final List<BrazeGeofence> a;

    public q1(List<BrazeGeofence> list) {
        list.getClass();
        this.a = list;
    }

    public final List<BrazeGeofence> a() {
        return this.a;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof q1) && Intrinsics.f(this.a, ((q1) other).a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return phd.c(CoreConstants.RIGHT_PARENTHESIS_CHAR, this.a, new StringBuilder("GeofencesReceivedEvent(geofencesList="));
    }
}
