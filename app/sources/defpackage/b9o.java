package defpackage;

import java.util.Map;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class b9o implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ d9o c;

    public /* synthetic */ b9o(d9o d9oVar, byte b) {
        this.b = b;
        this.c = d9oVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        d9o d9oVar = this.c;
        switch (b) {
            case 0:
                euw euwVar = d9oVar.l;
                skd skdVar = d9oVar.m;
                blg blgVar = d9oVar.a;
                String versionName = blgVar.h.getProject().getVersionName();
                if (versionName == null) {
                    versionName = "UNKNOWN";
                }
                String packageName = blgVar.h.getProject().getPackageName();
                return new gco(euwVar, skdVar, versionName, packageName != null ? packageName : "UNKNOWN", blgVar.c, blgVar.d, new b9o(d9oVar, (byte) 11), new b9o(d9oVar, (byte) 1), new b9o(d9oVar, (byte) 2), d9oVar.c);
            case 1:
                u0v u0vVar = d9oVar.e;
                if (u0vVar != null) {
                    return (String) u0vVar.invoke();
                }
                return null;
            case 2:
                u0v u0vVar2 = d9oVar.f;
                if (u0vVar2 != null) {
                    return (Map) u0vVar2.invoke();
                }
                aaa aaaVar = aaa.b;
                aaaVar.getClass();
                return aaaVar;
            case 3:
                return d9o.d(d9oVar);
            case 4:
                return (paz) d9oVar.b().b.getValue();
            case 5:
                return (y8o) d9oVar.b().e.getValue();
            case 6:
                return d9oVar.p;
            case 7:
                return d9oVar.g;
            case 8:
                al3 al3Var = d9oVar.i;
                return Integer.valueOf(al3Var != null ? al3Var.a() : 100);
            case 9:
                return (paz) d9oVar.b().b.getValue();
            case 10:
                return (y8o) d9oVar.b().e.getValue();
            default:
                return d9oVar.d;
        }
    }
}
