package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public enum rw3 {
    Login(0),
    Share(1),
    Message(2),
    Like(3),
    GameRequest(4),
    AppGroupCreate(5),
    AppGroupJoin(6),
    AppInvite(7),
    DeviceShare(8),
    GamingFriendFinder(9),
    GamingGroupIntegration(10),
    Referral(11),
    GamingContextCreate(12),
    GamingContextSwitch(13),
    GamingContextChoose(14),
    TournamentShareDialog(15);

    public final byte b;

    /* JADX WARN: Multi-variable type inference failed */
    rw3(int i) {
        this.b = i;
    }

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static rw3[] valuesCustom() {
        return (rw3[]) Arrays.copyOf(values(), 16);
    }

    public final int toRequestCode() {
        y8c y8cVar = y8c.a;
        roy.m();
        return y8c.i + this.b;
    }
}
