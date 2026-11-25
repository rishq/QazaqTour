package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class u56 {
    public static final boolean isConnectionBlocked(uz5 uz5Var) {
        uz5Var.getClass();
        return uz5Var.getConnectionStatuses().contains(u26.Blocking);
    }

    public static final boolean isConnectionFollowedByYou(uz5 uz5Var) {
        uz5Var.getClass();
        return uz5Var.getConnectionStatuses().contains(u26.Following);
    }

    public static final boolean isConnectionFollowingYou(uz5 uz5Var) {
        uz5Var.getClass();
        return uz5Var.getConnectionStatuses().contains(u26.FollowedBy);
    }
}
