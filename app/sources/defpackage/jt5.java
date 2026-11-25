package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class jt5 {
    public final String a;
    public final Context b;
    public final byte c;
    public final int d;
    public final String e;
    public final kax f;
    public final s0f g;
    public final vnv h;
    public final dfz i;
    public final boolean j;
    public final long k;
    public final short l;
    public final kax m;
    public final ug5 n;
    public final boolean o;
    public Boolean p;
    public final kvg q;
    public final boolean r;
    public final boolean s;
    public File t;
    public LinkedHashSet u;

    public jt5(String str, Context context, int i, long j) {
        e0t e0tVar = cd2.b;
        s0f s0fVar = new s0f((byte) 9);
        vnv vnvVar = vnv.US;
        dfz dfzVar = new dfz();
        dfzVar.a = new HashSet();
        es8 es8Var = new es8();
        elv elvVar = cd2.d;
        ug5 ug5Var = cd2.c;
        Boolean bool = Boolean.FALSE;
        str.getClass();
        vnvVar.getClass();
        LinkedHashSet linkedHashSetA = es8Var.a();
        kvg kvgVar = new kvg();
        this.a = str;
        this.b = context;
        this.c = (byte) 30;
        this.d = i;
        this.e = "$default_instance";
        this.f = e0tVar;
        this.g = s0fVar;
        this.h = vnvVar;
        this.i = dfzVar;
        this.j = true;
        this.k = j;
        this.l = (short) 30000;
        this.m = elvVar;
        this.n = ug5Var;
        this.o = true;
        this.p = bool;
        this.q = kvgVar;
        this.r = true;
        this.s = true;
        this.u = CollectionsKt.P0(linkedHashSetA);
        new es8().e.add(new it5(this, (byte) 0));
        es8Var.a = false;
        ArrayList arrayList = es8Var.e;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((Function1) it.next()).invoke(es8Var);
        }
        this.u = es8Var.a();
        arrayList.add(new it5(this, (byte) 1));
    }

    public final File a() {
        if (this.t == null) {
            Context context = this.b;
            File dir = context.getDir("amplitude", 0);
            StringBuilder sb = new StringBuilder();
            sb.append(context.getPackageName());
            sb.append('/');
            File file = new File(dir, u.p(sb, this.e, "/analytics/"));
            this.t = file;
            file.mkdirs();
        }
        File file2 = this.t;
        file2.getClass();
        return file2;
    }
}
