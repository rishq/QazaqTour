package defpackage;

import android.content.Context;
import android.os.VibrationEffect;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class pn3 {
    public final Context a;

    public pn3(ofy ofyVar, Context context) {
        ofyVar.getClass();
        this.a = context;
    }

    public static VibrationEffect a(pn3 pn3Var) {
        long[] jArr = new long[2];
        int[] iArr = new int[2];
        int i = 0;
        while (i < 1) {
            int i2 = i + 1;
            int i3 = i * 2;
            jArr[i3] = 0;
            int i4 = i3 + 1;
            jArr[i4] = 50;
            iArr[i3] = 0;
            iArr[i4] = 255 * i2;
            i = i2;
        }
        VibrationEffect vibrationEffectCreateWaveform = VibrationEffect.createWaveform(jArr, iArr, -1);
        vibrationEffectCreateWaveform.getClass();
        return vibrationEffectCreateWaveform;
    }

    public jg9 b(long j, n40 n40Var) {
        String str;
        ri1.a.getClass();
        String strA = ri1.a(this.a);
        String strA2 = z7v.a("VSVyEmxVWhNSCAQKbj1aG3k0ZlRQJWEbbzV0EX85XAs=");
        if ((n40Var == null || (str = n40Var.b) == null) && (n40Var == null || (str = n40Var.a) == null)) {
            str = null;
        }
        return nie.z(j, strA, strA2, str);
    }

    public /* synthetic */ pn3(Context context) {
        this.a = context;
    }
}
