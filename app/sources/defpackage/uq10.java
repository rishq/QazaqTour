package defpackage;

import android.graphics.SurfaceTexture;
import android.media.MediaCodec;
import android.view.SurfaceHolder;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 uq10[], still in use, count: 1, list:
  (r0v1 uq10[]) from 0x0045: CONSTRUCTOR (r0v1 uq10[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:70) call: yra.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class uq10 {
    PREVIEW(SurfaceHolder.class, 34),
    IMAGE_CAPTURE(null, 256),
    VIDEO_CAPTURE(MediaCodec.class, 34),
    STREAM_SHARING(SurfaceTexture.class, 34),
    UNDEFINED(null, 34);

    public static final sq10 Companion = new sq10();
    public static final /* synthetic */ yra e;
    public final Class b;
    public final short c;

    static {
        e = new yra(new uq10[]{r0, r1, r2, r3, r5});
    }

    /* JADX WARN: Multi-variable type inference failed */
    public uq10(Class cls, int i) {
        super(str, i);
        this.b = cls;
        this.c = i;
    }

    public static wra getEntries() {
        return e;
    }

    public static final uq10 getFeatureGroupUseCaseType(iq10 iq10Var) {
        Companion.getClass();
        return sq10.a(iq10Var);
    }

    public static /* synthetic */ int getImageFormat$default(uq10 uq10Var, Integer num, int i, Object obj) {
        if (obj != null) {
            k530.o("Super calls with default arguments not supported in this target, function: getImageFormat");
            return 0;
        }
        if ((i & 1) != 0) {
            num = null;
        }
        return uq10Var.getImageFormat(num);
    }

    public static uq10 valueOf(String str) {
        return (uq10) Enum.valueOf(uq10.class, str);
    }

    public static uq10[] values() {
        return (uq10[]) d.clone();
    }

    public final int getDefaultImageFormat() {
        return this.c;
    }

    public final int getImageFormat(Integer num) {
        return (this != IMAGE_CAPTURE || num == null) ? this.c : num.intValue();
    }

    public final Class<?> getSurfaceClass() {
        return this.b;
    }

    @Override // java.lang.Enum
    public String toString() {
        int i = tq10.a[ordinal()];
        if (i == 1) {
            return "Preview";
        }
        if (i == 2) {
            return "ImageCapture";
        }
        if (i == 3) {
            return "VideoCapture";
        }
        if (i == 4) {
            return "StreamSharing";
        }
        if (i == 5) {
            return "Undefined";
        }
        k530.a();
        return null;
    }

    public static final uq10 getFeatureGroupUseCaseType(mq10 mq10Var) {
        Companion.getClass();
        return sq10.b(mq10Var);
    }
}
