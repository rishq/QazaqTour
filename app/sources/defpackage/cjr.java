package defpackage;

import java.nio.FloatBuffer;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class cjr {
    public final int a;
    public final FloatBuffer b;
    public final FloatBuffer c;
    public final byte d;

    public cjr(bq8 bq8Var) {
        float[] fArr = (float[]) bq8Var.c;
        this.a = fArr.length / 3;
        this.b = j62.H(fArr);
        this.c = j62.H((float[]) bq8Var.d);
        int i = bq8Var.b;
        if (i == 1) {
            this.d = (byte) 5;
        } else if (i != 2) {
            this.d = (byte) 4;
        } else {
            this.d = (byte) 6;
        }
    }
}
