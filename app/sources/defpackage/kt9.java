package defpackage;

import androidx.media3.common.a;
import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class kt9 {
    public final int a;
    public final ark b;
    public final CopyOnWriteArrayList c;

    public /* synthetic */ kt9(CopyOnWriteArrayList copyOnWriteArrayList, int i, ark arkVar) {
        this.c = copyOnWriteArrayList;
        this.a = i;
        this.b = arkVar;
    }

    public void a(q96 q96Var) {
        for (drk drkVar : this.c) {
            va20.U(drkVar.a, new c9i(q96Var, drkVar.b, (byte) 12));
        }
    }

    public void b(yzi yziVar, int i, int i2, a aVar, int i3, Object obj, long j, long j2) {
        a(new crk(this, yziVar, new jqk(i, i2, aVar, i3, obj, va20.c0(j), va20.c0(j2)), (byte) 1));
    }

    public void c(yzi yziVar, int i, int i2, a aVar, int i3, Object obj, long j, long j2) {
        a(new crk(this, yziVar, new jqk(i, i2, aVar, i3, obj, va20.c0(j), va20.c0(j2)), (byte) 0));
    }

    public void d(yzi yziVar, int i, int i2, a aVar, int i3, Object obj, long j, long j2, IOException iOException, boolean z) {
        a(new gfk(this, yziVar, new jqk(i, i2, aVar, i3, obj, va20.c0(j), va20.c0(j2)), iOException, z));
    }

    public void e(yzi yziVar, int i, IOException iOException, boolean z) {
        d(yziVar, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, iOException, z);
    }

    public void f(yzi yziVar, int i, int i2, a aVar, int i3, Object obj, long j, long j2, int i4) {
        a(new vk8(this, yziVar, new jqk(i, i2, aVar, i3, obj, va20.c0(j), va20.c0(j2)), i4));
    }
}
