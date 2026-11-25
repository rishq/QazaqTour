package defpackage;

import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class s0g {
    public final Function2 a;
    public final /* synthetic */ byte b;

    public s0g(Function2 function2, byte b) {
        this.b = b;
        this.a = function2;
    }

    public final float a(float f, guh guhVar, guh guhVar2) {
        switch (this.b) {
            case 0:
                return Float.intBitsToFloat((int) (guhVar2.w(guhVar, (((long) Float.floatToRawIntBits(f)) & 4294967295L) | (Float.floatToRawIntBits(((int) (guhVar.g() >> 32)) / 2.0f) << 32)) & 4294967295L));
            default:
                return Float.intBitsToFloat((int) (guhVar2.w(guhVar, (((long) Float.floatToRawIntBits(((int) (guhVar.g() & 4294967295L)) / 2.0f)) & 4294967295L) | (Float.floatToRawIntBits(f) << 32)) >> 32));
        }
    }

    public final Function2 b() {
        return this.a;
    }
}
