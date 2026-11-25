package androidx.media;

import defpackage.qf20;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(qf20 qf20Var) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.a = qf20Var.f(audioAttributesImplBase.a, 1);
        audioAttributesImplBase.b = qf20Var.f(audioAttributesImplBase.b, 2);
        audioAttributesImplBase.c = qf20Var.f(audioAttributesImplBase.c, 3);
        audioAttributesImplBase.d = qf20Var.f(audioAttributesImplBase.d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, qf20 qf20Var) {
        qf20Var.getClass();
        qf20Var.j(audioAttributesImplBase.a, 1);
        qf20Var.j(audioAttributesImplBase.b, 2);
        qf20Var.j(audioAttributesImplBase.c, 3);
        qf20Var.j(audioAttributesImplBase.d, 4);
    }
}
