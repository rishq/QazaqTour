package androidx.media;

import defpackage.qf20;
import defpackage.sf20;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(qf20 qf20Var) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        sf20 sf20VarH = audioAttributesCompat.a;
        if (qf20Var.e(1)) {
            sf20VarH = qf20Var.h();
        }
        audioAttributesCompat.a = (AudioAttributesImpl) sf20VarH;
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, qf20 qf20Var) {
        qf20Var.getClass();
        AudioAttributesImpl audioAttributesImpl = audioAttributesCompat.a;
        qf20Var.i(1);
        qf20Var.k(audioAttributesImpl);
    }
}
