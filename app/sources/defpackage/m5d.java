package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class m5d extends jdq {
    public final /* synthetic */ byte g;

    public m5d(int i, int i2, byte b) {
        this.g = b;
        switch (b) {
            case 1:
                m0((((long) i2) & 4294967295L) | (((long) i) << 32));
                break;
            case 2:
                m0((((long) i2) & 4294967295L) | (((long) i) << 32));
                break;
            default:
                m0((((long) i2) & 4294967295L) | (((long) i) << 32));
                break;
        }
    }

    @Override // defpackage.jdq
    public final int Z(az azVar) {
        switch (this.g) {
        }
        return Level.ALL_INT;
    }

    @Override // defpackage.jdq
    public final void i0(long j, float f, Function1 function1) {
        byte b = this.g;
    }

    private final void s0(long j, float f, Function1 function1) {
    }

    private final void v0(long j, float f, Function1 function1) {
    }

    private final void y0(long j, float f, Function1 function1) {
    }
}
