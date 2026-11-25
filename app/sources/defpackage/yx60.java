package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioProfile;
import android.media.AudioTrack;
import android.os.Build;
import android.provider.Settings;
import android.util.Pair;
import android.util.SparseArray;
import io.ktor.http.ContentType;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class yx60 {
    public static final yx60 c = new yx60(o160.v(xx60.d));
    public static final g260 d;
    public static final l260 e;
    public final SparseArray a = new SparseArray();
    public final int b;

    static {
        Object[] objArr = {2, 5, 6};
        ro40.c(3, objArr);
        d = o160.s(3, objArr);
        t040 t040Var = new t040(4);
        t040Var.z(5, 6);
        t040Var.z(17, 6);
        t040Var.z(7, 6);
        t040Var.z(30, 10);
        t040Var.z(18, 6);
        t040Var.z(6, 8);
        t040Var.z(8, 8);
        t040Var.z(14, 8);
        e = t040Var.H();
    }

    public yx60(g260 g260Var) {
        for (int i = 0; i < g260Var.e; i++) {
            xx60 xx60Var = (xx60) g260Var.get(i);
            this.a.put(xx60Var.a, xx60Var);
        }
        int iMax = 0;
        for (int i2 = 0; i2 < this.a.size(); i2++) {
            iMax = Math.max(iMax, ((xx60) this.a.valueAt(i2)).b);
        }
        this.b = iMax;
    }

    public static yx60 b(Context context, if50 if50Var, vo30 vo30Var) {
        return c(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), if50Var, vo30Var);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0296  */
    /* JADX WARN: Code duplicated, block: B:99:0x028d  */
    public static yx60 c(Context context, Intent intent, if50 if50Var, vo30 vo30Var) {
        vo30 vo30Var2;
        int i;
        Object systemService = context.getSystemService(ContentType.Audio.TYPE);
        systemService.getClass();
        AudioManager audioManager = (AudioManager) systemService;
        byte b = 29;
        int i2 = 0;
        if (vo30Var == null) {
            vo30Var2 = null;
            if (vi50.a >= 33) {
                try {
                    List audioDevicesForAttributes = audioManager.getAudioDevicesForAttributes(if50Var.a().a);
                    if (!audioDevicesForAttributes.isEmpty()) {
                        vo30Var2 = new vo30((AudioDeviceInfo) audioDevicesForAttributes.get(0), b);
                    }
                } catch (RuntimeException unused) {
                }
            }
        } else {
            vo30Var2 = vo30Var;
        }
        int i3 = vi50.a;
        l260 l260Var = e;
        if (i3 >= 33 && (vi50.e(context) || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive"))) {
            List<AudioProfile> directProfilesForAttributes = audioManager.getDirectProfilesForAttributes(if50Var.a().a);
            HashMap map = new HashMap();
            map.put(2, new HashSet(dz40.f(12)));
            for (int i4 = 0; i4 < directProfilesForAttributes.size(); i4++) {
                AudioProfile audioProfileF = gww.f(directProfilesForAttributes.get(i4));
                if (audioProfileF.getEncapsulationType() != 1) {
                    int format = audioProfileF.getFormat();
                    if (vi50.c(format) || l260Var.containsKey(Integer.valueOf(format))) {
                        Integer numValueOf = Integer.valueOf(format);
                        if (map.containsKey(numValueOf)) {
                            Set set = (Set) map.get(numValueOf);
                            set.getClass();
                            set.addAll(dz40.f(audioProfileF.getChannelMasks()));
                        } else {
                            map.put(numValueOf, new HashSet(dz40.f(audioProfileF.getChannelMasks())));
                        }
                    }
                }
            }
            m160 m160Var = o160.c;
            v060.a(4, "initialCapacity");
            Object[] objArrCopyOf = new Object[4];
            for (Map.Entry entry : map.entrySet()) {
                xx60 xx60Var = new xx60((Set) entry.getValue(), ((Integer) entry.getKey()).intValue());
                int length = objArrCopyOf.length;
                int i5 = i2 + 1;
                int iD = i160.d(length, i5);
                if (iD > length) {
                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, iD);
                }
                objArrCopyOf[i2] = xx60Var;
                i2 = i5;
            }
            return new yx60(o160.s(i2, objArrCopyOf));
        }
        AudioDeviceInfo[] devices = vo30Var2 == null ? audioManager.getDevices(2) : new AudioDeviceInfo[]{(AudioDeviceInfo) vo30Var2.c};
        q160 q160Var = new q160(4);
        Integer[] numArr = {8, 7};
        if (q160Var.d != null) {
            for (int i6 = 0; i6 < 2; i6++) {
                q160Var.f(numArr[i6]);
            }
        } else {
            ro40.c(2, numArr);
            q160Var.e(2);
            System.arraycopy(numArr, 0, q160Var.a, q160Var.b, 2);
            q160Var.b += 2;
        }
        if (i3 >= 31) {
            Integer[] numArr2 = {26, 27};
            if (q160Var.d != null) {
                for (int i7 = 0; i7 < 2; i7++) {
                    q160Var.f(numArr2[i7]);
                }
            } else {
                ro40.c(2, numArr2);
                q160Var.e(2);
                System.arraycopy(numArr2, 0, q160Var.a, q160Var.b, 2);
                q160Var.b += 2;
            }
        }
        if (i3 >= 33) {
            q160Var.f(30);
        }
        t160 t160VarH = q160Var.h();
        for (AudioDeviceInfo audioDeviceInfo : devices) {
            if (t160VarH.contains(Integer.valueOf(audioDeviceInfo.getType()))) {
                return c;
            }
        }
        q160 q160Var2 = new q160(4);
        q160Var2.f(2);
        if (vi50.a >= 29 && (vi50.e(context) || context.getPackageManager().hasSystemFeature("android.hardware.type.automotive"))) {
            m160 m160Var2 = o160.c;
            l160 l160Var = new l160(4);
            j260 j260Var = l260Var.c;
            if (j260Var == null) {
                j260Var = new j260(l260Var, new k260(0, l260Var.g, l260Var.f));
                l260Var.c = j260Var;
            }
            wx30 wx30VarN = j260Var.n();
            while (wx30VarN.hasNext()) {
                Integer num = (Integer) wx30VarN.next();
                int iIntValue = num.intValue();
                if (vi50.a >= vi50.m(iIntValue) && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setChannelMask(12).setEncoding(iIntValue).setSampleRate(48000).build(), if50Var.a().a)) {
                    l160Var.a(num);
                }
            }
            l160Var.a(2);
            q160Var2.g(l160Var.f());
            return new yx60(d(10, dz40.g(q160Var2.h())));
        }
        ContentResolver contentResolver = context.getContentResolver();
        boolean z = Settings.Global.getInt(contentResolver, "use_external_surround_sound_flag", 0) == 1;
        if (z) {
            i = 1;
            if (Settings.Global.getInt(contentResolver, "external_surround_sound_enabled", 0) == 1) {
                q160Var2.g(d);
            }
        } else {
            String str = Build.MANUFACTURER;
            if (str.equals("Amazon") || str.equals("Xiaomi")) {
                i = 1;
                if (Settings.Global.getInt(contentResolver, "external_surround_sound_enabled", 0) == 1) {
                    q160Var2.g(d);
                }
            } else {
                i = 1;
            }
        }
        if (intent == null || z || intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) != i) {
            return new yx60(d(10, dz40.g(q160Var2.h())));
        }
        int[] intArrayExtra = intent.getIntArrayExtra("android.media.extra.ENCODINGS");
        if (intArrayExtra != null) {
            q160Var2.g(dz40.f(intArrayExtra));
        }
        return new yx60(d(intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 10), dz40.g(q160Var2.h())));
    }

    public static g260 d(int i, int[] iArr) {
        m160 m160Var = o160.c;
        v060.a(4, "initialCapacity");
        Object[] objArrCopyOf = new Object[4];
        int i2 = 0;
        int i3 = 0;
        while (i2 < iArr.length) {
            xx60 xx60Var = new xx60(iArr[i2], i);
            int length = objArrCopyOf.length;
            int i4 = i3 + 1;
            int iD = i160.d(length, i4);
            if (iD > length) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iD);
            }
            objArrCopyOf[i3] = xx60Var;
            i2++;
            i3 = i4;
        }
        return o160.s(i3, objArrCopyOf);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002f  */
    /* JADX WARN: Code duplicated, block: B:14:0x0035  */
    /* JADX WARN: Code duplicated, block: B:15:0x0037  */
    /* JADX WARN: Code duplicated, block: B:16:0x0039 A[PHI: r0
  0x0039: PHI (r0v3 int) = (r0v2 int), (r0v6 int) binds: [B:11:0x002d, B:14:0x0035] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:18:0x003d  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ad  */
    public final Pair a(if50 if50Var, r670 r670Var) {
        String str = r670Var.m;
        str.getClass();
        int iA = x540.a(str, r670Var.j);
        if (!e.containsKey(Integer.valueOf(iA))) {
            return null;
        }
        int i = 8;
        SparseArray sparseArray = this.a;
        if (iA != 18) {
            if (iA != 8) {
                if (iA == 30 && sparseArray.indexOfKey(30) < 0) {
                    iA = 7;
                }
            } else if (sparseArray.indexOfKey(8) >= 0) {
                iA = 8;
                if (iA == 30) {
                    iA = 7;
                }
            } else {
                iA = 7;
            }
        } else if (sparseArray.indexOfKey(18) >= 0) {
            iA = 18;
            if (iA != 8) {
                if (iA == 30) {
                    iA = 7;
                }
            } else if (sparseArray.indexOfKey(8) >= 0) {
                iA = 8;
                if (iA == 30) {
                    iA = 7;
                }
            } else {
                iA = 7;
            }
        } else {
            iA = 6;
        }
        if (sparseArray.indexOfKey(iA) < 0) {
            return null;
        }
        xx60 xx60Var = (xx60) sparseArray.get(iA);
        xx60Var.getClass();
        int iA2 = r670Var.C;
        if (iA2 == -1 || iA == 18) {
            int i2 = r670Var.D;
            if (i2 == -1) {
                i2 = 48000;
            }
            iA2 = xx60Var.a(i2, if50Var);
        } else if (!r670Var.m.equals("audio/vnd.dts.uhd;profile=p2") || vi50.a >= 33) {
            t160 t160Var = xx60Var.c;
            boolean zContains = false;
            if (t160Var != null) {
                int iN = vi50.n(iA2);
                if (iN != 0) {
                    zContains = t160Var.contains(Integer.valueOf(iN));
                }
            } else if (iA2 <= xx60Var.b) {
                zContains = true;
            }
            if (!zContains) {
                return null;
            }
        } else if (iA2 > 10) {
            return null;
        }
        int i3 = vi50.a;
        if (i3 > 28) {
            i = iA2;
        } else if (iA2 != 7) {
            if (iA2 == 3 || iA2 == 4 || iA2 == 5) {
                i = 6;
            } else {
                i = iA2;
            }
        }
        if (i3 <= 26 && "fugu".equals(vi50.b) && i == 1) {
            i = 2;
        }
        int iN2 = vi50.n(i);
        if (iN2 != 0) {
            return Pair.create(Integer.valueOf(iA), Integer.valueOf(iN2));
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0045 A[RETURN] */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yx60)) {
            return false;
        }
        yx60 yx60Var = (yx60) obj;
        SparseArray sparseArray = yx60Var.a;
        int i = vi50.a;
        SparseArray sparseArray2 = this.a;
        if (i < 31) {
            int size = sparseArray2.size();
            if (size == sparseArray.size()) {
                for (int i2 = 0; i2 < size; i2++) {
                    if (Objects.equals(sparseArray2.valueAt(i2), sparseArray.get(sparseArray2.keyAt(i2)))) {
                    }
                }
                if (this.b == yx60Var.b) {
                    return true;
                }
            }
        } else if (sparseArray2.contentEquals(sparseArray)) {
            if (this.b == yx60Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iContentHashCode;
        int i = vi50.a;
        SparseArray sparseArray = this.a;
        if (i >= 31) {
            iContentHashCode = sparseArray.contentHashCode();
        } else {
            int iHashCode = 17;
            for (int i2 = 0; i2 < sparseArray.size(); i2++) {
                iHashCode = Objects.hashCode(sparseArray.valueAt(i2)) + ((sparseArray.keyAt(i2) + (iHashCode * 31)) * 31);
            }
            iContentHashCode = iHashCode;
        }
        return (iContentHashCode * 31) + this.b;
    }

    public final String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.b + ", audioProfiles=" + this.a.toString() + "]";
    }
}
