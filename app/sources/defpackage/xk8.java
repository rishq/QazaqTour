package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.lang.reflect.Constructor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class xk8 implements vpi {
    public final /* synthetic */ byte b;

    public static /* synthetic */ void d(int i, int i2, Object obj, String str) {
        throw new IllegalArgumentException(str + i + obj + i2);
    }

    public static /* synthetic */ void f(Object obj, String str) {
        throw new IllegalStateException(str + obj + CoreConstants.SINGLE_QUOTE_CHAR);
    }

    public static /* synthetic */ void g(String str, Object obj, Object obj2, Object obj3) {
        throw new zo6(str + obj + obj2 + obj3);
    }

    public static /* synthetic */ void h(StringBuilder sb, Object obj) {
        sb.append(" with ");
        sb.append(obj);
        throw new ClassCastException(sb.toString());
    }

    public Constructor a() {
        switch (this.b) {
            case 14:
                if (Boolean.TRUE.equals(Class.forName("androidx.media3.decoder.flac.FlacLibrary").getMethod("isAvailable", null).invoke(null, null))) {
                    return Class.forName("androidx.media3.decoder.flac.FlacExtractor").asSubclass(c7c.class).getConstructor(Integer.TYPE);
                }
                return null;
            default:
                return Class.forName("androidx.media3.decoder.midi.MidiExtractor").asSubclass(c7c.class).getConstructor(null);
        }
    }

    @Override // defpackage.vpi
    public void invoke(Object obj) {
        gz0 gz0Var = (gz0) obj;
        switch (this.b) {
            case 0:
                gz0Var.getClass();
                break;
            case 1:
                gz0Var.getClass();
                break;
            case 2:
                gz0Var.getClass();
                break;
            case 3:
                gz0Var.getClass();
                break;
            case 4:
                gz0Var.getClass();
                break;
            case 5:
                gz0Var.getClass();
                break;
            case 6:
                gz0Var.getClass();
                break;
            case 7:
                gz0Var.getClass();
                break;
            default:
                gz0Var.getClass();
                break;
        }
    }
}
