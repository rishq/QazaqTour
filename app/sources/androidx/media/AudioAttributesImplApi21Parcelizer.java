package androidx.media;

import android.media.AudioAttributes;
import defpackage.qf20;
import defpackage.rf20;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(qf20 qf20Var) {
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21();
        audioAttributesImplApi21.a = (AudioAttributes) qf20Var.g(audioAttributesImplApi21.a, 1);
        audioAttributesImplApi21.b = qf20Var.f(audioAttributesImplApi21.b, 2);
        return audioAttributesImplApi21;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi21, qf20 qf20Var) {
        qf20Var.getClass();
        AudioAttributes audioAttributes = audioAttributesImplApi21.a;
        qf20Var.i(1);
        ((rf20) qf20Var).e.writeParcelable(audioAttributes, 0);
        qf20Var.j(audioAttributesImplApi21.b, 2);
    }
}
