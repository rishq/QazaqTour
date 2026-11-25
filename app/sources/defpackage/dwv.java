package defpackage;

import android.graphics.Paint;
import android.graphics.Shader;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class dwv extends yl3 {
    public yuf a;
    public long b = 9205357640488583168L;

    @Override // defpackage.yl3
    public final void a(float f, long j, o71 o71Var) {
        yuf yufVar = this.a;
        if (yufVar == null || !bhw.b(this.b, j)) {
            if (bhw.f(j)) {
                this.a = null;
                this.b = 9205357640488583168L;
                yufVar = null;
            } else {
                yufVar = this.a;
                if (yufVar == null) {
                    yufVar = new yuf((byte) 26);
                    this.a = yufVar;
                }
                yufVar.z(b(j));
                this.a = yufVar;
                this.b = j;
            }
        }
        Paint paint = o71Var.a;
        long jB = uq50.b(paint.getColor());
        long j2 = vz4.b;
        if (!l610.a(jB, j2)) {
            o71Var.e(j2);
        }
        if (!Intrinsics.f(o71Var.c, yufVar != null ? yufVar.b() : null)) {
            o71Var.i(yufVar != null ? yufVar.b() : null);
        }
        if (paint.getAlpha() / 255.0f == f) {
            return;
        }
        o71Var.c(f);
    }

    public abstract Shader b(long j);
}
