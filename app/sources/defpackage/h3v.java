package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class h3v implements z3s {
    public final c3v a;
    public final tfj b;

    public h3v(c3v c3vVar, tfj tfjVar) {
        c3vVar.getClass();
        tfjVar.getClass();
        this.a = c3vVar;
        this.b = tfjVar;
    }

    public static b3v a(h3v h3vVar, y3v y3vVar, long j, dpb dpbVar, String str, cpb cpbVar, String str2, yob.b bVar, List list, String str3, String str4, String str5, epb epbVar, yob.c cVar, yob.a aVar, int i) {
        String str6 = (i & 4) != 0 ? "" : str;
        cpb cpbVar2 = (i & 8) != 0 ? null : cpbVar;
        String str7 = (i & 16) != 0 ? null : str2;
        yob.b bVar2 = (i & 32) != 0 ? null : bVar;
        List list2 = (i & 64) != 0 ? null : list;
        String str8 = (i & 128) != 0 ? null : str3;
        String str9 = (i & 256) != 0 ? null : str4;
        String str10 = (i & 512) != 0 ? null : str5;
        epb epbVar2 = (i & 1024) != 0 ? null : epbVar;
        yob.c cVar2 = (i & 2048) != 0 ? null : cVar;
        yob.a aVar2 = (i & 4096) != 0 ? null : aVar;
        h3vVar.getClass();
        return new b3v(0L, y3vVar.getName(), str6, dpbVar, y3vVar.a(), j, cpbVar2, str7, bVar2, list2, str8, str9, str10, epbVar2, cVar2, aVar2);
    }

    public final qgn b() {
        tfj.i(this.b, "SearchHistoryWorker", "Fetching search history", luv.b(pfj.a), 4);
        e3v e3vVar = (e3v) this.a;
        return new qin(new qin(lwi.T(e3vVar.a, new String[]{"SearchHistoryItem"}, new vz(e3vVar, (byte) 29)), new o6s(new f3v(this, (byte) 0), (byte) 3), (byte) 0), new o6s(new ftu((byte) 9), (byte) 4), (byte) 0).B(new nyi());
    }
}
