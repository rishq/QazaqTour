package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class eez {
    public static final eez OFF;
    public static final eez PAUSED;
    public static final eez RECORDING;
    public static final /* synthetic */ eez[] b;
    public static final /* synthetic */ yra c;

    static {
        eez eezVar = new eez("OFF", 0);
        OFF = eezVar;
        eez eezVar2 = new eez("PAUSED", 1);
        PAUSED = eezVar2;
        eez eezVar3 = new eez("RECORDING", 2);
        RECORDING = eezVar3;
        eez[] eezVarArr = {eezVar, eezVar2, eezVar3};
        b = eezVarArr;
        c = new yra(eezVarArr);
    }

    public static wra getEntries() {
        return c;
    }

    public static eez valueOf(String str) {
        return (eez) Enum.valueOf(eez.class, str);
    }

    public static eez[] values() {
        return (eez[]) b.clone();
    }

    public final boolean isActivelyRecording() {
        return this == RECORDING;
    }

    public final boolean isOff() {
        return this == OFF;
    }

    public final boolean isPaused() {
        return this == PAUSED;
    }

    public final boolean isRecording() {
        return this == RECORDING || this == PAUSED;
    }
}
