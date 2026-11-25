package defpackage;

import android.media.AudioFormat;
import android.media.AudioTrack;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class xx60 {
    public static final xx60 d;
    public final int a;
    public final int b;
    public final t160 c;

    static {
        xx60 xx60Var;
        if (vi50.a >= 33) {
            q160 q160Var = new q160(4);
            for (int i = 1; i <= 10; i++) {
                q160Var.f(Integer.valueOf(vi50.n(i)));
            }
            xx60Var = new xx60(q160Var.h(), 2);
        } else {
            xx60Var = new xx60(2, 10);
        }
        d = xx60Var;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001b  */
    public xx60(Set set, int i) {
        t160 t160VarU;
        this.a = i;
        Set set2 = set;
        int i2 = t160.d;
        if (!(set2 instanceof t160) || (set2 instanceof SortedSet)) {
            Object[] array = set2.toArray();
            t160VarU = t160.u(array.length, array);
        } else {
            t160VarU = (t160) set2;
            if (t160VarU.p()) {
                Object[] array2 = set2.toArray();
                t160VarU = t160.u(array2.length, array2);
            }
        }
        this.c = t160VarU;
        wx30 wx30VarN = t160VarU.n();
        int iMax = 0;
        while (wx30VarN.hasNext()) {
            iMax = Math.max(iMax, Integer.bitCount(((Integer) wx30VarN.next()).intValue()));
        }
        this.b = iMax;
    }

    public final int a(int i, if50 if50Var) {
        if (this.c != null) {
            return this.b;
        }
        int i2 = vi50.a;
        int i3 = this.a;
        if (i2 < 29) {
            Object obj = yx60.e.get(Integer.valueOf(i3));
            return ((Integer) (obj != null ? obj : 0)).intValue();
        }
        for (int i4 = 10; i4 > 0; i4--) {
            int iN = vi50.n(i4);
            if (iN != 0 && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setEncoding(i3).setSampleRate(i).setChannelMask(iN).build(), if50Var.a().a)) {
                return i4;
            }
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xx60)) {
            return false;
        }
        xx60 xx60Var = (xx60) obj;
        if (this.a == xx60Var.a && this.b == xx60Var.b) {
            t160 t160Var = xx60Var.c;
            int i = vi50.a;
            if (Objects.equals(this.c, t160Var)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        t160 t160Var = this.c;
        return (((this.a * 31) + this.b) * 31) + (t160Var == null ? 0 : t160Var.hashCode());
    }

    public final String toString() {
        return "AudioProfile[format=" + this.a + ", maxChannelCount=" + this.b + ", channelMasks=" + String.valueOf(this.c) + "]";
    }

    public xx60(int i, int i2) {
        this.a = i;
        this.b = i2;
        this.c = null;
    }
}
