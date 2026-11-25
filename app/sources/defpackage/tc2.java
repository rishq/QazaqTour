package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.os.Build;
import android.provider.Settings;
import android.util.Pair;
import android.util.SparseArray;
import androidx.media3.common.a;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class tc2 {
    public static final cqs e;
    public static final tc2 f;
    public static final cqs g;
    public static final hqs h;
    public final SparseArray a = new SparseArray();
    public final int b;
    public final sfg c;
    public final sfg d;

    static {
        cqs cqsVarZ = sfg.z(12);
        e = cqsVarZ;
        f = new tc2(sfg.z(sc2.d), cqsVarZ, cqs.f);
        Object[] objArr = {2, 5, 6};
        ut3.b0(3, objArr);
        g = sfg.r(3, objArr);
        pl1 pl1Var = new pl1(4);
        pl1Var.g(5, 6);
        pl1Var.g(17, 6);
        pl1Var.g(7, 6);
        pl1Var.g(30, 10);
        pl1Var.g(18, 6);
        pl1Var.g(6, 8);
        pl1Var.g(8, 8);
        pl1Var.g(14, 8);
        h = pl1Var.d(true);
    }

    public tc2(cqs cqsVar, List list, List list2) {
        for (int i = 0; i < cqsVar.e; i++) {
            sc2 sc2Var = (sc2) cqsVar.get(i);
            this.a.put(sc2Var.a, sc2Var);
        }
        int iMax = 0;
        for (int i2 = 0; i2 < this.a.size(); i2++) {
            iMax = Math.max(iMax, ((sc2) this.a.valueAt(i2)).b);
        }
        this.b = iMax;
        this.c = sfg.u(list);
        this.d = sfg.u(list2);
    }

    public static cqs a(int i, int[] iArr) {
        nfg nfgVarS = sfg.s();
        if (iArr == null) {
            iArr = new int[0];
        }
        for (int i2 : iArr) {
            nfgVarS.b(new sc2(i2, i));
        }
        return nfgVarS.g();
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ce  */
    public static tc2 b(Context context, Intent intent, pc2 pc2Var, AudioDeviceInfo audioDeviceInfo, List list) {
        AudioManager audioManagerU = cd2.u(context);
        if (audioDeviceInfo == null) {
            audioDeviceInfo = Build.VERSION.SDK_INT >= 33 ? w7.k(audioManagerU, pc2Var) : null;
        }
        sfg sfgVarB = audioDeviceInfo != null ? hww.b(audioDeviceInfo) : e;
        if (Build.VERSION.SDK_INT >= 33 && (va20.P(context) || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive"))) {
            return w7.j(audioManagerU, pc2Var, sfgVarB, list);
        }
        for (AudioDeviceInfo audioDeviceInfo2 : audioDeviceInfo == null ? audioManagerU.getDevices(2) : new AudioDeviceInfo[]{audioDeviceInfo}) {
            if (fos.G(audioDeviceInfo2.getType())) {
                return new tc2(sfg.z(sc2.d), sfgVarB, list);
            }
        }
        zfg zfgVar = new zfg(4);
        zfgVar.g(2);
        if (Build.VERSION.SDK_INT >= 29 && (va20.P(context) || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive"))) {
            zfgVar.h(j61.W(pc2Var));
            return new tc2(a(10, j62.W(zfgVar.i())), sfgVarB, list);
        }
        ContentResolver contentResolver = context.getContentResolver();
        boolean z = Settings.Global.getInt(contentResolver, "use_external_surround_sound_flag", 0) == 1;
        if (!z) {
            String str = Build.MANUFACTURER;
            if (str.equals("Amazon") || str.equals("Xiaomi")) {
                if (Settings.Global.getInt(contentResolver, "external_surround_sound_enabled", 0) == 1) {
                    zfgVar.h(g);
                }
            }
        } else if (Settings.Global.getInt(contentResolver, "external_surround_sound_enabled", 0) == 1) {
            zfgVar.h(g);
        }
        if (intent == null || z || intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) != 1) {
            return new tc2(a(10, j62.W(zfgVar.i())), sfgVarB, list);
        }
        int[] intArrayExtra = intent.getIntArrayExtra("android.media.extra.ENCODINGS");
        if (intArrayExtra != null) {
            zfgVar.h(j62.A(intArrayExtra));
        }
        return new tc2(a(intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 10), j62.W(zfgVar.i())), sfgVarB, list);
    }

    /* JADX WARN: Code duplicated, block: B:70:0x00d5  */
    public final Pair c(pc2 pc2Var, a aVar) {
        String str = aVar.p;
        int iS = aVar.K;
        int i = aVar.J;
        str.getClass();
        int iC = b4l.c(str, aVar.l);
        Integer numValueOf = Integer.valueOf(iC);
        hqs hqsVar = h;
        if (!hqsVar.containsKey(numValueOf)) {
            return null;
        }
        int i2 = 6;
        SparseArray sparseArray = this.a;
        if (iC == 18 && !va20.l(sparseArray, 18)) {
            iC = 6;
        } else if ((iC == 8 && !va20.l(sparseArray, 8)) || (iC == 30 && !va20.l(sparseArray, 30))) {
            iC = 7;
        }
        if (!va20.l(sparseArray, iC)) {
            return null;
        }
        sc2 sc2Var = (sc2) sparseArray.get(iC);
        sc2Var.getClass();
        int iIntValue = sc2Var.b;
        cgg cggVar = sc2Var.c;
        boolean zContains = false;
        if (i == -1 || iC == 18) {
            int i3 = aVar.L;
            if (i3 == -1) {
                i3 = 48000;
            }
            int i4 = sc2Var.a;
            if (cggVar == null) {
                if (Build.VERSION.SDK_INT >= 29) {
                    iIntValue = j61.Z(i4, i3, pc2Var);
                } else {
                    Object obj = hqsVar.get(Integer.valueOf(i4));
                    iIntValue = ((Integer) (obj != null ? obj : 0)).intValue();
                }
            }
        } else {
            if (!aVar.p.equals("audio/vnd.dts.uhd;profile=p2") || Build.VERSION.SDK_INT >= 33) {
                sc2 sc2Var2 = sc2.d;
                if (cggVar != null) {
                    int iS2 = iS != -1 ? iS : va20.s(i);
                    if (iS2 != 0) {
                        zContains = cggVar.contains(Integer.valueOf(iS2));
                    }
                } else if (i <= iIntValue) {
                    zContains = true;
                }
                if (!zContains) {
                    return null;
                }
            } else if (i > 10) {
                return null;
            }
            iIntValue = i;
        }
        if (Build.VERSION.SDK_INT > 28) {
            i2 = iIntValue;
        } else if (iIntValue == 7) {
            i2 = 8;
        } else if (iIntValue != 3 && iIntValue != 4 && iIntValue != 5) {
            i2 = iIntValue;
        }
        HashSet hashSet = iqk.a;
        if (iS == -1 || i != i2) {
            iS = va20.s(i2);
        }
        if (iS == 0) {
            return null;
        }
        return Pair.create(Integer.valueOf(iC), Integer.valueOf(iS));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tc2)) {
            return false;
        }
        tc2 tc2Var = (tc2) obj;
        return va20.n(this.a, tc2Var.a) && this.b == tc2Var.b && Objects.equals(this.c, tc2Var.c) && Objects.equals(this.d, tc2Var.d);
    }

    public final int hashCode() {
        return Objects.hashCode(this.d) + ((Objects.hashCode(this.c) + ((va20.o(this.a) + (this.b * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.b + ", audioProfiles=" + this.a + ", speakerLayoutChannelMasks=" + this.c + ", spatializerChannelMasks=" + this.d + "]";
    }
}
