package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ek extends yj {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fk b;
    public final /* synthetic */ String c;
    public final /* synthetic */ vj d;

    public /* synthetic */ ek(fk fkVar, String str, vj vjVar, byte b) {
        this.a = b;
        this.b = fkVar;
        this.c = str;
        this.d = vjVar;
    }

    @Override // defpackage.yj
    public final void a(Object obj, pxm pxmVar) {
        byte b = this.a;
        vj vjVar = this.d;
        String str = this.c;
        fk fkVar = this.b;
        switch (b) {
            case 0:
                LinkedHashMap linkedHashMap = fkVar.b;
                ArrayList arrayList = fkVar.d;
                Object obj2 = linkedHashMap.get(str);
                if (obj2 == null) {
                    i1f.m("Attempting to launch an unregistered ActivityResultLauncher with contract ", vjVar, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                    return;
                }
                int iIntValue = ((Number) obj2).intValue();
                arrayList.add(str);
                try {
                    fkVar.b(iIntValue, vjVar, obj, pxmVar);
                    return;
                } catch (Exception e) {
                    arrayList.remove(str);
                    throw e;
                }
            default:
                ArrayList arrayList2 = fkVar.d;
                Object obj3 = fkVar.b.get(str);
                if (obj3 == null) {
                    i1f.m("Attempting to launch an unregistered ActivityResultLauncher with contract ", vjVar, " and input ", obj, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
                    return;
                }
                int iIntValue2 = ((Number) obj3).intValue();
                arrayList2.add(str);
                try {
                    fkVar.b(iIntValue2, vjVar, obj, pxmVar);
                    return;
                } catch (Exception e2) {
                    arrayList2.remove(str);
                    throw e2;
                }
        }
    }

    @Override // defpackage.yj
    public final void b() {
        byte b = this.a;
        String str = this.c;
        fk fkVar = this.b;
        switch (b) {
            case 0:
                fkVar.f(str);
                break;
            default:
                fkVar.f(str);
                break;
        }
    }
}
