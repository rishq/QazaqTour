package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class hqn {
    public static final /* synthetic */ dgh[] f = {new khl(hqn.class, "offlineNotificationTimestamp", "getOfflineNotificationTimestamp()Ljava/lang/String;", 0), new khl(hqn.class, "_notificationSchedulerInitialDelayTime", "get_notificationSchedulerInitialDelayTime()J", 0), new khl(hqn.class, "_notificationWindowTime", "get_notificationWindowTime()J", 0), new khl(hqn.class, "_notificationBackoffTime", "get_notificationBackoffTime()J", 0)};
    public final v0s a;
    public final v0s b;
    public final long c;
    public final v0s d;
    public final v0s e;

    public hqn(ozq ozqVar) {
        ozqVar.getClass();
        kzq kzqVar = kzq.Apply;
        this.a = ozqVar.c(gqn.d, "1970-01-01T00:00:00", kzqVar);
        v0s v0sVarC = ozqVar.c(fqn.d, 21600L, kzqVar);
        this.b = v0sVarC;
        this.c = ((Number) v0sVarC.getValue(this, f[1])).longValue();
        this.d = ozqVar.c(eqn.d, 1440L, kzqVar);
        this.e = ozqVar.c(dqn.d, 60L, kzqVar);
    }
}
