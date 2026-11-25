package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class sq10 {
    public static uq10 a(iq10 iq10Var) {
        iq10Var.getClass();
        if (iq10Var instanceof h4r) {
            return uq10.PREVIEW;
        }
        if (iq10Var instanceof dbg) {
            return uq10.IMAGE_CAPTURE;
        }
        if (i54.y(iq10Var)) {
            return uq10.VIDEO_CAPTURE;
        }
        return iq10Var instanceof hcx ? uq10.STREAM_SHARING : uq10.UNDEFINED;
    }

    public static uq10 b(mq10 mq10Var) {
        mq10Var.getClass();
        int i = rq10.a[mq10Var.S().ordinal()];
        if (i == 1) {
            return uq10.IMAGE_CAPTURE;
        }
        if (i == 2) {
            return uq10.PREVIEW;
        }
        if (i != 3) {
            return i != 4 ? uq10.UNDEFINED : uq10.STREAM_SHARING;
        }
        return uq10.VIDEO_CAPTURE;
    }
}
