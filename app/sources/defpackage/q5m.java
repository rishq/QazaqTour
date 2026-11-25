package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class q5m {
    public static final /* synthetic */ int[] a;
    public static final /* synthetic */ int[] b;
    public static final /* synthetic */ int[] c;

    static {
        int[] iArr = new int[t1m.values().length];
        try {
            iArr[t1m.InProgress.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[t1m.Paused.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[t1m.PreStart.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        a = iArr;
        int[] iArr2 = new int[tom.values().length];
        try {
            iArr2[tom.Activity.ordinal()] = 1;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr2[tom.AddRoute.ordinal()] = 2;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr2[tom.AddWaypoint.ordinal()] = 3;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            iArr2[tom.ChangeRoute.ordinal()] = 4;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            iArr2[tom.DrivingDirections.ordinal()] = 5;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            iArr2[tom.PersistentFooterDrivingDirections.ordinal()] = 6;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            iArr2[tom.GPSDetails.ordinal()] = 7;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            iArr2[tom.RouteOverview.ordinal()] = 8;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            iArr2[tom.Share.ordinal()] = 9;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            iArr2[tom.TrailOverview.ordinal()] = 10;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            iArr2[tom.WrongTurnAlerts.ordinal()] = 11;
        } catch (NoSuchFieldError unused14) {
        }
        try {
            iArr2[tom.LiveShare.ordinal()] = 12;
        } catch (NoSuchFieldError unused15) {
        }
        try {
            iArr2[tom.MinimizeNavigation.ordinal()] = 13;
        } catch (NoSuchFieldError unused16) {
        }
        try {
            iArr2[tom.NavigationSettings.ordinal()] = 14;
        } catch (NoSuchFieldError unused17) {
        }
        try {
            iArr2[tom.OnTrailDirections.ordinal()] = 15;
        } catch (NoSuchFieldError unused18) {
        }
        try {
            iArr2[tom.DeviceConnectionNone.ordinal()] = 16;
        } catch (NoSuchFieldError unused19) {
        }
        try {
            iArr2[tom.DeviceConnectionCoros.ordinal()] = 17;
        } catch (NoSuchFieldError unused20) {
        }
        try {
            iArr2[tom.DeviceConnectionGarmin.ordinal()] = 18;
        } catch (NoSuchFieldError unused21) {
        }
        b = iArr2;
        int[] iArr3 = new int[uhs.values().length];
        try {
            iArr3[uhs.KeepScreenOn.ordinal()] = 1;
        } catch (NoSuchFieldError unused22) {
        }
        try {
            iArr3[uhs.TurnByTurn.ordinal()] = 2;
        } catch (NoSuchFieldError unused23) {
        }
        try {
            iArr3[uhs.AudioAlerts.ordinal()] = 3;
        } catch (NoSuchFieldError unused24) {
        }
        try {
            iArr3[uhs.AutoPause.ordinal()] = 4;
        } catch (NoSuchFieldError unused25) {
        }
        try {
            iArr3[uhs.WrongTurnAlert.ordinal()] = 5;
        } catch (NoSuchFieldError unused26) {
        }
        c = iArr3;
    }
}
