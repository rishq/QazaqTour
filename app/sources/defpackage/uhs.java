package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class uhs {
    public static final uhs AudioAlerts;
    public static final uhs AutoPause;
    public static final uhs KeepScreenOn;
    public static final uhs TurnByTurn;
    public static final uhs WrongTurnAlert;
    public static final /* synthetic */ uhs[] b;
    public static final /* synthetic */ yra c;

    static {
        uhs uhsVar = new uhs("KeepScreenOn", 0);
        KeepScreenOn = uhsVar;
        uhs uhsVar2 = new uhs("WrongTurnAlert", 1);
        WrongTurnAlert = uhsVar2;
        uhs uhsVar3 = new uhs("TurnByTurn", 2);
        TurnByTurn = uhsVar3;
        uhs uhsVar4 = new uhs("AudioAlerts", 3);
        AudioAlerts = uhsVar4;
        uhs uhsVar5 = new uhs("AutoPause", 4);
        AutoPause = uhsVar5;
        uhs[] uhsVarArr = {uhsVar, uhsVar2, uhsVar3, uhsVar4, uhsVar5};
        b = uhsVarArr;
        c = new yra(uhsVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static uhs valueOf(String str) {
        return (uhs) Enum.valueOf(uhs.class, str);
    }

    public static uhs[] values() {
        return (uhs[]) b.clone();
    }
}
