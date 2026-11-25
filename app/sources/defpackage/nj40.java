package defpackage;

import com.google.android.gms.internal.ads.zzben;
import io.ktor.sse.ServerSentEventKt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class nj40 implements xll {
    public final Set a;
    public final boolean b;
    public final int c;
    public final zzben d;
    public final boolean f;
    public final ArrayList e = new ArrayList();
    public final HashMap g = new HashMap();

    public nj40(HashSet hashSet, boolean z, int i, zzben zzbenVar, List list, boolean z2) {
        this.a = hashSet;
        this.b = z;
        this.c = i;
        this.d = zzbenVar;
        this.f = z2;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (str.startsWith("custom:")) {
                    String[] strArrSplit = str.split(ServerSentEventKt.COLON, 3);
                    if (strArrSplit.length == 3) {
                        if ("true".equals(strArrSplit[2])) {
                            this.g.put(strArrSplit[1], Boolean.TRUE);
                        } else if ("false".equals(strArrSplit[2])) {
                            this.g.put(strArrSplit[1], Boolean.FALSE);
                        }
                    }
                } else {
                    this.e.add(str);
                }
            }
        }
    }

    @Override // defpackage.atk
    public final int a() {
        return this.c;
    }

    @Override // defpackage.atk
    public final boolean b() {
        return this.f;
    }

    @Override // defpackage.atk
    public final boolean c() {
        return this.b;
    }

    @Override // defpackage.atk
    public final Set d() {
        return this.a;
    }
}
