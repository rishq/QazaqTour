package defpackage;

import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class kvw implements tfj {
    public final /* synthetic */ lvw a;

    public kvw(lvw lvwVar) {
        this.a = lvwVar;
    }

    @Override // defpackage.tfj
    public final void a(String str, String str2, Map map, Set set) {
        coi.r(str, str2, map, set);
        this.a.a(new jvw(qfj.DEBUG, str, str2, null, map, set));
    }

    @Override // defpackage.tfj
    public final void d(String str, String str2, Map map, Set set) {
        coi.r(str, str2, map, set);
        this.a.a(new jvw(qfj.VERBOSE, str, str2, null, map, set));
    }

    @Override // defpackage.tfj
    public final void e(String str, String str2, Throwable th, Map map, Set set) {
        coi.r(str, str2, map, set);
        this.a.a(new jvw(qfj.ERROR, str, str2, th, map, set));
    }

    @Override // defpackage.tfj
    public final void f(String str, String str2, Throwable th, Map map, Set set) {
        coi.r(str, str2, map, set);
        this.a.a(new jvw(qfj.WARN, str, str2, th, map, set));
    }

    @Override // defpackage.tfj
    public final void g(String str, String str2, Set set) {
        str.getClass();
        str2.getClass();
        set.getClass();
        qfj qfjVar = qfj.CRUMB;
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        this.a.a(new jvw(qfjVar, str, str2, null, aaaVar, set));
    }

    @Override // defpackage.tfj
    public final void l(String str, String str2, Map map, Set set) {
        coi.r(str, str2, map, set);
        this.a.a(new jvw(qfj.INFO, str, str2, null, map, set));
    }
}
