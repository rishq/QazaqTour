package defpackage;

import android.os.Build;
import android.os.VibrationEffect;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ris {
    public static final ris Large;
    public static final ris Medium;
    public static final ris Small;
    public static final long[] b;
    public static final /* synthetic */ ris[] c;
    public static final /* synthetic */ yra d;

    static {
        ris risVar = new ris("Small", 0);
        Small = risVar;
        ris risVar2 = new ris("Medium", 1);
        Medium = risVar2;
        ris risVar3 = new ris("Large", 2);
        Large = risVar3;
        ris[] risVarArr = {risVar, risVar2, risVar3};
        c = risVarArr;
        d = new yra(risVarArr);
        b = new long[]{0, 50, 80, 50};
    }

    public static wra getEntries() {
        return d;
    }

    public static ris valueOf(String str) {
        return (ris) Enum.valueOf(ris.class, str);
    }

    public static ris[] values() {
        return (ris[]) c.clone();
    }

    public final int predefinedEffectId() {
        int i = qis.a[ordinal()];
        if (i == 1) {
            return 2;
        }
        if (i == 2) {
            return 0;
        }
        if (i == 3) {
            return 5;
        }
        k530.a();
        return 0;
    }

    public final VibrationEffect toVibrationEffect() {
        if (Build.VERSION.SDK_INT >= 29) {
            VibrationEffect vibrationEffectCreatePredefined = VibrationEffect.createPredefined(predefinedEffectId());
            vibrationEffectCreatePredefined.getClass();
            return vibrationEffectCreatePredefined;
        }
        int i = qis.a[ordinal()];
        if (i == 1) {
            VibrationEffect vibrationEffectCreateOneShot = VibrationEffect.createOneShot(20L, -1);
            vibrationEffectCreateOneShot.getClass();
            return vibrationEffectCreateOneShot;
        }
        if (i == 2) {
            VibrationEffect vibrationEffectCreateOneShot2 = VibrationEffect.createOneShot(40L, -1);
            vibrationEffectCreateOneShot2.getClass();
            return vibrationEffectCreateOneShot2;
        }
        if (i != 3) {
            k530.a();
            return null;
        }
        VibrationEffect vibrationEffectCreateWaveform = VibrationEffect.createWaveform(b, -1);
        vibrationEffectCreateWaveform.getClass();
        return vibrationEffectCreateWaveform;
    }
}
