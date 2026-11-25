package defpackage;

import android.content.Context;
import android.util.Pair;
import android.util.SparseArray;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ar30 {
    public final Context a;
    public final quy b = new quy((byte) 1);
    public final zq30 c;
    public final SparseArray d;
    public final g260 e;
    public final w670 f;
    public final we50 g;
    public final CopyOnWriteArraySet h;
    public ch50 i;
    public Pair j;
    public byte k;
    public long l;

    public ar30(x46 x46Var) {
        this.a = (Context) x46Var.c;
        zq30 zq30Var = (zq30) x46Var.f;
        i150.c(zq30Var);
        this.c = zq30Var;
        this.d = new SparseArray();
        this.e = (g260) x46Var.g;
        we50 we50Var = (we50) x46Var.h;
        this.g = we50Var;
        this.f = new w670((br30) x46Var.d, we50Var);
        this.h = new CopyOnWriteArraySet();
        new r670(new r570());
        this.k = (byte) 0;
    }
}
