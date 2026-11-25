package defpackage;

import android.graphics.PointF;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class fa3 {
    public static final fa3 a = new fa3();

    public static Pair a(PointF pointF, PointF pointF2) {
        float f = (pointF2.x + pointF.x) / 2.0f;
        return new Pair(new PointF(f, pointF.y), new PointF(f, pointF2.y));
    }
}
