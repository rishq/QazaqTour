package defpackage;

import android.content.Context;
import android.util.Pair;
import android.util.SparseArray;
import androidx.media3.common.a;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class thq {
    public static final ks8 q = new ks8((byte) 0);
    public final Context a;
    public final rhq b;
    public final SparseArray c;
    public final boolean d;
    public final ns8 e;
    public final h3y f;
    public final CopyOnWriteArraySet g;
    public final long h;
    public final ph20 i;
    public quy j = new quy((byte) 0);
    public n3y k;
    public Pair l;
    public int m;
    public byte n;
    public long o;
    public int p;

    public thq(ohq ohqVar) {
        this.a = ohqVar.a;
        rhq rhqVar = ohqVar.c;
        rhqVar.getClass();
        this.b = rhqVar;
        this.c = new SparseArray();
        ofg ofgVar = sfg.c;
        cqs cqsVar = cqs.f;
        this.d = ohqVar.d;
        h3y h3yVar = ohqVar.e;
        this.f = h3yVar;
        long j = ohqVar.g;
        this.h = j != -9223372036854775807L ? -j : -9223372036854775807L;
        ph20 ph20Var = ohqVar.h;
        this.i = ph20Var;
        this.e = new ns8(ohqVar.b, ph20Var, h3yVar);
        this.g = new CopyOnWriteArraySet();
        new a(new nud());
        this.o = -9223372036854775807L;
        this.p = -1;
        this.n = (byte) 0;
    }
}
